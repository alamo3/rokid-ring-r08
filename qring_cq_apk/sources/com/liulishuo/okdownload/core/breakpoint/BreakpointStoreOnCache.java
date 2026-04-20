package com.liulishuo.okdownload.core.breakpoint;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.IdentifiedTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BreakpointStoreOnCache implements DownloadStore {
    public final SparseArray a;
    public final HashMap b;
    public final KeyToIdMap c;
    public final SparseArray d;
    public final List e;
    public final List f;

    public BreakpointStoreOnCache() {
        this(new SparseArray(), new ArrayList(), new HashMap());
    }

    public synchronized int allocateId() {
        int iIntValue;
        int i = 0;
        int size = 0;
        int i2 = 0;
        while (true) {
            try {
                iIntValue = 1;
                if (size >= this.e.size()) {
                    size = 0;
                    break;
                }
                Integer num = (Integer) this.e.get(size);
                if (num == null) {
                    i = i2 + 1;
                    break;
                }
                int iIntValue2 = num.intValue();
                if (i2 != 0) {
                    int i3 = i2 + 1;
                    if (iIntValue2 != i3) {
                        i = i3;
                        break;
                    }
                    size++;
                    i2 = iIntValue2;
                } else {
                    if (iIntValue2 != 1) {
                        size = 0;
                        i = 1;
                        break;
                    }
                    size++;
                    i2 = iIntValue2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i != 0) {
            iIntValue = i;
        } else if (!this.e.isEmpty()) {
            List list = this.e;
            iIntValue = 1 + ((Integer) list.get(list.size() - 1)).intValue();
            size = this.e.size();
        }
        this.e.add(size, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    @NonNull
    public BreakpointInfo createAndInsert(@NonNull DownloadTask downloadTask) {
        int id = downloadTask.getId();
        BreakpointInfo breakpointInfo = new BreakpointInfo(id, downloadTask.getUrl(), downloadTask.getParentFile(), downloadTask.getFilename());
        synchronized (this) {
            this.a.put(id, breakpointInfo);
            this.d.remove(id);
        }
        return breakpointInfo;
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    public BreakpointInfo findAnotherInfoFromCompare(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        SparseArray sparseArrayClone;
        synchronized (this) {
            sparseArrayClone = this.a.clone();
        }
        int size = sparseArrayClone.size();
        for (int i = 0; i < size; i++) {
            BreakpointInfo breakpointInfo2 = (BreakpointInfo) sparseArrayClone.valueAt(i);
            if (breakpointInfo2 != breakpointInfo && breakpointInfo2.isSameFrom(downloadTask)) {
                return breakpointInfo2;
            }
        }
        return null;
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    public synchronized int findOrCreateId(@NonNull DownloadTask downloadTask) {
        Integer num = this.c.get(downloadTask);
        if (num != null) {
            return num.intValue();
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            BreakpointInfo breakpointInfo = (BreakpointInfo) this.a.valueAt(i);
            if (breakpointInfo != null && breakpointInfo.isSameFrom(downloadTask)) {
                return breakpointInfo.a;
            }
        }
        int size2 = this.d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            IdentifiedTask identifiedTask = (IdentifiedTask) this.d.valueAt(i2);
            if (identifiedTask != null && identifiedTask.compareIgnoreId(downloadTask)) {
                return identifiedTask.getId();
            }
        }
        int iAllocateId = allocateId();
        this.d.put(iAllocateId, downloadTask.mock(iAllocateId));
        this.c.add(downloadTask, iAllocateId);
        return iAllocateId;
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    public BreakpointInfo get(int i) {
        return (BreakpointInfo) this.a.get(i);
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore
    @Nullable
    public BreakpointInfo getAfterCompleted(int i) {
        return null;
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    @Nullable
    public String getResponseFilename(String str) {
        return (String) this.b.get(str);
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    public boolean isFileDirty(int i) {
        return this.f.contains(Integer.valueOf(i));
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    public boolean isOnlyMemoryCache() {
        return true;
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore
    public boolean markFileClear(int i) {
        boolean zRemove;
        synchronized (this.f) {
            zRemove = this.f.remove(Integer.valueOf(i));
        }
        return zRemove;
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore
    public boolean markFileDirty(int i) {
        if (this.f.contains(Integer.valueOf(i))) {
            return false;
        }
        synchronized (this.f) {
            try {
                if (this.f.contains(Integer.valueOf(i))) {
                    return false;
                }
                this.f.add(Integer.valueOf(i));
                return true;
            } finally {
            }
        }
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore
    public void onSyncToFilesystemSuccess(@NonNull BreakpointInfo breakpointInfo, int i, long j) throws IOException {
        BreakpointInfo breakpointInfo2 = (BreakpointInfo) this.a.get(breakpointInfo.a);
        if (breakpointInfo != breakpointInfo2) {
            throw new IOException("Info not on store!");
        }
        breakpointInfo2.getBlock(i).increaseCurrentOffset(j);
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore
    public void onTaskEnd(int i, @NonNull EndCause endCause, @Nullable Exception exc) {
        if (endCause == EndCause.COMPLETED) {
            remove(i);
        }
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore
    public void onTaskStart(int i) {
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    public synchronized void remove(int i) {
        try {
            this.a.remove(i);
            if (this.d.get(i) == null) {
                this.e.remove(Integer.valueOf(i));
            }
            this.c.remove(i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.liulishuo.okdownload.core.breakpoint.DownloadStore, com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    public boolean update(@NonNull BreakpointInfo breakpointInfo) {
        String filename = breakpointInfo.getFilename();
        if (breakpointInfo.isTaskOnlyProvidedParentPath() && filename != null) {
            this.b.put(breakpointInfo.getUrl(), filename);
        }
        BreakpointInfo breakpointInfo2 = (BreakpointInfo) this.a.get(breakpointInfo.a);
        if (breakpointInfo2 == null) {
            return false;
        }
        if (breakpointInfo2 == breakpointInfo) {
            return true;
        }
        synchronized (this) {
            this.a.put(breakpointInfo.a, breakpointInfo.copy());
        }
        return true;
    }

    public BreakpointStoreOnCache(SparseArray<BreakpointInfo> sparseArray, List<Integer> list, HashMap<String, String> map, SparseArray<IdentifiedTask> sparseArray2, List<Integer> list2, KeyToIdMap keyToIdMap) {
        this.d = sparseArray2;
        this.f = list;
        this.a = sparseArray;
        this.b = map;
        this.e = list2;
        this.c = keyToIdMap;
    }

    public BreakpointStoreOnCache(SparseArray<BreakpointInfo> sparseArray, List<Integer> list, HashMap<String, String> map) {
        this.d = new SparseArray();
        this.a = sparseArray;
        this.f = list;
        this.b = map;
        this.c = new KeyToIdMap();
        int size = sparseArray.size();
        this.e = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            this.e.add(Integer.valueOf(sparseArray.valueAt(i).a));
        }
        Collections.sort(this.e);
    }
}
