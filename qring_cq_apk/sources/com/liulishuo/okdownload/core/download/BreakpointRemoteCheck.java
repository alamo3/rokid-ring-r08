package com.liulishuo.okdownload.core.download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.FileBusyAfterRunException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class BreakpointRemoteCheck {
    public boolean a;
    public boolean b;
    public ResumeFailedCause c;
    public long d;
    public final DownloadTask e;
    public final BreakpointInfo f;

    public BreakpointRemoteCheck(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        this.e = downloadTask;
        this.f = breakpointInfo;
    }

    public void check() throws IOException {
        DownloadStrategy downloadStrategy = OkDownload.with().downloadStrategy();
        ConnectTrial connectTrialCreateConnectTrial = createConnectTrial();
        connectTrialCreateConnectTrial.executeTrial();
        boolean zIsAcceptRange = connectTrialCreateConnectTrial.isAcceptRange();
        boolean zIsChunked = connectTrialCreateConnectTrial.isChunked();
        long instanceLength = connectTrialCreateConnectTrial.getInstanceLength();
        String responseEtag = connectTrialCreateConnectTrial.getResponseEtag();
        String responseFilename = connectTrialCreateConnectTrial.getResponseFilename();
        int responseCode = connectTrialCreateConnectTrial.getResponseCode();
        downloadStrategy.validFilenameFromResponse(responseFilename, this.e, this.f);
        this.f.setChunked(zIsChunked);
        this.f.setEtag(responseEtag);
        if (OkDownload.with().downloadDispatcher().isFileConflictAfterRun(this.e)) {
            throw FileBusyAfterRunException.SIGNAL;
        }
        ResumeFailedCause preconditionFailedCause = downloadStrategy.getPreconditionFailedCause(responseCode, this.f.getTotalOffset() != 0, this.f, responseEtag);
        boolean z = preconditionFailedCause == null;
        this.b = z;
        this.c = preconditionFailedCause;
        this.d = instanceLength;
        this.a = zIsAcceptRange;
        if (isTrialSpecialPass(responseCode, instanceLength, z)) {
            return;
        }
        if (downloadStrategy.isServerCanceled(responseCode, this.f.getTotalOffset() != 0)) {
            throw new ServerCanceledException(responseCode, this.f.getTotalOffset());
        }
    }

    public ConnectTrial createConnectTrial() {
        return new ConnectTrial(this.e, this.f);
    }

    @Nullable
    public ResumeFailedCause getCause() {
        return this.c;
    }

    @NonNull
    public ResumeFailedCause getCauseOrThrow() {
        ResumeFailedCause resumeFailedCause = this.c;
        if (resumeFailedCause != null) {
            return resumeFailedCause;
        }
        throw new IllegalStateException("No cause find with resumable: " + this.b);
    }

    public long getInstanceLength() {
        return this.d;
    }

    public boolean isAcceptRange() {
        return this.a;
    }

    public boolean isResumable() {
        return this.b;
    }

    public boolean isTrialSpecialPass(int i, long j, boolean z) {
        return i == 416 && j >= 0 && z;
    }

    public String toString() {
        return "acceptRange[" + this.a + "] resumable[" + this.b + "] failedCause[" + this.c + "] instanceLength[" + this.d + "] " + super.toString();
    }
}
