package com.qcwireless.smart.ui.config.supdia.acp;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class Acp {
    public volatile boolean a;
    public AcpManager b;

    public static class HolderClass {
        public static final Acp a = new Acp();

        private HolderClass() {
        }
    }

    public static Acp getInstance(Context context) {
        Acp acp = HolderClass.a;
        acp.init(context);
        return acp;
    }

    private void init(Context context) {
        if (this.a) {
            return;
        }
        this.b = new AcpManager(context.getApplicationContext());
        this.a = true;
    }

    public AcpManager getAcpManager() {
        return this.b;
    }

    public void onDestroy() {
        this.b.onDestroy();
    }

    public void request(AcpOptions acpOptions, AcpListener acpListener) {
        this.b.request(acpOptions, acpListener);
    }
}
