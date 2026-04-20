package com.qcwireless.smart.ui.mine.about;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.StepsRecord;
import com.bumptech.glide.request.target.Target;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.hjq.permissions.OnPermissionCallback;
import com.qcwireless.smart.base.ktx.SystemServiceExtKt;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.utils.TelephonyHelper;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityTestBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.mine.about.TestActivity;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u001b\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0014¢\u0006\u0004\b \u0010\u0003R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00109\u001a\u000603j\u0002`48\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006:"}, d2 = {"Lcom/qcwireless/smart/ui/mine/about/TestActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "startListener", "Landroid/content/Context;", "context", "", "checkInstall", "(Landroid/content/Context;)Z", "requestHealthPermissions", "isHealthConnectAvailable", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroidx/health/connect/client/HealthConnectClient;", "healthConnectClient", "readStepsByTimeRange", "(Landroidx/health/connect/client/HealthConnectClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasHealthPermissions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityTestBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityTestBinding;", "binding", "b", "I", "REQUEST_CODE_HEALTH_CONNECT_PERMISSIONS", "", "", "c", "Ljava/util/Set;", "getPermissions", "()Ljava/util/Set;", "permissions", "Lcom/qcwireless/smart/base/utils/TelephonyHelper;", "d", "Lcom/qcwireless/smart/base/utils/TelephonyHelper;", "telephonyHelper", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "e", "Ljava/lang/StringBuilder;", "getSb", "()Ljava/lang/StringBuilder;", "sb", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TestActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityTestBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int REQUEST_CODE_HEALTH_CONNECT_PERMISSIONS = 1001;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Set permissions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TelephonyHelper telephonyHelper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final StringBuilder sb;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.about.TestActivity$hasHealthPermissions$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.about.TestActivity", f = "TestActivity.kt", i = {0}, l = {182}, m = "hasHealthPermissions", n = {"this"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return TestActivity.this.hasHealthPermissions(this);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.about.TestActivity$onActivityResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.about.TestActivity$onActivityResult$1", f = "TestActivity.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C10471(Continuation<? super C10471> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TestActivity.this.new C10471(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TestActivity testActivity = TestActivity.this;
                this.label = 1;
                obj = testActivity.hasHealthPermissions(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                GlobalKt.showToast$default("已授权", 0, 1, null);
            } else {
                GlobalKt.showToast$default("权限已被拒绝", 0, 1, null);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10471) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.mine.about.TestActivity$readStepsByTimeRange$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.mine.about.TestActivity", f = "TestActivity.kt", i = {0}, l = {115}, m = "readStepsByTimeRange", n = {"this"}, s = {"L$0"})
    public static final class C10481 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C10481(Continuation<? super C10481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Target.SIZE_ORIGINAL;
            return TestActivity.this.readStepsByTimeRange(null, this);
        }
    }

    public TestActivity() {
        HealthPermission.Companion companion = HealthPermission.INSTANCE;
        this.permissions = SetsKt.setOf((Object[]) new String[]{companion.getReadPermission(Reflection.getOrCreateKotlinClass(StepsRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(StepsRecord.class)), companion.getReadPermission(Reflection.getOrCreateKotlinClass(HeartRateRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(HeartRateRecord.class)), companion.getReadPermission(Reflection.getOrCreateKotlinClass(SleepSessionRecord.class)), companion.getWritePermission(Reflection.getOrCreateKotlinClass(SleepSessionRecord.class))});
        this.sb = new StringBuilder();
    }

    private final boolean checkInstall(Context context) {
        int sdkStatus = HealthConnectClient.INSTANCE.getSdkStatus(context, "com.google.android.apps.healthdata");
        if (sdkStatus == 1) {
            return false;
        }
        if (sdkStatus != 2) {
            return true;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.vending");
        intent.setData(Uri.parse("market://details?id=com.google.android.apps.healthdata&url=healthconnect%3A%2F%2Fonboarding"));
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", context.getPackageName());
        context.startActivity(intent);
        return false;
    }

    private final boolean isHealthConnectAvailable() {
        try {
            HealthConnectClient.Companion.getOrCreate$default(HealthConnectClient.INSTANCE, this, null, 2, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(TestActivity this$0, List list, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(list, "list");
        if (z) {
            this$0.startListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readStepsByTimeRange$lambda$1(TestActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityTestBinding activityTestBinding = this$0.binding;
        if (activityTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTestBinding = null;
        }
        activityTestBinding.i.setText(this$0.sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestHealthPermissions() {
        Intent intentCreateIntent = PermissionController.Companion.createRequestPermissionResultContract$default(PermissionController.INSTANCE, null, 1, null).createIntent(this, this.permissions);
        Intrinsics.checkNotNullExpressionValue(intentCreateIntent, "createIntent(...)");
        startActivityForResult(intentCreateIntent, this.REQUEST_CODE_HEALTH_CONNECT_PERMISSIONS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(TestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TestActivity$setupViews$1$1(this$0, HealthConnectClient.Companion.getOrCreate$default(HealthConnectClient.INSTANCE, this$0, null, 2, null), null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(TestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.checkInstall(this$0)) {
            return;
        }
        GlobalKt.showToast$default("请先安装 Health Connect app", 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(TestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TestActivity$setupViews$3$1(this$0, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$6(TestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TestActivity$setupViews$4$1(this$0, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7(TestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AudioManager audioManager = SystemServiceExtKt.getAudioManager(this$0);
        Intrinsics.checkNotNull(audioManager);
        audioManager.adjustStreamVolume(3, 1, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$8(TestActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AudioManager audioManager = SystemServiceExtKt.getAudioManager(this$0);
        Intrinsics.checkNotNull(audioManager);
        audioManager.adjustStreamVolume(3, -1, 1);
    }

    private final void startListener() {
        TelephonyHelper telephonyHelper = this.telephonyHelper;
        TelephonyHelper telephonyHelper2 = null;
        if (telephonyHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telephonyHelper");
            telephonyHelper = null;
        }
        telephonyHelper.unregisterCallStateListener();
        TelephonyHelper telephonyHelper3 = this.telephonyHelper;
        if (telephonyHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telephonyHelper");
        } else {
            telephonyHelper2 = telephonyHelper3;
        }
        telephonyHelper2.registerCallStateListener(new TelephonyHelper.CallStateListener() { // from class: com.qcwireless.smart.ui.mine.about.TestActivity.startListener.1
            @Override // com.qcwireless.smart.base.utils.TelephonyHelper.CallStateListener
            public void onCallEnded(@Nullable String phoneNumber) {
                XLog.i("电话状态：挂断电话，挂断电话状态不能准确监听到，当呼叫界面退到后台时也会回调此方法");
            }

            @Override // com.qcwireless.smart.base.utils.TelephonyHelper.CallStateListener
            public void onCallIdle() {
                XLog.i("电话状态：空闲电话");
            }

            @Override // com.qcwireless.smart.base.utils.TelephonyHelper.CallStateListener
            public void onCallStateChanged(int state, @Nullable String phoneNumber) {
                if (state == 0) {
                    Log.d("yufs", "电话挂断或空闲");
                    return;
                }
                if (state != 1) {
                    if (state != 2) {
                        return;
                    }
                    XLog.i("电话状态：电话已接听");
                    return;
                }
                if (phoneNumber == null) {
                    phoneNumber = "未知";
                }
                Log.d("yufs", "来电响铃，号码: " + phoneNumber);
                XLog.i("电话状态：来电了");
            }
        });
    }

    @NotNull
    public final Set<String> getPermissions() {
        return this.permissions;
    }

    @NotNull
    public final StringBuilder getSb() {
        return this.sb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object hasHealthPermissions(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.qcwireless.smart.ui.mine.about.TestActivity.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.qcwireless.smart.ui.mine.about.TestActivity$hasHealthPermissions$1 r0 = (com.qcwireless.smart.ui.mine.about.TestActivity.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.qcwireless.smart.ui.mine.about.TestActivity$hasHealthPermissions$1 r0 = new com.qcwireless.smart.ui.mine.about.TestActivity$hasHealthPermissions$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            com.qcwireless.smart.ui.mine.about.TestActivity r0 = (com.qcwireless.smart.ui.mine.about.TestActivity) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.health.connect.client.HealthConnectClient$Companion r6 = androidx.health.connect.client.HealthConnectClient.INSTANCE
            r2 = 2
            r4 = 0
            androidx.health.connect.client.HealthConnectClient r6 = androidx.health.connect.client.HealthConnectClient.Companion.getOrCreate$default(r6, r5, r4, r2, r4)
            androidx.health.connect.client.PermissionController r6 = r6.getPermissionController()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.getGrantedPermissions(r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r0 = r5
        L50:
            java.util.Set r6 = (java.util.Set) r6
            java.util.Set r0 = r0.permissions
            boolean r6 = r6.containsAll(r0)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.mine.about.TestActivity.hasHealthPermissions(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.REQUEST_CODE_HEALTH_CONNECT_PERMISSIONS) {
            if (resultCode != -1) {
                Toast.makeText(this, "Health permissions denied", 0).show();
                return;
            }
            Log.d("HealthConnect", "Result code: " + resultCode);
            Log.d("HealthConnect", "Data: " + (data != null ? data.getExtras() : null));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C10471(null), 3, null);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTestBinding activityTestBindingInflate = ActivityTestBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityTestBindingInflate, "inflate(...)");
        this.binding = activityTestBindingInflate;
        if (activityTestBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTestBindingInflate = null;
        }
        ConstraintLayout root = activityTestBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        this.telephonyHelper = TelephonyHelper.INSTANCE.getInstance(this);
        PermissionUtilKt.requestReadPhoneStatePermission(this, new OnPermissionCallback() { // from class: com.realsil.sdk.bbpro.q7.r
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z) {
                TestActivity.onCreate$lambda$0(this.a, list, z);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        TelephonyHelper telephonyHelper = this.telephonyHelper;
        if (telephonyHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telephonyHelper");
            telephonyHelper = null;
        }
        telephonyHelper.unregisterCallStateListener();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object readStepsByTimeRange(@org.jetbrains.annotations.NotNull androidx.health.connect.client.HealthConnectClient r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.mine.about.TestActivity.readStepsByTimeRange(androidx.health.connect.client.HealthConnectClient, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityTestBinding activityTestBinding = this.binding;
        ActivityTestBinding activityTestBinding2 = null;
        if (activityTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTestBinding = null;
        }
        activityTestBinding.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q7.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TestActivity.setupViews$lambda$3(this.a, view);
            }
        });
        ActivityTestBinding activityTestBinding3 = this.binding;
        if (activityTestBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTestBinding3 = null;
        }
        activityTestBinding3.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q7.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TestActivity.setupViews$lambda$4(this.a, view);
            }
        });
        ActivityTestBinding activityTestBinding4 = this.binding;
        if (activityTestBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTestBinding4 = null;
        }
        activityTestBinding4.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q7.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TestActivity.setupViews$lambda$5(this.a, view);
            }
        });
        ActivityTestBinding activityTestBinding5 = this.binding;
        if (activityTestBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTestBinding5 = null;
        }
        activityTestBinding5.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q7.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TestActivity.setupViews$lambda$6(this.a, view);
            }
        });
        ActivityTestBinding activityTestBinding6 = this.binding;
        if (activityTestBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTestBinding6 = null;
        }
        activityTestBinding6.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q7.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TestActivity.setupViews$lambda$7(this.a, view);
            }
        });
        ActivityTestBinding activityTestBinding7 = this.binding;
        if (activityTestBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTestBinding2 = activityTestBinding7;
        }
        activityTestBinding2.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q7.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TestActivity.setupViews$lambda$8(this.a, view);
            }
        });
    }
}
