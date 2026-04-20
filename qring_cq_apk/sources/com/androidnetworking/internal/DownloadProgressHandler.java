package com.androidnetworking.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.androidnetworking.interfaces.DownloadProgressListener;
import com.androidnetworking.model.Progress;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadProgressHandler extends Handler {
    public final DownloadProgressListener a;

    public DownloadProgressHandler(DownloadProgressListener downloadProgressListener) {
        super(Looper.getMainLooper());
        this.a = downloadProgressListener;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        DownloadProgressListener downloadProgressListener = this.a;
        if (downloadProgressListener != null) {
            Progress progress = (Progress) message.obj;
            downloadProgressListener.onProgress(progress.currentBytes, progress.totalBytes);
        }
    }
}
