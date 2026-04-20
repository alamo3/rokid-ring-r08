package com.qcwireless.smart.ui.device.connect;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.ParcelUuid;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import com.bumptech.glide.request.target.Target;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.scan.BleScannerHelper;
import com.oudmon.ble.base.scan.ScanWrapperCallback;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.ui.base.repository.device.DeviceBindRepository;
import com.qcwireless.smart.ui.device.connect.bean.SmartWatch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0011J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0007¢\u0006\u0004\b#\u0010$R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010$R\u001b\u0010.\u001a\u00060)R\u00020\u00008\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R(\u00106\u001a\b\u0012\u0004\u0012\u00020\"0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001a0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, d2 = {"Lcom/qcwireless/smart/ui/device/connect/DeviceBindViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceBindRepository;", "deviceBindRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/DeviceBindRepository;)V", "", "band", "getScanConfigFromServer", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filter1", "filter2", "mergeScanFilters", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "scanFilter", "", "processMergedScanFilter", "(Ljava/lang/String;)V", "name", "", "filterResult", "(Ljava/lang/String;)I", "", "value", "digits", "(JI)Ljava/lang/String;", "", "isScanBand", "appName", "isCombineScanDevice", "getBandScanConfig", "(ZLjava/lang/String;Z)V", "getCombinedDeviceScanConfig", "", "Lcom/qcwireless/smart/ui/device/connect/bean/SmartWatch;", "addSystemBondedDevice", "()Ljava/util/List;", "a", "Ljava/util/List;", "getDeviceList", "deviceList", "Lcom/qcwireless/smart/ui/device/connect/DeviceBindViewModel$BleCallback;", "b", "Lcom/qcwireless/smart/ui/device/connect/DeviceBindViewModel$BleCallback;", "getBleScanCallback", "()Lcom/qcwireless/smart/ui/device/connect/DeviceBindViewModel$BleCallback;", "bleScanCallback", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "getDeviceLiveData", "()Landroidx/lifecycle/MutableLiveData;", "setDeviceLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "deviceLiveData", "d", "getStartBandScanLD", "setStartBandScanLD", "startBandScanLD", "", "e", "[Ljava/lang/String;", "getSFILTER_PREFIX", "()[Ljava/lang/String;", "sFILTER_PREFIX", "BleCallback", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceBindViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List deviceList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final BleCallback bleScanCallback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MutableLiveData deviceLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public MutableLiveData startBandScanLD;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String[] sFILTER_PREFIX;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016J.\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0017J\u001c\u0010\u0010\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0004H\u0016¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/device/connect/DeviceBindViewModel$BleCallback;", "Lcom/oudmon/ble/base/scan/ScanWrapperCallback;", "(Lcom/qcwireless/smart/ui/device/connect/DeviceBindViewModel;)V", "onBatchScanResults", "", "results", "", "Landroid/bluetooth/le/ScanResult;", "onLeScan", "device", "Landroid/bluetooth/BluetoothDevice;", "rssi", "", "scanRecord", "", "scanResult", "onParsedData", "Lcom/oudmon/ble/base/scan/ScanRecord;", "onScanFailed", "errorCode", "onStart", "onStop", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class BleCallback implements ScanWrapperCallback {
        public BleCallback() {
        }

        @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
        public void onBatchScanResults(@Nullable List<ScanResult> results) {
        }

        @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
        @RequiresPermission("android.permission.BLUETOOTH_CONNECT")
        public void onLeScan(@Nullable BluetoothDevice device, int rssi, @Nullable byte[] scanRecord, @Nullable ScanResult scanResult) {
            ScanRecord scanRecord2;
            if (device != null) {
                try {
                    String name = device.getName();
                    if (name != null && name.length() != 0) {
                        StringBuilder sb = new StringBuilder();
                        String name2 = device.getName();
                        List<ParcelUuid> serviceUuids = (scanResult == null || (scanRecord2 = scanResult.getScanRecord()) == null) ? null : scanRecord2.getServiceUuids();
                        int length = name2.length();
                        int i = 0;
                        for (int i2 = 0; i2 < length; i2++) {
                            sb.append(name2.charAt(i2));
                            if (QJavaApplication.getInstance().getKeysMap().get(sb.toString()) != null) {
                                if (serviceUuids != null) {
                                    DeviceBindViewModel deviceBindViewModel = DeviceBindViewModel.this;
                                    int size = serviceUuids.size();
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= size) {
                                            break;
                                        }
                                        String upperCase = deviceBindViewModel.digits(serviceUuids.get(i3).getUuid().getMostSignificantBits() >> 32, 4).toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                        if (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "FEE7", false, 2, (Object) null)) {
                                            break;
                                        }
                                        if (StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "FE00", false, 2, (Object) null)) {
                                            i = 1;
                                            break;
                                        }
                                        i3++;
                                    }
                                    XLog.tag("typeDeviceTest").i("typeDevice:" + i);
                                }
                                MutableLiveData<SmartWatch> deviceLiveData = DeviceBindViewModel.this.getDeviceLiveData();
                                String name3 = device.getName();
                                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                                deviceLiveData.setValue(new SmartWatch(name3, device.getAddress(), rssi, i));
                                XLog.i(device.getName() + "---" + device.getAddress());
                                return;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
        public void onParsedData(@Nullable BluetoothDevice device, @Nullable com.oudmon.ble.base.scan.ScanRecord scanRecord) {
        }

        @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
        public void onScanFailed(int errorCode) {
        }

        @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
        public void onStart() {
        }

        @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
        public void onStop() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getBandScanConfig$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getBandScanConfig$1", f = "DeviceBindViewModel.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $appName;
        final /* synthetic */ boolean $isCombineScanDevice;
        final /* synthetic */ boolean $isScanBand;
        int label;
        final /* synthetic */ DeviceBindViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, DeviceBindViewModel deviceBindViewModel, String str, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isCombineScanDevice = z;
            this.this$0 = deviceBindViewModel;
            this.$appName = str;
            this.$isScanBand = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$isCombineScanDevice, this.this$0, this.$appName, this.$isScanBand, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L59
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L45
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                boolean r6 = r5.$isCombineScanDevice
                if (r6 == 0) goto L2d
                com.qcwireless.smart.ui.device.connect.DeviceBindViewModel r6 = r5.this$0
                java.lang.String r0 = r5.$appName
                r6.getCombinedDeviceScanConfig(r0)
                goto L59
            L2d:
                boolean r6 = r5.$isScanBand
                if (r6 == 0) goto L34
                java.lang.String r6 = "QRingBand"
                goto L36
            L34:
                java.lang.String r6 = r5.$appName
            L36:
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$Companion r1 = com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.INSTANCE
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository r1 = r1.getGetInstance()
                r5.label = r3
                java.lang.Object r6 = r1.getDeviceScanConfigFromServer(r6, r5)
                if (r6 != r0) goto L45
                return r0
            L45:
                kotlinx.coroutines.flow.Flow r6 = (kotlinx.coroutines.flow.Flow) r6
                com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getBandScanConfig$1$1 r1 = new com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getBandScanConfig$1$1
                boolean r3 = r5.$isScanBand
                com.qcwireless.smart.ui.device.connect.DeviceBindViewModel r4 = r5.this$0
                r1.<init>()
                r5.label = r2
                java.lang.Object r6 = r6.collect(r1, r5)
                if (r6 != r0) goto L59
                return r0
            L59:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.connect.DeviceBindViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getCombinedDeviceScanConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getCombinedDeviceScanConfig$1", f = "DeviceBindViewModel.kt", i = {0, 1}, l = {166, BDLocation.TypeServerError}, m = "invokeSuspend", n = {"appNameDeferred", "qRingBandFilter"}, s = {"L$0", "L$0"})
    public static final class C06871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $appName;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06871(String str, Continuation<? super C06871> continuation) {
            super(2, continuation);
            this.$appName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06871 c06871 = DeviceBindViewModel.this.new C06871(this.$appName, continuation);
            c06871.L$0 = obj;
            return c06871;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Deferred deferred;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                e.printStackTrace();
                DeviceBindViewModel.this.getStartBandScanLD().postValue(Boxing.boxBoolean(false));
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new DeviceBindViewModel$getCombinedDeviceScanConfig$1$qRingBandDeferred$1(DeviceBindViewModel.this, null), 3, null);
                Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new DeviceBindViewModel$getCombinedDeviceScanConfig$1$appNameDeferred$1(DeviceBindViewModel.this, this.$appName, null), 3, null);
                this.L$0 = deferredAsync$default2;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred = deferredAsync$default2;
                obj = objAwait;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    String strMergeScanFilters = DeviceBindViewModel.this.mergeScanFilters(str, (String) obj);
                    XLog.tag("typeDeviceTest").i("band->combinedFilter:" + strMergeScanFilters);
                    DeviceBindViewModel.this.processMergedScanFilter(strMergeScanFilters);
                    return Unit.a;
                }
                deferred = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            this.L$0 = str2;
            this.label = 2;
            Object objAwait2 = deferred.await(this);
            if (objAwait2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = str2;
            obj = objAwait2;
            String strMergeScanFilters2 = DeviceBindViewModel.this.mergeScanFilters(str, (String) obj);
            XLog.tag("typeDeviceTest").i("band->combinedFilter:" + strMergeScanFilters2);
            DeviceBindViewModel.this.processMergedScanFilter(strMergeScanFilters2);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C06871) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getScanConfigFromServer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.connect.DeviceBindViewModel", f = "DeviceBindViewModel.kt", i = {0, 1}, l = {185, 186}, m = "getScanConfigFromServer", n = {"result", "result"}, s = {"L$0", "L$0"})
    public static final class C06881 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06881(Continuation<? super C06881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return DeviceBindViewModel.this.getScanConfigFromServer(null, this);
        }
    }

    public DeviceBindViewModel(@NotNull DeviceBindRepository deviceBindRepository) {
        Intrinsics.checkNotNullParameter(deviceBindRepository, "deviceBindRepository");
        this.deviceList = new ArrayList();
        this.bleScanCallback = new BleCallback();
        this.deviceLiveData = new MutableLiveData();
        this.startBandScanLD = new MutableLiveData();
        this.sFILTER_PREFIX = new String[]{"T80", "T90", "T91", "T93", "T95", "TW68", "S9", "C60", "C66", "C67", "C68", "C80", "C86", "C88", "C96", "wxb_w4"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String digits(long value, int digits) {
        long j = 1 << (digits * 4);
        String hexString = Long.toHexString((value & (j - 1)) | j);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        String strSubstring = hexString.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final int filterResult(String name) {
        if (TextUtils.isEmpty(name)) {
            return -1;
        }
        if (StringsKt.startsWith$default(name, "O_", false, 2, (Object) null) || StringsKt.startsWith$default(name, "o_", false, 2, (Object) null)) {
            return 2;
        }
        for (String str : QJavaApplication.getInstance().getDeviceKeys()) {
            Intrinsics.checkNotNull(str);
            if (StringsKt.startsWith$default(name, str, false, 2, (Object) null)) {
                return 2;
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = name.length();
        for (int i = 0; i < length; i++) {
            sb.append(name.charAt(i));
            if (QJavaApplication.getInstance().getKeysMap().get(sb.toString()) != null) {
                return 2;
            }
        }
        if (StringsKt.startsWith$default(name, "Q_", false, 2, (Object) null) || StringsKt.startsWith$default(name, "q_", false, 2, (Object) null) || StringsKt.startsWith$default(name, "R3L", false, 2, (Object) null) || StringsKt.startsWith$default(name, "QC", false, 2, (Object) null) || StringsKt.startsWith$default(name, "qc", false, 2, (Object) null) || StringsKt.startsWith$default(name, "Wa", false, 2, (Object) null)) {
            return 3;
        }
        for (String str2 : this.sFILTER_PREFIX) {
            if (StringsKt.startsWith$default(name, str2, false, 2, (Object) null)) {
                return 1;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getScanConfigFromServer(java.lang.String r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.qcwireless.smart.ui.device.connect.DeviceBindViewModel.C06881
            if (r0 == 0) goto L13
            r0 = r8
            com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getScanConfigFromServer$1 r0 = (com.qcwireless.smart.ui.device.connect.DeviceBindViewModel.C06881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getScanConfigFromServer$1 r0 = new com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getScanConfigFromServer$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            java.lang.String r2 = ""
            r8.element = r2
            com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$Companion r2 = com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.INSTANCE
            com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository r2 = r2.getGetInstance()
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r7 = r2.getDeviceScanConfigFromServer(r7, r0)
            if (r7 != r1) goto L5d
            return r1
        L5d:
            r5 = r8
            r8 = r7
            r7 = r5
        L60:
            kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
            com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getScanConfigFromServer$2 r2 = new com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getScanConfigFromServer$2
            r2.<init>()
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = r8.collect(r2, r0)
            if (r8 != r1) goto L72
            return r1
        L72:
            T r7 = r7.element
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.connect.DeviceBindViewModel.getScanConfigFromServer(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String mergeScanFilters(String filter1, String filter2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (filter1.length() > 0 && !Intrinsics.areEqual(filter1, "null")) {
            linkedHashSet.addAll(StringsKt.split$default((CharSequence) filter1, new String[]{","}, false, 0, 6, (Object) null));
        }
        if (filter2.length() > 0 && !Intrinsics.areEqual(filter2, "null")) {
            linkedHashSet.addAll(StringsKt.split$default((CharSequence) filter2, new String[]{","}, false, 0, 6, (Object) null));
        }
        return CollectionsKt.joinToString$default(linkedHashSet, ",", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processMergedScanFilter(String scanFilter) {
        try {
            XLog.i(scanFilter);
            if (scanFilter.length() <= 0 || Intrinsics.areEqual(scanFilter, "null")) {
                QCApplication.INSTANCE.getGetInstance().defaultScanDevice();
            } else {
                QJavaApplication.getInstance().m = scanFilter;
                PreUtil.putString("com.qc.app_scan_config", scanFilter);
                for (String str : StringsKt.split$default((CharSequence) scanFilter, new String[]{","}, false, 0, 6, (Object) null)) {
                    QJavaApplication.getInstance().putDeviceScanKeys(str);
                    QJavaApplication.getInstance().putScanKeysMap(str);
                }
                BleScannerHelper.getInstance().setScanFilter(QJavaApplication.getInstance().getDeviceKeys());
            }
            this.startBandScanLD.postValue(Boolean.TRUE);
        } catch (Exception e) {
            e.printStackTrace();
            this.startBandScanLD.postValue(Boolean.FALSE);
        }
    }

    @RequiresPermission("android.permission.BLUETOOTH_CONNECT")
    @NotNull
    public final List<SmartWatch> addSystemBondedDevice() {
        ArrayList arrayList = new ArrayList();
        Set<BluetoothDevice> bondedDevices = BluetoothAdapter.getDefaultAdapter().getBondedDevices();
        if (bondedDevices.size() > 0) {
            Iterator<BluetoothDevice> it = bondedDevices.iterator();
            while (it.hasNext()) {
                BluetoothDevice next = it.next();
                if ((next != null ? next.getName() : null) != null && next.getAddress() != null) {
                    String name = next.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (filterResult(name) > 0) {
                        String name2 = next.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        arrayList.add(new SmartWatch(name2, next.getAddress(), 90, 0));
                    }
                }
            }
        }
        return arrayList;
    }

    public final void getBandScanConfig(boolean isScanBand, @NotNull String appName, boolean isCombineScanDevice) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        XLog.tag("typeDeviceTest").i("isCombineScanDevice:" + isCombineScanDevice + ",isScanBand:" + isScanBand + ",appName:" + appName);
        QJavaApplication.getInstance().cleanListCache();
        if (isCombineScanDevice) {
            String scanFilterDevice = QJavaApplication.getInstance().m;
            Intrinsics.checkNotNullExpressionValue(scanFilterDevice, "scanFilterDevice");
            if (scanFilterDevice.length() > 0) {
                PreUtil.putString("com.qc.app_scan_config", QJavaApplication.getInstance().m);
                String scanFilterDevice2 = QJavaApplication.getInstance().m;
                Intrinsics.checkNotNullExpressionValue(scanFilterDevice2, "scanFilterDevice");
                List<String> listSplit$default = StringsKt.split$default((CharSequence) scanFilterDevice2, new String[]{","}, false, 0, 6, (Object) null);
                for (String str : listSplit$default) {
                    QJavaApplication.getInstance().putDeviceScanKeys(str);
                    QJavaApplication.getInstance().putScanKeysMap(str);
                }
                BleScannerHelper.getInstance().setScanFilter(QJavaApplication.getInstance().getDeviceKeys());
                this.startBandScanLD.postValue(Boolean.TRUE);
                XLog.i("缓存过滤扫码设备：" + listSplit$default);
                return;
            }
        } else {
            if (isScanBand) {
                String scanFilterBand = QJavaApplication.getInstance().l;
                Intrinsics.checkNotNullExpressionValue(scanFilterBand, "scanFilterBand");
                if (scanFilterBand.length() > 0) {
                    PreUtil.putString("com.qc.app_scan_config", QJavaApplication.getInstance().l);
                    String scanFilterBand2 = QJavaApplication.getInstance().l;
                    Intrinsics.checkNotNullExpressionValue(scanFilterBand2, "scanFilterBand");
                    List<String> listSplit$default2 = StringsKt.split$default((CharSequence) scanFilterBand2, new String[]{","}, false, 0, 6, (Object) null);
                    for (String str2 : listSplit$default2) {
                        QJavaApplication.getInstance().putDeviceScanKeys(str2);
                        QJavaApplication.getInstance().putScanKeysMap(str2);
                    }
                    BleScannerHelper.getInstance().setScanFilter(QJavaApplication.getInstance().getDeviceKeys());
                    this.startBandScanLD.postValue(Boolean.TRUE);
                    XLog.i("缓存过滤扫码手环：" + listSplit$default2);
                    return;
                }
            }
            if (!isScanBand) {
                String scanFilterRing = QJavaApplication.getInstance().k;
                Intrinsics.checkNotNullExpressionValue(scanFilterRing, "scanFilterRing");
                if (scanFilterRing.length() > 0) {
                    PreUtil.putString("com.qc.app_scan_config", QJavaApplication.getInstance().k);
                    String scanFilterRing2 = QJavaApplication.getInstance().k;
                    Intrinsics.checkNotNullExpressionValue(scanFilterRing2, "scanFilterRing");
                    List<String> listSplit$default3 = StringsKt.split$default((CharSequence) scanFilterRing2, new String[]{","}, false, 0, 6, (Object) null);
                    for (String str3 : listSplit$default3) {
                        QJavaApplication.getInstance().putDeviceScanKeys(str3);
                        QJavaApplication.getInstance().putScanKeysMap(str3);
                    }
                    BleScannerHelper.getInstance().setScanFilter(QJavaApplication.getInstance().getDeviceKeys());
                    this.startBandScanLD.postValue(Boolean.TRUE);
                    XLog.i("缓存过滤扫码戒指：" + listSplit$default3);
                    return;
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(isCombineScanDevice, this, appName, isScanBand, null), 2, null);
    }

    @NotNull
    public final BleCallback getBleScanCallback() {
        return this.bleScanCallback;
    }

    public final void getCombinedDeviceScanConfig(@NotNull String appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        XLog.tag("typeDeviceTest").i("appName:" + appName);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C06871(appName, null), 2, null);
    }

    @NotNull
    public final List<SmartWatch> getDeviceList() {
        return this.deviceList;
    }

    @NotNull
    public final MutableLiveData<SmartWatch> getDeviceLiveData() {
        return this.deviceLiveData;
    }

    @NotNull
    public final String[] getSFILTER_PREFIX() {
        return this.sFILTER_PREFIX;
    }

    @NotNull
    public final MutableLiveData<Boolean> getStartBandScanLD() {
        return this.startBandScanLD;
    }

    public final void setDeviceLiveData(@NotNull MutableLiveData<SmartWatch> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.deviceLiveData = mutableLiveData;
    }

    public final void setStartBandScanLD(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.startBandScanLD = mutableLiveData;
    }
}
