package com.liulishuo.okdownload.core.download;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.NamedRunnable;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.breakpoint.DownloadStore;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadCall extends NamedRunnable implements Comparable<DownloadCall> {
    public static final ExecutorService j = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkDownload Block", false));
    public final DownloadTask b;
    public final boolean c;
    public final ArrayList d;
    public volatile DownloadCache e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile Thread h;
    public final DownloadStore i;

    private DownloadCall(DownloadTask downloadTask, boolean z, @NonNull DownloadStore downloadStore) {
        this(downloadTask, z, new ArrayList(), downloadStore);
    }

    public static DownloadCall create(DownloadTask downloadTask, boolean z, @NonNull DownloadStore downloadStore) {
        return new DownloadCall(downloadTask, z, downloadStore);
    }

    private void inspectTaskEnd(DownloadCache downloadCache, @NonNull EndCause endCause, @Nullable Exception exc) {
        if (endCause == EndCause.CANCELED) {
            throw new IllegalAccessError("can't recognize cancelled on here");
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                this.g = true;
                this.i.onTaskEnd(this.b.getId(), endCause, exc);
                if (endCause == EndCause.COMPLETED) {
                    this.i.markFileClear(this.b.getId());
                    OkDownload.with().processFileStrategy().completeProcessStream(downloadCache.getOutputStream(), this.b);
                }
                OkDownload.with().callbackDispatcher().dispatch().taskEnd(this.b, endCause, exc);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void inspectTaskStart() {
        this.i.onTaskStart(this.b.getId());
        OkDownload.with().callbackDispatcher().dispatch().taskStart(this.b);
    }

    public void assembleBlockAndCallbackFromBeginning(@NonNull BreakpointInfo breakpointInfo, @NonNull BreakpointRemoteCheck breakpointRemoteCheck, @NonNull ResumeFailedCause resumeFailedCause) {
        Util.assembleBlock(this.b, breakpointInfo, breakpointRemoteCheck.getInstanceLength(), breakpointRemoteCheck.isAcceptRange());
        OkDownload.with().callbackDispatcher().dispatch().downloadFromBeginning(this.b, breakpointInfo, resumeFailedCause);
    }

    public boolean cancel() {
        synchronized (this) {
            try {
                if (this.f) {
                    return false;
                }
                if (this.g) {
                    return false;
                }
                this.f = true;
                long jUptimeMillis = SystemClock.uptimeMillis();
                OkDownload.with().downloadDispatcher().flyingCanceled(this);
                DownloadCache downloadCache = this.e;
                if (downloadCache != null) {
                    downloadCache.setUserCanceled();
                }
                Object[] array = this.d.toArray();
                if (array != null && array.length != 0) {
                    for (Object obj : array) {
                        if (obj instanceof DownloadChain) {
                            ((DownloadChain) obj).cancel();
                        }
                    }
                } else if (this.h != null) {
                    Util.d("DownloadCall", "interrupt thread with cancel operation because of chains are not running " + this.b.getId());
                    this.h.interrupt();
                }
                if (downloadCache != null) {
                    downloadCache.getOutputStream().cancelAsync();
                }
                Util.d("DownloadCall", "cancel task " + this.b.getId() + " consume: " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public DownloadCache createCache(@NonNull BreakpointInfo breakpointInfo) {
        return new DownloadCache(OkDownload.with().processFileStrategy().createProcessStream(this.b, breakpointInfo, this.i));
    }

    @NonNull
    public BreakpointLocalCheck createLocalCheck(@NonNull BreakpointInfo breakpointInfo, long j2) {
        return new BreakpointLocalCheck(this.b, breakpointInfo, j2);
    }

    @NonNull
    public BreakpointRemoteCheck createRemoteCheck(@NonNull BreakpointInfo breakpointInfo) {
        return new BreakpointRemoteCheck(this.b, breakpointInfo);
    }

    public boolean equalsTask(@NonNull DownloadTask downloadTask) {
        return this.b.equals(downloadTask);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x015f A[EDGE_INSN: B:78:0x015f->B:47:0x015f BREAK  A[LOOP:0: B:3:0x0013->B:81:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[LOOP:0: B:3:0x0013->B:81:?, LOOP_END, SYNTHETIC] */
    @Override // com.liulishuo.okdownload.core.NamedRunnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void execute() throws java.lang.InterruptedException {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.core.download.DownloadCall.execute():void");
    }

    @Override // com.liulishuo.okdownload.core.NamedRunnable
    public void finished() {
        OkDownload.with().downloadDispatcher().finish(this);
        Util.d("DownloadCall", "call is finished " + this.b.getId());
    }

    @Nullable
    public File getFile() {
        return this.b.getFile();
    }

    public int getPriority() {
        return this.b.getPriority();
    }

    @Override // com.liulishuo.okdownload.core.NamedRunnable
    public void interrupted(InterruptedException interruptedException) {
    }

    public boolean isCanceled() {
        return this.f;
    }

    public boolean isFinishing() {
        return this.g;
    }

    public void setInfoToTask(@NonNull BreakpointInfo breakpointInfo) {
        DownloadTask.TaskHideWrapper.setBreakpointInfo(this.b, breakpointInfo);
    }

    public void start(DownloadCache downloadCache, BreakpointInfo breakpointInfo) throws InterruptedException {
        int blockCount = breakpointInfo.getBlockCount();
        ArrayList arrayList = new ArrayList(breakpointInfo.getBlockCount());
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < blockCount; i++) {
            BlockInfo block = breakpointInfo.getBlock(i);
            if (!Util.isCorrectFull(block.getCurrentOffset(), block.getContentLength())) {
                Util.resetBlockIfDirty(block);
                DownloadChain downloadChainCreateChain = DownloadChain.createChain(i, this.b, breakpointInfo, downloadCache, this.i);
                arrayList.add(downloadChainCreateChain);
                arrayList2.add(Integer.valueOf(downloadChainCreateChain.getBlockIndex()));
            }
        }
        if (this.f) {
            return;
        }
        downloadCache.getOutputStream().setRequireStreamBlocks(arrayList2);
        startBlocks(arrayList);
    }

    public void startBlocks(List<DownloadChain> list) throws InterruptedException {
        ArrayList<Future> arrayList = new ArrayList(list.size());
        try {
            Iterator<DownloadChain> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(submitChain(it.next()));
            }
            this.d.addAll(list);
            for (Future future : arrayList) {
                if (!future.isDone()) {
                    try {
                        future.get();
                    } catch (CancellationException | ExecutionException unused) {
                    }
                }
            }
            this.d.removeAll(list);
        } catch (Throwable th) {
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Future) it2.next()).cancel(true);
                }
                throw th;
            } finally {
                this.d.removeAll(list);
            }
        }
    }

    public Future<?> submitChain(DownloadChain downloadChain) {
        return j.submit(downloadChain);
    }

    public DownloadCall(DownloadTask downloadTask, boolean z, @NonNull ArrayList<DownloadChain> arrayList, @NonNull DownloadStore downloadStore) {
        super("download call: " + downloadTask.getId());
        this.b = downloadTask;
        this.c = z;
        this.d = arrayList;
        this.i = downloadStore;
    }

    @Override // java.lang.Comparable
    @SuppressFBWarnings(justification = "This special case is just for task priority", value = {"Eq"})
    public int compareTo(@NonNull DownloadCall downloadCall) {
        return downloadCall.getPriority() - getPriority();
    }
}
