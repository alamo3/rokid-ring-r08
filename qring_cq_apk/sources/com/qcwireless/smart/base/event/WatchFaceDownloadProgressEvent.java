package com.qcwireless.smart.base.event;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/base/event/WatchFaceDownloadProgressEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "progressValue", "<init>", "(I)V", "a", "I", "getProgressValue", "()I", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class WatchFaceDownloadProgressEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int progressValue;

    public WatchFaceDownloadProgressEvent(int i) {
        this.progressValue = i;
    }

    public final int getProgressValue() {
        return this.progressValue;
    }
}
