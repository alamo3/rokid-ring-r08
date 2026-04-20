package com.qcwireless.smart.ui.base.repository.device;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001f\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/OTAFileStatus;", "", "<init>", "()V", "", "a", "I", "getCurrIndex", "()I", "setCurrIndex", "(I)V", "currIndex", "b", "getTotalIndex", "setTotalIndex", "totalIndex", "c", "getProgressBar", "setProgressBar", "progressBar", "", "d", "Z", "getOtaSuccess", "()Z", "setOtaSuccess", "(Z)V", "otaSuccess", "e", "getFileExists", "setFileExists", "fileExists", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OTAFileStatus {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int currIndex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int totalIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int progressBar;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean otaSuccess;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean fileExists = true;

    public final int getCurrIndex() {
        return this.currIndex;
    }

    public final boolean getFileExists() {
        return this.fileExists;
    }

    public final boolean getOtaSuccess() {
        return this.otaSuccess;
    }

    public final int getProgressBar() {
        return this.progressBar;
    }

    public final int getTotalIndex() {
        return this.totalIndex;
    }

    public final void setCurrIndex(int i) {
        this.currIndex = i;
    }

    public final void setFileExists(boolean z) {
        this.fileExists = z;
    }

    public final void setOtaSuccess(boolean z) {
        this.otaSuccess = z;
    }

    public final void setProgressBar(int i) {
        this.progressBar = i;
    }

    public final void setTotalIndex(int i) {
        this.totalIndex = i;
    }
}
