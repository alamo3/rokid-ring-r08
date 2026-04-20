package com.qcwireless.smart.ui.home.sport;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.PhoneSportReq;
import com.oudmon.ble.base.communication.responseImpl.DeviceSportNotifyListener;
import com.oudmon.ble.base.communication.rsp.AppSportRsp;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.DeviceNotifyRsp;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivitySportRunningBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.event.HealthItemRefreshEvent;
import com.qcwireless.smart.ui.base.view.QSportItemView;
import com.qcwireless.smart.ui.base.view.gps.GpsEndView;
import com.qcwireless.smart.ui.base.view.gps.GpsStartView;
import com.qcwireless.smart.ui.base.view.gps.LockView;
import com.qcwireless.smart.ui.home.sport.SportRunningActivity;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003MNOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u00060\u001bR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\u0016\u0010*\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010!R\u0016\u0010,\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010!R(\u00101\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0.0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00109\u001a\u000606R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010=\u001a\u00060:R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010!R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006P"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "stopRun", "showGpsExitDialog", "stopGps", "endViewAnim", "startViewAnim", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "showGpsEnd", "onBackPressed", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivitySportRunningBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivitySportRunningBinding;", "binding", "Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$MyDeviceNotifyListener;", "b", "Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$MyDeviceNotifyListener;", "myDeviceSportNotifyListener", "", "c", "I", "sportDuration", "", "d", "J", "startTime", "e", "sportType", "f", "sportStatus", "g", "running", "", "", "h", "Ljava/util/Map;", "sportMap", "", "i", "Z", "startFlag", "Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$FiveSecondTimeOutRunnable;", "j", "Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$FiveSecondTimeOutRunnable;", "fiveSecondTimeOutRunnable", "Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$TenSecondTimeOutRunnable;", "k", "Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$TenSecondTimeOutRunnable;", "tenSecondTimeOutRunnable", "l", "durationTime", "Landroid/os/Handler;", "m", "Landroid/os/Handler;", "handler", "Lcom/oudmon/ble/base/communication/ICommandResponse;", "Lcom/oudmon/ble/base/communication/rsp/AppSportRsp;", "n", "Lcom/oudmon/ble/base/communication/ICommandResponse;", "gpsResponse", "Landroid/view/animation/TranslateAnimation;", "o", "Landroid/view/animation/TranslateAnimation;", "startAnim", "FiveSecondTimeOutRunnable", "MyDeviceNotifyListener", "TenSecondTimeOutRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRunningActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRunningActivity.kt\ncom/qcwireless/smart/ui/home/sport/SportRunningActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,725:1\n1#2:726\n*E\n"})
public final class SportRunningActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivitySportRunningBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int sportDuration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long startTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int sportType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int sportStatus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int running;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean startFlag;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int durationTime;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ICommandResponse gpsResponse;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TranslateAnimation startAnim;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MyDeviceNotifyListener myDeviceSportNotifyListener = new MyDeviceNotifyListener();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Map sportMap = new LinkedHashMap();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FiveSecondTimeOutRunnable fiveSecondTimeOutRunnable = new FiveSecondTimeOutRunnable();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TenSecondTimeOutRunnable tenSecondTimeOutRunnable = new TenSecondTimeOutRunnable();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$FiveSecondTimeOutRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class FiveSecondTimeOutRunnable implements Runnable {
        public FiveSecondTimeOutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SportRunningActivity sportRunningActivity = SportRunningActivity.this;
            sportRunningActivity.durationTime = sportRunningActivity.sportDuration;
            XLog.i("-----" + SportRunningActivity.this.durationTime);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceSportNotifyListener;", "(Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyDeviceNotifyListener extends DeviceSportNotifyListener {
        public MyDeviceNotifyListener() {
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.DeviceSportNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable DeviceNotifyRsp resultEntity) {
            super.onDataResponse(resultEntity);
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0) {
                final int iBytes2Int = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[2], resultEntity.getLoadData()[3]});
                final int iBytes2Int2 = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[4]});
                final int iBytes2Int3 = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[5], resultEntity.getLoadData()[6], resultEntity.getLoadData()[7]});
                final int iBytes2Int4 = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[8], resultEntity.getLoadData()[9], resultEntity.getLoadData()[10]});
                final int iBytes2Int5 = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[11], resultEntity.getLoadData()[12], resultEntity.getLoadData()[13]});
                final int iBytes2Int6 = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[1]});
                if (iBytes2Int6 == 3) {
                    final SportRunningActivity sportRunningActivity = SportRunningActivity.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<MyDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity$MyDeviceNotifyListener$onDataResponse$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SportRunningActivity.MyDeviceNotifyListener myDeviceNotifyListener) {
                            invoke2(myDeviceNotifyListener);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull SportRunningActivity.MyDeviceNotifyListener ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            String string = sportRunningActivity.getString(R.string.qc_text_6666064);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                            sportRunningActivity.finish();
                        }
                    });
                }
                final SportRunningActivity sportRunningActivity2 = SportRunningActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<MyDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity$MyDeviceNotifyListener$onDataResponse$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SportRunningActivity.MyDeviceNotifyListener myDeviceNotifyListener) {
                        invoke2(myDeviceNotifyListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull SportRunningActivity.MyDeviceNotifyListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ActivitySportRunningBinding activitySportRunningBinding = sportRunningActivity2.binding;
                        if (activitySportRunningBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activitySportRunningBinding = null;
                        }
                        int i = iBytes2Int6;
                        SportRunningActivity sportRunningActivity3 = sportRunningActivity2;
                        int i2 = iBytes2Int;
                        int i3 = iBytes2Int4;
                        int i4 = iBytes2Int3;
                        int i5 = iBytes2Int5;
                        int i6 = iBytes2Int2;
                        if (i == 1 && !sportRunningActivity3.startFlag) {
                            sportRunningActivity3.startFlag = true;
                            activitySportRunningBinding.i.performClick();
                            XLog.i("imageContinue start");
                        }
                        activitySportRunningBinding.m.setText(DateUtil.minsToHHmmdd(i2));
                        sportRunningActivity3.sportDuration = i2;
                        try {
                            if (UserConfig.INSTANCE.getInstance().getMetric()) {
                                String strValueOf = String.valueOf(new BigDecimal(String.valueOf((i3 * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP));
                                QSportItemView qSportItemView = activitySportRunningBinding.c;
                                Intrinsics.checkNotNull(strValueOf);
                                qSportItemView.setItemTitle(strValueOf);
                                QSportItemView qSportItemView2 = activitySportRunningBinding.c;
                                String string = sportRunningActivity3.getString(R.string.qc_text_88);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                qSportItemView2.setItemUnit(string);
                            } else {
                                String strValueOf2 = String.valueOf(new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn((i3 * 1.0f) / 1000))).setScale(2, RoundingMode.HALF_UP));
                                QSportItemView qSportItemView3 = activitySportRunningBinding.c;
                                Intrinsics.checkNotNull(strValueOf2);
                                qSportItemView3.setItemTitle(strValueOf2);
                                QSportItemView qSportItemView4 = activitySportRunningBinding.c;
                                String string2 = sportRunningActivity3.getString(R.string.qc_text_358);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                qSportItemView4.setItemUnit(string2);
                            }
                        } catch (Exception unused) {
                        }
                        if (i4 <= 0) {
                            activitySportRunningBinding.f.setItemTitle("--");
                        } else {
                            activitySportRunningBinding.f.setItemTitle(String.valueOf(i4));
                        }
                        int i7 = i5 / 1000;
                        if (i7 <= 0) {
                            activitySportRunningBinding.b.setItemTitle("--");
                        } else {
                            activitySportRunningBinding.b.setItemTitle(String.valueOf(i7));
                        }
                        if (i3 <= 0) {
                            activitySportRunningBinding.c.setItemTitle("--");
                        }
                        if (i6 > 0) {
                            activitySportRunningBinding.d.setItemTitle(String.valueOf(i6));
                        } else {
                            activitySportRunningBinding.d.setItemTitle("--");
                        }
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity$TenSecondTimeOutRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/sport/SportRunningActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TenSecondTimeOutRunnable implements Runnable {
        public TenSecondTimeOutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            XLog.i(SportRunningActivity.this.sportDuration + "-----" + SportRunningActivity.this.durationTime);
        }
    }

    public SportRunningActivity() {
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.sportMap.put(4, new Integer[]{Integer.valueOf(R.string.qc_text_213), Integer.valueOf(R.mipmap.ic_sport_4)});
        this.sportMap.put(5, new Integer[]{Integer.valueOf(R.string.qc_text_271), Integer.valueOf(R.mipmap.ic_sport_5)});
        this.sportMap.put(6, new Integer[]{Integer.valueOf(R.string.qc_text_338), Integer.valueOf(R.mipmap.ic_sport_6)});
        this.sportMap.put(7, new Integer[]{Integer.valueOf(R.string.qc_text_295), Integer.valueOf(R.mipmap.ic_sport_7)});
        this.sportMap.put(8, new Integer[]{Integer.valueOf(R.string.qc_text_214), Integer.valueOf(R.mipmap.ic_sport_8)});
        this.sportMap.put(9, new Integer[]{Integer.valueOf(R.string.qc_text_216), Integer.valueOf(R.mipmap.ic_sport_9)});
        this.sportMap.put(10, new Integer[]{Integer.valueOf(R.string.qc_text_215), Integer.valueOf(R.mipmap.ic_sport_10)});
        this.sportMap.put(11, new Integer[]{Integer.valueOf(R.string.qc_text_217), Integer.valueOf(R.mipmap.ic_sport_11)});
        this.sportMap.put(20, new Integer[]{Integer.valueOf(R.string.qc_text_339), Integer.valueOf(R.mipmap.ic_sport_8)});
        this.sportMap.put(21, new Integer[]{Integer.valueOf(R.string.qc_text_340), Integer.valueOf(R.mipmap.ic_sport_21)});
        this.sportMap.put(22, new Integer[]{Integer.valueOf(R.string.qc_text_341), Integer.valueOf(R.mipmap.ic_sport_22)});
        this.sportMap.put(23, new Integer[]{Integer.valueOf(R.string.qc_text_342), Integer.valueOf(R.mipmap.ic_sport_23)});
        this.sportMap.put(24, new Integer[]{Integer.valueOf(R.string.qc_text_343), Integer.valueOf(R.mipmap.ic_sport_24)});
        this.sportMap.put(25, new Integer[]{Integer.valueOf(R.string.qc_text_344), Integer.valueOf(R.mipmap.ic_sport_25)});
        this.sportMap.put(26, new Integer[]{Integer.valueOf(R.string.qc_text_345), Integer.valueOf(R.mipmap.ic_sport_26)});
        this.sportMap.put(27, new Integer[]{Integer.valueOf(R.string.qc_text_346), Integer.valueOf(R.mipmap.ic_sport_27)});
        this.sportMap.put(28, new Integer[]{Integer.valueOf(R.string.qc_text_347), Integer.valueOf(R.mipmap.ic_sport_28)});
        this.sportMap.put(29, new Integer[]{Integer.valueOf(R.string.qc_text_348), Integer.valueOf(R.mipmap.ic_sport_29)});
        this.sportMap.put(30, new Integer[]{Integer.valueOf(R.string.qc_text_349), Integer.valueOf(R.mipmap.ic_sport_30)});
        this.sportMap.put(31, new Integer[]{Integer.valueOf(R.string.qc_text_350), Integer.valueOf(R.mipmap.ic_sport_31)});
        this.sportMap.put(32, new Integer[]{Integer.valueOf(R.string.qc_text_351), Integer.valueOf(R.mipmap.ic_sport_32)});
        this.sportMap.put(33, new Integer[]{Integer.valueOf(R.string.qc_text_352), Integer.valueOf(R.mipmap.ic_sport_33)});
        this.sportMap.put(34, new Integer[]{Integer.valueOf(R.string.qc_text_353), Integer.valueOf(R.mipmap.ic_sport_34)});
        this.sportMap.put(35, new Integer[]{Integer.valueOf(R.string.qc_text_354), Integer.valueOf(R.mipmap.ic_sport_35)});
        this.sportMap.put(36, new Integer[]{Integer.valueOf(R.string.qc_text_355), Integer.valueOf(R.mipmap.ic_sport_36)});
        this.sportMap.put(40, new Integer[]{Integer.valueOf(R.string.qc_text_2590), Integer.valueOf(R.mipmap.ic_sport_40)});
        this.sportMap.put(41, new Integer[]{Integer.valueOf(R.string.qc_text_2615), Integer.valueOf(R.mipmap.ic_sport_41)});
        this.sportMap.put(42, new Integer[]{Integer.valueOf(R.string.qc_text_2654), Integer.valueOf(R.mipmap.ic_sport_42)});
        this.sportMap.put(43, new Integer[]{Integer.valueOf(R.string.qc_text_2576), Integer.valueOf(R.mipmap.ic_sport_43)});
        this.sportMap.put(44, new Integer[]{Integer.valueOf(R.string.qc_text_2526), Integer.valueOf(R.mipmap.ic_sport_44)});
        this.sportMap.put(45, new Integer[]{Integer.valueOf(R.string.qc_text_2567), Integer.valueOf(R.mipmap.ic_sport_45)});
        this.sportMap.put(50, new Integer[]{Integer.valueOf(R.string.qc_text_2557), Integer.valueOf(R.mipmap.ic_sport_50)});
        this.sportMap.put(51, new Integer[]{Integer.valueOf(R.string.qc_text_2618), Integer.valueOf(R.mipmap.ic_sport_51)});
        this.sportMap.put(52, new Integer[]{Integer.valueOf(R.string.qc_text_2613), Integer.valueOf(R.mipmap.ic_sport_52)});
        this.sportMap.put(53, new Integer[]{Integer.valueOf(R.string.qc_text_2645), Integer.valueOf(R.mipmap.ic_sport_53)});
        this.sportMap.put(55, new Integer[]{Integer.valueOf(R.string.qc_text_2651), Integer.valueOf(R.mipmap.ic_sport_55)});
        this.sportMap.put(56, new Integer[]{Integer.valueOf(R.string.qc_text_2620), Integer.valueOf(R.mipmap.ic_sport_56)});
        this.sportMap.put(57, new Integer[]{Integer.valueOf(R.string.qc_text_2597), Integer.valueOf(R.mipmap.ic_sport_57)});
        this.sportMap.put(58, new Integer[]{Integer.valueOf(R.string.qc_text_2559), Integer.valueOf(R.mipmap.ic_sport_58)});
        this.sportMap.put(60, new Integer[]{Integer.valueOf(R.string.qc_text_2558), Integer.valueOf(R.mipmap.ic_sport_60)});
        this.sportMap.put(61, new Integer[]{Integer.valueOf(R.string.qc_text_2537), Integer.valueOf(R.mipmap.ic_sport_61)});
        this.sportMap.put(62, new Integer[]{Integer.valueOf(R.string.qc_text_2535), Integer.valueOf(R.mipmap.ic_sport_62)});
        this.sportMap.put(63, new Integer[]{Integer.valueOf(R.string.qc_text_2528), Integer.valueOf(R.mipmap.ic_sport_63)});
        this.sportMap.put(64, new Integer[]{Integer.valueOf(R.string.qc_text_2560), Integer.valueOf(R.mipmap.ic_sport_64)});
        this.sportMap.put(65, new Integer[]{Integer.valueOf(R.string.qc_text_2591), Integer.valueOf(R.mipmap.ic_sport_65)});
        this.sportMap.put(66, new Integer[]{Integer.valueOf(R.string.qc_text_2610), Integer.valueOf(R.mipmap.ic_sport_66)});
        this.sportMap.put(67, new Integer[]{Integer.valueOf(R.string.qc_text_2653), Integer.valueOf(R.mipmap.ic_sport_67)});
        this.sportMap.put(68, new Integer[]{Integer.valueOf(R.string.qc_text_2607), Integer.valueOf(R.mipmap.ic_sport_68)});
        this.sportMap.put(69, new Integer[]{Integer.valueOf(R.string.qc_text_2622), Integer.valueOf(R.mipmap.ic_sport_69)});
        this.sportMap.put(70, new Integer[]{Integer.valueOf(R.string.qc_text_2584), Integer.valueOf(R.mipmap.ic_sport_70)});
        this.sportMap.put(71, new Integer[]{Integer.valueOf(R.string.qc_text_2657), Integer.valueOf(R.mipmap.ic_sport_71)});
        this.sportMap.put(80, new Integer[]{Integer.valueOf(R.string.qc_text_2589), Integer.valueOf(R.mipmap.ic_sport_80)});
        this.sportMap.put(81, new Integer[]{Integer.valueOf(R.string.qc_text_2627), Integer.valueOf(R.mipmap.ic_sport_81)});
        this.sportMap.put(82, new Integer[]{Integer.valueOf(R.string.qc_text_2563), Integer.valueOf(R.mipmap.ic_sport_82)});
        this.sportMap.put(83, new Integer[]{Integer.valueOf(R.string.qc_text_2525), Integer.valueOf(R.mipmap.ic_sport_83)});
        this.sportMap.put(84, new Integer[]{Integer.valueOf(R.string.qc_text_2553), Integer.valueOf(R.mipmap.ic_sport_84)});
        this.sportMap.put(85, new Integer[]{Integer.valueOf(R.string.qc_text_2573), Integer.valueOf(R.mipmap.ic_sport_85)});
        this.sportMap.put(86, new Integer[]{Integer.valueOf(R.string.qc_text_2617), Integer.valueOf(R.mipmap.ic_sport_86)});
        this.sportMap.put(87, new Integer[]{Integer.valueOf(R.string.qc_text_2638), Integer.valueOf(R.mipmap.ic_sport_87)});
        this.sportMap.put(88, new Integer[]{Integer.valueOf(R.string.qc_text_2582), Integer.valueOf(R.mipmap.ic_sport_88)});
        this.sportMap.put(89, new Integer[]{Integer.valueOf(R.string.qc_text_2566), Integer.valueOf(R.mipmap.ic_sport_89)});
        this.sportMap.put(90, new Integer[]{Integer.valueOf(R.string.qc_text_2672), Integer.valueOf(R.mipmap.ic_sport_90)});
        this.sportMap.put(91, new Integer[]{Integer.valueOf(R.string.qc_text_2605), Integer.valueOf(R.mipmap.ic_sport_91)});
        this.sportMap.put(92, new Integer[]{Integer.valueOf(R.string.qc_text_2634), Integer.valueOf(R.mipmap.ic_sport_92)});
        this.sportMap.put(93, new Integer[]{Integer.valueOf(R.string.qc_text_2580), Integer.valueOf(R.mipmap.ic_sport_93)});
        this.sportMap.put(94, new Integer[]{Integer.valueOf(R.string.qc_text_2596), Integer.valueOf(R.mipmap.ic_sport_94)});
        this.sportMap.put(95, new Integer[]{Integer.valueOf(R.string.qc_text_2530), Integer.valueOf(R.mipmap.ic_sport_95)});
        this.sportMap.put(96, new Integer[]{Integer.valueOf(R.string.qc_text_2625), Integer.valueOf(R.mipmap.ic_sport_96)});
        this.sportMap.put(97, new Integer[]{Integer.valueOf(R.string.qc_text_2656), Integer.valueOf(R.mipmap.ic_sport_97)});
        this.sportMap.put(98, new Integer[]{Integer.valueOf(R.string.qc_text_2570), Integer.valueOf(R.mipmap.ic_sport_98)});
        this.sportMap.put(99, new Integer[]{Integer.valueOf(R.string.qc_text_2595), Integer.valueOf(R.mipmap.ic_sport_99)});
        this.sportMap.put(100, new Integer[]{Integer.valueOf(R.string.qc_text_2628), Integer.valueOf(R.mipmap.ic_sport_100)});
        this.sportMap.put(110, new Integer[]{Integer.valueOf(R.string.qc_text_2550), Integer.valueOf(R.mipmap.ic_sport_110)});
        this.sportMap.put(111, new Integer[]{Integer.valueOf(R.string.qc_text_2574), Integer.valueOf(R.mipmap.ic_sport_111)});
        this.sportMap.put(Integer.valueOf(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), new Integer[]{Integer.valueOf(R.string.qc_text_2539), Integer.valueOf(R.mipmap.ic_sport_112)});
        this.sportMap.put(Integer.valueOf(LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED), new Integer[]{Integer.valueOf(R.string.qc_text_2516), Integer.valueOf(R.mipmap.ic_sport_113)});
        this.sportMap.put(114, new Integer[]{Integer.valueOf(R.string.qc_text_2575), Integer.valueOf(R.mipmap.ic_sport_114)});
        this.sportMap.put(115, new Integer[]{Integer.valueOf(R.string.qc_text_2673), Integer.valueOf(R.mipmap.ic_sport_115)});
        this.sportMap.put(116, new Integer[]{Integer.valueOf(R.string.qc_text_2579), Integer.valueOf(R.mipmap.ic_sport_116)});
        this.sportMap.put(117, new Integer[]{Integer.valueOf(R.string.qc_text_2577), Integer.valueOf(R.mipmap.ic_sport_117)});
        this.sportMap.put(118, new Integer[]{Integer.valueOf(R.string.qc_text_2642), Integer.valueOf(R.mipmap.ic_sport_118)});
        this.sportMap.put(119, new Integer[]{Integer.valueOf(R.string.qc_text_2548), Integer.valueOf(R.mipmap.ic_sport_119)});
        this.sportMap.put(120, new Integer[]{Integer.valueOf(R.string.qc_text_2592), Integer.valueOf(R.mipmap.ic_sport_120)});
        this.sportMap.put(121, new Integer[]{Integer.valueOf(R.string.qc_text_2588), Integer.valueOf(R.mipmap.ic_sport_121)});
        this.sportMap.put(122, new Integer[]{Integer.valueOf(R.string.qc_text_2641), Integer.valueOf(R.mipmap.ic_sport_122)});
        this.sportMap.put(123, new Integer[]{Integer.valueOf(R.string.qc_text_2643), Integer.valueOf(R.mipmap.ic_sport_123)});
        this.sportMap.put(124, new Integer[]{Integer.valueOf(R.string.qc_text_2533), Integer.valueOf(R.mipmap.ic_sport_124)});
        this.sportMap.put(125, new Integer[]{Integer.valueOf(R.string.qc_text_2633), Integer.valueOf(R.mipmap.ic_sport_125)});
        this.sportMap.put(126, new Integer[]{Integer.valueOf(R.string.qc_text_2598), Integer.valueOf(R.mipmap.ic_sport_126)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_WRONG_STATE), new Integer[]{Integer.valueOf(R.string.qc_text_2603), Integer.valueOf(R.mipmap.ic_sport_130)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_DB_FULL), new Integer[]{Integer.valueOf(R.string.qc_text_2623), Integer.valueOf(R.mipmap.ic_sport_131)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_BUSY), new Integer[]{Integer.valueOf(R.string.qc_text_2640), Integer.valueOf(R.mipmap.ic_sport_132)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_ERROR), new Integer[]{Integer.valueOf(R.string.qc_text_2630), Integer.valueOf(R.mipmap.ic_sport_133)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_CMD_STARTED), new Integer[]{Integer.valueOf(R.string.qc_text_2631), Integer.valueOf(R.mipmap.ic_sport_134)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_ILLEGAL_PARAMETER), new Integer[]{Integer.valueOf(R.string.qc_text_2604), Integer.valueOf(R.mipmap.ic_sport_135)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_PENDING), new Integer[]{Integer.valueOf(R.string.qc_text_2629), Integer.valueOf(R.mipmap.ic_sport_136)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_AUTH_FAIL), new Integer[]{Integer.valueOf(R.string.qc_text_2578), Integer.valueOf(R.mipmap.ic_sport_137)});
        this.sportMap.put(138, new Integer[]{Integer.valueOf(R.string.qc_text_2671), Integer.valueOf(R.mipmap.ic_sport_138)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_INVALID_CFG), new Integer[]{Integer.valueOf(R.string.qc_text_2569), Integer.valueOf(R.mipmap.ic_sport_139)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_SERVICE_STARTED), new Integer[]{Integer.valueOf(R.string.qc_text_2606), Integer.valueOf(R.mipmap.ic_sport_140)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_ENCRYPED_NO_MITM), new Integer[]{Integer.valueOf(R.string.qc_text_2568), Integer.valueOf(R.mipmap.ic_sport_141)});
        this.sportMap.put(Integer.valueOf(GattError.GATT_NOT_ENCRYPTED), new Integer[]{Integer.valueOf(R.string.qc_text_2568), Integer.valueOf(R.mipmap.ic_sport_142)});
        this.sportMap.put(150, new Integer[]{Integer.valueOf(R.string.qc_text_2612), Integer.valueOf(R.mipmap.ic_sport_150)});
        this.sportMap.put(151, new Integer[]{Integer.valueOf(R.string.qc_text_2611), Integer.valueOf(R.mipmap.ic_sport_151)});
        this.sportMap.put(152, new Integer[]{Integer.valueOf(R.string.qc_text_2519), Integer.valueOf(R.mipmap.ic_sport_152)});
        this.sportMap.put(153, new Integer[]{Integer.valueOf(R.string.qc_text_2581), Integer.valueOf(R.mipmap.ic_sport_153)});
        this.sportMap.put(154, new Integer[]{Integer.valueOf(R.string.qc_text_2674), Integer.valueOf(R.mipmap.ic_sport_154)});
        this.sportMap.put(155, new Integer[]{Integer.valueOf(R.string.qc_text_2602), Integer.valueOf(R.mipmap.ic_sport_155)});
        this.sportMap.put(156, new Integer[]{Integer.valueOf(R.string.qc_text_2522), Integer.valueOf(R.mipmap.ic_sport_156)});
        this.sportMap.put(157, new Integer[]{Integer.valueOf(R.string.qc_text_2587), Integer.valueOf(R.mipmap.ic_sport_157)});
        this.sportMap.put(158, new Integer[]{Integer.valueOf(R.string.qc_text_2518), Integer.valueOf(R.mipmap.ic_sport_158)});
        this.sportMap.put(159, new Integer[]{Integer.valueOf(R.string.qc_text_2621), Integer.valueOf(R.mipmap.ic_sport_159)});
        this.sportMap.put(Integer.valueOf(BDLocation.TypeCoarseLocation), new Integer[]{Integer.valueOf(R.string.qc_text_2520), Integer.valueOf(R.mipmap.ic_sport_160)});
        this.sportMap.put(Integer.valueOf(BDLocation.TypeNetWorkLocation), new Integer[]{Integer.valueOf(R.string.qc_text_2585), Integer.valueOf(R.mipmap.ic_sport_161)});
        this.sportMap.put(Integer.valueOf(BDLocation.TypeServerDecryptError), new Integer[]{Integer.valueOf(R.string.qc_text_2599), Integer.valueOf(R.mipmap.ic_sport_162)});
        this.sportMap.put(163, new Integer[]{Integer.valueOf(R.string.qc_text_2658), Integer.valueOf(R.mipmap.ic_sport_163)});
        this.sportMap.put(164, new Integer[]{Integer.valueOf(R.string.qc_text_2632), Integer.valueOf(R.mipmap.ic_sport_164)});
        this.sportMap.put(165, new Integer[]{Integer.valueOf(R.string.qc_text_2540), Integer.valueOf(R.mipmap.ic_sport_165)});
        this.sportMap.put(166, new Integer[]{Integer.valueOf(R.string.qc_text_2626), Integer.valueOf(R.mipmap.ic_sport_166)});
        this.sportMap.put(Integer.valueOf(BDLocation.TypeServerError), new Integer[]{Integer.valueOf(R.string.qc_text_2524), Integer.valueOf(R.mipmap.ic_sport_167)});
        this.sportMap.put(168, new Integer[]{Integer.valueOf(R.string.qc_text_2571), Integer.valueOf(R.mipmap.ic_sport_168)});
        this.sportMap.put(169, new Integer[]{Integer.valueOf(R.string.qc_text_2619), Integer.valueOf(R.mipmap.ic_sport_169)});
        this.sportMap.put(170, new Integer[]{Integer.valueOf(R.string.qc_text_2608), Integer.valueOf(R.mipmap.ic_sport_170)});
        this.sportMap.put(171, new Integer[]{Integer.valueOf(R.string.qc_text_2532), Integer.valueOf(R.mipmap.ic_sport_171)});
        this.sportMap.put(172, new Integer[]{Integer.valueOf(R.string.qc_text_2562), Integer.valueOf(R.mipmap.ic_sport_172)});
        this.sportMap.put(173, new Integer[]{Integer.valueOf(R.string.qc_text_2531), Integer.valueOf(R.mipmap.ic_sport_173)});
        this.sportMap.put(174, new Integer[]{Integer.valueOf(R.string.qc_text_2515), Integer.valueOf(R.mipmap.ic_sport_174)});
        this.sportMap.put(175, new Integer[]{Integer.valueOf(R.string.qc_text_2593), Integer.valueOf(R.mipmap.ic_sport_175)});
        this.sportMap.put(180, new Integer[]{Integer.valueOf(R.string.qc_text_2556), Integer.valueOf(R.mipmap.ic_sport_180)});
        this.sportMap.put(181, new Integer[]{Integer.valueOf(R.string.qc_text_2541), Integer.valueOf(R.mipmap.ic_sport_181)});
        this.sportMap.put(182, new Integer[]{Integer.valueOf(R.string.qc_text_2583), Integer.valueOf(R.mipmap.ic_sport_182)});
        this.sportMap.put(183, new Integer[]{Integer.valueOf(R.string.qc_text_2527), Integer.valueOf(R.mipmap.ic_sport_183)});
        this.sportMap.put(184, new Integer[]{Integer.valueOf(R.string.qc_text_2545), Integer.valueOf(R.mipmap.ic_sport_184)});
        this.sportMap.put(185, new Integer[]{Integer.valueOf(R.string.qc_text_2561), Integer.valueOf(R.mipmap.ic_sport_185)});
        this.sportMap.put(186, new Integer[]{Integer.valueOf(R.string.qc_text_2572), Integer.valueOf(R.mipmap.ic_sport_186)});
        this.sportMap.put(187, new Integer[]{Integer.valueOf(R.string.qc_text_2616), Integer.valueOf(R.mipmap.ic_sport_187)});
        this.sportMap.put(188, new Integer[]{Integer.valueOf(R.string.qc_text_2594), Integer.valueOf(R.mipmap.ic_sport_188)});
        this.sportMap.put(189, new Integer[]{Integer.valueOf(R.string.qc_text_2546), Integer.valueOf(R.mipmap.ic_sport_189)});
        this.sportMap.put(190, new Integer[]{Integer.valueOf(R.string.qc_text_2624), Integer.valueOf(R.mipmap.ic_sport_190)});
        this.sportMap.put(191, new Integer[]{Integer.valueOf(R.string.qc_text_2529), Integer.valueOf(R.mipmap.ic_sport_191)});
        this.sportMap.put(192, new Integer[]{Integer.valueOf(R.string.qc_text_2549), Integer.valueOf(R.mipmap.ic_sport_192)});
        this.sportMap.put(193, new Integer[]{Integer.valueOf(R.string.qc_text_2652), Integer.valueOf(R.mipmap.ic_sport_193)});
        this.sportMap.put(194, new Integer[]{Integer.valueOf(R.string.qc_text_2536), Integer.valueOf(R.mipmap.ic_sport_194)});
        this.sportMap.put(195, new Integer[]{Integer.valueOf(R.string.qc_text_2538), Integer.valueOf(R.mipmap.ic_sport_195)});
        this.sportMap.put(196, new Integer[]{Integer.valueOf(R.string.qc_text_2555), Integer.valueOf(R.mipmap.ic_sport_196)});
        this.sportMap.put(197, new Integer[]{Integer.valueOf(R.string.qc_text_2675), Integer.valueOf(R.mipmap.ic_sport_197)});
        this.sportMap.put(198, new Integer[]{Integer.valueOf(R.string.qc_text_2523), Integer.valueOf(R.mipmap.ic_sport_198)});
        this.sportMap.put(199, new Integer[]{Integer.valueOf(R.string.qc_text_2646), Integer.valueOf(R.mipmap.ic_sport_199)});
        this.sportMap.put(200, new Integer[]{Integer.valueOf(R.string.qc_text_2648), Integer.valueOf(R.mipmap.ic_sport_200)});
        this.sportMap.put(201, new Integer[]{Integer.valueOf(R.string.qc_text_2647), Integer.valueOf(R.mipmap.ic_sport_201)});
        this.sportMap.put(202, new Integer[]{Integer.valueOf(R.string.qc_text_2649), Integer.valueOf(R.mipmap.ic_sport_202)});
        this.sportMap.put(210, new Integer[]{Integer.valueOf(R.string.qc_text_2554), Integer.valueOf(R.mipmap.ic_sport_210)});
        this.sportMap.put(211, new Integer[]{Integer.valueOf(R.string.qc_text_2544), Integer.valueOf(R.mipmap.ic_sport_211)});
        this.sportMap.put(Integer.valueOf(AudioEq.PARSE_EQ_DATA_LENGTH), new Integer[]{Integer.valueOf(R.string.qc_text_2543), Integer.valueOf(R.mipmap.ic_sport_212)});
        this.sportMap.put(213, new Integer[]{Integer.valueOf(R.string.qc_text_2542), Integer.valueOf(R.mipmap.ic_sport_213)});
        this.sportMap.put(214, new Integer[]{Integer.valueOf(R.string.qc_text_2517), Integer.valueOf(R.mipmap.ic_sport_214)});
        this.sportMap.put(215, new Integer[]{Integer.valueOf(R.string.qc_text_2534), Integer.valueOf(R.mipmap.ic_sport_215)});
        this.sportMap.put(216, new Integer[]{Integer.valueOf(R.string.qc_text_2586), Integer.valueOf(R.mipmap.ic_sport_216)});
        this.sportMap.put(217, new Integer[]{Integer.valueOf(R.string.qc_text_2601), Integer.valueOf(R.mipmap.ic_sport_217)});
        this.sportMap.put(218, new Integer[]{Integer.valueOf(R.string.qc_text_2609), Integer.valueOf(R.mipmap.ic_sport_218)});
        this.sportMap.put(219, new Integer[]{Integer.valueOf(R.string.qc_text_2659), Integer.valueOf(R.mipmap.ic_sport_219)});
        this.sportMap.put(220, new Integer[]{Integer.valueOf(R.string.qc_text_2635), Integer.valueOf(R.mipmap.ic_sport_220)});
        this.sportMap.put(221, new Integer[]{Integer.valueOf(R.string.qc_text_2521), Integer.valueOf(R.mipmap.ic_sport_221)});
        this.sportMap.put(222, new Integer[]{Integer.valueOf(R.string.qc_text_2636), Integer.valueOf(R.mipmap.ic_sport_222)});
        this.sportMap.put(223, new Integer[]{Integer.valueOf(R.string.qc_text_2514), Integer.valueOf(R.mipmap.ic_sport_223)});
        this.sportMap.put(224, new Integer[]{Integer.valueOf(R.string.qc_text_2650), Integer.valueOf(R.mipmap.ic_sport_224)});
        this.sportMap.put(225, new Integer[]{Integer.valueOf(R.string.qc_text_2655), Integer.valueOf(R.mipmap.ic_sport_225)});
        this.sportMap.put(230, new Integer[]{Integer.valueOf(R.string.qc_text_2552), Integer.valueOf(R.mipmap.ic_sport_230)});
        this.sportMap.put(231, new Integer[]{Integer.valueOf(R.string.qc_text_2639), Integer.valueOf(R.mipmap.ic_sport_231)});
        this.sportMap.put(232, new Integer[]{Integer.valueOf(R.string.qc_text_2551), Integer.valueOf(R.mipmap.ic_sport_232)});
        this.sportMap.put(233, new Integer[]{Integer.valueOf(R.string.qc_text_2670), Integer.valueOf(R.mipmap.ic_sport_233)});
        this.sportMap.put(234, new Integer[]{Integer.valueOf(R.string.qc_text_2600), Integer.valueOf(R.mipmap.ic_sport_234)});
        this.sportMap.put(235, new Integer[]{Integer.valueOf(R.string.qc_text_2637), Integer.valueOf(R.mipmap.ic_sport_235)});
        this.sportMap.put(236, new Integer[]{Integer.valueOf(R.string.qc_text_2614), Integer.valueOf(R.mipmap.ic_sport_236)});
        this.sportMap.put(237, new Integer[]{Integer.valueOf(R.string.qc_text_2547), Integer.valueOf(R.mipmap.ic_sport_237)});
        this.sportMap.put(238, new Integer[]{Integer.valueOf(R.string.qc_text_2565), Integer.valueOf(R.mipmap.ic_sport_238)});
        this.gpsResponse = new ICommandResponse() { // from class: com.realsil.sdk.bbpro.f7.m
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                SportRunningActivity.gpsResponse$lambda$7(this.a, (AppSportRsp) baseRspCmd);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endViewAnim() {
        ActivitySportRunningBinding activitySportRunningBinding = this.binding;
        ActivitySportRunningBinding activitySportRunningBinding2 = null;
        if (activitySportRunningBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding = null;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(activitySportRunningBinding.l.getMeasuredWidth(), 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(300L);
        ActivitySportRunningBinding activitySportRunningBinding3 = this.binding;
        if (activitySportRunningBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding3 = null;
        }
        activitySportRunningBinding3.j.startAnimation(translateAnimation);
        ActivitySportRunningBinding activitySportRunningBinding4 = this.binding;
        if (activitySportRunningBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding4 = null;
        }
        TranslateAnimation translateAnimation2 = new TranslateAnimation(-activitySportRunningBinding4.l.getMeasuredWidth(), 0.0f, 0.0f, 0.0f);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity.endViewAnim.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ActivitySportRunningBinding activitySportRunningBinding5 = SportRunningActivity.this.binding;
                if (activitySportRunningBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding5 = null;
                }
                ViewKt.visible(activitySportRunningBinding5.o);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        translateAnimation2.setDuration(300L);
        ActivitySportRunningBinding activitySportRunningBinding5 = this.binding;
        if (activitySportRunningBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySportRunningBinding2 = activitySportRunningBinding5;
        }
        activitySportRunningBinding2.i.startAnimation(translateAnimation2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gpsResponse$lambda$7(SportRunningActivity this$0, AppSportRsp appSportRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(appSportRsp);
        if (appSportRsp != null) {
            try {
                int gpsStatus = appSportRsp.getGpsStatus();
                if (gpsStatus == 2) {
                    ThreadExtKt.ktxRunOnUi(this$0, new Function1<SportRunningActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity$gpsResponse$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SportRunningActivity sportRunningActivity) {
                            invoke2(sportRunningActivity);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull SportRunningActivity ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            ActivitySportRunningBinding activitySportRunningBinding = ktxRunOnUi.binding;
                            ActivitySportRunningBinding activitySportRunningBinding2 = null;
                            if (activitySportRunningBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activitySportRunningBinding = null;
                            }
                            activitySportRunningBinding.l.setVisibility(4);
                            ActivitySportRunningBinding activitySportRunningBinding3 = ktxRunOnUi.binding;
                            if (activitySportRunningBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activitySportRunningBinding3 = null;
                            }
                            ViewKt.visible(activitySportRunningBinding3.i);
                            ActivitySportRunningBinding activitySportRunningBinding4 = ktxRunOnUi.binding;
                            if (activitySportRunningBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activitySportRunningBinding4 = null;
                            }
                            ViewKt.visible(activitySportRunningBinding4.j);
                            ActivitySportRunningBinding activitySportRunningBinding5 = ktxRunOnUi.binding;
                            if (activitySportRunningBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                activitySportRunningBinding5 = null;
                            }
                            ViewKt.gone(activitySportRunningBinding5.k);
                            ActivitySportRunningBinding activitySportRunningBinding6 = ktxRunOnUi.binding;
                            if (activitySportRunningBinding6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                activitySportRunningBinding2 = activitySportRunningBinding6;
                            }
                            activitySportRunningBinding2.l.setEnabled(false);
                            ktxRunOnUi.endViewAnim();
                        }
                    });
                    return;
                }
                if (gpsStatus != 3) {
                    if (gpsStatus == 4) {
                        if (this$0.sportDuration / 60 >= 1) {
                            ThreadExtKt.ktxRunOnUi(this$0, new Function1<SportRunningActivity, Unit>() { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity$gpsResponse$1$2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(SportRunningActivity sportRunningActivity) {
                                    invoke2(sportRunningActivity);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull SportRunningActivity ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    ktxRunOnUi.stopGps();
                                }
                            });
                            return;
                        }
                        return;
                    } else {
                        if (gpsStatus != 6) {
                            return;
                        }
                        this$0.startTime = appSportRsp.getTimeStamp();
                        XLog.i(Integer.valueOf(appSportRsp.getTimeStamp()));
                        return;
                    }
                }
                ActivitySportRunningBinding activitySportRunningBinding = this$0.binding;
                ActivitySportRunningBinding activitySportRunningBinding2 = null;
                if (activitySportRunningBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding = null;
                }
                ViewKt.gone(activitySportRunningBinding.o);
                ActivitySportRunningBinding activitySportRunningBinding3 = this$0.binding;
                if (activitySportRunningBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activitySportRunningBinding2 = activitySportRunningBinding3;
                }
                ViewKt.visible(activitySportRunningBinding2.k);
                this$0.startViewAnim();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(SportRunningActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivitySportRunningBinding activitySportRunningBinding = this$0.binding;
        ActivitySportRunningBinding activitySportRunningBinding2 = null;
        if (activitySportRunningBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding = null;
        }
        activitySportRunningBinding.l.setVisibility(4);
        ActivitySportRunningBinding activitySportRunningBinding3 = this$0.binding;
        if (activitySportRunningBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding3 = null;
        }
        ViewKt.visible(activitySportRunningBinding3.i);
        ActivitySportRunningBinding activitySportRunningBinding4 = this$0.binding;
        if (activitySportRunningBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding4 = null;
        }
        ViewKt.visible(activitySportRunningBinding4.j);
        ActivitySportRunningBinding activitySportRunningBinding5 = this$0.binding;
        if (activitySportRunningBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding5 = null;
        }
        ViewKt.gone(activitySportRunningBinding5.k);
        ActivitySportRunningBinding activitySportRunningBinding6 = this$0.binding;
        if (activitySportRunningBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySportRunningBinding2 = activitySportRunningBinding6;
        }
        activitySportRunningBinding2.l.setEnabled(false);
        this$0.endViewAnim();
        CommandHandle.getInstance().executeReqCmd(PhoneSportReq.getSportStatus((byte) 2, (byte) this$0.sportType), this$0.gpsResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(SportRunningActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.sportDuration / 60 < 1) {
            this$0.showGpsExitDialog();
        } else {
            this$0.stopRun();
            CommandHandle.getInstance().executeReqCmd(PhoneSportReq.getSportStatus((byte) 4, (byte) this$0.sportType), this$0.gpsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(SportRunningActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivitySportRunningBinding activitySportRunningBinding = this$0.binding;
        ActivitySportRunningBinding activitySportRunningBinding2 = null;
        if (activitySportRunningBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding = null;
        }
        activitySportRunningBinding.l.setLock(false);
        ActivitySportRunningBinding activitySportRunningBinding3 = this$0.binding;
        if (activitySportRunningBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding3 = null;
        }
        ViewKt.gone(activitySportRunningBinding3.p);
        ActivitySportRunningBinding activitySportRunningBinding4 = this$0.binding;
        if (activitySportRunningBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding4 = null;
        }
        ViewKt.visible(activitySportRunningBinding4.k);
        ActivitySportRunningBinding activitySportRunningBinding5 = this$0.binding;
        if (activitySportRunningBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySportRunningBinding2 = activitySportRunningBinding5;
        }
        ViewKt.gone(activitySportRunningBinding2.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showGpsExitDialog() {
        String string;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (this.sportDuration / 60 < 1) {
            booleanRef.element = false;
            string = getString(R.string.qc_text_278);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            booleanRef.element = true;
            string = getString(R.string.qc_text_279);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_gps_exit);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_title);
        TextView textView3 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        TextView textView4 = (TextView) contentView.findViewById(R.id.tv_content);
        textView2.setText("");
        textView4.setText(string);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f7.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRunningActivity.showGpsExitDialog$lambda$4(objectRef, view);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f7.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRunningActivity.showGpsExitDialog$lambda$6(booleanRef, this, objectRef, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showGpsExitDialog$lambda$4(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showGpsExitDialog$lambda$6(Ref.BooleanRef exitSave, final SportRunningActivity this$0, Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(exitSave, "$exitSave");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        if (exitSave.element) {
            XLog.i("退出");
        }
        if (BleOperateManager.getInstance().isConnected()) {
            CommandHandle.getInstance().executeReqCmd(PhoneSportReq.getSportStatus((byte) 4, (byte) this$0.sportType), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.f7.n
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    SportRunningActivity.showGpsExitDialog$lambda$6$lambda$5(this.a, (AppSportRsp) baseRspCmd);
                }
            });
        } else {
            this$0.finish();
        }
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showGpsExitDialog$lambda$6$lambda$5(SportRunningActivity this$0, AppSportRsp appSportRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
        EventBus.getDefault().post(new HealthItemRefreshEvent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startViewAnim() {
        ActivitySportRunningBinding activitySportRunningBinding = this.binding;
        ActivitySportRunningBinding activitySportRunningBinding2 = null;
        if (activitySportRunningBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding = null;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, activitySportRunningBinding.l.getMeasuredWidth(), 0.0f, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity.startViewAnim.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(@NotNull Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        if (this.startAnim == null) {
            ActivitySportRunningBinding activitySportRunningBinding3 = this.binding;
            if (activitySportRunningBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activitySportRunningBinding3 = null;
            }
            TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, -activitySportRunningBinding3.l.getMeasuredWidth(), 0.0f, 0.0f);
            this.startAnim = translateAnimation2;
            Intrinsics.checkNotNull(translateAnimation2);
            translateAnimation2.setDuration(300L);
            TranslateAnimation translateAnimation3 = this.startAnim;
            Intrinsics.checkNotNull(translateAnimation3);
            translateAnimation3.setAnimationListener(new Animation.AnimationListener() { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity.startViewAnim.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(@NotNull Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SportRunningActivity.this.showGpsEnd();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(@NotNull Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(@NotNull Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
        }
        ActivitySportRunningBinding activitySportRunningBinding4 = this.binding;
        if (activitySportRunningBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding4 = null;
        }
        activitySportRunningBinding4.j.startAnimation(translateAnimation);
        ActivitySportRunningBinding activitySportRunningBinding5 = this.binding;
        if (activitySportRunningBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySportRunningBinding2 = activitySportRunningBinding5;
        }
        activitySportRunningBinding2.i.startAnimation(this.startAnim);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopGps() {
        CommandHandle.getInstance().executeReqCmd(PhoneSportReq.getSportStatus((byte) 6, (byte) this.sportType), this.gpsResponse);
        CommandHandle.getInstance().executeReqCmd(PhoneSportReq.getSportStatus((byte) 4, (byte) this.sportType), this.gpsResponse);
    }

    private final void stopRun() {
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ActivitySportRunningBinding activitySportRunningBinding = this.binding;
        if (activitySportRunningBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding = null;
        }
        if (!activitySportRunningBinding.l.isLock()) {
            showGpsExitDialog();
            return;
        }
        String string = getString(R.string.qc_text_277);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySportRunningBinding activitySportRunningBindingInflate = ActivitySportRunningBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySportRunningBindingInflate, "inflate(...)");
        this.binding = activitySportRunningBindingInflate;
        if (activitySportRunningBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBindingInflate = null;
        }
        ConstraintLayout root = activitySportRunningBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BleOperateManager.getInstance().removeSportDeviceListener(120);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof BluetoothEvent) {
            try {
                ActivitySportRunningBinding activitySportRunningBinding = null;
                if (((BluetoothEvent) messageEvent).getConnect()) {
                    this.handler.removeCallbacks(this.fiveSecondTimeOutRunnable);
                    this.handler.removeCallbacks(this.tenSecondTimeOutRunnable);
                    this.handler.postDelayed(this.fiveSecondTimeOutRunnable, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
                    this.handler.postDelayed(this.tenSecondTimeOutRunnable, 10000L);
                    ActivitySportRunningBinding activitySportRunningBinding2 = this.binding;
                    if (activitySportRunningBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activitySportRunningBinding = activitySportRunningBinding2;
                    }
                    activitySportRunningBinding.h.setImageResource(R.mipmap.ble_connect_1);
                    return;
                }
                this.startFlag = false;
                ActivitySportRunningBinding activitySportRunningBinding3 = this.binding;
                if (activitySportRunningBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding3 = null;
                }
                activitySportRunningBinding3.h.setImageResource(R.mipmap.ble_disconnect);
                String string = getString(R.string.qc_text_75);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BleOperateManager.getInstance().addSportDeviceListener(120, this.myDeviceSportNotifyListener);
        ActivitySportRunningBinding activitySportRunningBinding = null;
        if (BleOperateManager.getInstance().isConnected()) {
            ActivitySportRunningBinding activitySportRunningBinding2 = this.binding;
            if (activitySportRunningBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activitySportRunningBinding = activitySportRunningBinding2;
            }
            activitySportRunningBinding.h.setImageResource(R.mipmap.ble_connect_1);
            return;
        }
        ActivitySportRunningBinding activitySportRunningBinding3 = this.binding;
        if (activitySportRunningBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding3 = null;
        }
        activitySportRunningBinding3.h.setImageResource(R.mipmap.ble_disconnect);
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        ActivitySportRunningBinding activitySportRunningBinding = null;
        Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("sportType")) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.sportType = numValueOf.intValue();
        Bundle extras2 = getIntent().getExtras();
        Integer numValueOf2 = extras2 != null ? Integer.valueOf(extras2.getInt("running")) : null;
        Intrinsics.checkNotNull(numValueOf2);
        this.running = numValueOf2.intValue();
        Bundle extras3 = getIntent().getExtras();
        Integer numValueOf3 = extras3 != null ? Integer.valueOf(extras3.getInt("sportStatus")) : null;
        Intrinsics.checkNotNull(numValueOf3);
        this.sportStatus = numValueOf3.intValue();
        XLog.i(Integer.valueOf(this.sportType));
        ActivitySportRunningBinding activitySportRunningBinding2 = this.binding;
        if (activitySportRunningBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding2 = null;
        }
        TextView textView = activitySportRunningBinding2.n.h;
        Integer[] numArr = (Integer[]) this.sportMap.get(Integer.valueOf(this.sportType));
        textView.setText(numArr != null ? getString(numArr[0].intValue()) : null);
        if (this.running >= 0) {
            CommandHandle.getInstance().executeReqCmd(PhoneSportReq.getSportStatus((byte) 1, (byte) this.sportType), this.gpsResponse);
        }
        int i = this.sportType;
        if (i == 4 || i == 7 || i == 8) {
            ActivitySportRunningBinding activitySportRunningBinding3 = this.binding;
            if (activitySportRunningBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activitySportRunningBinding3 = null;
            }
            ViewKt.visible(activitySportRunningBinding3.c);
            ActivitySportRunningBinding activitySportRunningBinding4 = this.binding;
            if (activitySportRunningBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activitySportRunningBinding4 = null;
            }
            ViewKt.visible(activitySportRunningBinding4.f);
        } else {
            ActivitySportRunningBinding activitySportRunningBinding5 = this.binding;
            if (activitySportRunningBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activitySportRunningBinding5 = null;
            }
            ViewKt.gone(activitySportRunningBinding5.c);
            ActivitySportRunningBinding activitySportRunningBinding6 = this.binding;
            if (activitySportRunningBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activitySportRunningBinding6 = null;
            }
            ViewKt.gone(activitySportRunningBinding6.f);
        }
        ActivitySportRunningBinding activitySportRunningBinding7 = this.binding;
        if (activitySportRunningBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding7 = null;
        }
        activitySportRunningBinding7.l.setListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f7.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportRunningActivity.setupViews$lambda$1(this.a, view);
            }
        });
        ActivitySportRunningBinding activitySportRunningBinding8 = this.binding;
        if (activitySportRunningBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding8 = null;
        }
        activitySportRunningBinding8.j.setListener(new GpsEndView.GpsEndListener() { // from class: com.realsil.sdk.bbpro.f7.k
            @Override // com.qcwireless.smart.ui.base.view.gps.GpsEndView.GpsEndListener
            public final void gpsEnd() {
                SportRunningActivity.setupViews$lambda$2(this.a);
            }
        });
        ActivitySportRunningBinding activitySportRunningBinding9 = this.binding;
        if (activitySportRunningBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding9 = null;
        }
        activitySportRunningBinding9.l.setEndListener(new LockView.EndListener() { // from class: com.realsil.sdk.bbpro.f7.l
            @Override // com.qcwireless.smart.ui.base.view.gps.LockView.EndListener
            public final void onEnd() {
                SportRunningActivity.setupViews$lambda$3(this.a);
            }
        });
        ActivitySportRunningBinding activitySportRunningBinding10 = this.binding;
        if (activitySportRunningBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding10 = null;
        }
        ImageView imageView = activitySportRunningBinding10.n.d;
        ActivitySportRunningBinding activitySportRunningBinding11 = this.binding;
        if (activitySportRunningBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding11 = null;
        }
        GpsStartView gpsStartView = activitySportRunningBinding11.i;
        ActivitySportRunningBinding activitySportRunningBinding12 = this.binding;
        if (activitySportRunningBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding12 = null;
        }
        ImageView imageView2 = activitySportRunningBinding12.k;
        ActivitySportRunningBinding activitySportRunningBinding13 = this.binding;
        if (activitySportRunningBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding13 = null;
        }
        GlobalKt.setOnClickListener(new View[]{imageView, gpsStartView, imageView2, activitySportRunningBinding13.q}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.sport.SportRunningActivity.setupViews.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivitySportRunningBinding activitySportRunningBinding14 = SportRunningActivity.this.binding;
                ActivitySportRunningBinding activitySportRunningBinding15 = null;
                if (activitySportRunningBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding14 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activitySportRunningBinding14.n.d)) {
                    SportRunningActivity.this.showGpsExitDialog();
                    return;
                }
                ActivitySportRunningBinding activitySportRunningBinding16 = SportRunningActivity.this.binding;
                if (activitySportRunningBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding16 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activitySportRunningBinding16.i)) {
                    CommandHandle.getInstance().executeReqCmd(PhoneSportReq.getSportStatus((byte) 3, (byte) SportRunningActivity.this.sportType), SportRunningActivity.this.gpsResponse);
                    ActivitySportRunningBinding activitySportRunningBinding17 = SportRunningActivity.this.binding;
                    if (activitySportRunningBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activitySportRunningBinding17 = null;
                    }
                    ViewKt.gone(activitySportRunningBinding17.o);
                    ActivitySportRunningBinding activitySportRunningBinding18 = SportRunningActivity.this.binding;
                    if (activitySportRunningBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activitySportRunningBinding15 = activitySportRunningBinding18;
                    }
                    ViewKt.visible(activitySportRunningBinding15.k);
                    SportRunningActivity.this.startViewAnim();
                    return;
                }
                ActivitySportRunningBinding activitySportRunningBinding19 = SportRunningActivity.this.binding;
                if (activitySportRunningBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding19 = null;
                }
                if (!Intrinsics.areEqual(setOnClickListener, activitySportRunningBinding19.k)) {
                    ActivitySportRunningBinding activitySportRunningBinding20 = SportRunningActivity.this.binding;
                    if (activitySportRunningBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activitySportRunningBinding15 = activitySportRunningBinding20;
                    }
                    if (Intrinsics.areEqual(setOnClickListener, activitySportRunningBinding15.q)) {
                        XLog.i("---click--");
                        return;
                    }
                    return;
                }
                ActivitySportRunningBinding activitySportRunningBinding21 = SportRunningActivity.this.binding;
                if (activitySportRunningBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding21 = null;
                }
                activitySportRunningBinding21.l.setLock(true);
                ActivitySportRunningBinding activitySportRunningBinding22 = SportRunningActivity.this.binding;
                if (activitySportRunningBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding22 = null;
                }
                ViewKt.visible(activitySportRunningBinding22.p);
                ActivitySportRunningBinding activitySportRunningBinding23 = SportRunningActivity.this.binding;
                if (activitySportRunningBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding23 = null;
                }
                activitySportRunningBinding23.l.flipAnimator(1);
                ActivitySportRunningBinding activitySportRunningBinding24 = SportRunningActivity.this.binding;
                if (activitySportRunningBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activitySportRunningBinding24 = null;
                }
                ViewKt.gone(activitySportRunningBinding24.k);
                ActivitySportRunningBinding activitySportRunningBinding25 = SportRunningActivity.this.binding;
                if (activitySportRunningBinding25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activitySportRunningBinding15 = activitySportRunningBinding25;
                }
                ViewKt.visible(activitySportRunningBinding15.q);
            }
        });
        if (this.sportStatus == 2) {
            ActivitySportRunningBinding activitySportRunningBinding14 = this.binding;
            if (activitySportRunningBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activitySportRunningBinding = activitySportRunningBinding14;
            }
            activitySportRunningBinding.i.performClick();
        } else {
            this.handler.removeCallbacks(this.fiveSecondTimeOutRunnable);
            this.handler.removeCallbacks(this.tenSecondTimeOutRunnable);
            this.handler.postDelayed(this.fiveSecondTimeOutRunnable, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            this.handler.postDelayed(this.tenSecondTimeOutRunnable, 10000L);
        }
        ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION");
    }

    public final void showGpsEnd() {
        XLog.i("showGpsEnd");
        ActivitySportRunningBinding activitySportRunningBinding = this.binding;
        ActivitySportRunningBinding activitySportRunningBinding2 = null;
        if (activitySportRunningBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding = null;
        }
        ViewKt.gone(activitySportRunningBinding.j);
        ActivitySportRunningBinding activitySportRunningBinding3 = this.binding;
        if (activitySportRunningBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding3 = null;
        }
        ViewKt.gone(activitySportRunningBinding3.i);
        ActivitySportRunningBinding activitySportRunningBinding4 = this.binding;
        if (activitySportRunningBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySportRunningBinding4 = null;
        }
        ViewKt.visible(activitySportRunningBinding4.l);
        ActivitySportRunningBinding activitySportRunningBinding5 = this.binding;
        if (activitySportRunningBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySportRunningBinding2 = activitySportRunningBinding5;
        }
        activitySportRunningBinding2.l.setEnabled(true);
    }
}
