package com.qcwireless.smart.ui.device.dfu.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener1;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist;
import com.qcwireless.smart.base.event.OTAFileStatusEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.response.device.FirmwareOtaResp;
import com.qcwireless.smart.ui.base.repository.device.OTARepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.home.healthy.bean.DFUInformationBean;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002,-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u00060 R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110&8F¢\u0006\u0006\u001a\u0004\b*\u0010(¨\u0006."}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/OTARepository;", "otaRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/OTARepository;)V", "", ImagesContract.URL, "fileName", "tag", "Lcom/liulishuo/okdownload/DownloadTask;", "createTask", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/liulishuo/okdownload/DownloadTask;", "", "checkOta", "()V", "checkOtaChina", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;", "firmwareOtaResp", "saveDeviceDfuInformation", "(Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;)V", "cancelTask", "a", "Lcom/qcwireless/smart/ui/base/repository/device/OTARepository;", "b", "Lcom/liulishuo/okdownload/DownloadTask;", "task", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel$FirmwareUI;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel$QueueBinListener;", "d", "Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel$QueueBinListener;", "callback", "e", "_updateUiInfo", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUpdateUiInfo", "updateUiInfo", "FirmwareUI", "QueueBinListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceFirmwareUpdateViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final OTARepository otaRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DownloadTask task;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final QueueBinListener callback;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _updateUiInfo;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel$FirmwareUI;", "", "", "progressBar", "", "fileName", "", "success", "<init>", "(JLjava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(JLjava/lang/String;Z)Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel$FirmwareUI;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getProgressBar", "setProgressBar", "(J)V", "b", "Ljava/lang/String;", "getFileName", "setFileName", "(Ljava/lang/String;)V", "c", "Z", "getSuccess", "setSuccess", "(Z)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class FirmwareUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long progressBar;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public String fileName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public boolean success;

        public FirmwareUI() {
            this(0L, null, false, 7, null);
        }

        public static /* synthetic */ FirmwareUI copy$default(FirmwareUI firmwareUI, long j, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = firmwareUI.progressBar;
            }
            if ((i & 2) != 0) {
                str = firmwareUI.fileName;
            }
            if ((i & 4) != 0) {
                z = firmwareUI.success;
            }
            return firmwareUI.copy(j, str, z);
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
        public final FirmwareUI copy(long progressBar, @NotNull String fileName, boolean success) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return new FirmwareUI(progressBar, fileName, success);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirmwareUI)) {
                return false;
            }
            FirmwareUI firmwareUI = (FirmwareUI) other;
            return this.progressBar == firmwareUI.progressBar && Intrinsics.areEqual(this.fileName, firmwareUI.fileName) && this.success == firmwareUI.success;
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
            return "FirmwareUI(progressBar=" + this.progressBar + ", fileName=" + this.fileName + ", success=" + this.success + ")";
        }

        public FirmwareUI(long j, @NotNull String fileName, boolean z) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            this.progressBar = j;
            this.fileName = fileName;
            this.success = z;
        }

        public /* synthetic */ FirmwareUI(long j, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J \u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J*\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel$QueueBinListener;", "Lcom/liulishuo/okdownload/core/listener/DownloadListener1;", "(Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel;)V", "connected", "", "task", "Lcom/liulishuo/okdownload/DownloadTask;", "blockCount", "", "currentOffset", "", "totalLength", "progress", "retry", "cause", "Lcom/liulishuo/okdownload/core/cause/ResumeFailedCause;", "taskEnd", "Lcom/liulishuo/okdownload/core/cause/EndCause;", "realCause", "Ljava/lang/Exception;", "model", "Lcom/liulishuo/okdownload/core/listener/assist/Listener1Assist$Listener1Model;", "taskStart", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class QueueBinListener extends DownloadListener1 {
        public QueueBinListener() {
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
                DeviceFirmwareUpdateViewModel.this._uiState.postValue(new FirmwareUI(100L, task.getTag().toString(), true));
                EventBus.getDefault().post(new OTAFileStatusEvent(3, 100, true, task.getTag().toString()));
            } else {
                DeviceFirmwareUpdateViewModel.this._uiState.postValue(new FirmwareUI(j, task.getTag().toString(), false));
                EventBus.getDefault().post(new OTAFileStatusEvent(3, i, false, task.getTag().toString()));
            }
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void retry(@NotNull DownloadTask task, @NotNull ResumeFailedCause cause) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void taskEnd(@NotNull DownloadTask task, @NotNull EndCause cause, @Nullable Exception realCause, @NotNull Listener1Assist.Listener1Model model) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(cause, "cause");
            Intrinsics.checkNotNullParameter(model, "model");
        }

        @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
        public void taskStart(@NotNull DownloadTask task, @NotNull Listener1Assist.Listener1Model model) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(model, "model");
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel$checkOta$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel$checkOta$1", f = "DeviceFirmwareUpdateViewModel.kt", i = {}, l = {44, VendorConstants.Operation.SET_APT_NR_ON_OFF}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceFirmwareUpdateViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final DeviceFirmwareUpdateViewModel deviceFirmwareUpdateViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OTARepository oTARepository = DeviceFirmwareUpdateViewModel.this.otaRepository;
                deviceFirmwareUpdateViewModel = DeviceFirmwareUpdateViewModel.this;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String hwVersion = companion.getInstance().getHwVersion();
                String fmVersion = companion.getInstance().getFmVersion();
                this.L$0 = deviceFirmwareUpdateViewModel;
                this.label = 1;
                obj = oTARepository.checkOtaFromServer(hwVersion, fmVersion, this);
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
                deviceFirmwareUpdateViewModel = (DeviceFirmwareUpdateViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel$checkOta$1$1$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<FirmwareOtaResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<FirmwareOtaResp> netState, @NotNull Continuation<? super Unit> continuation) {
                    try {
                        FirmwareOtaResp firmwareOtaRespIsSuccess = netState.isSuccess();
                        if (firmwareOtaRespIsSuccess != null) {
                            deviceFirmwareUpdateViewModel.saveDeviceDfuInformation(firmwareOtaRespIsSuccess);
                        }
                        MutableLiveData mutableLiveData = deviceFirmwareUpdateViewModel._updateUiInfo;
                        FirmwareOtaResp firmwareOtaRespIsSuccess2 = netState.isSuccess();
                        Intrinsics.checkNotNull(firmwareOtaRespIsSuccess2);
                        mutableLiveData.postValue(firmwareOtaRespIsSuccess2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return Unit.a;
                }
            };
            this.L$0 = null;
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel$checkOtaChina$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel$checkOtaChina$1", f = "DeviceFirmwareUpdateViewModel.kt", i = {}, l = {62, 65}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C06941(Continuation<? super C06941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceFirmwareUpdateViewModel.this.new C06941(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final DeviceFirmwareUpdateViewModel deviceFirmwareUpdateViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OTARepository oTARepository = DeviceFirmwareUpdateViewModel.this.otaRepository;
                deviceFirmwareUpdateViewModel = DeviceFirmwareUpdateViewModel.this;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String hwVersion = companion.getInstance().getHwVersion();
                String fmVersion = companion.getInstance().getFmVersion();
                this.L$0 = deviceFirmwareUpdateViewModel;
                this.label = 1;
                obj = oTARepository.checkOtaFromServerChina(hwVersion, fmVersion, this);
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
                deviceFirmwareUpdateViewModel = (DeviceFirmwareUpdateViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel$checkOtaChina$1$1$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<FirmwareOtaResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<FirmwareOtaResp> netState, @NotNull Continuation<? super Unit> continuation) {
                    MutableLiveData mutableLiveData = deviceFirmwareUpdateViewModel._updateUiInfo;
                    FirmwareOtaResp firmwareOtaRespIsSuccess = netState.isSuccess();
                    Intrinsics.checkNotNull(firmwareOtaRespIsSuccess);
                    mutableLiveData.postValue(firmwareOtaRespIsSuccess);
                    return Unit.a;
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06941) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public DeviceFirmwareUpdateViewModel(@NotNull OTARepository otaRepository) {
        Intrinsics.checkNotNullParameter(otaRepository, "otaRepository");
        this.otaRepository = otaRepository;
        this._uiState = new MutableLiveData();
        this.callback = new QueueBinListener();
        this._updateUiInfo = new MutableLiveData();
    }

    private final DownloadTask createTask(String url, String fileName, String tag) {
        DownloadTask downloadTaskBuild = new DownloadTask.Builder(url, FileUtils.a.getBinDirFile()).setFilename(fileName).setMinIntervalMillisCallbackProcess(64).setPassIfAlreadyCompleted(false).setPriority(11).setReadBufferSize(8192).build();
        downloadTaskBuild.setTag(tag);
        Intrinsics.checkNotNull(downloadTaskBuild);
        return downloadTaskBuild;
    }

    public final void cancelTask() {
        try {
            DownloadTask downloadTask = this.task;
            if (downloadTask == null) {
                Intrinsics.throwUninitializedPropertyAccessException("task");
                downloadTask = null;
            }
            downloadTask.cancel();
        } catch (Exception unused) {
        }
    }

    public final void checkOta() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void checkOtaChina() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C06941(null), 3, null);
    }

    @NotNull
    public final LiveData<FirmwareUI> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final LiveData<FirmwareOtaResp> getUpdateUiInfo() {
        return this._updateUiInfo;
    }

    public final void saveDeviceDfuInformation(@NotNull FirmwareOtaResp firmwareOtaResp) {
        Intrinsics.checkNotNullParameter(firmwareOtaResp, "firmwareOtaResp");
        DFUInformationBean dFUInformationBean = new DFUInformationBean();
        dFUInformationBean.setHardwareVersion(firmwareOtaResp.getHardwareVersion());
        dFUInformationBean.setLastVersion(firmwareOtaResp.getVersion());
        if (firmwareOtaResp.getIsEnforceUpdate().length() == 0) {
            dFUInformationBean.setEnforceUpdate(1);
        }
        dFUInformationBean.setOpenOrNot(firmwareOtaResp.getOpenOrNot());
        dFUInformationBean.setDownloadUrl(firmwareOtaResp.getDownloadUrl());
        if (dFUInformationBean.getLastVersion().length() > 0) {
            int openOrNot = dFUInformationBean.getOpenOrNot();
            boolean development = UserConfig.INSTANCE.getInstance().getDevelopment();
            String str = dFUInformationBean.getLastVersion() + ".bin";
            DownloadTask downloadTask = null;
            if (development) {
                if (openOrNot == 3) {
                    DownloadTask downloadTaskCreateTask = createTask(dFUInformationBean.getDownloadUrl(), str, str);
                    this.task = downloadTaskCreateTask;
                    if (downloadTaskCreateTask == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("task");
                    } else {
                        downloadTask = downloadTaskCreateTask;
                    }
                    downloadTask.enqueue(this.callback);
                    return;
                }
                return;
            }
            if (openOrNot == 2) {
                DownloadTask downloadTaskCreateTask2 = createTask(dFUInformationBean.getDownloadUrl(), str, str);
                this.task = downloadTaskCreateTask2;
                if (downloadTaskCreateTask2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("task");
                } else {
                    downloadTask = downloadTaskCreateTask2;
                }
                downloadTask.enqueue(this.callback);
            }
        }
    }
}
