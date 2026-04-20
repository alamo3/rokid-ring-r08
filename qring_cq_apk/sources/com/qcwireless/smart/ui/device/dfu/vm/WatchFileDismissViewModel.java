package com.qcwireless.smart.ui.device.dfu.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener1;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.communication.file.SimpleCallback;
import com.oudmon.ble.base.util.ThreadUtils;
import com.qcwireless.smart.base.event.OTAFileStatusEvent;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.response.device.DeviceMissFileResp;
import com.qcwireless.smart.ui.base.repository.device.OTAFileStatus;
import com.qcwireless.smart.ui.base.repository.device.OTARepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003BCDB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00112\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0018J%\u0010\u001b\u001a\u00020\u00112\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00060\rj\b\u0012\u0004\u0012\u00020\u0006`\u000f¢\u0006\u0004\b\u001b\u0010\u0013J\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u00060/R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u000603R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u0002070*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010-R&\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020+0<8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u0002070<8F¢\u0006\u0006\u001a\u0004\b@\u0010>¨\u0006E"}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/OTARepository;", "otaRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/OTARepository;)V", "", ImagesContract.URL, "fileName", "tag", "Lcom/liulishuo/okdownload/DownloadTask;", "createTask", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/liulishuo/okdownload/DownloadTask;", "Ljava/util/ArrayList;", "Lcom/qcwireless/smart/ui/base/bean/response/device/DeviceMissFileResp;", "Lkotlin/collections/ArrayList;", "list", "", "downloadWatchDismissFiles", "(Ljava/util/ArrayList;)V", "", "startDismissFileOTA", "(Ljava/util/List;)V", "initFileHandler", "()V", "sendFile", "fileNames", "downloadFile", "cancelTask", "a", "Lcom/qcwireless/smart/ui/base/repository/device/OTARepository;", "b", "Lcom/liulishuo/okdownload/DownloadTask;", "task", "", "c", "I", "mSendFileIndex", "", "d", "Ljava/util/List;", "dismissFile", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/base/repository/device/OTAFileStatus;", "e", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$Callback;", "f", "Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$Callback;", "callback", "Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$QueueDismissFileListener;", "g", "Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$QueueDismissFileListener;", "downloadCallback", "Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$DismissFileFirmwareUI;", "h", "_dismissFileState", "i", "Ljava/util/ArrayList;", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getDismissFileState", "dismissFileState", "Callback", "DismissFileFirmwareUI", "QueueDismissFileListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WatchFileDismissViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final OTARepository otaRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DownloadTask task;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int mSendFileIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List dismissFile;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Callback callback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final QueueDismissFileListener downloadCallback;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final MutableLiveData _dismissFileState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ArrayList list;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$Callback;", "Lcom/oudmon/ble/base/communication/file/SimpleCallback;", "(Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel;)V", "onComplete", "", "onProgress", "percent", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Callback extends SimpleCallback {
        public Callback() {
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onComplete() {
            WatchFileDismissViewModel.this.mSendFileIndex++;
            if (WatchFileDismissViewModel.this.mSendFileIndex < WatchFileDismissViewModel.this.dismissFile.size()) {
                WatchFileDismissViewModel.this.sendFile();
                return;
            }
            OTAFileStatus oTAFileStatus = new OTAFileStatus();
            oTAFileStatus.setOtaSuccess(true);
            WatchFileDismissViewModel.this._uiState.postValue(oTAFileStatus);
            EventBus.getDefault().post(new OTAFileStatusEvent(2, 100, true, ""));
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onProgress(int percent) {
            OTAFileStatus oTAFileStatus = new OTAFileStatus();
            oTAFileStatus.setCurrIndex(WatchFileDismissViewModel.this.mSendFileIndex);
            oTAFileStatus.setTotalIndex(WatchFileDismissViewModel.this.dismissFile.size());
            oTAFileStatus.setProgressBar(percent);
            oTAFileStatus.setOtaSuccess(false);
            WatchFileDismissViewModel.this._uiState.postValue(oTAFileStatus);
            EventBus.getDefault().post(new OTAFileStatusEvent(2, percent, false, ""));
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$DismissFileFirmwareUI;", "", "", "progressBar", "", "fileName", "", "success", "<init>", "(JLjava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(JLjava/lang/String;Z)Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$DismissFileFirmwareUI;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getProgressBar", "setProgressBar", "(J)V", "b", "Ljava/lang/String;", "getFileName", "setFileName", "(Ljava/lang/String;)V", "c", "Z", "getSuccess", "setSuccess", "(Z)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DismissFileFirmwareUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long progressBar;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public String fileName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public boolean success;

        public DismissFileFirmwareUI() {
            this(0L, null, false, 7, null);
        }

        public static /* synthetic */ DismissFileFirmwareUI copy$default(DismissFileFirmwareUI dismissFileFirmwareUI, long j, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = dismissFileFirmwareUI.progressBar;
            }
            if ((i & 2) != 0) {
                str = dismissFileFirmwareUI.fileName;
            }
            if ((i & 4) != 0) {
                z = dismissFileFirmwareUI.success;
            }
            return dismissFileFirmwareUI.copy(j, str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getProgressBar() {
            return this.progressBar;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @NotNull
        public final DismissFileFirmwareUI copy(long progressBar, @NotNull String fileName, boolean success) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return new DismissFileFirmwareUI(progressBar, fileName, success);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DismissFileFirmwareUI)) {
                return false;
            }
            DismissFileFirmwareUI dismissFileFirmwareUI = (DismissFileFirmwareUI) other;
            return this.progressBar == dismissFileFirmwareUI.progressBar && Intrinsics.areEqual(this.fileName, dismissFileFirmwareUI.fileName) && this.success == dismissFileFirmwareUI.success;
        }

        @NotNull
        public final String getFileName() {
            return this.fileName;
        }

        public final long getProgressBar() {
            return this.progressBar;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.progressBar) * 31) + this.fileName.hashCode()) * 31;
            boolean z = this.success;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public final void setFileName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.fileName = str;
        }

        public final void setProgressBar(long j) {
            this.progressBar = j;
        }

        public final void setSuccess(boolean z) {
            this.success = z;
        }

        @NotNull
        public String toString() {
            return "DismissFileFirmwareUI(progressBar=" + this.progressBar + ", fileName=" + this.fileName + ", success=" + this.success + ")";
        }

        public DismissFileFirmwareUI(long j, @NotNull String fileName, boolean z) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            this.progressBar = j;
            this.fileName = fileName;
            this.success = z;
        }

        public /* synthetic */ DismissFileFirmwareUI(long j, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J \u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J*\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel$QueueDismissFileListener;", "Lcom/liulishuo/okdownload/core/listener/DownloadListener1;", "(Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel;)V", "connected", "", "task", "Lcom/liulishuo/okdownload/DownloadTask;", "blockCount", "", "currentOffset", "", "totalLength", "progress", "retry", "cause", "Lcom/liulishuo/okdownload/core/cause/ResumeFailedCause;", "taskEnd", "Lcom/liulishuo/okdownload/core/cause/EndCause;", "realCause", "Ljava/lang/Exception;", "model", "Lcom/liulishuo/okdownload/core/listener/assist/Listener1Assist$Listener1Model;", "taskStart", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class QueueDismissFileListener extends DownloadListener1 {
        public QueueDismissFileListener() {
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void connected(@NotNull DownloadTask task, int blockCount, long currentOffset, long totalLength) {
            Intrinsics.checkNotNullParameter(task, "task");
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void progress(@NotNull DownloadTask task, long currentOffset, long totalLength) {
            int i;
            Intrinsics.checkNotNullParameter(task, "task");
            XLog.i("下载进度:" + currentOffset + "--" + totalLength);
            long j = (((long) 100) * currentOffset) / totalLength;
            XLog.i(Long.valueOf(j));
            if (currentOffset == totalLength || (i = (int) j) == 100) {
                WatchFileDismissViewModel.this._dismissFileState.postValue(new DismissFileFirmwareUI(100L, task.getTag().toString(), true));
                EventBus.getDefault().post(new OTAFileStatusEvent(1, 100, true, task.getTag().toString()));
            } else {
                WatchFileDismissViewModel.this._dismissFileState.postValue(new DismissFileFirmwareUI(j, task.getTag().toString(), false));
                EventBus.getDefault().post(new OTAFileStatusEvent(1, i, false, task.getTag().toString()));
            }
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void retry(@NotNull DownloadTask task, @NotNull ResumeFailedCause cause) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(cause, "cause");
            XLog.i("task retry");
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void taskEnd(@NotNull DownloadTask task, @NotNull EndCause cause, @Nullable Exception realCause, @NotNull Listener1Assist.Listener1Model model) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(cause, "cause");
            Intrinsics.checkNotNullParameter(model, "model");
            if (cause == EndCause.ERROR) {
                ArrayList arrayList = WatchFileDismissViewModel.this.list;
                ArrayList arrayList2 = null;
                if (arrayList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("list");
                    arrayList = null;
                }
                if (arrayList.size() > 0) {
                    WatchFileDismissViewModel watchFileDismissViewModel = WatchFileDismissViewModel.this;
                    ArrayList arrayList3 = watchFileDismissViewModel.list;
                    if (arrayList3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("list");
                    } else {
                        arrayList2 = arrayList3;
                    }
                    watchFileDismissViewModel.downloadWatchDismissFiles(arrayList2);
                }
            }
            XLog.i("task end" + realCause);
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void taskStart(@NotNull DownloadTask task, @NotNull Listener1Assist.Listener1Model model) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(model, "model");
            XLog.i("task start");
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.dfu.vm.WatchFileDismissViewModel$downloadFile$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.dfu.vm.WatchFileDismissViewModel$downloadFile$1", f = "WatchFileDismissViewModel.kt", i = {}, l = {83, 83}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<String> $fileNames;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ArrayList<String> arrayList, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fileNames = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return WatchFileDismissViewModel.this.new AnonymousClass1(this.$fileNames, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OTARepository oTARepository = WatchFileDismissViewModel.this.otaRepository;
                ArrayList<String> arrayList = this.$fileNames;
                this.label = 1;
                obj = oTARepository.getDeviceMissFileFromServer(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final WatchFileDismissViewModel watchFileDismissViewModel = WatchFileDismissViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.dfu.vm.WatchFileDismissViewModel.downloadFile.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<ArrayList<DeviceMissFileResp>>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<ArrayList<DeviceMissFileResp>> netState, @NotNull Continuation<? super Unit> continuation) {
                    XLog.i(new Gson().toJson(netState));
                    if (netState.isSuccess() != null) {
                        watchFileDismissViewModel.downloadWatchDismissFiles(netState.isSuccess());
                        watchFileDismissViewModel.list = netState.isSuccess();
                    }
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public WatchFileDismissViewModel(@NotNull OTARepository otaRepository) {
        Intrinsics.checkNotNullParameter(otaRepository, "otaRepository");
        this.otaRepository = otaRepository;
        this.dismissFile = new ArrayList();
        this._uiState = new MutableLiveData();
        this.callback = new Callback();
        this.downloadCallback = new QueueDismissFileListener();
        this._dismissFileState = new MutableLiveData();
    }

    private final DownloadTask createTask(String url, String fileName, String tag) {
        DownloadTask downloadTaskBuild = new DownloadTask.Builder(url, FileUtils.a.getBinDirFile()).setFilename(fileName).setMinIntervalMillisCallbackProcess(64).setPassIfAlreadyCompleted(false).setPriority(100).setReadBufferSize(8192).build();
        Intrinsics.checkNotNullExpressionValue(downloadTaskBuild, "build(...)");
        this.task = downloadTaskBuild;
        if (downloadTaskBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("task");
            downloadTaskBuild = null;
        }
        downloadTaskBuild.setTag(tag);
        DownloadTask downloadTask = this.task;
        if (downloadTask != null) {
            return downloadTask;
        }
        Intrinsics.throwUninitializedPropertyAccessException("task");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downloadWatchDismissFiles(ArrayList<DeviceMissFileResp> list) {
        File binDirFile = FileUtils.a.getBinDirFile();
        for (DeviceMissFileResp deviceMissFileResp : list) {
            FileUtils fileUtils = FileUtils.a;
            if (fileUtils.fileExists(binDirFile.getAbsolutePath() + "/" + deviceMissFileResp.getFileName())) {
                fileUtils.deleteFile(binDirFile.getAbsolutePath() + "/" + deviceMissFileResp.getFileName());
            }
            createTask(deviceMissFileResp.getDownloadUrl(), deviceMissFileResp.getFileName(), deviceMissFileResp.getFileName()).enqueue(this.downloadCallback);
        }
    }

    public final void cancelTask() {
        try {
            DownloadTask downloadTask = this.task;
            if (downloadTask != null) {
                if (downloadTask == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("task");
                    downloadTask = null;
                }
                downloadTask.cancel();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void downloadFile(@NotNull ArrayList<String> fileNames) {
        Intrinsics.checkNotNullParameter(fileNames, "fileNames");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(fileNames, null), 3, null);
    }

    @NotNull
    public final LiveData<DismissFileFirmwareUI> getDismissFileState() {
        return this._dismissFileState;
    }

    @NotNull
    public final LiveData<OTAFileStatus> getUiState() {
        return this._uiState;
    }

    public final void initFileHandler() {
        FileHandle.getInstance().removeCallback(this.callback);
        FileHandle.getInstance().registerCallback(this.callback);
        FileHandle.getInstance().initRegister();
    }

    public final void sendFile() {
        try {
            if (this.mSendFileIndex < this.dismissFile.size()) {
                final DeviceMissFileResp deviceMissFileResp = (DeviceMissFileResp) this.dismissFile.get(this.mSendFileIndex);
                if (FileHandle.getInstance().checkFile(new File(FileUtils.a.getBinDirFile(), deviceMissFileResp.getFileName()).getAbsolutePath())) {
                    ThreadUtils.postDelay(new ThreadUtils.TimeTask() { // from class: com.qcwireless.smart.ui.device.dfu.vm.WatchFileDismissViewModel.sendFile.1
                        @Override // com.oudmon.ble.base.util.ThreadUtils.TimeTask
                        public void task() {
                            FileHandle.getInstance().cmdFileInit(deviceMissFileResp.getFileName());
                        }
                    }, 1000L);
                } else {
                    OTAFileStatus oTAFileStatus = new OTAFileStatus();
                    oTAFileStatus.setFileExists(false);
                    this._uiState.postValue(oTAFileStatus);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void startDismissFileOTA(@NotNull List<DeviceMissFileResp> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        initFileHandler();
        this.dismissFile.clear();
        this.dismissFile.addAll(list);
        this.mSendFileIndex = 0;
        sendFile();
    }
}
