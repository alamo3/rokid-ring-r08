package com.androidnetworking.internal;

import com.androidnetworking.interfaces.UploadProgressListener;
import com.androidnetworking.model.Progress;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* JADX INFO: loaded from: classes2.dex */
public class RequestProgressBody extends RequestBody {
    public final RequestBody b;
    public BufferedSink c;
    public UploadProgressHandler d;

    public RequestProgressBody(RequestBody requestBody, UploadProgressListener uploadProgressListener) {
        this.b = requestBody;
        if (uploadProgressListener != null) {
            this.d = new UploadProgressHandler(uploadProgressListener);
        }
    }

    private Sink sink(Sink sink) {
        return new ForwardingSink(sink) { // from class: com.androidnetworking.internal.RequestProgressBody.1
            public long b = 0;
            public long c = 0;

            @Override // okio.ForwardingSink, okio.Sink
            public void write(Buffer buffer, long j) throws IOException {
                super.write(buffer, j);
                if (this.c == 0) {
                    this.c = RequestProgressBody.this.contentLength();
                }
                this.b += j;
                if (RequestProgressBody.this.d != null) {
                    RequestProgressBody.this.d.obtainMessage(1, new Progress(this.b, this.c)).sendToTarget();
                }
            }
        };
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.b.contentLength();
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public MediaType getContentType() {
        return this.b.getContentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) throws IOException {
        if (this.c == null) {
            this.c = Okio.buffer(sink(bufferedSink));
        }
        this.b.writeTo(this.c);
        this.c.flush();
    }
}
