package com.androidnetworking.interfaces;

import com.androidnetworking.error.ANError;

/* JADX INFO: loaded from: classes2.dex */
public interface DownloadListener {
    void onDownloadComplete();

    void onError(ANError aNError);
}
