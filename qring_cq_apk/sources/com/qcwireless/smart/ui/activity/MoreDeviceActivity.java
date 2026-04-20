package com.qcwireless.smart.ui.activity;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleAction;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.event.DoUnbindDeviceEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityCommonListBinding;
import com.qcwireless.smart.ui.activity.MoreDeviceActivity;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import com.qcwireless.smart.ui.base.view.recycleview.SwipeItemLayout;
import com.qcwireless.smart.ui.device.adapter.MoreDeviceAdapter;
import com.qcwireless.smart.ui.device.connect.DeviceBindActivity;
import com.qcwireless.smart.ui.device.vm.DeviceViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010,\u001a\u00060)R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MoreDeviceActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;", "device", "", "delayConnect", "(Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;)V", "observer", "showBluetoothRestartDialog", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityCommonListBinding;", "binding", "Lcom/qcwireless/smart/ui/device/adapter/MoreDeviceAdapter;", "b", "Lcom/qcwireless/smart/ui/device/adapter/MoreDeviceAdapter;", "mAdapter", "Landroid/bluetooth/BluetoothAdapter;", "c", "Landroid/bluetooth/BluetoothAdapter;", "bluetoothAdapter", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lkotlin/Pair;", "", "d", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "downloadQueue", "Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel;", "e", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel;", "mViewModel", "Lcom/qcwireless/smart/ui/activity/MoreDeviceActivity$MyReceiver;", "f", "Lcom/qcwireless/smart/ui/activity/MoreDeviceActivity$MyReceiver;", "myBleReceiver", "", "g", "I", "connectFailNumber", "", "h", "J", "delayConnectTime", "MyReceiver", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreDeviceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreDeviceActivity.kt\ncom/qcwireless/smart/ui/activity/MoreDeviceActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n54#2,3:243\n16#3,9:246\n25#3,2:256\n86#3,38:258\n27#3:296\n16#3,9:297\n25#3,2:307\n86#3,38:309\n27#3:347\n1#4:255\n1#4:306\n*S KotlinDebug\n*F\n+ 1 MoreDeviceActivity.kt\ncom/qcwireless/smart/ui/activity/MoreDeviceActivity\n*L\n45#1:243,3\n94#1:246,9\n94#1:256,2\n94#1:258,38\n94#1:296\n96#1:297,9\n96#1:307,2\n96#1:309,38\n96#1:347\n94#1:255\n96#1:306\n*E\n"})
public final class MoreDeviceActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityCommonListBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public MoreDeviceAdapter mAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public BluetoothAdapter bluetoothAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ConcurrentLinkedQueue downloadQueue = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MyReceiver myBleReceiver;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int connectFailNumber;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long delayConnectTime;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/activity/MoreDeviceActivity$MyReceiver;", "Lcom/oudmon/ble/base/bluetooth/QCBluetoothCallbackCloneReceiver;", "(Lcom/qcwireless/smart/ui/activity/MoreDeviceActivity;)V", "bleStatus", "", "status", "", "newState", "connectStatue", "device", "Landroid/bluetooth/BluetoothDevice;", "connected", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyReceiver extends QCBluetoothCallbackCloneReceiver {
        public MyReceiver() {
        }

        @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
        public void bleStatus(int status, int newState) {
            super.bleStatus(status, newState);
            if (status > 0) {
                MoreDeviceActivity.this.connectFailNumber++;
                if (MoreDeviceActivity.this.connectFailNumber > 4) {
                    MoreDeviceActivity.this.showBluetoothRestartDialog();
                }
            }
        }

        @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
        public void connectStatue(@Nullable BluetoothDevice device, boolean connected) {
            if (connected) {
                MoreDeviceActivity.this.connectFailNumber = 0;
                MoreDeviceActivity.this.dismissLoadingDialog();
                MoreDeviceActivity.this.finish();
            }
        }
    }

    public MoreDeviceActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<DeviceViewModel>() { // from class: com.qcwireless.smart.ui.activity.MoreDeviceActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.vm.DeviceViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DeviceViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DeviceViewModel.class), qualifier, b);
            }
        });
        this.myBleReceiver = new MyReceiver();
        this.delayConnectTime = 2000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void delayConnect(QcDeviceEntity device) {
        XLog.i("开始扫连：" + device.getDeviceAddress());
        BleOperateManager.getInstance().setReConnectMac(device.getDeviceAddress());
        BleOperateManager.getInstance().connectWithScan(device.getDeviceAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceViewModel getMViewModel() {
        return (DeviceViewModel) this.mViewModel.getValue();
    }

    private final void observer() {
        DeviceViewModel mViewModel = getMViewModel();
        MutableLiveData<List<QcDeviceEntity>> allDeviceLD = mViewModel.getAllDeviceLD();
        final Function1<List<? extends QcDeviceEntity>, Unit> function1 = new Function1<List<? extends QcDeviceEntity>, Unit>() { // from class: com.qcwireless.smart.ui.activity.MoreDeviceActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends QcDeviceEntity> list) {
                invoke2((List<QcDeviceEntity>) list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<QcDeviceEntity> list) {
                MoreDeviceAdapter moreDeviceAdapter = this.this$0.mAdapter;
                if (moreDeviceAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    moreDeviceAdapter = null;
                }
                moreDeviceAdapter.setList(list);
            }
        };
        allDeviceLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t4.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MoreDeviceActivity.observer$lambda$5$lambda$2(function1, obj);
            }
        });
        MutableLiveData<List<QcDeviceEntity>> devicesNoPicLD = mViewModel.getDevicesNoPicLD();
        final Function1<List<QcDeviceEntity>, Unit> function12 = new Function1<List<QcDeviceEntity>, Unit>() { // from class: com.qcwireless.smart.ui.activity.MoreDeviceActivity$observer$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<QcDeviceEntity> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<QcDeviceEntity> list) {
                Intrinsics.checkNotNull(list);
                MoreDeviceActivity moreDeviceActivity = this.this$0;
                for (QcDeviceEntity qcDeviceEntity : list) {
                    moreDeviceActivity.downloadQueue.add(TuplesKt.to(qcDeviceEntity.getDeviceAddress(), qcDeviceEntity.getFmVersion()));
                }
                if (this.this$0.downloadQueue.isEmpty()) {
                    return;
                }
                Pair pair = (Pair) this.this$0.downloadQueue.poll();
                String str = pair != null ? (String) pair.getFirst() : null;
                String str2 = pair != null ? (String) pair.getSecond() : null;
                if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
                    return;
                }
                this.this$0.getMViewModel().moreDeviceGetPicture(str, str2);
            }
        };
        devicesNoPicLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t4.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MoreDeviceActivity.observer$lambda$5$lambda$3(function12, obj);
            }
        });
        MutableLiveData<DeviceViewModel.DevicePictureUI> deviceMorePicLD = mViewModel.getDeviceMorePicLD();
        final Function1<DeviceViewModel.DevicePictureUI, Unit> function13 = new Function1<DeviceViewModel.DevicePictureUI, Unit>() { // from class: com.qcwireless.smart.ui.activity.MoreDeviceActivity$observer$1$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceViewModel.DevicePictureUI devicePictureUI) {
                invoke2(devicePictureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceViewModel.DevicePictureUI devicePictureUI) {
                this.this$0.getMViewModel().updateDeviceImageUrls(devicePictureUI.getDeviceAddress(), devicePictureUI.getLocalUrl(), devicePictureUI.getUrl());
                MoreDeviceAdapter moreDeviceAdapter = this.this$0.mAdapter;
                if (moreDeviceAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    moreDeviceAdapter = null;
                }
                int i = 0;
                int i2 = -1;
                for (Object obj : moreDeviceAdapter.getData()) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(((QcDeviceEntity) obj).getDeviceAddress(), devicePictureUI.getDeviceAddress())) {
                        i2 = i;
                    }
                    i = i3;
                }
                if (i2 != -1) {
                    MoreDeviceAdapter moreDeviceAdapter2 = this.this$0.mAdapter;
                    if (moreDeviceAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        moreDeviceAdapter2 = null;
                    }
                    moreDeviceAdapter2.notifyItemChanged(i2, "deviceUrl");
                }
                if (this.this$0.downloadQueue.isEmpty()) {
                    return;
                }
                Pair pair = (Pair) this.this$0.downloadQueue.poll();
                String str = pair != null ? (String) pair.getFirst() : null;
                String str2 = pair != null ? (String) pair.getSecond() : null;
                if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
                    return;
                }
                this.this$0.getMViewModel().moreDeviceGetPicture(str, str2);
            }
        };
        deviceMorePicLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t4.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MoreDeviceActivity.observer$lambda$5$lambda$4(function13, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$5$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$5$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$5$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(MoreDeviceActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (UserConfig.INSTANCE.getInstance().getIsCombineScanDevice()) {
            Pair pair = new Pair("need_unbind_device", Boolean.TRUE);
            ArrayList<Pair> arrayList = new ArrayList();
            arrayList.add(pair);
            Intent intent = new Intent(this$0, (Class<?>) DeviceBindActivity.class);
            for (Pair pair2 : arrayList) {
                if (pair2 != null) {
                    String str = (String) pair2.getFirst();
                    Object second = pair2.getSecond();
                    if (second instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                    } else if (second instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                    } else if (second instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                    } else if (second instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                    } else if (second instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                    } else if (second instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                    } else if (second instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                    } else if (second instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                    } else if (second instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                    } else if (second instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                    } else if (second instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                    } else if (second instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                    } else if (second instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                    } else if (second instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                    } else if (second instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                    } else if (second instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                    } else if (second instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                    } else if (second instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                    } else if (second instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                    } else if (second instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                    } else if (second instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                    } else {
                        Unit unit = Unit.a;
                    }
                }
            }
            this$0.startActivity(intent);
            return;
        }
        Pair pair3 = new Pair("need_unbind_device", Boolean.TRUE);
        ArrayList<Pair> arrayList2 = new ArrayList();
        arrayList2.add(pair3);
        Intent intent2 = new Intent(this$0, (Class<?>) SelectDeviceActivity.class);
        for (Pair pair4 : arrayList2) {
            if (pair4 != null) {
                String str2 = (String) pair4.getFirst();
                Object second2 = pair4.getSecond();
                if (second2 instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                } else if (second2 instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                } else if (second2 instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                } else if (second2 instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                } else if (second2 instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                } else if (second2 instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                } else if (second2 instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                } else if (second2 instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                } else if (second2 instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (String) second2), "putExtra(...)");
                } else if (second2 instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                } else if (second2 instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                } else if (second2 instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                } else if (second2 instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                } else if (second2 instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                } else if (second2 instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                } else if (second2 instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (byte[]) second2), "putExtra(...)");
                } else if (second2 instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (short[]) second2), "putExtra(...)");
                } else if (second2 instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (char[]) second2), "putExtra(...)");
                } else if (second2 instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (int[]) second2), "putExtra(...)");
                } else if (second2 instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (long[]) second2), "putExtra(...)");
                } else if (second2 instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (float[]) second2), "putExtra(...)");
                } else if (second2 instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (double[]) second2), "putExtra(...)");
                } else if (second2 instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Bundle) second2), "putExtra(...)");
                } else if (second2 instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                } else {
                    Unit unit2 = Unit.a;
                }
            }
        }
        this$0.startActivity(intent2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBluetoothRestartDialog() {
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_bluetooth_warming);
        final CenterDialog centerDialogCreate = builder.create();
        centerDialogCreate.show();
        View contentView = centerDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        ((TextView) contentView.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreDeviceActivity.showBluetoothRestartDialog$lambda$6(centerDialogCreate, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBluetoothRestartDialog$lambda$6(CenterDialog centerDialog, MoreDeviceActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        centerDialog.dismiss();
        if (Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(this$0, "android.permission.BLUETOOTH_CONNECT") == 0) {
            BluetoothAdapter bluetoothAdapter = this$0.bluetoothAdapter;
            if (bluetoothAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bluetoothAdapter");
                bluetoothAdapter = null;
            }
            bluetoothAdapter.disable();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCommonListBinding activityCommonListBindingInflate = ActivityCommonListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityCommonListBindingInflate, "inflate(...)");
        this.binding = activityCommonListBindingInflate;
        if (activityCommonListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBindingInflate = null;
        }
        ConstraintLayout root = activityCommonListBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.myBleReceiver);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.step_bg);
        observer();
        ActivityCommonListBinding activityCommonListBinding = this.binding;
        MoreDeviceAdapter moreDeviceAdapter = null;
        if (activityCommonListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCommonListBinding = null;
        }
        activityCommonListBinding.g.h.setText(getString(R.string.qc_muslim_21));
        ViewKt.visible(activityCommonListBinding.j);
        activityCommonListBinding.j.setText(getString(R.string.qc_muslim_24));
        this.mAdapter = new MoreDeviceAdapter();
        activityCommonListBinding.f.setEnableRefresh(false);
        activityCommonListBinding.f.setEnableLoadMore(false);
        activityCommonListBinding.e.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityCommonListBinding.e;
        MoreDeviceAdapter moreDeviceAdapter2 = this.mAdapter;
        if (moreDeviceAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            moreDeviceAdapter2 = null;
        }
        recyclerView.setAdapter(moreDeviceAdapter2);
        activityCommonListBinding.e.addOnItemTouchListener(new SwipeItemLayout.OnSwipeItemTouchListener(this));
        ViewKt.visible(activityCommonListBinding.b);
        activityCommonListBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t4.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreDeviceActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        MoreDeviceAdapter moreDeviceAdapter3 = this.mAdapter;
        if (moreDeviceAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            moreDeviceAdapter = moreDeviceAdapter3;
        }
        moreDeviceAdapter.initListener(new MoreDeviceAdapter.InitListener() { // from class: com.qcwireless.smart.ui.activity.MoreDeviceActivity$setupViews$1$2
            @Override // com.qcwireless.smart.ui.device.adapter.MoreDeviceAdapter.InitListener
            public void onDeleteItem(int position) {
                MoreDeviceAdapter moreDeviceAdapter4 = this.a.mAdapter;
                MoreDeviceAdapter moreDeviceAdapter5 = null;
                if (moreDeviceAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    moreDeviceAdapter4 = null;
                }
                QcDeviceEntity qcDeviceEntity = moreDeviceAdapter4.getData().get(position);
                if (Intrinsics.areEqual(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), qcDeviceEntity.getDeviceAddress())) {
                    String string = this.a.getString(R.string.ring_text_delete);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                this.a.getMViewModel().deleteDevice(qcDeviceEntity.getDeviceAddress());
                MoreDeviceAdapter moreDeviceAdapter6 = this.a.mAdapter;
                if (moreDeviceAdapter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    moreDeviceAdapter6 = null;
                }
                moreDeviceAdapter6.removeAt(position);
                MoreDeviceAdapter moreDeviceAdapter7 = this.a.mAdapter;
                if (moreDeviceAdapter7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    moreDeviceAdapter5 = moreDeviceAdapter7;
                }
                moreDeviceAdapter5.notifyDataSetChanged();
            }

            @Override // com.qcwireless.smart.ui.device.adapter.MoreDeviceAdapter.InitListener
            public void onItemClick(int position) {
                MoreDeviceAdapter moreDeviceAdapter4 = this.a.mAdapter;
                if (moreDeviceAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    moreDeviceAdapter4 = null;
                }
                QcDeviceEntity item = moreDeviceAdapter4.getItem(position);
                if (!Intrinsics.areEqual(item.getDeviceAddress(), UserConfig.INSTANCE.getInstance().getDeviceAddress())) {
                    EventBus.getDefault().post(new DoUnbindDeviceEvent());
                    BleOperateManager.getInstance().setNeedConnect(false);
                    BleOperateManager.getInstance().disconnect();
                    this.a.showLoadingDialog();
                    this.a.delayConnect(item);
                    return;
                }
                if (BleOperateManager.getInstance().isConnected()) {
                    String string = this.a.getString(R.string.qc_muslim_25);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                } else {
                    String string2 = this.a.getString(R.string.qc_text_75);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    GlobalKt.showToast$default(string2, 0, 1, null);
                }
            }
        });
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        Intrinsics.checkNotNullExpressionValue(defaultAdapter, "getDefaultAdapter(...)");
        this.bluetoothAdapter = defaultAdapter;
        IntentFilter intentFilter = BleAction.getIntentFilter();
        Intrinsics.checkNotNullExpressionValue(intentFilter, "getIntentFilter(...)");
        LocalBroadcastManager.getInstance(QCApplication.INSTANCE.getCONTEXT()).registerReceiver(this.myBleReceiver, intentFilter);
        getMViewModel().getAllDevicesOrderByUpdateTimeAsc();
    }
}
