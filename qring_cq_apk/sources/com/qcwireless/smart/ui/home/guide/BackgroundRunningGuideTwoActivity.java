package com.qcwireless.smart.ui.home.guide;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityBackgroundRunningGuideTwoBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.guide.BackgroundRunningGuideTwoActivity;
import com.qcwireless.smart.ui.mine.guide.GuideActivity;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J)\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u00060 R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/ui/home/guide/BackgroundRunningGuideTwoActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "doRefresh", "", "type", "showSelectDialog", "(I)V", "showNotificationDialog", "", "isNotificationListenerEnabled", "()Z", "openBatteryWhiteList", "checkPermission", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/databinding/ActivityBackgroundRunningGuideTwoBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityBackgroundRunningGuideTwoBinding;", "binding", "Lcom/qcwireless/smart/ui/home/guide/BackgroundRunningGuideTwoActivity$MyRunnable;", "b", "Lcom/qcwireless/smart/ui/home/guide/BackgroundRunningGuideTwoActivity$MyRunnable;", "myRunnable", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "handler", "MyRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackgroundRunningGuideTwoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackgroundRunningGuideTwoActivity.kt\ncom/qcwireless/smart/ui/home/guide/BackgroundRunningGuideTwoActivity\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,260:1\n37#2,2:261\n*S KotlinDebug\n*F\n+ 1 BackgroundRunningGuideTwoActivity.kt\ncom/qcwireless/smart/ui/home/guide/BackgroundRunningGuideTwoActivity\n*L\n219#1:261,2\n*E\n"})
public final class BackgroundRunningGuideTwoActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityBackgroundRunningGuideTwoBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MyRunnable myRunnable = new MyRunnable();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/guide/BackgroundRunningGuideTwoActivity$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/guide/BackgroundRunningGuideTwoActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding = null;
            if (BackgroundRunningGuideTwoActivity.this.checkPermission()) {
                ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding2 = BackgroundRunningGuideTwoActivity.this.binding;
                if (activityBackgroundRunningGuideTwoBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityBackgroundRunningGuideTwoBinding2 = null;
                }
                activityBackgroundRunningGuideTwoBinding2.t.setText(R.string.qc_text_411);
                ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding3 = BackgroundRunningGuideTwoActivity.this.binding;
                if (activityBackgroundRunningGuideTwoBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityBackgroundRunningGuideTwoBinding = activityBackgroundRunningGuideTwoBinding3;
                }
                activityBackgroundRunningGuideTwoBinding.t.setBackgroundResource(R.drawable.bg_corners_bg_text_1);
                return;
            }
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding4 = BackgroundRunningGuideTwoActivity.this.binding;
            if (activityBackgroundRunningGuideTwoBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBackgroundRunningGuideTwoBinding4 = null;
            }
            activityBackgroundRunningGuideTwoBinding4.t.setText(R.string.qc_text_410);
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding5 = BackgroundRunningGuideTwoActivity.this.binding;
            if (activityBackgroundRunningGuideTwoBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBackgroundRunningGuideTwoBinding = activityBackgroundRunningGuideTwoBinding5;
            }
            activityBackgroundRunningGuideTwoBinding.t.setBackgroundResource(R.drawable.bg_corners_bg_text_2);
        }
    }

    public BackgroundRunningGuideTwoActivity() {
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.guide.BackgroundRunningGuideTwoActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkPermission() {
        Object systemService = getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isIgnoringBatteryOptimizations(getPackageName());
    }

    private final void doRefresh() {
        ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding = this.binding;
        if (activityBackgroundRunningGuideTwoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBackgroundRunningGuideTwoBinding = null;
        }
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getWarmingAutoStart()) {
            activityBackgroundRunningGuideTwoBinding.q.setText(R.string.qc_text_411);
            activityBackgroundRunningGuideTwoBinding.q.setBackgroundResource(R.drawable.bg_corners_bg_text_1);
        } else {
            activityBackgroundRunningGuideTwoBinding.q.setText(R.string.qc_text_410);
            activityBackgroundRunningGuideTwoBinding.q.setBackgroundResource(R.drawable.bg_corners_bg_text_2);
        }
        if (companion.getInstance().getWarmingLock()) {
            activityBackgroundRunningGuideTwoBinding.r.setText(R.string.qc_text_411);
            activityBackgroundRunningGuideTwoBinding.r.setBackgroundResource(R.drawable.bg_corners_bg_text_1);
        } else {
            activityBackgroundRunningGuideTwoBinding.r.setText(R.string.qc_text_410);
            activityBackgroundRunningGuideTwoBinding.r.setBackgroundResource(R.drawable.bg_corners_bg_text_2);
        }
        if (companion.getInstance().getWarmingBatteryAllow()) {
            activityBackgroundRunningGuideTwoBinding.s.setText(R.string.qc_text_411);
            activityBackgroundRunningGuideTwoBinding.s.setBackgroundResource(R.drawable.bg_corners_bg_text_1);
        } else {
            activityBackgroundRunningGuideTwoBinding.s.setText(R.string.qc_text_410);
            activityBackgroundRunningGuideTwoBinding.s.setBackgroundResource(R.drawable.bg_corners_bg_text_2);
        }
    }

    private final boolean isNotificationListenerEnabled() {
        QCApplication.Companion companion = QCApplication.INSTANCE;
        String packageName = companion.getCONTEXT().getPackageName();
        String string = Settings.Secure.getString(companion.getCONTEXT().getContentResolver(), "enabled_notification_listeners");
        if (!TextUtils.isEmpty(string)) {
            Intrinsics.checkNotNull(string);
            for (String str : (String[]) new Regex(":").split(string, 0).toArray(new String[0])) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && TextUtils.equals(packageName, componentNameUnflattenFromString.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openBatteryWhiteList() {
        try {
            Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, 888);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.CenterDialog] */
    public final void showNotificationDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_notification);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((CenterDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        ((TextView) contentView.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.m6.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackgroundRunningGuideTwoActivity.showNotificationDialog$lambda$5(objectRef, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showNotificationDialog$lambda$5(Ref.ObjectRef bottomDialog, BackgroundRunningGuideTwoActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((CenterDialog) bottomDialog.element).dismiss();
        try {
            this$0.startActivityForResult(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"), 100);
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showSelectDialog(final int type) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_guide);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_take_photo);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_take_picture);
        ((TextView) contentView.findViewById(R.id.tv_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.m6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackgroundRunningGuideTwoActivity.showSelectDialog$lambda$2(objectRef, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.m6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackgroundRunningGuideTwoActivity.showSelectDialog$lambda$3(objectRef, type, this, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.m6.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackgroundRunningGuideTwoActivity.showSelectDialog$lambda$4(type, objectRef, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showSelectDialog$lambda$2(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showSelectDialog$lambda$3(Ref.ObjectRef bottomDialog, int i, BackgroundRunningGuideTwoActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((BottomDialog) bottomDialog.element).dismiss();
        if (i == 2) {
            UserConfig.INSTANCE.getInstance().setWarmingAutoStart(false);
        } else if (i == 3) {
            UserConfig.INSTANCE.getInstance().setWarmingLock(false);
        } else if (i == 4) {
            UserConfig.INSTANCE.getInstance().setWarmingBatteryAllow(false);
        }
        UserConfig.INSTANCE.getInstance().save();
        this$0.doRefresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showSelectDialog$lambda$4(int i, Ref.ObjectRef bottomDialog, BackgroundRunningGuideTwoActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == 2) {
            UserConfig.INSTANCE.getInstance().setWarmingAutoStart(true);
        } else if (i == 3) {
            UserConfig.INSTANCE.getInstance().setWarmingLock(true);
        } else if (i == 4) {
            UserConfig.INSTANCE.getInstance().setWarmingBatteryAllow(true);
        }
        UserConfig.INSTANCE.getInstance().save();
        ((BottomDialog) bottomDialog.element).dismiss();
        this$0.doRefresh();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.handler.removeCallbacks(this.myRunnable);
        this.handler.postDelayed(this.myRunnable, 3000L);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBindingInflate = ActivityBackgroundRunningGuideTwoBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityBackgroundRunningGuideTwoBindingInflate, "inflate(...)");
        this.binding = activityBackgroundRunningGuideTwoBindingInflate;
        if (activityBackgroundRunningGuideTwoBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBackgroundRunningGuideTwoBindingInflate = null;
        }
        ConstraintLayout root = activityBackgroundRunningGuideTwoBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding = null;
        if (isNotificationListenerEnabled()) {
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding2 = this.binding;
            if (activityBackgroundRunningGuideTwoBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBackgroundRunningGuideTwoBinding2 = null;
            }
            activityBackgroundRunningGuideTwoBinding2.p.setText(R.string.qc_text_411);
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding3 = this.binding;
            if (activityBackgroundRunningGuideTwoBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBackgroundRunningGuideTwoBinding3 = null;
            }
            activityBackgroundRunningGuideTwoBinding3.p.setBackgroundResource(R.drawable.bg_corners_bg_text_1);
        } else {
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding4 = this.binding;
            if (activityBackgroundRunningGuideTwoBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBackgroundRunningGuideTwoBinding4 = null;
            }
            activityBackgroundRunningGuideTwoBinding4.p.setText(R.string.qc_text_410);
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding5 = this.binding;
            if (activityBackgroundRunningGuideTwoBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBackgroundRunningGuideTwoBinding5 = null;
            }
            activityBackgroundRunningGuideTwoBinding5.p.setBackgroundResource(R.drawable.bg_corners_bg_text_2);
        }
        if (checkPermission()) {
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding6 = this.binding;
            if (activityBackgroundRunningGuideTwoBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBackgroundRunningGuideTwoBinding6 = null;
            }
            activityBackgroundRunningGuideTwoBinding6.t.setText(R.string.qc_text_411);
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding7 = this.binding;
            if (activityBackgroundRunningGuideTwoBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBackgroundRunningGuideTwoBinding = activityBackgroundRunningGuideTwoBinding7;
            }
            activityBackgroundRunningGuideTwoBinding.t.setBackgroundResource(R.drawable.bg_corners_bg_text_1);
        } else {
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding8 = this.binding;
            if (activityBackgroundRunningGuideTwoBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityBackgroundRunningGuideTwoBinding8 = null;
            }
            activityBackgroundRunningGuideTwoBinding8.t.setText(R.string.qc_text_410);
            ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding9 = this.binding;
            if (activityBackgroundRunningGuideTwoBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityBackgroundRunningGuideTwoBinding = activityBackgroundRunningGuideTwoBinding9;
            }
            activityBackgroundRunningGuideTwoBinding.t.setBackgroundResource(R.drawable.bg_corners_bg_text_2);
        }
        this.handler.removeCallbacks(this.myRunnable);
        this.handler.postDelayed(this.myRunnable, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityBackgroundRunningGuideTwoBinding activityBackgroundRunningGuideTwoBinding = this.binding;
        if (activityBackgroundRunningGuideTwoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityBackgroundRunningGuideTwoBinding = null;
        }
        activityBackgroundRunningGuideTwoBinding.g.h.setText(getString(R.string.qc_text_247));
        GlobalKt.setOnClickListener(new View[]{activityBackgroundRunningGuideTwoBinding.p, activityBackgroundRunningGuideTwoBinding.q, activityBackgroundRunningGuideTwoBinding.r, activityBackgroundRunningGuideTwoBinding.s, activityBackgroundRunningGuideTwoBinding.t, activityBackgroundRunningGuideTwoBinding.b, activityBackgroundRunningGuideTwoBinding.f, activityBackgroundRunningGuideTwoBinding.c, activityBackgroundRunningGuideTwoBinding.d, activityBackgroundRunningGuideTwoBinding.e}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.guide.BackgroundRunningGuideTwoActivity$setupViews$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.b) ? true : Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.p)) {
                    this.showNotificationDialog();
                    return;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.q)) {
                    this.showSelectDialog(2);
                    return;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.r)) {
                    this.showSelectDialog(3);
                    return;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.s)) {
                    this.showSelectDialog(4);
                    return;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.t) ? true : Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.f)) {
                    if (this.checkPermission()) {
                        return;
                    }
                    this.openBatteryWhiteList();
                    return;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.c) ? true : Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.d) ? true : Intrinsics.areEqual(setOnClickListener, activityBackgroundRunningGuideTwoBinding.e)) {
                    BackgroundRunningGuideTwoActivity backgroundRunningGuideTwoActivity = this;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(backgroundRunningGuideTwoActivity, (Class<?>) GuideActivity.class);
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
                    backgroundRunningGuideTwoActivity.startActivity(intent);
                }
            }
        });
        doRefresh();
    }
}
