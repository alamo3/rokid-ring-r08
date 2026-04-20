package com.liulishuo.okdownload.core.file;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.breakpoint.DownloadStore;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class CustomMultiPointOutputStream extends MultiPointOutputStream {
    public final DownloadTask z;

    public CustomMultiPointOutputStream(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull DownloadStore downloadStore, @Nullable Runnable runnable) {
        super(downloadTask, breakpointInfo, downloadStore, runnable);
        this.z = downloadTask;
    }

    @Override // com.liulishuo.okdownload.core.file.MultiPointOutputStream
    public synchronized void close(int i) throws IOException {
        DownloadOutputStream downloadOutputStream = (DownloadOutputStream) this.a.get(i);
        if (downloadOutputStream != null) {
            downloadOutputStream.close();
            synchronized (this.b) {
                this.a.remove(i);
                this.b.remove(i);
            }
            Util.d("CustomMultiPointOutputStream", "OutputStream close task[" + this.z.getId() + "] block[" + i + "]");
        }
    }

    public CustomMultiPointOutputStream(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull DownloadStore downloadStore) {
        this(downloadTask, breakpointInfo, downloadStore, null);
    }
}
