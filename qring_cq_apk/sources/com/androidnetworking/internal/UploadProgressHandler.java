package com.androidnetworking.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.androidnetworking.interfaces.UploadProgressListener;
import com.androidnetworking.model.Progress;

/* JADX INFO: loaded from: classes2.dex */
public class UploadProgressHandler extends Handler {
    public final UploadProgressListener a;

    public UploadProgressHandler(UploadProgressListener uploadProgressListener) {
        super(Looper.getMainLooper());
        this.a = uploadProgressListener;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        UploadProgressListener uploadProgressListener = this.a;
        if (uploadProgressListener != null) {
            Progress progress = (Progress) message.obj;
            uploadProgressListener.onProgress(progress.currentBytes, progress.totalBytes);
        }
    }
}
