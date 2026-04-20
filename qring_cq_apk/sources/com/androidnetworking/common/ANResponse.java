package com.androidnetworking.common;

import com.androidnetworking.error.ANError;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public class ANResponse<T> {
    public final Object a;
    public final ANError b;
    public Response c;

    public ANResponse(T t) {
        this.a = t;
        this.b = null;
    }

    public static <T> ANResponse<T> failed(ANError aNError) {
        return new ANResponse<>(aNError);
    }

    public static <T> ANResponse<T> success(T t) {
        return new ANResponse<>(t);
    }

    public ANError getError() {
        return this.b;
    }

    public Response getOkHttpResponse() {
        return this.c;
    }

    public T getResult() {
        return (T) this.a;
    }

    public boolean isSuccess() {
        return this.b == null;
    }

    public void setOkHttpResponse(Response response) {
        this.c = response;
    }

    public ANResponse(ANError aNError) {
        this.a = null;
        this.b = aNError;
    }
}
