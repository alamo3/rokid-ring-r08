package com.qcwireless.smart.ui.device.vm;

import android.bluetooth.BluetoothDevice;
import android.content.IntentFilter;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.liulishuo.okdownload.DownloadTask;
import com.oudmon.ble.base.bluetooth.BleAction;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.DeviceManager;
import com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.scan.BleScannerHelper;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.base.event.UnbindDeviceEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DevicePictureBean;
import com.qcwireless.smart.ui.base.bean.response.device.FirmwareOtaResp;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import com.qcwireless.smart.ui.device.vm.DeviceViewModel;
import com.qcwireless.smart.ui.home.healthy.bean.DFUInformationBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003?@AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0013J\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0013J\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u0013J\u0015\u0010!\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'R#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0,0$8\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u00100R#\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-020$8\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b4\u00100R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020)0$8\u0006¢\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b7\u00100R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020%098F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020)098F¢\u0006\u0006\u001a\u0004\b=\u0010;¨\u0006B"}, d2 = {"Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;", "firmwareOtaResp", "", "saveDeviceDfuInformation", "(Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;)V", "", ImagesContract.URL, "fileName", "Lcom/liulishuo/okdownload/DownloadTask;", "createTask", "(Ljava/lang/String;Ljava/lang/String;)Lcom/liulishuo/okdownload/DownloadTask;", "createGlideTask", "getAllDevicesOrderByUpdateTimeAsc", "()V", "deviceAddress", "deleteDevice", "(Ljava/lang/String;)V", "localUrl", "remoteUrl", "updateDeviceImageUrls", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "hardwareVersion", "moreDeviceGetPicture", "(Ljava/lang/String;Ljava/lang/String;)V", "init", "unBindDevice", "checkOta", "devicePicture", "a", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel$DeviceFragmentUI;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel$DevicePictureUI;", "c", "_picUiState", "", "Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;", "d", "getAllDeviceLD", "()Landroidx/lifecycle/MutableLiveData;", "allDeviceLD", "", "e", "getDevicesNoPicLD", "devicesNoPicLD", "f", "getDeviceMorePicLD", "deviceMorePicLD", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getPicUiState", "picUiState", "DeviceFragmentUI", "DevicePictureUI", "MyReceiver", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _picUiState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData allDeviceLD;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData devicesNoPicLD;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData deviceMorePicLD;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel$DevicePictureUI;", "", "", ImagesContract.URL, "localUrl", "deviceAddress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel$DevicePictureUI;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrl", "b", "getLocalUrl", "c", "getDeviceAddress", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DevicePictureUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String localUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String deviceAddress;

        public DevicePictureUI(@NotNull String url, @NotNull String localUrl, @NotNull String deviceAddress) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(localUrl, "localUrl");
            Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
            this.url = url;
            this.localUrl = localUrl;
            this.deviceAddress = deviceAddress;
        }

        public static /* synthetic */ DevicePictureUI copy$default(DevicePictureUI devicePictureUI, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = devicePictureUI.url;
            }
            if ((i & 2) != 0) {
                str2 = devicePictureUI.localUrl;
            }
            if ((i & 4) != 0) {
                str3 = devicePictureUI.deviceAddress;
            }
            return devicePictureUI.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLocalUrl() {
            return this.localUrl;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDeviceAddress() {
            return this.deviceAddress;
        }

        @NotNull
        public final DevicePictureUI copy(@NotNull String url, @NotNull String localUrl, @NotNull String deviceAddress) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(localUrl, "localUrl");
            Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
            return new DevicePictureUI(url, localUrl, deviceAddress);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DevicePictureUI)) {
                return false;
            }
            DevicePictureUI devicePictureUI = (DevicePictureUI) other;
            return Intrinsics.areEqual(this.url, devicePictureUI.url) && Intrinsics.areEqual(this.localUrl, devicePictureUI.localUrl) && Intrinsics.areEqual(this.deviceAddress, devicePictureUI.deviceAddress);
        }

        @NotNull
        public final String getDeviceAddress() {
            return this.deviceAddress;
        }

        @NotNull
        public final String getLocalUrl() {
            return this.localUrl;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (((this.url.hashCode() * 31) + this.localUrl.hashCode()) * 31) + this.deviceAddress.hashCode();
        }

        @NotNull
        public String toString() {
            return "DevicePictureUI(url=" + this.url + ", localUrl=" + this.localUrl + ", deviceAddress=" + this.deviceAddress + ")";
        }

        public /* synthetic */ DevicePictureUI(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? UserConfig.INSTANCE.getInstance().getDeviceAddress() : str3);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel$MyReceiver;", "Lcom/oudmon/ble/base/bluetooth/QCBluetoothCallbackCloneReceiver;", "(Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel;)V", "connectStatue", "", "device", "Landroid/bluetooth/BluetoothDevice;", "connected", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyReceiver extends QCBluetoothCallbackCloneReceiver {
        public MyReceiver() {
        }

        @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
        public void connectStatue(@Nullable BluetoothDevice device, boolean connected) {
            if (device == null || device.getName() == null) {
                return;
            }
            MutableLiveData mutableLiveData = DeviceViewModel.this._uiState;
            String name = device.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String address = device.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            mutableLiveData.postValue(new DeviceFragmentUI(1, connected, name, address));
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceViewModel$checkOta$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceViewModel$checkOta$1", f = "DeviceViewModel.kt", i = {}, l = {219, 222}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            final DeviceViewModel deviceViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = DeviceViewModel.this.deviceSettingRepository;
                deviceViewModel = DeviceViewModel.this;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String hwVersion = companion.getInstance().getHwVersion();
                String fmVersion = companion.getInstance().getFmVersion();
                this.L$0 = deviceViewModel;
                this.label = 1;
                obj = deviceSettingRepository.checkOtaFromServer(hwVersion, fmVersion, this);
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
                deviceViewModel = (DeviceViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.vm.DeviceViewModel$checkOta$1$1$1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<FirmwareOtaResp>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<FirmwareOtaResp> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 60001) {
                        deviceViewModel._uiState.postValue(new DeviceViewModel.DeviceFragmentUI(2, 1, false, netState.getRetCode()));
                    } else {
                        FirmwareOtaResp firmwareOtaRespIsSuccess = netState.isSuccess();
                        if (firmwareOtaRespIsSuccess != null) {
                            deviceViewModel.saveDeviceDfuInformation(firmwareOtaRespIsSuccess);
                        }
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceViewModel$deleteDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceViewModel$deleteDevice$1", f = "DeviceViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07451(String str, Continuation<? super C07451> continuation) {
            super(2, continuation);
            this.$deviceAddress = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07451 c07451 = DeviceViewModel.this.new C07451(this.$deviceAddress, continuation);
            c07451.L$0 = obj;
            return c07451;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new DeviceViewModel$deleteDevice$1$oldDevice$1(DeviceViewModel.this, this.$deviceAddress, null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            QcDeviceEntity qcDeviceEntity = (QcDeviceEntity) obj;
            if (qcDeviceEntity != null) {
                DeviceViewModel.this.deviceSettingRepository.deleteDeviceFromUser(qcDeviceEntity);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07451) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1", f = "DeviceViewModel.kt", i = {}, l = {274, 275}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07461(String str, Continuation<? super C07461> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceViewModel.this.new C07461(this.$hardwareVersion, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = DeviceViewModel.this.deviceSettingRepository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = deviceSettingRepository.getDevicePictureFromLocal(deviceAddressNoClear, this);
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
            C01601 c01601 = new C01601(DeviceViewModel.this, this.$hardwareVersion);
            this.label = 2;
            if (((Flow) obj).collect(c01601, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07461) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;", "emit", "(Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C01601<T> implements FlowCollector {
            public final /* synthetic */ DeviceViewModel a;
            public final /* synthetic */ String b;

            public C01601(DeviceViewModel deviceViewModel, String str) {
                this.a = deviceViewModel;
                this.b = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(@org.jetbrains.annotations.Nullable com.qcwireless.smart.ui.base.bean.device.DevicePictureBean r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Throwable {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1$emit$1 r0 = (com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1$emit$1 r0 = new com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1$emit$1
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L76
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    java.lang.Object r8 = r0.L$0
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1 r8 = (com.qcwireless.smart.ui.device.vm.DeviceViewModel.C07461.C01601) r8
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L5f
                L3c:
                    kotlin.ResultKt.throwOnFailure(r9)
                    if (r8 == 0) goto L93
                    java.lang.String r9 = r8.getLocalUrl()
                    int r9 = r9.length()
                    if (r9 != 0) goto L79
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel r8 = r7.a
                    com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository r8 = com.qcwireless.smart.ui.device.vm.DeviceViewModel.access$getDeviceSettingRepository$p(r8)
                    java.lang.String r9 = r7.b
                    r0.L$0 = r7
                    r0.label = r4
                    java.lang.Object r9 = r8.getDevicePictureFromServer(r9, r0)
                    if (r9 != r1) goto L5e
                    return r1
                L5e:
                    r8 = r7
                L5f:
                    kotlinx.coroutines.flow.Flow r9 = (kotlinx.coroutines.flow.Flow) r9
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1$1 r2 = new com.qcwireless.smart.ui.device.vm.DeviceViewModel$devicePicture$1$1$1
                    java.lang.String r4 = r8.b
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel r8 = r8.a
                    r2.<init>()
                    r8 = 0
                    r0.L$0 = r8
                    r0.label = r3
                    java.lang.Object r8 = r9.collect(r2, r0)
                    if (r8 != r1) goto L76
                    return r1
                L76:
                    kotlin.Unit r8 = kotlin.Unit.a
                    return r8
                L79:
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel r9 = r7.a
                    androidx.lifecycle.MutableLiveData r9 = com.qcwireless.smart.ui.device.vm.DeviceViewModel.access$get_picUiState$p(r9)
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$DevicePictureUI r6 = new com.qcwireless.smart.ui.device.vm.DeviceViewModel$DevicePictureUI
                    java.lang.String r1 = r8.getPictureUrl()
                    java.lang.String r2 = r8.getLocalUrl()
                    r4 = 4
                    r5 = 0
                    r3 = 0
                    r0 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    r9.postValue(r6)
                L93:
                    kotlin.Unit r8 = kotlin.Unit.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.vm.DeviceViewModel.C07461.C01601.emit(com.qcwireless.smart.ui.base.bean.device.DevicePictureBean, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((DevicePictureBean) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceViewModel$getAllDevicesOrderByUpdateTimeAsc$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceViewModel$getAllDevicesOrderByUpdateTimeAsc$1", f = "DeviceViewModel.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDeviceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceViewModel.kt\ncom/qcwireless/smart/ui/device/vm/DeviceViewModel$getAllDevicesOrderByUpdateTimeAsc$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,371:1\n1863#2,2:372\n*S KotlinDebug\n*F\n+ 1 DeviceViewModel.kt\ncom/qcwireless/smart/ui/device/vm/DeviceViewModel$getAllDevicesOrderByUpdateTimeAsc$1\n*L\n71#1:372,2\n*E\n"})
    public static final class C07471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C07471(Continuation<? super C07471> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07471 c07471 = DeviceViewModel.this.new C07471(continuation);
            c07471.L$0 = obj;
            return c07471;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new DeviceViewModel$getAllDevicesOrderByUpdateTimeAsc$1$list$1(DeviceViewModel.this, null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List<QcDeviceEntity> list = (List) obj;
            DeviceViewModel.this.getAllDeviceLD().postValue(list);
            ArrayList arrayList = new ArrayList();
            for (QcDeviceEntity qcDeviceEntity : list) {
                if (qcDeviceEntity.getImgLocalUrl().length() == 0 && qcDeviceEntity.getImgUrl().length() == 0) {
                    arrayList.add(qcDeviceEntity);
                }
            }
            if (!arrayList.isEmpty()) {
                DeviceViewModel.this.getDevicesNoPicLD().postValue(arrayList);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07471) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1", f = "DeviceViewModel.kt", i = {}, l = {104, 105}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddress;
        final /* synthetic */ String $hardwareVersion;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07481(String str, String str2, Continuation<? super C07481> continuation) {
            super(2, continuation);
            this.$deviceAddress = str;
            this.$hardwareVersion = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceViewModel.this.new C07481(this.$deviceAddress, this.$hardwareVersion, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = DeviceViewModel.this.deviceSettingRepository;
                String str = this.$deviceAddress;
                this.label = 1;
                obj = deviceSettingRepository.getDevicePictureFromLocal(str, this);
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
            C01631 c01631 = new C01631(DeviceViewModel.this, this.$hardwareVersion, this.$deviceAddress);
            this.label = 2;
            if (((Flow) obj).collect(c01631, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07481) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;", "emit", "(Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C01631<T> implements FlowCollector {
            public final /* synthetic */ DeviceViewModel a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            public C01631(DeviceViewModel deviceViewModel, String str, String str2) {
                this.a = deviceViewModel;
                this.b = str;
                this.c = str2;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(@org.jetbrains.annotations.Nullable com.qcwireless.smart.ui.base.bean.device.DevicePictureBean r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r8
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1$emit$1 r0 = (com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1$emit$1 r0 = new com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1$emit$1
                    r0.<init>(r6, r8)
                L18:
                    java.lang.Object r8 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L78
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.L$0
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1 r7 = (com.qcwireless.smart.ui.device.vm.DeviceViewModel.C07481.C01631) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L5f
                L3c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    if (r7 == 0) goto L93
                    java.lang.String r8 = r7.getLocalUrl()
                    int r8 = r8.length()
                    if (r8 != 0) goto L7b
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel r7 = r6.a
                    com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository r7 = com.qcwireless.smart.ui.device.vm.DeviceViewModel.access$getDeviceSettingRepository$p(r7)
                    java.lang.String r8 = r6.b
                    r0.L$0 = r6
                    r0.label = r4
                    java.lang.Object r8 = r7.getDevicePictureFromServer(r8, r0)
                    if (r8 != r1) goto L5e
                    return r1
                L5e:
                    r7 = r6
                L5f:
                    kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1$1 r2 = new com.qcwireless.smart.ui.device.vm.DeviceViewModel$moreDeviceGetPicture$1$1$1
                    java.lang.String r4 = r7.b
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel r5 = r7.a
                    java.lang.String r7 = r7.c
                    r2.<init>()
                    r7 = 0
                    r0.L$0 = r7
                    r0.label = r3
                    java.lang.Object r7 = r8.collect(r2, r0)
                    if (r7 != r1) goto L78
                    return r1
                L78:
                    kotlin.Unit r7 = kotlin.Unit.a
                    return r7
                L7b:
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel r8 = r6.a
                    androidx.lifecycle.MutableLiveData r8 = r8.getDeviceMorePicLD()
                    com.qcwireless.smart.ui.device.vm.DeviceViewModel$DevicePictureUI r0 = new com.qcwireless.smart.ui.device.vm.DeviceViewModel$DevicePictureUI
                    java.lang.String r1 = r7.getPictureUrl()
                    java.lang.String r7 = r7.getLocalUrl()
                    java.lang.String r2 = r6.c
                    r0.<init>(r1, r7, r2)
                    r8.postValue(r0)
                L93:
                    kotlin.Unit r7 = kotlin.Unit.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.vm.DeviceViewModel.C07481.C01631.emit(com.qcwireless.smart.ui.base.bean.device.DevicePictureBean, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((DevicePictureBean) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceViewModel$updateDeviceImageUrls$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceViewModel$updateDeviceImageUrls$1", f = "DeviceViewModel.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddress;
        final /* synthetic */ String $localUrl;
        final /* synthetic */ String $remoteUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07501(String str, String str2, String str3, Continuation<? super C07501> continuation) {
            super(2, continuation);
            this.$deviceAddress = str;
            this.$localUrl = str2;
            this.$remoteUrl = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceViewModel.this.new C07501(this.$deviceAddress, this.$localUrl, this.$remoteUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = DeviceViewModel.this.deviceSettingRepository;
                String str = this.$deviceAddress;
                String str2 = this.$localUrl;
                String str3 = this.$remoteUrl;
                this.label = 1;
                if (deviceSettingRepository.updateDeviceImageUrls(str, str2, str3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07501) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public DeviceViewModel(@NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.deviceSettingRepository = deviceSettingRepository;
        this._uiState = new MutableLiveData();
        this._picUiState = new MutableLiveData();
        this.allDeviceLD = new MutableLiveData();
        this.devicesNoPicLD = new MutableLiveData();
        this.deviceMorePicLD = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DownloadTask createGlideTask(String url, String fileName) {
        DownloadTask downloadTaskBuild = new DownloadTask.Builder(url, FileUtils.a.getGuideDirFile()).setFilename(fileName).setMinIntervalMillisCallbackProcess(64).setPassIfAlreadyCompleted(false).build();
        Intrinsics.checkNotNullExpressionValue(downloadTaskBuild, "build(...)");
        return downloadTaskBuild;
    }

    private final DownloadTask createTask(String url, String fileName) {
        DownloadTask downloadTaskBuild = new DownloadTask.Builder(url, FileUtils.a.getBinDirFile()).setFilename(fileName).setMinIntervalMillisCallbackProcess(64).setPassIfAlreadyCompleted(false).build();
        Intrinsics.checkNotNullExpressionValue(downloadTaskBuild, "build(...)");
        return downloadTaskBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveDeviceDfuInformation(FirmwareOtaResp firmwareOtaResp) {
        DFUInformationBean dFUInformationBean = new DFUInformationBean();
        dFUInformationBean.setHardwareVersion(firmwareOtaResp.getHardwareVersion());
        dFUInformationBean.setLastVersion(firmwareOtaResp.getVersion());
        if (firmwareOtaResp.getIsEnforceUpdate().length() == 0) {
            dFUInformationBean.setEnforceUpdate(1);
        } else {
            dFUInformationBean.setEnforceUpdate(Integer.parseInt(firmwareOtaResp.getIsEnforceUpdate()));
        }
        dFUInformationBean.setOpenOrNot(firmwareOtaResp.getOpenOrNot());
        dFUInformationBean.setDownloadUrl(firmwareOtaResp.getDownloadUrl());
        if (dFUInformationBean.getLastVersion().length() <= 0) {
            this._uiState.postValue(new DeviceFragmentUI(2, 1, false, -1));
            return;
        }
        int openOrNot = dFUInformationBean.getOpenOrNot();
        int isEnforceUpdate = dFUInformationBean.getIsEnforceUpdate();
        boolean development = UserConfig.INSTANCE.getInstance().getDevelopment();
        XLog.i(Boolean.valueOf(development));
        if (development) {
            if (openOrNot == 3) {
                this._uiState.postValue(new DeviceFragmentUI(2, isEnforceUpdate, true, 0));
                return;
            } else {
                this._uiState.postValue(new DeviceFragmentUI(2, isEnforceUpdate, false, 0));
                return;
            }
        }
        if (openOrNot == 2) {
            this._uiState.postValue(new DeviceFragmentUI(2, isEnforceUpdate, true, 0));
        } else {
            this._uiState.postValue(new DeviceFragmentUI(2, isEnforceUpdate, false, 0));
        }
    }

    public final void checkOta() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void deleteDevice(@NotNull String deviceAddress) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C07451(deviceAddress, null), 2, null);
    }

    public final void devicePicture(@NotNull String hardwareVersion) {
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C07461(hardwareVersion, null), 3, null);
    }

    @NotNull
    public final MutableLiveData<List<QcDeviceEntity>> getAllDeviceLD() {
        return this.allDeviceLD;
    }

    public final void getAllDevicesOrderByUpdateTimeAsc() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C07471(null), 2, null);
    }

    @NotNull
    public final MutableLiveData<DevicePictureUI> getDeviceMorePicLD() {
        return this.deviceMorePicLD;
    }

    @NotNull
    public final MutableLiveData<List<QcDeviceEntity>> getDevicesNoPicLD() {
        return this.devicesNoPicLD;
    }

    @NotNull
    public final LiveData<DevicePictureUI> getPicUiState() {
        return this._picUiState;
    }

    @NotNull
    public final LiveData<DeviceFragmentUI> getUiState() {
        return this._uiState;
    }

    public final void init() {
        IntentFilter intentFilter = BleAction.getIntentFilter();
        LocalBroadcastManager.getInstance(QCApplication.INSTANCE.getCONTEXT()).registerReceiver(new MyReceiver(), intentFilter);
    }

    public final void moreDeviceGetPicture(@NotNull String deviceAddress, @NotNull String hardwareVersion) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C07481(deviceAddress, hardwareVersion, null), 3, null);
    }

    public final void unBindDevice() {
        BleOperateManager.getInstance().disconnectRtkSPP();
        DeviceManager.getInstance().reSet();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setGpsLocationTime(0L);
        companion.getInstance().setLastDeviceAddress(companion.getInstance().getDeviceAddress());
        companion.getInstance().setServerMarketSize(0);
        companion.getInstance().setDeviceName("");
        companion.getInstance().setDeviceAddress("");
        companion.getInstance().setHwVersion("");
        companion.getInstance().setFmVersion("");
        companion.getInstance().setRtkMcuSupport(false);
        companion.getInstance().setMusicSupport(false);
        companion.getInstance().setSupportSkinTemperature(false);
        companion.getInstance().setBatteryWarmingOpen(true);
        companion.getInstance().setNotificationGoTo(false);
        companion.getInstance().setLastCollectionTime(0L);
        PreUtil.putString("com.qc.Action_Device_Address", "");
        companion.getInstance().setMaxWatchFace(6);
        companion.getInstance().setDeviceSupportMuslim(false);
        NotificationUtils.c = false;
        FileHandle.getInstance().endAndRelease();
        companion.getInstance().setDeviceSupportList(MoshiUtilsKt.toJson(new DeviceFunctionSupport(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 2097151, null)));
        BleOperateManager.getInstance().unBindDevice();
        QJavaApplication.getInstance().removeAllKeys();
        ThreadExtKt.ktxRunOnUiDelay(this, 2000L, new Function1<DeviceViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.vm.DeviceViewModel.unBindDevice.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceViewModel deviceViewModel) {
                invoke2(deviceViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceViewModel ktxRunOnUiDelay) {
                Intrinsics.checkNotNullParameter(ktxRunOnUiDelay, "$this$ktxRunOnUiDelay");
                BleScannerHelper.getInstance().removeSystemBle();
                BleScannerHelper.getInstance().removeMacSystemBond(UserConfig.INSTANCE.getInstance().getClassicBluetoothMac());
            }
        });
        companion.getInstance().save();
        EventBus.getDefault().post(new UnbindDeviceEvent());
        new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
    }

    public final void updateDeviceImageUrls(@NotNull String deviceAddress, @NotNull String localUrl, @NotNull String remoteUrl) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(localUrl, "localUrl");
        Intrinsics.checkNotNullParameter(remoteUrl, "remoteUrl");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C07501(deviceAddress, localUrl, remoteUrl, null), 2, null);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\"\u0018\u00002\u00020\u0001B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0010\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0016\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0010\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u0014¨\u0006-"}, d2 = {"Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel$DeviceFragmentUI;", "", "", "refreshType", "dfuType", "", "showDfuButton", "retCode", "<init>", "(IIZI)V", "connect", "", "deviceName", "deviceAddress", "(IZLjava/lang/String;Ljava/lang/String;)V", "a", "I", "getRefreshType", "()I", "setRefreshType", "(I)V", "b", "Z", "getConnect", "()Z", "setConnect", "(Z)V", "c", "Ljava/lang/String;", "getDeviceName", "()Ljava/lang/String;", "setDeviceName", "(Ljava/lang/String;)V", "d", "getDeviceAddress", "setDeviceAddress", "e", "getDfuType", "setDfuType", "f", "getShowDfuButton", "setShowDfuButton", "g", "getRetCode", "setRetCode", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DeviceFragmentUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int refreshType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean connect;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String deviceName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String deviceAddress;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public int dfuType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean showDfuButton;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int retCode;

        public DeviceFragmentUI(int i, int i2, boolean z, int i3) {
            this.deviceName = "--";
            this.deviceAddress = "--";
            this.refreshType = i;
            this.dfuType = i2;
            this.showDfuButton = z;
            this.retCode = i3;
        }

        public final boolean getConnect() {
            return this.connect;
        }

        @NotNull
        public final String getDeviceAddress() {
            return this.deviceAddress;
        }

        @NotNull
        public final String getDeviceName() {
            return this.deviceName;
        }

        public final int getDfuType() {
            return this.dfuType;
        }

        public final int getRefreshType() {
            return this.refreshType;
        }

        public final int getRetCode() {
            return this.retCode;
        }

        public final boolean getShowDfuButton() {
            return this.showDfuButton;
        }

        public final void setConnect(boolean z) {
            this.connect = z;
        }

        public final void setDeviceAddress(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.deviceAddress = str;
        }

        public final void setDeviceName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.deviceName = str;
        }

        public final void setDfuType(int i) {
            this.dfuType = i;
        }

        public final void setRefreshType(int i) {
            this.refreshType = i;
        }

        public final void setRetCode(int i) {
            this.retCode = i;
        }

        public final void setShowDfuButton(boolean z) {
            this.showDfuButton = z;
        }

        public DeviceFragmentUI(int i, boolean z, @NotNull String deviceName, @NotNull String deviceAddress) {
            Intrinsics.checkNotNullParameter(deviceName, "deviceName");
            Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
            this.retCode = -1;
            this.refreshType = i;
            this.connect = z;
            this.deviceName = deviceName;
            this.deviceAddress = deviceAddress;
        }
    }
}
