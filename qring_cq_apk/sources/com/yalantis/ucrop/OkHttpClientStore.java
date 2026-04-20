package com.yalantis.ucrop;

import androidx.annotation.NonNull;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public class OkHttpClientStore {
    public static final OkHttpClientStore b = new OkHttpClientStore();
    public OkHttpClient a;

    private OkHttpClientStore() {
    }

    @NonNull
    public OkHttpClient getClient() {
        if (this.a == null) {
            this.a = new OkHttpClient();
        }
        return this.a;
    }

    public void setClient(@NonNull OkHttpClient okHttpClient) {
        this.a = okHttpClient;
    }
}
