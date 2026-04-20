package com.liulishuo.okdownload;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BreakpointStore;
import com.liulishuo.okdownload.core.breakpoint.DownloadStore;
import com.liulishuo.okdownload.core.connection.DownloadConnection;
import com.liulishuo.okdownload.core.dispatcher.CallbackDispatcher;
import com.liulishuo.okdownload.core.dispatcher.DownloadDispatcher;
import com.liulishuo.okdownload.core.download.DownloadStrategy;
import com.liulishuo.okdownload.core.file.DownloadOutputStream;
import com.liulishuo.okdownload.core.file.DownloadUriOutputStream;
import com.liulishuo.okdownload.core.file.ProcessFileStrategy;

/* JADX INFO: loaded from: classes4.dex */
public class OkDownload {
    public static volatile OkDownload j;
    public final DownloadDispatcher a;
    public final CallbackDispatcher b;
    public final BreakpointStore c;
    public final DownloadConnection.Factory d;
    public final DownloadOutputStream.Factory e;
    public final ProcessFileStrategy f;
    public final DownloadStrategy g;
    public final Context h;
    public DownloadMonitor i;

    public static class Builder {
        public DownloadDispatcher a;
        public CallbackDispatcher b;
        public DownloadStore c;
        public DownloadConnection.Factory d;
        public ProcessFileStrategy e;
        public DownloadStrategy f;
        public DownloadOutputStream.Factory g;
        public DownloadMonitor h;
        public final Context i;

        public Builder(@NonNull Context context) {
            this.i = context.getApplicationContext();
        }

        public OkDownload build() {
            if (this.a == null) {
                this.a = new DownloadDispatcher();
            }
            if (this.b == null) {
                this.b = new CallbackDispatcher();
            }
            if (this.c == null) {
                this.c = Util.createDefaultDatabase(this.i);
            }
            if (this.d == null) {
                this.d = Util.createDefaultConnectionFactory();
            }
            if (this.g == null) {
                this.g = new DownloadUriOutputStream.Factory();
            }
            if (this.e == null) {
                this.e = new ProcessFileStrategy();
            }
            if (this.f == null) {
                this.f = new DownloadStrategy();
            }
            OkDownload okDownload = new OkDownload(this.i, this.a, this.b, this.c, this.d, this.g, this.e, this.f);
            okDownload.setMonitor(this.h);
            Util.d("OkDownload", "downloadStore[" + this.c + "] connectionFactory[" + this.d);
            return okDownload;
        }

        public Builder callbackDispatcher(CallbackDispatcher callbackDispatcher) {
            this.b = callbackDispatcher;
            return this;
        }

        public Builder connectionFactory(DownloadConnection.Factory factory) {
            this.d = factory;
            return this;
        }

        public Builder downloadDispatcher(DownloadDispatcher downloadDispatcher) {
            this.a = downloadDispatcher;
            return this;
        }

        public Builder downloadStore(DownloadStore downloadStore) {
            this.c = downloadStore;
            return this;
        }

        public Builder downloadStrategy(DownloadStrategy downloadStrategy) {
            this.f = downloadStrategy;
            return this;
        }

        public Builder monitor(DownloadMonitor downloadMonitor) {
            this.h = downloadMonitor;
            return this;
        }

        public Builder outputStreamFactory(DownloadOutputStream.Factory factory) {
            this.g = factory;
            return this;
        }

        public Builder processFileStrategy(ProcessFileStrategy processFileStrategy) {
            this.e = processFileStrategy;
            return this;
        }
    }

    public OkDownload(Context context, DownloadDispatcher downloadDispatcher, CallbackDispatcher callbackDispatcher, DownloadStore downloadStore, DownloadConnection.Factory factory, DownloadOutputStream.Factory factory2, ProcessFileStrategy processFileStrategy, DownloadStrategy downloadStrategy) {
        this.h = context;
        this.a = downloadDispatcher;
        this.b = callbackDispatcher;
        this.c = downloadStore;
        this.d = factory;
        this.e = factory2;
        this.f = processFileStrategy;
        this.g = downloadStrategy;
        downloadDispatcher.setDownloadStore(Util.createRemitDatabase(downloadStore));
    }

    public static void setSingletonInstance(@NonNull OkDownload okDownload) {
        if (j != null) {
            throw new IllegalArgumentException("OkDownload must be null.");
        }
        synchronized (OkDownload.class) {
            try {
                if (j != null) {
                    throw new IllegalArgumentException("OkDownload must be null.");
                }
                j = okDownload;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static OkDownload with() {
        if (j == null) {
            synchronized (OkDownload.class) {
                try {
                    if (j == null) {
                        Context context = OkDownloadProvider.a;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        j = new Builder(context).build();
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public BreakpointStore breakpointStore() {
        return this.c;
    }

    public CallbackDispatcher callbackDispatcher() {
        return this.b;
    }

    public DownloadConnection.Factory connectionFactory() {
        return this.d;
    }

    public Context context() {
        return this.h;
    }

    public DownloadDispatcher downloadDispatcher() {
        return this.a;
    }

    public DownloadStrategy downloadStrategy() {
        return this.g;
    }

    @Nullable
    public DownloadMonitor getMonitor() {
        return this.i;
    }

    public DownloadOutputStream.Factory outputStreamFactory() {
        return this.e;
    }

    public ProcessFileStrategy processFileStrategy() {
        return this.f;
    }

    public void setMonitor(@Nullable DownloadMonitor downloadMonitor) {
        this.i = downloadMonitor;
    }
}
