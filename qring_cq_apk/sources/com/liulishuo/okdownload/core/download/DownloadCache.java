package com.liulishuo.okdownload.core.download;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.FileBusyAfterRunException;
import com.liulishuo.okdownload.core.exception.InterruptException;
import com.liulishuo.okdownload.core.exception.PreAllocateException;
import com.liulishuo.okdownload.core.exception.ResumeFailedException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import com.liulishuo.okdownload.core.file.MultiPointOutputStream;
import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadCache {
    public String a;
    public final MultiPointOutputStream b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile IOException i;

    public static class PreError extends DownloadCache {
        public PreError(IOException iOException) {
            super(null);
            setUnknownError(iOException);
        }
    }

    public DownloadCache(@NonNull MultiPointOutputStream multiPointOutputStream) {
        this.b = multiPointOutputStream;
    }

    public void catchException(IOException iOException) {
        if (isUserCanceled()) {
            return;
        }
        if (iOException instanceof ResumeFailedException) {
            setPreconditionFailed(iOException);
            return;
        }
        if (iOException instanceof ServerCanceledException) {
            setServerCanceled(iOException);
            return;
        }
        if (iOException == FileBusyAfterRunException.SIGNAL) {
            setFileBusyAfterRun();
            return;
        }
        if (iOException instanceof PreAllocateException) {
            setPreAllocateFailed(iOException);
            return;
        }
        if (iOException != InterruptException.SIGNAL) {
            setUnknownError(iOException);
            if (iOException instanceof SocketException) {
                return;
            }
            Util.d("DownloadCache", "catch unknown error " + iOException);
        }
    }

    @NonNull
    public MultiPointOutputStream getOutputStream() {
        MultiPointOutputStream multiPointOutputStream = this.b;
        if (multiPointOutputStream != null) {
            return multiPointOutputStream;
        }
        throw new IllegalArgumentException();
    }

    public IOException getRealCause() {
        return this.i;
    }

    public String getRedirectLocation() {
        return this.a;
    }

    public ResumeFailedCause getResumeFailedCause() {
        return ((ResumeFailedException) this.i).getResumeFailedCause();
    }

    public boolean isFileBusyAfterRun() {
        return this.g;
    }

    public boolean isInterrupt() {
        return this.c || this.d || this.e || this.f || this.g || this.h;
    }

    public boolean isPreAllocateFailed() {
        return this.h;
    }

    public boolean isPreconditionFailed() {
        return this.c;
    }

    public boolean isServerCanceled() {
        return this.e;
    }

    public boolean isUnknownError() {
        return this.f;
    }

    public boolean isUserCanceled() {
        return this.d;
    }

    public void setFileBusyAfterRun() {
        this.g = true;
    }

    public void setPreAllocateFailed(IOException iOException) {
        this.h = true;
        this.i = iOException;
    }

    public void setPreconditionFailed(IOException iOException) {
        this.c = true;
        this.i = iOException;
    }

    public void setRedirectLocation(String str) {
        this.a = str;
    }

    public void setServerCanceled(IOException iOException) {
        this.e = true;
        this.i = iOException;
    }

    public void setUnknownError(IOException iOException) {
        this.f = true;
        this.i = iOException;
    }

    public void setUserCanceled() {
        this.d = true;
    }

    private DownloadCache() {
        this.b = null;
    }
}
