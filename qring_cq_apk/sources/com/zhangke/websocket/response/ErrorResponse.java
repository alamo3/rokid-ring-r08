package com.zhangke.websocket.response;

import com.zhangke.websocket.request.Request;

/* JADX INFO: loaded from: classes4.dex */
public class ErrorResponse {
    public int a;
    public Throwable b;
    public Request c;
    public Response d;
    public String e;
    public Object f;

    public Throwable getCause() {
        return this.b;
    }

    public String getDescription() {
        return this.e;
    }

    public int getErrorCode() {
        return this.a;
    }

    public Request getRequestData() {
        return this.c;
    }

    public Object getReserved() {
        return this.f;
    }

    public Response getResponseData() {
        return this.d;
    }

    public void init(Request request, int i, Throwable th) {
        this.c = request;
        this.b = th;
        this.a = i;
    }

    public void release() {
        ResponseFactory.releaseErrorResponse(this);
    }

    public void setCause(Throwable th) {
        this.b = th;
    }

    public void setDescription(String str) {
        this.e = str;
    }

    public void setErrorCode(int i) {
        this.a = i;
    }

    public void setRequestData(Request request) {
        this.c = request;
    }

    public void setReserved(Object obj) {
        this.f = obj;
    }

    public void setResponseData(Response response) {
        this.d = response;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[@ErrorResponse");
        sb.append(hashCode());
        sb.append(",");
        sb.append("errorCode=");
        sb.append(this.a);
        sb.append(",");
        sb.append("cause=");
        Throwable th = this.b;
        sb.append(th == null ? "null" : th.toString());
        sb.append(",");
        sb.append("requestData=");
        Request request = this.c;
        sb.append(request != null ? request.toString() : "null");
        sb.append(",");
        sb.append("responseData=");
        Response response = this.d;
        sb.append(response != null ? response.toString() : "null");
        sb.append(",");
        sb.append("description=");
        sb.append(this.e);
        sb.append(",");
        if (this.f != null) {
            sb.append("reserved=");
            sb.append(this.f.toString());
            sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }
}
