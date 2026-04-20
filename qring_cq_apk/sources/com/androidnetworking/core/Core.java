package com.androidnetworking.core;

/* JADX INFO: loaded from: classes2.dex */
public class Core {
    public static Core b;
    public final ExecutorSupplier a = new DefaultExecutorSupplier();

    private Core() {
    }

    public static Core getInstance() {
        if (b == null) {
            synchronized (Core.class) {
                try {
                    if (b == null) {
                        b = new Core();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static void shutDown() {
        if (b != null) {
            b = null;
        }
    }

    public ExecutorSupplier getExecutorSupplier() {
        return this.a;
    }
}
