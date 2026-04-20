package com.liulishuo.okdownload.core.interceptor;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.dispatcher.CallbackDispatcher;
import com.liulishuo.okdownload.core.download.DownloadChain;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.file.MultiPointOutputStream;
import com.liulishuo.okdownload.core.interceptor.Interceptor;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class FetchDataInterceptor implements Interceptor.Fetch {
    public final InputStream a;
    public final byte[] b;
    public final MultiPointOutputStream c;
    public final int d;
    public final DownloadTask e;
    public final CallbackDispatcher f = OkDownload.with().callbackDispatcher();

    public FetchDataInterceptor(int i, @NonNull InputStream inputStream, @NonNull MultiPointOutputStream multiPointOutputStream, DownloadTask downloadTask) {
        this.d = i;
        this.a = inputStream;
        this.b = new byte[downloadTask.getReadBufferSize()];
        this.c = multiPointOutputStream;
        this.e = downloadTask;
    }

    @Override // com.liulishuo.okdownload.core.interceptor.Interceptor.Fetch
    public long interceptFetch(DownloadChain downloadChain) throws IOException {
        if (downloadChain.getCache().isInterrupt()) {
            throw InterruptException.SIGNAL;
        }
        OkDownload.with().downloadStrategy().inspectNetworkOnWifi(downloadChain.getTask());
        int i = this.a.read(this.b);
        if (i == -1) {
            return i;
        }
        this.c.write(this.d, this.b, i);
        long j = i;
        downloadChain.increaseCallbackBytes(j);
        if (this.f.isFetchProcessMoment(this.e)) {
            downloadChain.flushNoCallbackIncreaseBytes();
        }
        return j;
    }
}
