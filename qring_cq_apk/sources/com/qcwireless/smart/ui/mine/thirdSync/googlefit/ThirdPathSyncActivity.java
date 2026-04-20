package com.qcwireless.smart.ui.mine.thirdSync.googlefit;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.android.gms.common.internal.ImagesContract;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CommonDialog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityThirdPathSyncBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.mine.privacy.WebActivity;
import com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync;
import com.qcwireless.smart.ui.mine.thirdSync.googlefit.ThirdPathSyncActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR,\u0010!\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R1\u0010(\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\f #*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e0\u001e0\"8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/ui/mine/thirdSync/googlefit/ThirdPathSyncActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "openHealthConnectApp", "Landroid/content/Context;", "context", "", "checkApk", "(Landroid/content/Context;)Z", "checkInstall", "", "getHelpUrl", "()Ljava/lang/String;", "requestHealthPermissions", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/databinding/ActivityThirdPathSyncBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityThirdPathSyncBinding;", "binding", "b", "Z", "isClickSwitch", "Landroidx/activity/result/contract/ActivityResultContract;", "", "c", "Landroidx/activity/result/contract/ActivityResultContract;", "requestPermissionActivityContract", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "d", "Landroidx/activity/result/ActivityResultLauncher;", "getRequestPermissions", "()Landroidx/activity/result/ActivityResultLauncher;", "requestPermissions", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThirdPathSyncActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdPathSyncActivity.kt\ncom/qcwireless/smart/ui/mine/thirdSync/googlefit/ThirdPathSyncActivity\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n16#2,9:259\n25#2,2:269\n86#2,38:271\n27#2:309\n1#3:268\n*S KotlinDebug\n*F\n+ 1 ThirdPathSyncActivity.kt\ncom/qcwireless/smart/ui/mine/thirdSync/googlefit/ThirdPathSyncActivity\n*L\n159#1:259,9\n159#1:269,2\n159#1:271,38\n159#1:309\n159#1:268\n*E\n"})
public final class ThirdPathSyncActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityThirdPathSyncBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isClickSwitch;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ActivityResultContract requestPermissionActivityContract;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ActivityResultLauncher requestPermissions;

    public ThirdPathSyncActivity() {
        ActivityResultContract activityResultContractCreateRequestPermissionResultContract$default = PermissionController.Companion.createRequestPermissionResultContract$default(PermissionController.INSTANCE, null, 1, null);
        this.requestPermissionActivityContract = activityResultContractCreateRequestPermissionResultContract$default;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(activityResultContractCreateRequestPermissionResultContract$default, new ActivityResultCallback() { // from class: com.realsil.sdk.bbpro.c8.c
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ThirdPathSyncActivity.requestPermissions$lambda$0(this.a, (Set) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissions = activityResultLauncherRegisterForActivityResult;
    }

    private final boolean checkApk(Context context) {
        return HealthConnectClient.INSTANCE.getSdkStatus(context, "com.google.android.apps.healthdata") != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkInstall(Context context) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final String getHelpUrl() {
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNull(language);
        if (StringsKt.contains$default((CharSequence) language, (CharSequence) "de", false, 2, (Object) null)) {
            return "https://api2.qcwxkjvip.com/download/static/ppm/fit_guide.html?lang=de";
        }
        if (!StringsKt.contains$default((CharSequence) language, (CharSequence) "en", false, 2, (Object) null)) {
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "es", false, 2, (Object) null)) {
                return "https://api2.qcwxkjvip.com/download/static/ppm/fit_guide.html?lang=es";
            }
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "fr", false, 2, (Object) null)) {
                return "https://api2.qcwxkjvip.com/download/static/ppm/fit_guide.html?lang=fr";
            }
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "it", false, 2, (Object) null)) {
                return "https://api2.qcwxkjvip.com/download/static/ppm/fit_guide.html?lang=it";
            }
            if (StringsKt.contains$default((CharSequence) language, (CharSequence) "ja", false, 2, (Object) null)) {
                return "https://api2.qcwxkjvip.com/download/static/ppm/fit_guide.html?lang=ja";
            }
        }
        return "https://api2.qcwxkjvip.com/download/static/ppm/fit_guide.html?lang=en";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openHealthConnectApp() {
        Intent intent = new Intent();
        intent.setAction(HealthConnectClient.INSTANCE.getHealthConnectSettingsAction());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestHealthPermissions() {
        this.requestPermissions.launch(GoogleFitSync.INSTANCE.getGetInstance().getPermissions());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissions$lambda$0(final ThirdPathSyncActivity this$0, Set set) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GoogleFitSync.Companion companion = GoogleFitSync.INSTANCE;
        if (set.containsAll(companion.getGetInstance().getPermissions())) {
            if (!this$0.isClickSwitch) {
                if (UserConfig.INSTANCE.getInstance().getGoogleFit()) {
                    companion.getGetInstance().syncGoogleFit();
                    return;
                }
                return;
            } else {
                UserConfig.Companion companion2 = UserConfig.INSTANCE;
                companion2.getInstance().setGoogleFit(true);
                companion2.getInstance().save();
                companion.getGetInstance().syncGoogleFit();
                return;
            }
        }
        UserConfig.Companion companion3 = UserConfig.INSTANCE;
        companion3.getInstance().setGoogleFit(false);
        companion3.getInstance().save();
        CommonDialog.Builder builder = new CommonDialog.Builder();
        String string = this$0.getString(R.string.qc_text_46);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CommonDialog.Builder confirmMessage = builder.setConfirmMessage(string);
        String string2 = this$0.getString(R.string.qc_text_47);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CommonDialog.Builder cancelMessage = confirmMessage.setCancelMessage(string2);
        String string3 = this$0.getString(R.string.health_connect_1);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        CommonDialog commonDialogBuild = cancelMessage.setContent(string3).build();
        commonDialogBuild.show(this$0.getSupportFragmentManager(), "permissions_dialog");
        commonDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.thirdSync.googlefit.ThirdPathSyncActivity$requestPermissions$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.openHealthConnectApp();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$5(ThirdPathSyncActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putString(ImagesContract.URL, this$0.getHelpUrl());
        bundle.putString("web_title", this$0.getString(R.string.qc_help_1));
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) WebActivity.class);
        intent.setFlags(1);
        intent.putExtras(bundle);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$6(ThirdPathSyncActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.isClickSwitch = true;
            if (z) {
                this$0.requestHealthPermissions();
            } else {
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setGoogleFit(false);
                companion.getInstance().save();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public final ActivityResultLauncher<Set<String>> getRequestPermissions() {
        return this.requestPermissions;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityThirdPathSyncBinding activityThirdPathSyncBindingInflate = ActivityThirdPathSyncBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityThirdPathSyncBindingInflate, "inflate(...)");
        this.binding = activityThirdPathSyncBindingInflate;
        if (activityThirdPathSyncBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThirdPathSyncBindingInflate = null;
        }
        ConstraintLayout root = activityThirdPathSyncBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        GoogleFitSync.Companion companion = GoogleFitSync.INSTANCE;
        companion.getGetInstance().init(this);
        MutableLiveData<Boolean> permissionLD = companion.getGetInstance().getPermissionLD();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.mine.thirdSync.googlefit.ThirdPathSyncActivity.onCreate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Intrinsics.checkNotNull(bool);
                ActivityThirdPathSyncBinding activityThirdPathSyncBinding = null;
                if (!bool.booleanValue()) {
                    ActivityThirdPathSyncBinding activityThirdPathSyncBinding2 = ThirdPathSyncActivity.this.binding;
                    if (activityThirdPathSyncBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityThirdPathSyncBinding2 = null;
                    }
                    ViewKt.visible(activityThirdPathSyncBinding2.c);
                    UserConfig.Companion companion2 = UserConfig.INSTANCE;
                    companion2.getInstance().setGoogleFit(false);
                    companion2.getInstance().save();
                    ActivityThirdPathSyncBinding activityThirdPathSyncBinding3 = ThirdPathSyncActivity.this.binding;
                    if (activityThirdPathSyncBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityThirdPathSyncBinding = activityThirdPathSyncBinding3;
                    }
                    activityThirdPathSyncBinding.f.setChecked(false);
                    return;
                }
                ActivityThirdPathSyncBinding activityThirdPathSyncBinding4 = ThirdPathSyncActivity.this.binding;
                if (activityThirdPathSyncBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThirdPathSyncBinding4 = null;
                }
                ViewKt.gone(activityThirdPathSyncBinding4.c);
                if (UserConfig.INSTANCE.getInstance().getGoogleFit()) {
                    ActivityThirdPathSyncBinding activityThirdPathSyncBinding5 = ThirdPathSyncActivity.this.binding;
                    if (activityThirdPathSyncBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityThirdPathSyncBinding = activityThirdPathSyncBinding5;
                    }
                    activityThirdPathSyncBinding.f.setChecked(true);
                    return;
                }
                ActivityThirdPathSyncBinding activityThirdPathSyncBinding6 = ThirdPathSyncActivity.this.binding;
                if (activityThirdPathSyncBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityThirdPathSyncBinding = activityThirdPathSyncBinding6;
                }
                activityThirdPathSyncBinding.f.setChecked(false);
            }
        };
        permissionLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ThirdPathSyncActivity.onCreate$lambda$1(function1, obj);
            }
        });
        MutableLiveData<Boolean> permissionAgainLD = companion.getGetInstance().getPermissionAgainLD();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.mine.thirdSync.googlefit.ThirdPathSyncActivity.onCreate.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    GoogleFitSync.INSTANCE.getGetInstance().syncGoogleFit();
                } else {
                    ThirdPathSyncActivity.this.openHealthConnectApp();
                }
            }
        };
        permissionAgainLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ThirdPathSyncActivity.onCreate$lambda$2(function12, obj);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (checkApk(this)) {
            GoogleFitSync.INSTANCE.getGetInstance().checkPermission();
            return;
        }
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setGoogleFit(false);
        companion.getInstance().save();
        ActivityThirdPathSyncBinding activityThirdPathSyncBinding = this.binding;
        ActivityThirdPathSyncBinding activityThirdPathSyncBinding2 = null;
        if (activityThirdPathSyncBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThirdPathSyncBinding = null;
        }
        activityThirdPathSyncBinding.f.setChecked(false);
        ActivityThirdPathSyncBinding activityThirdPathSyncBinding3 = this.binding;
        if (activityThirdPathSyncBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThirdPathSyncBinding2 = activityThirdPathSyncBinding3;
        }
        ViewKt.visible(activityThirdPathSyncBinding2.c);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityThirdPathSyncBinding activityThirdPathSyncBinding = this.binding;
        ActivityThirdPathSyncBinding activityThirdPathSyncBinding2 = null;
        if (activityThirdPathSyncBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThirdPathSyncBinding = null;
        }
        activityThirdPathSyncBinding.g.h.setText(getString(R.string.qc_text_454));
        activityThirdPathSyncBinding.g.f.setImageResource(R.mipmap.app_desp);
        ViewKt.visible(activityThirdPathSyncBinding.g.f);
        activityThirdPathSyncBinding.g.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.c8.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdPathSyncActivity.setupViews$lambda$7$lambda$5(this.a, view);
            }
        });
        activityThirdPathSyncBinding.h.setText(getString(R.string.qc_text_455, GlobalKt.getAppName(this), GlobalKt.getAppName(this)));
        activityThirdPathSyncBinding.f.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.c8.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ThirdPathSyncActivity.setupViews$lambda$7$lambda$6(this.a, compoundButton, z);
            }
        });
        ActivityThirdPathSyncBinding activityThirdPathSyncBinding3 = this.binding;
        if (activityThirdPathSyncBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityThirdPathSyncBinding3 = null;
        }
        TextView textView = activityThirdPathSyncBinding3.i;
        ActivityThirdPathSyncBinding activityThirdPathSyncBinding4 = this.binding;
        if (activityThirdPathSyncBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityThirdPathSyncBinding2 = activityThirdPathSyncBinding4;
        }
        GlobalKt.setOnClickListener(new View[]{textView, activityThirdPathSyncBinding2.c}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.mine.thirdSync.googlefit.ThirdPathSyncActivity$setupViews$1$3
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
                ActivityThirdPathSyncBinding activityThirdPathSyncBinding5 = this.this$0.binding;
                ActivityThirdPathSyncBinding activityThirdPathSyncBinding6 = null;
                if (activityThirdPathSyncBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityThirdPathSyncBinding5 = null;
                }
                if (!Intrinsics.areEqual(setOnClickListener, activityThirdPathSyncBinding5.i)) {
                    ActivityThirdPathSyncBinding activityThirdPathSyncBinding7 = this.this$0.binding;
                    if (activityThirdPathSyncBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityThirdPathSyncBinding6 = activityThirdPathSyncBinding7;
                    }
                    if (Intrinsics.areEqual(setOnClickListener, activityThirdPathSyncBinding6.c)) {
                        ThirdPathSyncActivity thirdPathSyncActivity = this.this$0;
                        if (thirdPathSyncActivity.checkInstall(thirdPathSyncActivity)) {
                            this.this$0.requestHealthPermissions();
                            return;
                        }
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                ThirdPathSyncActivity thirdPathSyncActivity2 = this.this$0;
                bundle.putString(ImagesContract.URL, thirdPathSyncActivity2.getHelpUrl());
                bundle.putString("web_title", thirdPathSyncActivity2.getString(R.string.qc_help_1));
                ThirdPathSyncActivity thirdPathSyncActivity3 = this.this$0;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(thirdPathSyncActivity3, (Class<?>) WebActivity.class);
                intent.setFlags(1);
                intent.putExtras(bundle);
                for (Pair pair : arrayList) {
                    if (pair != null) {
                        String str = (String) pair.getFirst();
                        Object second = pair.getSecond();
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
                thirdPathSyncActivity3.startActivity(intent);
            }
        });
    }
}
