package com.androidnetworking.interfaces;

import com.androidnetworking.error.ANError;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public interface OkHttpResponseListener {
    void onError(ANError aNError);

    void onResponse(Response response);
}
