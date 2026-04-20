package com.liulishuo.okdownload.core.dispatcher;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.StatusUtil;
import com.liulishuo.okdownload.core.IdentifiedTask;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.DownloadStore;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.download.DownloadCall;
import java.io.File;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadDispatcher {
    public int a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final AtomicInteger f;
    public volatile ExecutorService g;
    public final AtomicInteger h;
    public DownloadStore i;

    public DownloadDispatcher() {
        this(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
    }

    private synchronized void cancelLocked(IdentifiedTask[] identifiedTaskArr) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Util.d("DownloadDispatcher", "start cancel bunch task manually: " + identifiedTaskArr.length);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (IdentifiedTask identifiedTask : identifiedTaskArr) {
                filterCanceledCalls(identifiedTask, arrayList, arrayList2);
            }
        } finally {
            handleCanceledCalls(arrayList, arrayList2);
            Util.d("DownloadDispatcher", "finish cancel bunch task manually: " + identifiedTaskArr.length + " consume " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
        }
    }

    private synchronized void enqueueIgnorePriority(DownloadTask downloadTask) {
        try {
            DownloadCall downloadCallCreate = DownloadCall.create(downloadTask, true, this.i);
            if (runningAsyncSize() < this.a) {
                this.c.add(downloadCallCreate);
                getExecutorService().execute(downloadCallCreate);
            } else {
                this.b.add(downloadCallCreate);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void enqueueLocked(DownloadTask[] downloadTaskArr) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Util.d("DownloadDispatcher", "start enqueueLocked for bunch task: " + downloadTaskArr.length);
            ArrayList<DownloadTask> arrayList = new ArrayList();
            Collections.addAll(arrayList, downloadTaskArr);
            if (arrayList.size() > 1) {
                Collections.sort(arrayList);
            }
            int size = this.b.size();
            try {
                OkDownload.with().downloadStrategy().inspectNetworkAvailable();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (DownloadTask downloadTask : arrayList) {
                    if (!inspectCompleted(downloadTask, arrayList2) && !inspectForConflict(downloadTask, arrayList3, arrayList4)) {
                        enqueueIgnorePriority(downloadTask);
                    }
                }
                OkDownload.with().callbackDispatcher().endTasks(arrayList2, arrayList3, arrayList4);
            } catch (UnknownHostException e) {
                OkDownload.with().callbackDispatcher().endTasksWithError(new ArrayList(arrayList), e);
            }
            if (size != this.b.size()) {
                Collections.sort(this.b);
            }
            Util.d("DownloadDispatcher", "end enqueueLocked for bunch task: " + downloadTaskArr.length + " consume " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void filterCanceledCalls(@NonNull IdentifiedTask identifiedTask, @NonNull List<DownloadCall> list, @NonNull List<DownloadCall> list2) {
        try {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                DownloadCall downloadCall = (DownloadCall) it.next();
                DownloadTask downloadTask = downloadCall.b;
                if (downloadTask != identifiedTask && downloadTask.getId() != identifiedTask.getId()) {
                }
                if (!downloadCall.isCanceled() && !downloadCall.isFinishing()) {
                    it.remove();
                    list.add(downloadCall);
                    return;
                }
                return;
            }
            for (DownloadCall downloadCall2 : this.c) {
                DownloadTask downloadTask2 = downloadCall2.b;
                if (downloadTask2 == identifiedTask || downloadTask2.getId() == identifiedTask.getId()) {
                    list.add(downloadCall2);
                    list2.add(downloadCall2);
                    return;
                }
            }
            for (DownloadCall downloadCall3 : this.d) {
                DownloadTask downloadTask3 = downloadCall3.b;
                if (downloadTask3 == identifiedTask || downloadTask3.getId() == identifiedTask.getId()) {
                    list.add(downloadCall3);
                    list2.add(downloadCall3);
                    return;
                }
            }
        } finally {
        }
    }

    private synchronized void handleCanceledCalls(@NonNull List<DownloadCall> list, @NonNull List<DownloadCall> list2) {
        try {
            Util.d("DownloadDispatcher", "handle cancel calls, cancel calls: " + list2.size());
            if (!list2.isEmpty()) {
                for (DownloadCall downloadCall : list2) {
                    if (!downloadCall.cancel()) {
                        list.remove(downloadCall);
                    }
                }
            }
            Util.d("DownloadDispatcher", "handle cancel calls, callback cancel event: " + list.size());
            if (!list.isEmpty()) {
                if (list.size() <= 1) {
                    OkDownload.with().callbackDispatcher().dispatch().taskEnd(list.get(0).b, EndCause.CANCELED, null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator<DownloadCall> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().b);
                    }
                    OkDownload.with().callbackDispatcher().endTasksWithCanceled(arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean inspectForConflict(@NonNull DownloadTask downloadTask) {
        return inspectForConflict(downloadTask, null, null);
    }

    private synchronized void processCalls() {
        try {
            if (this.h.get() > 0) {
                return;
            }
            if (runningAsyncSize() >= this.a) {
                return;
            }
            if (this.b.isEmpty()) {
                return;
            }
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                DownloadCall downloadCall = (DownloadCall) it.next();
                it.remove();
                DownloadTask downloadTask = downloadCall.b;
                if (isFileConflictAfterRun(downloadTask)) {
                    OkDownload.with().callbackDispatcher().dispatch().taskEnd(downloadTask, EndCause.FILE_BUSY, null);
                } else {
                    this.c.add(downloadCall);
                    getExecutorService().execute(downloadCall);
                    if (runningAsyncSize() >= this.a) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int runningAsyncSize() {
        return this.c.size() - this.f.get();
    }

    public static void setMaxParallelRunningCount(int i) {
        DownloadDispatcher downloadDispatcher = OkDownload.with().downloadDispatcher();
        if (downloadDispatcher.getClass() == DownloadDispatcher.class) {
            downloadDispatcher.a = Math.max(1, i);
            return;
        }
        throw new IllegalStateException("The current dispatcher is " + downloadDispatcher + " not DownloadDispatcher exactly!");
    }

    public void cancel(IdentifiedTask[] identifiedTaskArr) {
        this.h.incrementAndGet();
        cancelLocked(identifiedTaskArr);
        this.h.decrementAndGet();
        processCalls();
    }

    public void cancelAll() {
        this.h.incrementAndGet();
        ArrayList arrayList = new ArrayList();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            arrayList.add(((DownloadCall) it.next()).b);
        }
        Iterator it2 = this.c.iterator();
        while (it2.hasNext()) {
            arrayList.add(((DownloadCall) it2.next()).b);
        }
        Iterator it3 = this.d.iterator();
        while (it3.hasNext()) {
            arrayList.add(((DownloadCall) it3.next()).b);
        }
        if (!arrayList.isEmpty()) {
            cancelLocked((IdentifiedTask[]) arrayList.toArray(new DownloadTask[arrayList.size()]));
        }
        this.h.decrementAndGet();
    }

    public void enqueue(DownloadTask[] downloadTaskArr) {
        this.h.incrementAndGet();
        enqueueLocked(downloadTaskArr);
        this.h.decrementAndGet();
    }

    public void execute(DownloadTask downloadTask) {
        Util.d("DownloadDispatcher", "execute: " + downloadTask);
        synchronized (this) {
            try {
                if (inspectCompleted(downloadTask)) {
                    return;
                }
                if (inspectForConflict(downloadTask)) {
                    return;
                }
                DownloadCall downloadCallCreate = DownloadCall.create(downloadTask, false, this.i);
                this.d.add(downloadCallCreate);
                syncRunCall(downloadCallCreate);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public synchronized DownloadTask findSameTask(DownloadTask downloadTask) {
        Util.d("DownloadDispatcher", "findSameTask: " + downloadTask.getId());
        for (DownloadCall downloadCall : this.b) {
            if (!downloadCall.isCanceled() && downloadCall.equalsTask(downloadTask)) {
                return downloadCall.b;
            }
        }
        for (DownloadCall downloadCall2 : this.c) {
            if (!downloadCall2.isCanceled() && downloadCall2.equalsTask(downloadTask)) {
                return downloadCall2.b;
            }
        }
        for (DownloadCall downloadCall3 : this.d) {
            if (!downloadCall3.isCanceled() && downloadCall3.equalsTask(downloadTask)) {
                return downloadCall3.b;
            }
        }
        return null;
    }

    public synchronized void finish(DownloadCall downloadCall) {
        try {
            boolean z = downloadCall.c;
            if (!(this.e.contains(downloadCall) ? this.e : z ? this.c : this.d).remove(downloadCall)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            if (z && downloadCall.isCanceled()) {
                this.f.decrementAndGet();
            }
            if (z) {
                processCalls();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flyingCanceled(DownloadCall downloadCall) {
        Util.d("DownloadDispatcher", "flying canceled: " + downloadCall.b.getId());
        if (downloadCall.c) {
            this.f.incrementAndGet();
        }
    }

    public synchronized ExecutorService getExecutorService() {
        try {
            if (this.g == null) {
                this.g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkDownload Download", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.g;
    }

    public boolean inspectCompleted(@NonNull DownloadTask downloadTask) {
        return inspectCompleted(downloadTask, null);
    }

    public synchronized boolean isFileConflictAfterRun(@NonNull DownloadTask downloadTask) {
        DownloadTask downloadTask2;
        File file;
        DownloadTask downloadTask3;
        File file2;
        Util.d("DownloadDispatcher", "is file conflict after run: " + downloadTask.getId());
        File file3 = downloadTask.getFile();
        if (file3 == null) {
            return false;
        }
        for (DownloadCall downloadCall : this.d) {
            if (!downloadCall.isCanceled() && (downloadTask3 = downloadCall.b) != downloadTask && (file2 = downloadTask3.getFile()) != null && file3.equals(file2)) {
                return true;
            }
        }
        for (DownloadCall downloadCall2 : this.c) {
            if (!downloadCall2.isCanceled() && (downloadTask2 = downloadCall2.b) != downloadTask && (file = downloadTask2.getFile()) != null && file3.equals(file)) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean isPending(DownloadTask downloadTask) {
        Util.d("DownloadDispatcher", "isPending: " + downloadTask.getId());
        for (DownloadCall downloadCall : this.b) {
            if (!downloadCall.isCanceled() && downloadCall.equalsTask(downloadTask)) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean isRunning(DownloadTask downloadTask) {
        Util.d("DownloadDispatcher", "isRunning: " + downloadTask.getId());
        for (DownloadCall downloadCall : this.d) {
            if (!downloadCall.isCanceled() && downloadCall.equalsTask(downloadTask)) {
                return true;
            }
        }
        for (DownloadCall downloadCall2 : this.c) {
            if (!downloadCall2.isCanceled() && downloadCall2.equalsTask(downloadTask)) {
                return true;
            }
        }
        return false;
    }

    public void setDownloadStore(@NonNull DownloadStore downloadStore) {
        this.i = downloadStore;
    }

    public void syncRunCall(DownloadCall downloadCall) {
        downloadCall.run();
    }

    public DownloadDispatcher(List<DownloadCall> list, List<DownloadCall> list2, List<DownloadCall> list3, List<DownloadCall> list4) {
        this.a = 5;
        this.f = new AtomicInteger();
        this.h = new AtomicInteger();
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = list4;
    }

    private boolean inspectForConflict(@NonNull DownloadTask downloadTask, @Nullable Collection<DownloadTask> collection, @Nullable Collection<DownloadTask> collection2) {
        return inspectForConflict(downloadTask, this.b, collection, collection2) || inspectForConflict(downloadTask, this.c, collection, collection2) || inspectForConflict(downloadTask, this.d, collection, collection2);
    }

    public boolean inspectCompleted(@NonNull DownloadTask downloadTask, @Nullable Collection<DownloadTask> collection) {
        if (!downloadTask.isPassIfAlreadyCompleted() || !StatusUtil.isCompleted(downloadTask)) {
            return false;
        }
        if (downloadTask.getFilename() == null && !OkDownload.with().downloadStrategy().validFilenameFromStore(downloadTask)) {
            return false;
        }
        OkDownload.with().downloadStrategy().validInfoOnCompleted(downloadTask, this.i);
        if (collection != null) {
            collection.add(downloadTask);
            return true;
        }
        OkDownload.with().callbackDispatcher().dispatch().taskEnd(downloadTask, EndCause.COMPLETED, null);
        return true;
    }

    public void enqueue(DownloadTask downloadTask) {
        this.h.incrementAndGet();
        enqueueLocked(downloadTask);
        this.h.decrementAndGet();
    }

    public boolean cancel(IdentifiedTask identifiedTask) {
        this.h.incrementAndGet();
        boolean zCancelLocked = cancelLocked(identifiedTask);
        this.h.decrementAndGet();
        processCalls();
        return zCancelLocked;
    }

    public boolean inspectForConflict(@NonNull DownloadTask downloadTask, @NonNull Collection<DownloadCall> collection, @Nullable Collection<DownloadTask> collection2, @Nullable Collection<DownloadTask> collection3) {
        CallbackDispatcher callbackDispatcher = OkDownload.with().callbackDispatcher();
        Iterator<DownloadCall> it = collection.iterator();
        while (it.hasNext()) {
            DownloadCall next = it.next();
            if (!next.isCanceled()) {
                if (next.equalsTask(downloadTask)) {
                    if (!next.isFinishing()) {
                        if (collection2 != null) {
                            collection2.add(downloadTask);
                        } else {
                            callbackDispatcher.dispatch().taskEnd(downloadTask, EndCause.SAME_TASK_BUSY, null);
                        }
                        return true;
                    }
                    Util.d("DownloadDispatcher", "task: " + downloadTask.getId() + " is finishing, move it to finishing list");
                    this.e.add(next);
                    it.remove();
                    return false;
                }
                File file = next.getFile();
                File file2 = downloadTask.getFile();
                if (file != null && file2 != null && file.equals(file2)) {
                    if (collection3 != null) {
                        collection3.add(downloadTask);
                    } else {
                        callbackDispatcher.dispatch().taskEnd(downloadTask, EndCause.FILE_BUSY, null);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cancel(int i) {
        this.h.incrementAndGet();
        boolean zCancelLocked = cancelLocked(DownloadTask.mockTaskForCompare(i));
        this.h.decrementAndGet();
        processCalls();
        return zCancelLocked;
    }

    public synchronized boolean cancelLocked(IdentifiedTask identifiedTask) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Util.d("DownloadDispatcher", "cancel manually: " + identifiedTask.getId());
        arrayList = new ArrayList();
        arrayList2 = new ArrayList();
        try {
            filterCanceledCalls(identifiedTask, arrayList, arrayList2);
            handleCanceledCalls(arrayList, arrayList2);
        } catch (Throwable th) {
            handleCanceledCalls(arrayList, arrayList2);
            throw th;
        }
        return arrayList.size() > 0 || arrayList2.size() > 0;
    }

    private synchronized void enqueueLocked(DownloadTask downloadTask) {
        Util.d("DownloadDispatcher", "enqueueLocked for single task: " + downloadTask);
        if (inspectCompleted(downloadTask)) {
            return;
        }
        if (inspectForConflict(downloadTask)) {
            return;
        }
        int size = this.b.size();
        enqueueIgnorePriority(downloadTask);
        if (size != this.b.size()) {
            Collections.sort(this.b);
        }
    }
}
