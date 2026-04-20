package com.liulishuo.okdownload.kotlin;

import com.liulishuo.okdownload.DownloadTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0012¨\u0006)"}, d2 = {"Lcom/liulishuo/okdownload/kotlin/DownloadProgress;", "", "Lcom/liulishuo/okdownload/DownloadTask;", "task", "", "currentOffset", "totalOffset", "<init>", "(Lcom/liulishuo/okdownload/DownloadTask;JJ)V", "", "totalUnknown", "()Z", "", "progress", "()F", "component1", "()Lcom/liulishuo/okdownload/DownloadTask;", "component2", "()J", "component3", "copy", "(Lcom/liulishuo/okdownload/DownloadTask;JJ)Lcom/liulishuo/okdownload/kotlin/DownloadProgress;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/liulishuo/okdownload/DownloadTask;", "getTask", "b", "J", "getCurrentOffset", "c", "getTotalOffset", "d", "Companion", "kotlin_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class DownloadProgress {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final DownloadTask task;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long currentOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long totalOffset;

    public DownloadProgress(@NotNull DownloadTask task, long j, long j2) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        this.task = task;
        this.currentOffset = j;
        this.totalOffset = j2;
    }

    public static /* synthetic */ DownloadProgress copy$default(DownloadProgress downloadProgress, DownloadTask downloadTask, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            downloadTask = downloadProgress.task;
        }
        if ((i & 2) != 0) {
            j = downloadProgress.currentOffset;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = downloadProgress.totalOffset;
        }
        return downloadProgress.copy(downloadTask, j3, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DownloadTask getTask() {
        return this.task;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCurrentOffset() {
        return this.currentOffset;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTotalOffset() {
        return this.totalOffset;
    }

    @NotNull
    public final DownloadProgress copy(@NotNull DownloadTask task, long currentOffset, long totalOffset) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        return new DownloadProgress(task, currentOffset, totalOffset);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadProgress)) {
            return false;
        }
        DownloadProgress downloadProgress = (DownloadProgress) other;
        return Intrinsics.areEqual(this.task, downloadProgress.task) && this.currentOffset == downloadProgress.currentOffset && this.totalOffset == downloadProgress.totalOffset;
    }

    public final long getCurrentOffset() {
        return this.currentOffset;
    }

    @NotNull
    public final DownloadTask getTask() {
        return this.task;
    }

    public final long getTotalOffset() {
        return this.totalOffset;
    }

    public int hashCode() {
        DownloadTask downloadTask = this.task;
        int iHashCode = downloadTask != null ? downloadTask.hashCode() : 0;
        long j = this.currentOffset;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.totalOffset;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final float progress() {
        long j = this.totalOffset;
        if (j == -1) {
            return 0.0f;
        }
        return j == 0 ? this.currentOffset == 0 ? 1.0f : 0.0f : (this.currentOffset * 1.0f) / j;
    }

    @NotNull
    public String toString() {
        return "DownloadProgress(task=" + this.task + ", currentOffset=" + this.currentOffset + ", totalOffset=" + this.totalOffset + ")";
    }

    public final boolean totalUnknown() {
        return this.totalOffset == -1;
    }
}
