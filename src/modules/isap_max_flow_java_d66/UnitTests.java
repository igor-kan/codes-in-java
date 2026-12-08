package com.igorkan.modules.isap_max_flow_java_d66;

import java.util.*;

public final class UnitTests {
    public static void main(String[] args) {
        Validation.requirePositive(1);
        Core core = new Core();
    Types.FlowEdge[] diamond = {
        new Types.FlowEdge(0, 1, 3L),
        new Types.FlowEdge(0, 2, 2L),
        new Types.FlowEdge(1, 2, 1L),
        new Types.FlowEdge(1, 3, 2L),
        new Types.FlowEdge(2, 3, 3L),
    };
    if (core.maxFlow(4, 0, 3, diamond).maxFlow() != 5L) {
        throw new AssertionError("diamond max flow");
    }
    Types.FlowEdge[] path = {
        new Types.FlowEdge(0, 1, 7L),
        new Types.FlowEdge(1, 2, 3L),
        new Types.FlowEdge(2, 3, 5L),
    };
    if (core.maxFlow(4, 0, 3, path).maxFlow() != 3L) {
        throw new AssertionError("path max flow");
    }
    Types.FlowEdge[] lonely = {new Types.FlowEdge(0, 1, 9L)};
    if (core.maxFlow(3, 0, 2, lonely).maxFlow() != 0L) {
        throw new AssertionError("disconnected flow");
    }
    if (core.maxFlow(1, 0, 0, new Types.FlowEdge[0]).maxFlow() != 0L) {
        throw new AssertionError("singleton flow");
    }
        Invariants.ensure(true, "unit ok");
    }
}
