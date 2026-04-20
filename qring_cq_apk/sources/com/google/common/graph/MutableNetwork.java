package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
public interface MutableNetwork<N, E> extends Network<N, E> {
    @CanIgnoreReturnValue
    boolean addEdge(EndpointPair<N> endpointPair, E e);

    @CanIgnoreReturnValue
    boolean addEdge(N n, N n2, E e);

    @CanIgnoreReturnValue
    boolean addNode(N n);

    @Override // com.google.common.graph.Network
    /* synthetic */ Set adjacentEdges(Object obj);

    @Override // com.google.common.graph.Network
    /* synthetic */ Set adjacentNodes(Object obj);

    @Override // com.google.common.graph.Network
    /* synthetic */ boolean allowsParallelEdges();

    @Override // com.google.common.graph.Network
    /* synthetic */ boolean allowsSelfLoops();

    @Override // com.google.common.graph.Network
    /* synthetic */ Graph asGraph();

    @Override // com.google.common.graph.Network
    /* synthetic */ int degree(Object obj);

    @Override // com.google.common.graph.Network
    @CheckForNull
    /* synthetic */ Object edgeConnectingOrNull(EndpointPair endpointPair);

    @Override // com.google.common.graph.Network
    @CheckForNull
    /* synthetic */ Object edgeConnectingOrNull(Object obj, Object obj2);

    @Override // com.google.common.graph.Network
    /* synthetic */ ElementOrder edgeOrder();

    @Override // com.google.common.graph.Network
    /* synthetic */ Set edges();

    @Override // com.google.common.graph.Network
    /* synthetic */ Set edgesConnecting(EndpointPair endpointPair);

    @Override // com.google.common.graph.Network
    /* synthetic */ Set edgesConnecting(Object obj, Object obj2);

    @Override // com.google.common.graph.Network
    /* synthetic */ boolean hasEdgeConnecting(EndpointPair endpointPair);

    @Override // com.google.common.graph.Network
    /* synthetic */ boolean hasEdgeConnecting(Object obj, Object obj2);

    @Override // com.google.common.graph.Network
    /* synthetic */ int inDegree(Object obj);

    @Override // com.google.common.graph.Network
    /* synthetic */ Set inEdges(Object obj);

    @Override // com.google.common.graph.Network
    /* synthetic */ Set incidentEdges(Object obj);

    @Override // com.google.common.graph.Network
    /* synthetic */ EndpointPair incidentNodes(Object obj);

    @Override // com.google.common.graph.Network
    /* synthetic */ boolean isDirected();

    @Override // com.google.common.graph.Network
    /* synthetic */ ElementOrder nodeOrder();

    @Override // com.google.common.graph.Network
    /* synthetic */ Set nodes();

    @Override // com.google.common.graph.Network
    /* synthetic */ int outDegree(Object obj);

    @Override // com.google.common.graph.Network
    /* synthetic */ Set outEdges(Object obj);

    @Override // com.google.common.graph.Network, com.google.common.graph.PredecessorsFunction
    /* bridge */ /* synthetic */ default Iterable predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.Network, com.google.common.graph.PredecessorsFunction
    /* synthetic */ Set predecessors(Object obj);

    @CanIgnoreReturnValue
    boolean removeEdge(E e);

    @CanIgnoreReturnValue
    boolean removeNode(N n);

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction
    /* bridge */ /* synthetic */ default Iterable successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction
    /* synthetic */ Set successors(Object obj);
}
