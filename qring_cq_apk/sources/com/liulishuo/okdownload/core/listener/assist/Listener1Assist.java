package com.liulishuo.okdownload.core.listener.assist;

import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.assist.ListenerModelHandler;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class Listener1Assist implements ListenerAssist, ListenerModelHandler.ModelCreator<Listener1Model> {
    public final ListenerModelHandler a;
    public Listener1Callback b;

    public interface Listener1Callback {
        void connected(@NonNull DownloadTask downloadTask, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j2);

        void progress(@NonNull DownloadTask downloadTask, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j2);

        void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause);

        void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull Listener1Model listener1Model);

        void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Model listener1Model);
    }

    public static class Listener1Model implements ListenerModelHandler.ListenerModel {
        public final int a;
        public Boolean b;
        public Boolean c;
        public volatile Boolean d;
        public int e;
        public long f;
        public final AtomicLong g = new AtomicLong();

        public Listener1Model(int i) {
            this.a = i;
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.ListenerModelHandler.ListenerModel
        public int getId() {
            return this.a;
        }

        public long getTotalLength() {
            return this.f;
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.ListenerModelHandler.ListenerModel
        public void onInfoValid(@NonNull BreakpointInfo breakpointInfo) {
            this.e = breakpointInfo.getBlockCount();
            this.f = breakpointInfo.getTotalLength();
            this.g.set(breakpointInfo.getTotalOffset());
            if (this.b == null) {
                this.b = Boolean.FALSE;
            }
            if (this.c == null) {
                this.c = Boolean.valueOf(this.g.get() > 0);
            }
            if (this.d == null) {
                this.d = Boolean.TRUE;
            }
        }
    }

    public Listener1Assist() {
        this.a = new ListenerModelHandler(this);
    }

    public void connectEnd(DownloadTask downloadTask) {
        Listener1Model listener1Model = (Listener1Model) this.a.getOrRecoverModel(downloadTask, downloadTask.getInfo());
        if (listener1Model == null) {
            return;
        }
        if (listener1Model.c.booleanValue() && listener1Model.d.booleanValue()) {
            listener1Model.d = Boolean.FALSE;
        }
        Listener1Callback listener1Callback = this.b;
        if (listener1Callback != null) {
            listener1Callback.connected(downloadTask, listener1Model.e, listener1Model.g.get(), listener1Model.f);
        }
    }

    public void downloadFromBeginning(DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, ResumeFailedCause resumeFailedCause) {
        Listener1Callback listener1Callback;
        Listener1Model listener1Model = (Listener1Model) this.a.getOrRecoverModel(downloadTask, breakpointInfo);
        if (listener1Model == null) {
            return;
        }
        listener1Model.onInfoValid(breakpointInfo);
        if (listener1Model.b.booleanValue() && (listener1Callback = this.b) != null) {
            listener1Callback.retry(downloadTask, resumeFailedCause);
        }
        Boolean bool = Boolean.TRUE;
        listener1Model.b = bool;
        listener1Model.c = Boolean.FALSE;
        listener1Model.d = bool;
    }

    public void downloadFromBreakpoint(DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        Listener1Model listener1Model = (Listener1Model) this.a.getOrRecoverModel(downloadTask, breakpointInfo);
        if (listener1Model == null) {
            return;
        }
        listener1Model.onInfoValid(breakpointInfo);
        Boolean bool = Boolean.TRUE;
        listener1Model.b = bool;
        listener1Model.c = bool;
        listener1Model.d = bool;
    }

    public void fetchProgress(DownloadTask downloadTask, long j) {
        Listener1Model listener1Model = (Listener1Model) this.a.getOrRecoverModel(downloadTask, downloadTask.getInfo());
        if (listener1Model == null) {
            return;
        }
        listener1Model.g.addAndGet(j);
        Listener1Callback listener1Callback = this.b;
        if (listener1Callback != null) {
            listener1Callback.progress(downloadTask, listener1Model.g.get(), listener1Model.f);
        }
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.ListenerAssist
    public boolean isAlwaysRecoverAssistModel() {
        return this.a.isAlwaysRecoverAssistModel();
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.ListenerAssist
    public void setAlwaysRecoverAssistModel(boolean z) {
        this.a.setAlwaysRecoverAssistModel(z);
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.ListenerAssist
    public void setAlwaysRecoverAssistModelIfNotSet(boolean z) {
        this.a.setAlwaysRecoverAssistModelIfNotSet(z);
    }

    public void setCallback(@NonNull Listener1Callback listener1Callback) {
        this.b = listener1Callback;
    }

    public void taskEnd(DownloadTask downloadTask, EndCause endCause, @Nullable Exception exc) {
        Listener1Model listener1Model = (Listener1Model) this.a.removeOrCreate(downloadTask, downloadTask.getInfo());
        Listener1Callback listener1Callback = this.b;
        if (listener1Callback != null) {
            listener1Callback.taskEnd(downloadTask, endCause, exc, listener1Model);
        }
    }

    public void taskStart(DownloadTask downloadTask) {
        Listener1Model listener1Model = (Listener1Model) this.a.addAndGetModel(downloadTask, null);
        Listener1Callback listener1Callback = this.b;
        if (listener1Callback != null) {
            listener1Callback.taskStart(downloadTask, listener1Model);
        }
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.ListenerModelHandler.ModelCreator
    public Listener1Model create(int i) {
        return new Listener1Model(i);
    }

    public Listener1Assist(ListenerModelHandler<Listener1Model> listenerModelHandler) {
        this.a = listenerModelHandler;
    }
}
