package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
public interface MutableGraph<N> extends Graph<N> {
    @CanIgnoreReturnValue
    boolean addNode(N n);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ Set adjacentNodes(Object obj);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ boolean allowsSelfLoops();

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ int degree(Object obj);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ Set edges();

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ boolean hasEdgeConnecting(EndpointPair endpointPair);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ boolean hasEdgeConnecting(Object obj, Object obj2);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ int inDegree(Object obj);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ ElementOrder incidentEdgeOrder();

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ Set incidentEdges(Object obj);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ boolean isDirected();

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ ElementOrder nodeOrder();

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ Set nodes();

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph
    /* synthetic */ int outDegree(Object obj);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph, com.google.common.graph.PredecessorsFunction
    /* bridge */ /* synthetic */ default Iterable predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph, com.google.common.graph.PredecessorsFunction
    /* synthetic */ Set predecessors(Object obj);

    @CanIgnoreReturnValue
    boolean putEdge(EndpointPair<N> endpointPair);

    @CanIgnoreReturnValue
    boolean putEdge(N n, N n2);

    @CanIgnoreReturnValue
    boolean removeEdge(EndpointPair<N> endpointPair);

    @CanIgnoreReturnValue
    boolean removeEdge(N n, N n2);

    @CanIgnoreReturnValue
    boolean removeNode(N n);

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction
    /* bridge */ /* synthetic */ default Iterable successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.Graph, com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction
    /* synthetic */ Set successors(Object obj);
}
