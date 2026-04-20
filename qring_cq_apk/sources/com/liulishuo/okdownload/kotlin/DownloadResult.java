package com.liulishuo.okdownload.kotlin;

import com.liulishuo.okdownload.core.cause.EndCause;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/liulishuo/okdownload/kotlin/DownloadResult;", "", "Lcom/liulishuo/okdownload/core/cause/EndCause;", "cause", "<init>", "(Lcom/liulishuo/okdownload/core/cause/EndCause;)V", "", "becauseOfCompleted", "()Z", "becauseOfRepeatedTask", "component1", "()Lcom/liulishuo/okdownload/core/cause/EndCause;", "copy", "(Lcom/liulishuo/okdownload/core/cause/EndCause;)Lcom/liulishuo/okdownload/kotlin/DownloadResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/liulishuo/okdownload/core/cause/EndCause;", "getCause", "kotlin_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class DownloadResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final EndCause cause;

    public DownloadResult(@NotNull EndCause cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        this.cause = cause;
    }

    public static /* synthetic */ DownloadResult copy$default(DownloadResult downloadResult, EndCause endCause, int i, Object obj) {
        if ((i & 1) != 0) {
            endCause = downloadResult.cause;
        }
        return downloadResult.copy(endCause);
    }

    public final boolean becauseOfCompleted() {
        return this.cause == EndCause.COMPLETED;
    }

    public final boolean becauseOfRepeatedTask() {
        EndCause endCause = this.cause;
        return endCause == EndCause.SAME_TASK_BUSY || endCause == EndCause.FILE_BUSY;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EndCause getCause() {
        return this.cause;
    }

    @NotNull
    public final DownloadResult copy(@NotNull EndCause cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        return new DownloadResult(cause);
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof DownloadResult) && Intrinsics.areEqual(this.cause, ((DownloadResult) other).cause);
        }
        return true;
    }

    @NotNull
    public final EndCause getCause() {
        return this.cause;
    }

    public int hashCode() {
        EndCause endCause = this.cause;
        if (endCause != null) {
            return endCause.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return "DownloadResult(cause=" + this.cause + ")";
    }
}
