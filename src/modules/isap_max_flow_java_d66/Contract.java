package com.igorkan.modules.isap_max_flow_java_d66;

public interface Contract {
    Types.FlowReport maxFlow(int nodes, int source, int sink, Types.FlowEdge[] edges);
}
