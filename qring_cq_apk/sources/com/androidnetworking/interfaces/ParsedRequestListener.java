package com.androidnetworking.interfaces;

import com.androidnetworking.error.ANError;

/* JADX INFO: loaded from: classes2.dex */
public interface ParsedRequestListener<T> {
    void onError(ANError aNError);

    void onResponse(T t);
}
