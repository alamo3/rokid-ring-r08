package com.qcwireless.smart.base.utils;

import android.content.Context;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.baidu.location.LocationConst;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.realsil.sdk.bbpro.q4.b;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 /2\u00020\u0001:\u0003012B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010'\u001a\b\u0018\u00010$R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/qcwireless/smart/base/utils/TelephonyHelper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "registerModernTelephonyCallback", "()V", "registerLegacyPhoneStateListener", "", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "phoneNumber", "handleCallStateChange", "(ILjava/lang/String;)V", "stateToString", "(I)Ljava/lang/String;", "unregisterModernTelephonyCallback", "unregisterLegacyPhoneStateListener", "tryGetPhoneNumber", "()Ljava/lang/String;", "Lcom/qcwireless/smart/base/utils/TelephonyHelper$CallStateListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "registerCallStateListener", "(Lcom/qcwireless/smart/base/utils/TelephonyHelper$CallStateListener;)V", "unregisterCallStateListener", "a", "Landroid/content/Context;", "Landroid/telephony/TelephonyManager;", "b", "Landroid/telephony/TelephonyManager;", "telephonyManager", "c", "Lcom/qcwireless/smart/base/utils/TelephonyHelper$CallStateListener;", "callStateListener", "Lcom/qcwireless/smart/base/utils/TelephonyHelper$LegacyPhoneStateListener;", "d", "Lcom/qcwireless/smart/base/utils/TelephonyHelper$LegacyPhoneStateListener;", "legacyPhoneStateListener", "Landroid/telephony/TelephonyCallback;", "e", "Landroid/telephony/TelephonyCallback;", "telephonyCallback", "f", "I", "previousState", "g", "CallStateListener", "Companion", "LegacyPhoneStateListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TelephonyHelper {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static volatile TelephonyHelper h;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public TelephonyManager telephonyManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CallStateListener callStateListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public LegacyPhoneStateListener legacyPhoneStateListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TelephonyCallback telephonyCallback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int previousState;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/base/utils/TelephonyHelper$CallStateListener;", "", "onCallEnded", "", "phoneNumber", "", "onCallIdle", "onCallStateChanged", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface CallStateListener {
        void onCallEnded(@Nullable String phoneNumber);

        void onCallIdle();

        void onCallStateChanged(int state, @Nullable String phoneNumber);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/base/utils/TelephonyHelper$Companion;", "", "()V", "TAG", "", "instance", "Lcom/qcwireless/smart/base/utils/TelephonyHelper;", "getInstance", "context", "Landroid/content/Context;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelephonyHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelephonyHelper.kt\ncom/qcwireless/smart/base/utils/TelephonyHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TelephonyHelper getInstance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            TelephonyHelper telephonyHelper = TelephonyHelper.h;
            if (telephonyHelper == null) {
                synchronized (this) {
                    telephonyHelper = TelephonyHelper.h;
                    if (telephonyHelper == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        telephonyHelper = new TelephonyHelper(applicationContext, null);
                        TelephonyHelper.h = telephonyHelper;
                    }
                }
            }
            return telephonyHelper;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nRV\u0010\t\u001a6\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0005\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/base/utils/TelephonyHelper$LegacyPhoneStateListener;", "Landroid/telephony/PhoneStateListener;", "<init>", "(Lcom/qcwireless/smart/base/utils/TelephonyHelper;)V", "", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "phoneNumber", "", "onCallStateChanged", "(ILjava/lang/String;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "a", "Lkotlin/jvm/functions/Function2;", "getOnCallStateChanged", "()Lkotlin/jvm/functions/Function2;", "setOnCallStateChanged", "(Lkotlin/jvm/functions/Function2;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class LegacyPhoneStateListener extends PhoneStateListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public Function2 onCallStateChanged;

        public LegacyPhoneStateListener() {
        }

        @Nullable
        public final Function2<Integer, String, Unit> getOnCallStateChanged() {
            return this.onCallStateChanged;
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, @Nullable String phoneNumber) {
            Function2 function2 = this.onCallStateChanged;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(state), phoneNumber);
            }
        }

        public final void setOnCallStateChanged(@Nullable Function2<? super Integer, ? super String, Unit> function2) {
            this.onCallStateChanged = function2;
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.base.utils.TelephonyHelper$registerModernTelephonyCallback$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/qcwireless/smart/base/utils/TelephonyHelper$registerModernTelephonyCallback$1", "Landroid/telephony/TelephonyCallback;", "Landroid/telephony/TelephonyCallback$CallStateListener;", "onCallStateChanged", "", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends TelephonyCallback implements TelephonyCallback.CallStateListener {
        public AnonymousClass1() {
        }

        public void onCallStateChanged(int state) {
            TelephonyHelper telephonyHelper = TelephonyHelper.this;
            telephonyHelper.handleCallStateChange(state, telephonyHelper.tryGetPhoneNumber());
        }
    }

    public /* synthetic */ TelephonyHelper(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCallStateChange(int state, String phoneNumber) {
        Log.d("TelephonyHelper", "电话状态变化: " + stateToString(state) + ", 前一个状态: " + stateToString(this.previousState) + ", 号码: " + phoneNumber);
        CallStateListener callStateListener = this.callStateListener;
        if (callStateListener != null) {
            callStateListener.onCallStateChanged(state, phoneNumber);
        }
        if (state == 0) {
            int i = this.previousState;
            if (i == 1 || i == 2) {
                CallStateListener callStateListener2 = this.callStateListener;
                if (callStateListener2 != null) {
                    callStateListener2.onCallEnded(phoneNumber);
                }
                Log.d("TelephonyHelper", "电话挂断");
            } else {
                CallStateListener callStateListener3 = this.callStateListener;
                if (callStateListener3 != null) {
                    callStateListener3.onCallIdle();
                }
                Log.d("TelephonyHelper", "电话空闲");
            }
        } else if (state == 1) {
            Log.d("TelephonyHelper", "电话响铃");
        } else if (state == 2) {
            Log.d("TelephonyHelper", "电话接通");
        }
        this.previousState = state;
    }

    private final void registerLegacyPhoneStateListener() {
        LegacyPhoneStateListener legacyPhoneStateListener = new LegacyPhoneStateListener();
        legacyPhoneStateListener.setOnCallStateChanged(new Function2<Integer, String, Unit>() { // from class: com.qcwireless.smart.base.utils.TelephonyHelper$registerLegacyPhoneStateListener$1$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                invoke(num.intValue(), str);
                return Unit.a;
            }

            public final void invoke(int i, @Nullable String str) {
                this.this$0.handleCallStateChange(i, str);
            }
        });
        this.legacyPhoneStateListener = legacyPhoneStateListener;
        this.telephonyManager.listen(legacyPhoneStateListener, 32);
    }

    @RequiresApi(31)
    private final void registerModernTelephonyCallback() {
        this.telephonyCallback = b.a(new AnonymousClass1());
        try {
            TelephonyManager telephonyManager = this.telephonyManager;
            Executor mainExecutor = ContextCompat.getMainExecutor(this.context);
            TelephonyCallback telephonyCallback = this.telephonyCallback;
            Intrinsics.checkNotNull(telephonyCallback, "null cannot be cast to non-null type android.telephony.TelephonyCallback");
            telephonyManager.registerTelephonyCallback(mainExecutor, telephonyCallback);
        } catch (Exception e) {
            Log.e("TelephonyHelper", "注册 TelephonyCallback 失败", e);
        }
    }

    private final String stateToString(int state) {
        if (state == 0) {
            return "空闲";
        }
        if (state == 1) {
            return "响铃";
        }
        if (state == 2) {
            return "通话中";
        }
        return "未知(" + state + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String tryGetPhoneNumber() {
        return "";
    }

    private final void unregisterLegacyPhoneStateListener() {
        LegacyPhoneStateListener legacyPhoneStateListener = this.legacyPhoneStateListener;
        if (legacyPhoneStateListener != null) {
            this.telephonyManager.listen(legacyPhoneStateListener, 0);
            this.legacyPhoneStateListener = null;
        }
    }

    @RequiresApi(31)
    private final void unregisterModernTelephonyCallback() {
        TelephonyCallback telephonyCallback = this.telephonyCallback;
        if (telephonyCallback != null) {
            this.telephonyManager.unregisterTelephonyCallback(telephonyCallback);
            this.telephonyCallback = null;
        }
    }

    public final void registerCallStateListener(@NotNull CallStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.callStateListener = listener;
        this.previousState = 0;
        if (Build.VERSION.SDK_INT >= 31) {
            registerModernTelephonyCallback();
        } else {
            registerLegacyPhoneStateListener();
        }
    }

    public final void unregisterCallStateListener() {
        if (Build.VERSION.SDK_INT >= 31) {
            unregisterModernTelephonyCallback();
        } else {
            unregisterLegacyPhoneStateListener();
        }
        this.callStateListener = null;
        this.previousState = 0;
    }

    private TelephonyHelper(Context context) {
        this.context = context;
        Object systemService = context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        this.telephonyManager = (TelephonyManager) systemService;
    }
}
