package com.androidnetworking.internal;

import com.androidnetworking.common.ANRequest;
import com.androidnetworking.common.ANResponse;
import com.androidnetworking.common.Priority;
import com.androidnetworking.common.ResponseType;
import com.androidnetworking.core.Core;
import com.androidnetworking.error.ANError;
import com.androidnetworking.utils.SourceCloseUtil;
import com.androidnetworking.utils.Utils;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public class InternalRunnable implements Runnable {
    public final Priority a;
    public final int b;
    public final ANRequest c;

    public InternalRunnable(ANRequest aNRequest) {
        this.c = aNRequest;
        this.b = aNRequest.getSequenceNumber();
        this.a = aNRequest.getPriority();
    }

    private void deliverError(final ANRequest aNRequest, final ANError aNError) {
        Core.getInstance().getExecutorSupplier().forMainThreadTasks().execute(new Runnable() { // from class: com.androidnetworking.internal.InternalRunnable.1
            @Override // java.lang.Runnable
            public void run() {
                aNRequest.deliverError(aNError);
                aNRequest.finish();
            }
        });
    }

    private void executeDownloadRequest() {
        try {
            Response responsePerformDownloadRequest = InternalNetworking.performDownloadRequest(this.c);
            if (responsePerformDownloadRequest == null) {
                deliverError(this.c, Utils.getErrorForConnection(new ANError()));
            } else if (responsePerformDownloadRequest.code() >= 400) {
                deliverError(this.c, Utils.getErrorForServerResponse(new ANError(responsePerformDownloadRequest), this.c, responsePerformDownloadRequest.code()));
            } else {
                this.c.updateDownloadCompletion();
            }
        } catch (Exception e) {
            deliverError(this.c, Utils.getErrorForConnection(new ANError(e)));
        }
    }

    private void executeSimpleRequest() {
        Response responsePerformSimpleRequest = null;
        try {
            try {
                responsePerformSimpleRequest = InternalNetworking.performSimpleRequest(this.c);
            } catch (Exception e) {
                deliverError(this.c, Utils.getErrorForConnection(new ANError(e)));
            }
            if (responsePerformSimpleRequest == null) {
                deliverError(this.c, Utils.getErrorForConnection(new ANError()));
            } else if (this.c.getResponseAs() == ResponseType.OK_HTTP_RESPONSE) {
                this.c.deliverOkHttpResponse(responsePerformSimpleRequest);
            } else if (responsePerformSimpleRequest.code() >= 400) {
                deliverError(this.c, Utils.getErrorForServerResponse(new ANError(responsePerformSimpleRequest), this.c, responsePerformSimpleRequest.code()));
            } else {
                ANResponse response = this.c.parseResponse(responsePerformSimpleRequest);
                if (response.isSuccess()) {
                    response.setOkHttpResponse(responsePerformSimpleRequest);
                    this.c.deliverResponse(response);
                    return;
                }
                deliverError(this.c, response.getError());
            }
        } finally {
            SourceCloseUtil.close(null, this.c);
        }
    }

    private void executeUploadRequest() {
        Response responsePerformUploadRequest = null;
        try {
            try {
                responsePerformUploadRequest = InternalNetworking.performUploadRequest(this.c);
            } catch (Exception e) {
                deliverError(this.c, Utils.getErrorForConnection(new ANError(e)));
            }
            if (responsePerformUploadRequest == null) {
                deliverError(this.c, Utils.getErrorForConnection(new ANError()));
            } else if (this.c.getResponseAs() == ResponseType.OK_HTTP_RESPONSE) {
                this.c.deliverOkHttpResponse(responsePerformUploadRequest);
            } else if (responsePerformUploadRequest.code() >= 400) {
                deliverError(this.c, Utils.getErrorForServerResponse(new ANError(responsePerformUploadRequest), this.c, responsePerformUploadRequest.code()));
            } else {
                ANResponse response = this.c.parseResponse(responsePerformUploadRequest);
                if (response.isSuccess()) {
                    response.setOkHttpResponse(responsePerformUploadRequest);
                    this.c.deliverResponse(response);
                    return;
                }
                deliverError(this.c, response.getError());
            }
        } finally {
            SourceCloseUtil.close(null, this.c);
        }
    }

    public Priority getPriority() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.setRunning(true);
        int requestType = this.c.getRequestType();
        if (requestType == 0) {
            executeSimpleRequest();
        } else if (requestType == 1) {
            executeDownloadRequest();
        } else if (requestType == 2) {
            executeUploadRequest();
        }
        this.c.setRunning(false);
    }
}
