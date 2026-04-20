package com.liulishuo.okdownload.core.breakpoint;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface DownloadStore extends BreakpointStore {
    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    @NonNull
    /* synthetic */ BreakpointInfo createAndInsert(@NonNull DownloadTask downloadTask) throws IOException;

    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    @Nullable
    /* synthetic */ BreakpointInfo findAnotherInfoFromCompare(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo);

    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    /* synthetic */ int findOrCreateId(@NonNull DownloadTask downloadTask);

    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    @Nullable
    /* synthetic */ BreakpointInfo get(int i);

    @Nullable
    BreakpointInfo getAfterCompleted(int i);

    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    @Nullable
    /* synthetic */ String getResponseFilename(String str);

    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    /* synthetic */ boolean isFileDirty(int i);

    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    /* synthetic */ boolean isOnlyMemoryCache();

    boolean markFileClear(int i);

    boolean markFileDirty(int i);

    void onSyncToFilesystemSuccess(@NonNull BreakpointInfo breakpointInfo, int i, long j) throws IOException;

    void onTaskEnd(int i, @NonNull EndCause endCause, @Nullable Exception exc);

    void onTaskStart(int i);

    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    /* synthetic */ void remove(int i);

    @Override // com.liulishuo.okdownload.core.breakpoint.BreakpointStore
    /* synthetic */ boolean update(@NonNull BreakpointInfo breakpointInfo) throws IOException;
}
