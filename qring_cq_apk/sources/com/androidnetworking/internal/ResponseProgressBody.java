package com.androidnetworking.internal;

import com.androidnetworking.interfaces.DownloadProgressListener;
import com.androidnetworking.model.Progress;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
public class ResponseProgressBody extends ResponseBody {
    public final ResponseBody c;
    public BufferedSource d;
    public DownloadProgressHandler e;

    public ResponseProgressBody(ResponseBody responseBody, DownloadProgressListener downloadProgressListener) {
        this.c = responseBody;
        if (downloadProgressListener != null) {
            this.e = new DownloadProgressHandler(downloadProgressListener);
        }
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public long getContentLength() {
        return this.c.getContentLength();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public MediaType getD() {
        return this.c.getD();
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public BufferedSource getSource() {
        if (this.d == null) {
            this.d = Okio.buffer(source(this.c.getSource()));
        }
        return this.d;
    }

    private Source source(Source source) {
        return new ForwardingSource(source) { // from class: com.androidnetworking.internal.ResponseProgressBody.1
            public long b;

            @Override // okio.ForwardingSource, okio.Source
            public long read(Buffer buffer, long j) throws IOException {
                long j2 = super.read(buffer, j);
                this.b += j2 != -1 ? j2 : 0L;
                if (ResponseProgressBody.this.e != null) {
                    ResponseProgressBody.this.e.obtainMessage(1, new Progress(this.b, ResponseProgressBody.this.c.getContentLength())).sendToTarget();
                }
                return j2;
            }
        };
    }
}
