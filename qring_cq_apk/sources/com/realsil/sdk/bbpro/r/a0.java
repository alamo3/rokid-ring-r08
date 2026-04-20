package com.realsil.sdk.bbpro.r;

import androidx.camera.core.SafeCloseImageReaderProxy;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements Runnable {
    public final /* synthetic */ SafeCloseImageReaderProxy a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.safeClose();
    }
}
