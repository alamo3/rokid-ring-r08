package com.liulishuo.okdownload;

import android.net.Uri;
import android.util.SparseArray;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.liulishuo.okdownload.core.IdentifiedTask;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.download.DownloadStrategy;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadTask extends IdentifiedTask implements Comparable<DownloadTask> {
    public String A;
    public final int b;
    public final String c;
    public final Uri d;
    public final Map e;
    public BreakpointInfo f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final Integer l;
    public final Boolean m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public volatile DownloadListener q;
    public volatile SparseArray r;
    public Object s;
    public final boolean t;
    public final AtomicLong u = new AtomicLong();
    public final boolean v;
    public final DownloadStrategy.FilenameHolder w;
    public final File x;
    public final File y;
    public File z;

    public static class TaskHideWrapper {
        public static long getLastCallbackProcessTs(DownloadTask downloadTask) {
            return downloadTask.getLastCallbackProcessTs();
        }

        public static void setBreakpointInfo(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
            downloadTask.setBreakpointInfo(breakpointInfo);
        }

        public static void setLastCallbackProcessTs(DownloadTask downloadTask, long j) {
            downloadTask.setLastCallbackProcessTs(j);
        }
    }

    public DownloadTask(String str, Uri uri, int i, int i2, int i3, int i4, int i5, boolean z, int i6, Map<String, List<String>> map, @Nullable String str2, boolean z2, boolean z3, Boolean bool, @Nullable Integer num, @Nullable Boolean bool2) {
        Boolean bool3;
        String name = str2;
        this.c = str;
        this.d = uri;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.o = z;
        this.p = i6;
        this.e = map;
        this.n = z2;
        this.t = z3;
        this.l = num;
        this.m = bool2;
        if (Util.isUriFileScheme(uri)) {
            File file = new File(uri.getPath());
            if (bool != null) {
                if (bool.booleanValue()) {
                    if (file.exists() && file.isFile()) {
                        throw new IllegalArgumentException("If you want filename from response please make sure you provide path is directory " + file.getPath());
                    }
                    if (!Util.isEmpty(str2)) {
                        Util.w("DownloadTask", "Discard filename[" + name + "] because you set filenameFromResponse=true");
                        name = null;
                    }
                    this.y = file;
                } else {
                    if (file.exists() && file.isDirectory() && Util.isEmpty(str2)) {
                        throw new IllegalArgumentException("If you don't want filename from response please make sure you have already provided valid filename or not directory path " + file.getPath());
                    }
                    if (Util.isEmpty(str2)) {
                        name = file.getName();
                        this.y = Util.getParentFile(file);
                    } else {
                        this.y = file;
                    }
                }
                bool3 = bool;
            } else if (file.exists() && file.isDirectory()) {
                bool3 = Boolean.TRUE;
                this.y = file;
            } else {
                bool3 = Boolean.FALSE;
                if (file.exists()) {
                    if (!Util.isEmpty(str2) && !file.getName().equals(name)) {
                        throw new IllegalArgumentException("Uri already provided filename!");
                    }
                    name = file.getName();
                    this.y = Util.getParentFile(file);
                } else if (Util.isEmpty(str2)) {
                    name = file.getName();
                    this.y = Util.getParentFile(file);
                } else {
                    this.y = file;
                }
            }
            this.v = bool3.booleanValue();
        } else {
            this.v = false;
            this.y = new File(uri.getPath());
        }
        if (Util.isEmpty(name)) {
            this.w = new DownloadStrategy.FilenameHolder();
            this.x = this.y;
        } else {
            this.w = new DownloadStrategy.FilenameHolder(name);
            File file2 = new File(this.y, name);
            this.z = file2;
            this.x = file2;
        }
        this.b = OkDownload.with().breakpointStore().findOrCreateId(this);
    }

    public static void enqueue(DownloadTask[] downloadTaskArr, DownloadListener downloadListener) {
        for (DownloadTask downloadTask : downloadTaskArr) {
            downloadTask.q = downloadListener;
        }
        OkDownload.with().downloadDispatcher().enqueue(downloadTaskArr);
    }

    public static MockTaskForCompare mockTaskForCompare(int i) {
        return new MockTaskForCompare(i);
    }

    public synchronized DownloadTask addTag(int i, Object obj) {
        try {
            if (this.r == null) {
                synchronized (this) {
                    try {
                        if (this.r == null) {
                            this.r = new SparseArray();
                        }
                    } finally {
                    }
                }
            }
            this.r.put(i, obj);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public void cancel() {
        OkDownload.with().downloadDispatcher().cancel(this);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (!(obj instanceof DownloadTask)) {
            return false;
        }
        DownloadTask downloadTask = (DownloadTask) obj;
        if (downloadTask.b == this.b) {
            return true;
        }
        return compareIgnoreId(downloadTask);
    }

    public void execute(DownloadListener downloadListener) {
        this.q = downloadListener;
        OkDownload.with().downloadDispatcher().execute(this);
    }

    public int getConnectionCount() {
        BreakpointInfo breakpointInfo = this.f;
        if (breakpointInfo == null) {
            return 0;
        }
        return breakpointInfo.getBlockCount();
    }

    @Nullable
    public File getFile() {
        String str = this.w.get();
        if (str == null) {
            return null;
        }
        if (this.z == null) {
            this.z = new File(this.y, str);
        }
        return this.z;
    }

    @Override // com.liulishuo.okdownload.core.IdentifiedTask
    @Nullable
    public String getFilename() {
        return this.w.get();
    }

    public DownloadStrategy.FilenameHolder getFilenameHolder() {
        return this.w;
    }

    public int getFlushBufferSize() {
        return this.i;
    }

    @Nullable
    public Map<String, List<String>> getHeaderMapFields() {
        return this.e;
    }

    @Override // com.liulishuo.okdownload.core.IdentifiedTask
    public int getId() {
        return this.b;
    }

    @Nullable
    public BreakpointInfo getInfo() {
        if (this.f == null) {
            this.f = OkDownload.with().breakpointStore().get(this.b);
        }
        return this.f;
    }

    public long getLastCallbackProcessTs() {
        return this.u.get();
    }

    public DownloadListener getListener() {
        return this.q;
    }

    public int getMinIntervalMillisCallbackProcess() {
        return this.p;
    }

    @Override // com.liulishuo.okdownload.core.IdentifiedTask
    @NonNull
    public File getParentFile() {
        return this.y;
    }

    public int getPriority() {
        return this.g;
    }

    @Override // com.liulishuo.okdownload.core.IdentifiedTask
    @NonNull
    public File getProvidedPathFile() {
        return this.x;
    }

    public int getReadBufferSize() {
        return this.h;
    }

    @Nullable
    public String getRedirectLocation() {
        return this.A;
    }

    @Nullable
    public Integer getSetConnectionCount() {
        return this.l;
    }

    @Nullable
    public Boolean getSetPreAllocateLength() {
        return this.m;
    }

    public int getSyncBufferIntervalMills() {
        return this.k;
    }

    public int getSyncBufferSize() {
        return this.j;
    }

    public Object getTag(int i) {
        if (this.r == null) {
            return null;
        }
        return this.r.get(i);
    }

    public Uri getUri() {
        return this.d;
    }

    @Override // com.liulishuo.okdownload.core.IdentifiedTask
    @NonNull
    public String getUrl() {
        return this.c;
    }

    public int hashCode() {
        return (this.c + this.x.toString() + this.w.get()).hashCode();
    }

    public boolean isAutoCallbackToUIThread() {
        return this.o;
    }

    public boolean isFilenameFromResponse() {
        return this.v;
    }

    public boolean isPassIfAlreadyCompleted() {
        return this.n;
    }

    public boolean isWifiRequired() {
        return this.t;
    }

    @NonNull
    public MockTaskForCompare mock(int i) {
        return new MockTaskForCompare(i, this);
    }

    public synchronized void removeTag(int i) {
        if (this.r != null) {
            this.r.remove(i);
        }
    }

    public void replaceListener(@NonNull DownloadListener downloadListener) {
        this.q = downloadListener;
    }

    public void setBreakpointInfo(@NonNull BreakpointInfo breakpointInfo) {
        this.f = breakpointInfo;
    }

    public void setLastCallbackProcessTs(long j) {
        this.u.set(j);
    }

    public void setRedirectLocation(@Nullable String str) {
        this.A = str;
    }

    public void setTag(Object obj) {
        this.s = obj;
    }

    public void setTags(DownloadTask downloadTask) {
        this.s = downloadTask.s;
        this.r = downloadTask.r;
    }

    public Builder toBuilder(String str, Uri uri) {
        Builder passIfAlreadyCompleted = new Builder(str, uri).setPriority(this.g).setReadBufferSize(this.h).setFlushBufferSize(this.i).setSyncBufferSize(this.j).setSyncBufferIntervalMillis(this.k).setAutoCallbackToUIThread(this.o).setMinIntervalMillisCallbackProcess(this.p).setHeaderMapFields(this.e).setPassIfAlreadyCompleted(this.n);
        if (Util.isUriFileScheme(uri) && !new File(uri.getPath()).isFile() && Util.isUriFileScheme(this.d) && this.w.get() != null && !new File(this.d.getPath()).getName().equals(this.w.get())) {
            passIfAlreadyCompleted.setFilename(this.w.get());
        }
        return passIfAlreadyCompleted;
    }

    public String toString() {
        return super.toString() + "@" + this.b + "@" + this.c + "@" + this.y.toString() + "/" + this.w.get();
    }

    public static void cancel(DownloadTask[] downloadTaskArr) {
        OkDownload.with().downloadDispatcher().cancel(downloadTaskArr);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull DownloadTask downloadTask) {
        return downloadTask.getPriority() - getPriority();
    }

    public Object getTag() {
        return this.s;
    }

    public synchronized void removeTag() {
        this.s = null;
    }

    public static class Builder {
        public final String a;
        public final Uri b;
        public volatile Map c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public boolean i;
        public int j;
        public String k;
        public boolean l;
        public boolean m;
        public Boolean n;
        public Integer o;
        public Boolean p;

        public Builder(@NonNull String str, @NonNull String str2, @Nullable String str3) {
            this(str, Uri.fromFile(new File(str2)));
            if (Util.isEmpty(str3)) {
                this.n = Boolean.TRUE;
            } else {
                this.k = str3;
            }
        }

        public synchronized void addHeader(String str, String str2) {
            try {
                if (this.c == null) {
                    this.c = new HashMap();
                }
                List arrayList = (List) this.c.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.c.put(str, arrayList);
                }
                arrayList.add(str2);
            } catch (Throwable th) {
                throw th;
            }
        }

        public DownloadTask build() {
            return new DownloadTask(this.a, this.b, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.c, this.k, this.l, this.m, this.n, this.o, this.p);
        }

        public Builder setAutoCallbackToUIThread(boolean z) {
            this.i = z;
            return this;
        }

        public Builder setConnectionCount(@IntRange(from = 1) int i) {
            this.o = Integer.valueOf(i);
            return this;
        }

        public Builder setFilename(String str) {
            this.k = str;
            return this;
        }

        public Builder setFilenameFromResponse(@Nullable Boolean bool) {
            if (!Util.isUriFileScheme(this.b)) {
                throw new IllegalArgumentException("Uri isn't file scheme we can't let filename from response");
            }
            this.n = bool;
            return this;
        }

        public Builder setFlushBufferSize(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.f = i;
            return this;
        }

        public Builder setHeaderMapFields(Map<String, List<String>> map) {
            this.c = map;
            return this;
        }

        public Builder setMinIntervalMillisCallbackProcess(int i) {
            this.j = i;
            return this;
        }

        public Builder setPassIfAlreadyCompleted(boolean z) {
            this.l = z;
            return this;
        }

        public Builder setPreAllocateLength(boolean z) {
            this.p = Boolean.valueOf(z);
            return this;
        }

        public Builder setPriority(int i) {
            this.d = i;
            return this;
        }

        public Builder setReadBufferSize(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.e = i;
            return this;
        }

        public Builder setSyncBufferIntervalMillis(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.h = i;
            return this;
        }

        public Builder setSyncBufferSize(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Value must be positive!");
            }
            this.g = i;
            return this;
        }

        public Builder setWifiRequired(boolean z) {
            this.m = z;
            return this;
        }

        public Builder(@NonNull String str, @NonNull File file) {
            this.e = 4096;
            this.f = 16384;
            this.g = ArrayPool.STANDARD_BUFFER_SIZE_BYTES;
            this.h = 2000;
            this.i = true;
            this.j = 3000;
            this.l = true;
            this.m = false;
            this.a = str;
            this.b = Uri.fromFile(file);
        }

        public Builder(@NonNull String str, @NonNull Uri uri) {
            this.e = 4096;
            this.f = 16384;
            this.g = ArrayPool.STANDARD_BUFFER_SIZE_BYTES;
            this.h = 2000;
            this.i = true;
            this.j = 3000;
            this.l = true;
            this.m = false;
            this.a = str;
            this.b = uri;
            if (Util.isUriContentScheme(uri)) {
                this.k = Util.getFilenameFromContentUri(uri);
            }
        }
    }

    public void enqueue(DownloadListener downloadListener) {
        this.q = downloadListener;
        OkDownload.with().downloadDispatcher().enqueue(this);
    }

    public static class MockTaskForCompare extends IdentifiedTask {
        public final int b;
        public final String c;
        public final File d;
        public final String e;
        public final File f;

        public MockTaskForCompare(int i) {
            this.b = i;
            this.c = "";
            File file = IdentifiedTask.a;
            this.d = file;
            this.e = null;
            this.f = file;
        }

        @Override // com.liulishuo.okdownload.core.IdentifiedTask
        @Nullable
        public String getFilename() {
            return this.e;
        }

        @Override // com.liulishuo.okdownload.core.IdentifiedTask
        public int getId() {
            return this.b;
        }

        @Override // com.liulishuo.okdownload.core.IdentifiedTask
        @NonNull
        public File getParentFile() {
            return this.f;
        }

        @Override // com.liulishuo.okdownload.core.IdentifiedTask
        @NonNull
        public File getProvidedPathFile() {
            return this.d;
        }

        @Override // com.liulishuo.okdownload.core.IdentifiedTask
        @NonNull
        public String getUrl() {
            return this.c;
        }

        public MockTaskForCompare(int i, @NonNull DownloadTask downloadTask) {
            this.b = i;
            this.c = downloadTask.c;
            this.f = downloadTask.getParentFile();
            this.d = downloadTask.x;
            this.e = downloadTask.getFilename();
        }
    }

    public Builder toBuilder() {
        return toBuilder(this.c, this.d);
    }
}
