package com.liulishuo.okdownload.core.listener.assist;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.listener.assist.Listener4Assist.Listener4Model;
import com.liulishuo.okdownload.core.listener.assist.ListenerModelHandler;

/* JADX INFO: loaded from: classes4.dex */
public class Listener4Assist<T extends Listener4Model> implements ListenerAssist {
    public Listener4Callback a;
    public AssistExtend b;
    public final ListenerModelHandler c;

    public interface AssistExtend {
        boolean dispatchBlockEnd(DownloadTask downloadTask, int i, Listener4Model listener4Model);

        boolean dispatchFetchProgress(@NonNull DownloadTask downloadTask, int i, long j, @NonNull Listener4Model listener4Model);

        boolean dispatchInfoReady(DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, boolean z, @NonNull Listener4Model listener4Model);

        boolean dispatchTaskEnd(DownloadTask downloadTask, EndCause endCause, @Nullable Exception exc, @NonNull Listener4Model listener4Model);
    }

    public interface Listener4Callback {
        void blockEnd(DownloadTask downloadTask, int i, BlockInfo blockInfo);

        void infoReady(DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, boolean z, @NonNull Listener4Model listener4Model);

        void progress(DownloadTask downloadTask, long j);

        void progressBlock(DownloadTask downloadTask, int i, long j);

        void taskEnd(DownloadTask downloadTask, EndCause endCause, @Nullable Exception exc, @NonNull Listener4Model listener4Model);
    }

    public static class Listener4Model implements ListenerModelHandler.ListenerModel {
        public final int a;
        public BreakpointInfo b;
        public long c;
        public SparseArray d;

        public Listener4Model(int i) {
            this.a = i;
        }

        public SparseArray<Long> cloneBlockCurrentOffsetMap() {
            return this.d.clone();
        }

        public long getBlockCurrentOffset(int i) {
            return ((Long) this.d.get(i)).longValue();
        }

        public SparseArray<Long> getBlockCurrentOffsetMap() {
            return this.d;
        }

        public long getCurrentOffset() {
            return this.c;
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.ListenerModelHandler.ListenerModel
        public int getId() {
            return this.a;
        }

        public BreakpointInfo getInfo() {
            return this.b;
        }

        @Override // com.liulishuo.okdownload.core.listener.assist.ListenerModelHandler.ListenerModel
        public void onInfoValid(@NonNull BreakpointInfo breakpointInfo) {
            this.b = breakpointInfo;
            this.c = breakpointInfo.getTotalOffset();
            SparseArray sparseArray = new SparseArray();
            int blockCount = breakpointInfo.getBlockCount();
            for (int i = 0; i < blockCount; i++) {
                sparseArray.put(i, Long.valueOf(breakpointInfo.getBlock(i).getCurrentOffset()));
            }
            this.d = sparseArray;
        }
    }

    public Listener4Assist(ListenerModelHandler<T> listenerModelHandler) {
        this.c = listenerModelHandler;
    }

    public void fetchEnd(DownloadTask downloadTask, int i) {
        Listener4Callback listener4Callback;
        Listener4Model listener4Model = (Listener4Model) this.c.getOrRecoverModel(downloadTask, downloadTask.getInfo());
        if (listener4Model == null) {
            return;
        }
        AssistExtend assistExtend = this.b;
        if ((assistExtend == null || !assistExtend.dispatchBlockEnd(downloadTask, i, listener4Model)) && (listener4Callback = this.a) != null) {
            listener4Callback.blockEnd(downloadTask, i, listener4Model.b.getBlock(i));
        }
    }

    public void fetchProgress(DownloadTask downloadTask, int i, long j) {
        Listener4Callback listener4Callback;
        Listener4Model listener4Model = (Listener4Model) this.c.getOrRecoverModel(downloadTask, downloadTask.getInfo());
        if (listener4Model == null) {
            return;
        }
        long jLongValue = ((Long) listener4Model.d.get(i)).longValue() + j;
        listener4Model.d.put(i, Long.valueOf(jLongValue));
        listener4Model.c += j;
        AssistExtend assistExtend = this.b;
        if ((assistExtend == null || !assistExtend.dispatchFetchProgress(downloadTask, i, j, listener4Model)) && (listener4Callback = this.a) != null) {
            listener4Callback.progressBlock(downloadTask, i, jLongValue);
            this.a.progress(downloadTask, listener4Model.c);
        }
    }

    public AssistExtend getAssistExtend() {
        return this.b;
    }

    public void infoReady(DownloadTask downloadTask, BreakpointInfo breakpointInfo, boolean z) {
        Listener4Callback listener4Callback;
        Listener4Model listener4Model = (Listener4Model) this.c.addAndGetModel(downloadTask, breakpointInfo);
        AssistExtend assistExtend = this.b;
        if ((assistExtend == null || !assistExtend.dispatchInfoReady(downloadTask, breakpointInfo, z, listener4Model)) && (listener4Callback = this.a) != null) {
            listener4Callback.infoReady(downloadTask, breakpointInfo, z, listener4Model);
        }
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.ListenerAssist
    public boolean isAlwaysRecoverAssistModel() {
        return this.c.isAlwaysRecoverAssistModel();
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.ListenerAssist
    public void setAlwaysRecoverAssistModel(boolean z) {
        this.c.setAlwaysRecoverAssistModel(z);
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.ListenerAssist
    public void setAlwaysRecoverAssistModelIfNotSet(boolean z) {
        this.c.setAlwaysRecoverAssistModelIfNotSet(z);
    }

    public void setAssistExtend(@NonNull AssistExtend assistExtend) {
        this.b = assistExtend;
    }

    public void setCallback(@NonNull Listener4Callback listener4Callback) {
        this.a = listener4Callback;
    }

    public synchronized void taskEnd(DownloadTask downloadTask, EndCause endCause, @Nullable Exception exc) {
        Listener4Model listener4Model = (Listener4Model) this.c.removeOrCreate(downloadTask, downloadTask.getInfo());
        AssistExtend assistExtend = this.b;
        if (assistExtend == null || !assistExtend.dispatchTaskEnd(downloadTask, endCause, exc, listener4Model)) {
            Listener4Callback listener4Callback = this.a;
            if (listener4Callback != null) {
                listener4Callback.taskEnd(downloadTask, endCause, exc, listener4Model);
            }
        }
    }

    public Listener4Assist(ListenerModelHandler.ModelCreator<T> modelCreator) {
        this.c = new ListenerModelHandler(modelCreator);
    }
}
