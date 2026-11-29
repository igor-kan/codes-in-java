package com.igorkan.modules.tdigest_quantile_java_d62;

import java.util.*;

public final class Core implements Contract {
    private final double compression;
    private final java.util.List<Types.Centroid> centroids = new java.util.ArrayList<>();
    private long count;
    private double min;
    private double max;

    public Core(double compression) {
        this.compression = Math.max(compression, 10.0);
    }

    @Override
    public void add(double x) {
        if (Double.isNaN(x) || Double.isInfinite(x)) {
            return;
        }
        if (count == 0) {
            min = x;
            max = x;
        } else {
            if (x < min) min = x;
            if (x > max) max = x;
        }
        centroids.add(new Types.Centroid(x, 1.0));
        count++;
        if (centroids.size() > (int) (4.0 * compression) + 16) {
            compress();
        }
    }

    private double scale(double q) {
        if (q <= 0.0) return 0.0;
        if (q >= 1.0) return compression;
        return compression * (Math.asin(2.0 * q - 1.0) / Math.PI + 0.5);
    }

    private void compress() {
        if (centroids.size() < 2) {
            return;
        }
        centroids.sort((a, b) -> Double.compare(a.mean(), b.mean()));
        java.util.List<Types.Centroid> merged = new java.util.ArrayList<>(centroids.size());
        double total = (double) count;
        double accumulated = 0.0;
        int i = 0;
        while (i < centroids.size()) {
            Types.Centroid current = centroids.get(i);
            double startScale = scale(accumulated / total);
            accumulated += current.weight();
            i++;
            while (i < centroids.size()) {
                Types.Centroid next = centroids.get(i);
                if (scale((accumulated + next.weight()) / total) - startScale > 1.0) {
                    break;
                }
                double weight = current.weight() + next.weight();
                current = new Types.Centroid(
                    (current.mean() * current.weight() + next.mean() * next.weight()) / weight,
                    weight);
                accumulated += next.weight();
                i++;
            }
            merged.add(current);
        }
        centroids.clear();
        centroids.addAll(merged);
    }

    public void merge(Core other) {
        if (other == null || other.count == 0) {
            return;
        }
        if (count == 0) {
            min = other.min;
            max = other.max;
        } else {
            if (other.min < min) min = other.min;
            if (other.max > max) max = other.max;
        }
        centroids.addAll(other.centroids);
        count += other.count;
        compress();
    }

    @Override
    public double quantile(double q) {
        if (count == 0) {
            return Double.NaN;
        }
        if (q <= 0.0) return min;
        if (q >= 1.0) return max;
        if (centroids.size() == 1) {
            return centroids.get(0).mean();
        }
        double total = (double) count;
        double[] centers = new double[centroids.size()];
        double cumulative = 0.0;
        for (int i = 0; i < centroids.size(); i++) {
            Types.Centroid centroid = centroids.get(i);
            centers[i] = (cumulative + centroid.weight() / 2.0) / total;
            cumulative += centroid.weight();
        }
        if (q <= centers[0]) {
            double t = q / centers[0];
            return min + (centroids.get(0).mean() - min) * t;
        }
        int last = centers.length - 1;
        if (q >= centers[last]) {
            double t = (q - centers[last]) / (1.0 - centers[last]);
            return centroids.get(last).mean() + (max - centroids.get(last).mean()) * t;
        }
        for (int i = 0; i < last; i++) {
            if (q >= centers[i] && q <= centers[i + 1]) {
                double span = centers[i + 1] - centers[i];
                if (span <= 0.0) {
                    return (centroids.get(i).mean() + centroids.get(i + 1).mean()) / 2.0;
                }
                double t = (q - centers[i]) / span;
                return centroids.get(i).mean()
                    + (centroids.get(i + 1).mean() - centroids.get(i).mean()) * t;
            }
        }
        return max;
    }

    @Override
    public long count() {
        return count;
    }

    @Override
    public double min() {
        return min;
    }

    @Override
    public double max() {
        return max;
    }

    public Types.DigestSummary summary() {
        return new Types.DigestSummary(count, min, max, centroids.size());
    }
}
