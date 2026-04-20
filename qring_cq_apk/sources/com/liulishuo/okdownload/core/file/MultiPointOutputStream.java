package com.liulishuo.okdownload.core.file;

import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.breakpoint.DownloadStore;
import com.liulishuo.okdownload.core.exception.PreAllocateException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes4.dex */
public class MultiPointOutputStream {
    public static final ExecutorService y = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkDownload file io", false));
    public final SparseArray a;
    public final SparseArray b;
    public final AtomicLong c;
    public final AtomicLong d;
    public boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final BreakpointInfo i;
    public final DownloadTask j;
    public final DownloadStore k;
    public final boolean l;
    public final boolean m;
    public volatile Future n;
    public volatile Thread o;
    public final SparseArray p;
    public final Runnable q;
    public String r;
    public IOException s;
    public ArrayList t;
    public List u;
    public final StreamsState v;
    public StreamsState w;
    public volatile boolean x;

    public static class StreamsState {
        public boolean a;
        public List b = new ArrayList();
        public List c = new ArrayList();

        public boolean isStreamsEndOrChanged() {
            return this.a || this.c.size() > 0;
        }
    }

    public MultiPointOutputStream(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull DownloadStore downloadStore, @Nullable Runnable runnable) {
        this.a = new SparseArray();
        this.b = new SparseArray();
        this.c = new AtomicLong();
        this.d = new AtomicLong();
        this.e = false;
        this.p = new SparseArray();
        this.v = new StreamsState();
        this.w = new StreamsState();
        this.x = true;
        this.j = downloadTask;
        this.f = downloadTask.getFlushBufferSize();
        this.g = downloadTask.getSyncBufferSize();
        this.h = downloadTask.getSyncBufferIntervalMills();
        this.i = breakpointInfo;
        this.k = downloadStore;
        this.l = OkDownload.with().outputStreamFactory().supportSeek();
        this.m = OkDownload.with().processFileStrategy().isPreAllocateLength(downloadTask);
        this.t = new ArrayList();
        if (runnable == null) {
            this.q = new Runnable() { // from class: com.liulishuo.okdownload.core.file.MultiPointOutputStream.1
                @Override // java.lang.Runnable
                public void run() {
                    MultiPointOutputStream.this.runSyncDelayException();
                }
            };
        } else {
            this.q = runnable;
        }
        File file = downloadTask.getFile();
        if (file != null) {
            this.r = file.getAbsolutePath();
        }
    }

    private void inspectValidPath() {
        if (this.r != null || this.j.getFile() == null) {
            return;
        }
        this.r = this.j.getFile().getAbsolutePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d3 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #5 {, blocks: (B:3:0x0001, B:7:0x0007, B:12:0x000e, B:17:0x0022, B:18:0x0028, B:20:0x002e, B:21:0x0034, B:26:0x0040, B:27:0x006d, B:43:0x00c7, B:44:0x00cd, B:46:0x00d3, B:47:0x00d9, B:50:0x00e2, B:51:0x010f, B:54:0x011e, B:55:0x0124, B:57:0x012a, B:58:0x0130, B:61:0x0139, B:62:0x0166, B:63:0x0173, B:14:0x0016, B:30:0x007c, B:32:0x0080, B:34:0x0088, B:37:0x00a0, B:41:0x00b5, B:42:0x00c6, B:36:0x009d), top: B:75:0x0001, inners: #0, #1, #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void cancel() {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.core.file.MultiPointOutputStream.cancel():void");
    }

    public void cancelAsync() {
        y.execute(new Runnable() { // from class: com.liulishuo.okdownload.core.file.MultiPointOutputStream.2
            @Override // java.lang.Runnable
            public void run() {
                MultiPointOutputStream.this.cancel();
            }
        });
    }

    public void catchBlockConnectException(int i) {
        this.t.add(Integer.valueOf(i));
    }

    public synchronized void close(int i) throws IOException {
        DownloadOutputStream downloadOutputStream = (DownloadOutputStream) this.a.get(i);
        if (downloadOutputStream != null) {
            downloadOutputStream.close();
            this.a.remove(i);
            Util.d("MultiPointOutputStream", "OutputStream close task[" + this.j.getId() + "] block[" + i + "]");
        }
    }

    public void done(int i) throws IOException {
        this.t.add(Integer.valueOf(i));
        try {
            IOException iOException = this.s;
            if (iOException != null) {
                throw iOException;
            }
            if (this.n != null && !this.n.isDone()) {
                AtomicLong atomicLong = (AtomicLong) this.b.get(i);
                if (atomicLong != null && atomicLong.get() > 0) {
                    inspectStreamState(this.v);
                    ensureSync(this.v.a, i);
                }
            } else if (this.n == null) {
                Util.d("MultiPointOutputStream", "OutputStream done but no need to ensure sync, because the sync job not run yet. task[" + this.j.getId() + "] block[" + i + "]");
            } else {
                Util.d("MultiPointOutputStream", "OutputStream done but no need to ensure sync, because the syncFuture.isDone[" + this.n.isDone() + "] task[" + this.j.getId() + "] block[" + i + "]");
            }
            close(i);
        } catch (Throwable th) {
            close(i);
            throw th;
        }
    }

    public void ensureSync(boolean z, int i) {
        if (this.n == null || this.n.isDone()) {
            return;
        }
        if (!z) {
            this.p.put(i, Thread.currentThread());
        }
        if (this.o != null) {
            unparkThread(this.o);
        } else {
            while (!isRunSyncThreadValid()) {
                parkThread(25L);
            }
            unparkThread(this.o);
        }
        if (!z) {
            parkThread();
            return;
        }
        unparkThread(this.o);
        try {
            this.n.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public Future executeSyncRunnableAsync() {
        return y.submit(this.q);
    }

    public void flushProcess() throws IOException {
        int size;
        long j;
        synchronized (this.b) {
            size = this.b.size();
        }
        SparseArray sparseArray = new SparseArray(size);
        int i = 0;
        while (true) {
            j = 0;
            if (i >= size) {
                break;
            }
            try {
                int iKeyAt = this.a.keyAt(i);
                long j2 = ((AtomicLong) this.b.get(iKeyAt)).get();
                if (j2 > 0) {
                    sparseArray.put(iKeyAt, Long.valueOf(j2));
                    ((DownloadOutputStream) this.a.get(iKeyAt)).flushAndSync();
                }
                i++;
            } catch (IOException e) {
                Util.w("MultiPointOutputStream", "OutputStream flush and sync data to filesystem failed " + e);
                return;
            }
        }
        int size2 = sparseArray.size();
        for (int i2 = 0; i2 < size2; i2++) {
            int iKeyAt2 = sparseArray.keyAt(i2);
            long jLongValue = ((Long) sparseArray.valueAt(i2)).longValue();
            this.k.onSyncToFilesystemSuccess(this.i, iKeyAt2, jLongValue);
            j += jLongValue;
            ((AtomicLong) this.b.get(iKeyAt2)).addAndGet(-jLongValue);
            Util.d("MultiPointOutputStream", "OutputStream sync success (" + this.j.getId() + ") block(" + iKeyAt2 + ")  syncLength(" + jLongValue + ") currentOffset(" + this.i.getBlock(iKeyAt2).getCurrentOffset() + ")");
        }
        this.c.addAndGet(-j);
        this.d.set(SystemClock.uptimeMillis());
    }

    public long getNextParkMillisecond() {
        return ((long) this.h) - (now() - this.d.get());
    }

    public void inspectAndPersist() throws IOException {
        IOException iOException = this.s;
        if (iOException != null) {
            throw iOException;
        }
        if (this.n == null) {
            synchronized (this.q) {
                try {
                    if (this.n == null) {
                        this.n = executeSyncRunnableAsync();
                    }
                } finally {
                }
            }
        }
    }

    public void inspectComplete(int i) throws IOException {
        BlockInfo block = this.i.getBlock(i);
        if (Util.isCorrectFull(block.getCurrentOffset(), block.getContentLength())) {
            return;
        }
        throw new IOException("The current offset on block-info isn't update correct, " + block.getCurrentOffset() + " != " + block.getContentLength() + " on " + i);
    }

    public void inspectFreeSpace(StatFs statFs, long j) throws PreAllocateException {
        long freeSpaceBytes = Util.getFreeSpaceBytes(statFs);
        if (freeSpaceBytes < j) {
            throw new PreAllocateException(j, freeSpaceBytes);
        }
    }

    public void inspectStreamState(StreamsState streamsState) {
        streamsState.c.clear();
        int size = new HashSet((List) this.t.clone()).size();
        if (size != this.u.size()) {
            Util.d("MultiPointOutputStream", "task[" + this.j.getId() + "] current need fetching block count " + this.u.size() + " is not equal to no more stream block count " + size);
            streamsState.a = false;
        } else {
            Util.d("MultiPointOutputStream", "task[" + this.j.getId() + "] current need fetching block count " + this.u.size() + " is equal to no more stream block count " + size);
            streamsState.a = true;
        }
        SparseArray sparseArrayClone = this.a.clone();
        int size2 = sparseArrayClone.size();
        for (int i = 0; i < size2; i++) {
            int iKeyAt = sparseArrayClone.keyAt(i);
            if (this.t.contains(Integer.valueOf(iKeyAt)) && !streamsState.b.contains(Integer.valueOf(iKeyAt))) {
                streamsState.b.add(Integer.valueOf(iKeyAt));
                streamsState.c.add(Integer.valueOf(iKeyAt));
            }
        }
    }

    public boolean isNoNeedFlushForLength() {
        return this.c.get() < ((long) this.g);
    }

    public boolean isRunSyncThreadValid() {
        return this.o != null;
    }

    public long now() {
        return SystemClock.uptimeMillis();
    }

    public synchronized DownloadOutputStream outputStream(int i) throws IOException {
        DownloadOutputStream downloadOutputStream;
        Uri uri;
        try {
            downloadOutputStream = (DownloadOutputStream) this.a.get(i);
            if (downloadOutputStream == null) {
                boolean zIsUriFileScheme = Util.isUriFileScheme(this.j.getUri());
                if (zIsUriFileScheme) {
                    File file = this.j.getFile();
                    if (file == null) {
                        throw new FileNotFoundException("Filename is not ready!");
                    }
                    File parentFile = this.j.getParentFile();
                    if (!parentFile.exists() && !parentFile.mkdirs()) {
                        throw new IOException("Create parent folder failed!");
                    }
                    if (file.createNewFile()) {
                        Util.d("MultiPointOutputStream", "Create new file: " + file.getName());
                    }
                    uri = Uri.fromFile(file);
                } else {
                    uri = this.j.getUri();
                }
                DownloadOutputStream downloadOutputStreamCreate = OkDownload.with().outputStreamFactory().create(OkDownload.with().context(), uri, this.f);
                if (this.l) {
                    long rangeLeft = this.i.getBlock(i).getRangeLeft();
                    if (rangeLeft > 0) {
                        downloadOutputStreamCreate.seek(rangeLeft);
                        Util.d("MultiPointOutputStream", "Create output stream write from (" + this.j.getId() + ") block(" + i + ") " + rangeLeft);
                    }
                }
                if (this.x) {
                    this.k.markFileDirty(this.j.getId());
                }
                if (!this.i.isChunked() && this.x && this.m) {
                    long totalLength = this.i.getTotalLength();
                    if (zIsUriFileScheme) {
                        File file2 = this.j.getFile();
                        long length = totalLength - file2.length();
                        if (length > 0) {
                            inspectFreeSpace(new StatFs(file2.getAbsolutePath()), length);
                            downloadOutputStreamCreate.setLength(totalLength);
                        }
                    } else {
                        downloadOutputStreamCreate.setLength(totalLength);
                    }
                }
                synchronized (this.b) {
                    this.a.put(i, downloadOutputStreamCreate);
                    this.b.put(i, new AtomicLong());
                }
                this.x = false;
                downloadOutputStream = downloadOutputStreamCreate;
            }
        } catch (Throwable th) {
            throw th;
        }
        return downloadOutputStream;
    }

    public void parkThread(long j) {
        LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(j));
    }

    public void runSync() throws IOException {
        int i;
        Util.d("MultiPointOutputStream", "OutputStream start flush looper task[" + this.j.getId() + "] with syncBufferIntervalMills[" + this.h + "] syncBufferSize[" + this.g + "]");
        this.o = Thread.currentThread();
        long nextParkMillisecond = (long) this.h;
        flushProcess();
        while (true) {
            parkThread(nextParkMillisecond);
            inspectStreamState(this.w);
            if (this.w.isStreamsEndOrChanged()) {
                Util.d("MultiPointOutputStream", "runSync state change isNoMoreStream[" + this.w.a + "] newNoMoreStreamBlockList[" + this.w.c + "]");
                if (this.c.get() > 0) {
                    flushProcess();
                }
                for (Integer num : this.w.c) {
                    Thread thread = (Thread) this.p.get(num.intValue());
                    this.p.remove(num.intValue());
                    if (thread != null) {
                        unparkThread(thread);
                    }
                }
                if (this.w.a) {
                    break;
                }
            } else {
                if (isNoNeedFlushForLength()) {
                    i = this.h;
                } else {
                    nextParkMillisecond = getNextParkMillisecond();
                    if (nextParkMillisecond <= 0) {
                        flushProcess();
                        i = this.h;
                    }
                }
                nextParkMillisecond = i;
            }
        }
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            Thread thread2 = (Thread) this.p.valueAt(i2);
            if (thread2 != null) {
                unparkThread(thread2);
            }
        }
        this.p.clear();
        Util.d("MultiPointOutputStream", "OutputStream stop flush looper task[" + this.j.getId() + "]");
    }

    public void runSyncDelayException() {
        try {
            runSync();
        } catch (IOException e) {
            this.s = e;
            Util.w("MultiPointOutputStream", "Sync to breakpoint-store for task[" + this.j.getId() + "] failed with cause: " + e);
        }
    }

    public void setRequireStreamBlocks(List<Integer> list) {
        this.u = list;
    }

    public void unparkThread(Thread thread) {
        LockSupport.unpark(thread);
    }

    public synchronized void write(int i, byte[] bArr, int i2) throws IOException {
        if (this.e) {
            return;
        }
        outputStream(i).write(bArr, 0, i2);
        long j = i2;
        this.c.addAndGet(j);
        ((AtomicLong) this.b.get(i)).addAndGet(j);
        inspectAndPersist();
    }

    public void parkThread() {
        LockSupport.park();
    }

    public MultiPointOutputStream(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull DownloadStore downloadStore) {
        this(downloadTask, breakpointInfo, downloadStore, null);
    }
}
