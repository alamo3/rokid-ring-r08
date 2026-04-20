package com.qcwireless.smart.base.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/base/event/OTAFileStatusEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "type", "progressBar", "", "success", "", "fileName", "<init>", "(IIZLjava/lang/String;)V", "a", "I", "getType", "()I", "b", "getProgressBar", "c", "Z", "getSuccess", "()Z", "d", "Ljava/lang/String;", "getFileName", "()Ljava/lang/String;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class OTAFileStatusEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int progressBar;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean success;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String fileName;

    public OTAFileStatusEvent(int i, int i2, boolean z, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.type = i;
        this.progressBar = i2;
        this.success = z;
        this.fileName = fileName;
    }

    @NotNull
    public final String getFileName() {
        return this.fileName;
    }

    public final int getProgressBar() {
        return this.progressBar;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final int getType() {
        return this.type;
    }
}
