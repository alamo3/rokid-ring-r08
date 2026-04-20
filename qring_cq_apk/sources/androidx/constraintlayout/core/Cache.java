package androidx.constraintlayout.core;

import androidx.constraintlayout.core.Pools;

/* JADX INFO: loaded from: classes.dex */
public class Cache {
    public Pools.Pool a = new Pools.SimplePool(256);
    public Pools.Pool b = new Pools.SimplePool(256);
    public Pools.Pool c = new Pools.SimplePool(256);
    public SolverVariable[] d = new SolverVariable[32];
}
