package com.oudmon.ble.base.communication;

/* JADX INFO: loaded from: classes4.dex */
public class JPackageManager {
    public static JPackageManager b;
    public int a = 20;

    private JPackageManager() {
    }

    public static JPackageManager getInstance() {
        if (b == null) {
            synchronized (JPackageManager.class) {
                try {
                    if (b == null) {
                        b = new JPackageManager();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public int getLength() {
        return Math.max(this.a, 20);
    }

    public void setLength(int i) {
        this.a = i;
    }
}
