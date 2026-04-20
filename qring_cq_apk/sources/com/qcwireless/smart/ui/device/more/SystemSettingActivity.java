package com.qcwireless.smart.ui.device.more;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.RestoreKeyReq;
import com.oudmon.ble.base.communication.req.SimpleKeyPowerOffReq;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.ActivitySystemSettingBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.watch.DeviceCmdInit;
import com.qcwireless.smart.ui.device.more.SystemSettingActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/SystemSettingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "showRestartDialog", "showRestart2Dialog", "showFactoryDialog", "Lcom/qcwireless/smart/databinding/ActivitySystemSettingBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivitySystemSettingBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSystemSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemSettingActivity.kt\ncom/qcwireless/smart/ui/device/more/SystemSettingActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,153:1\n262#2,2:154\n*S KotlinDebug\n*F\n+ 1 SystemSettingActivity.kt\ncom/qcwireless/smart/ui/device/more/SystemSettingActivity\n*L\n59#1:154,2\n*E\n"})
public final class SystemSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivitySystemSettingBinding binding;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showFactoryDialog$lambda$5(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showFactoryDialog$lambda$6(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setMuslimDefaultTarget(3000);
        companion.getInstance().setMuslimCustomTarget(3000);
        companion.getInstance().setMuslimUserTarget(true);
        companion.getInstance().save();
        CommandHandle.getInstance().executeReqCmdNoCallback(new RestoreKeyReq((byte) -1));
        BloodSugarRepository.INSTANCE.getGetInstance().deleteData();
        BloodOxygenRepository.INSTANCE.getGetInstance().deleteData();
        HeartRateDetailRepository.INSTANCE.getGetInstance().deleteData();
        BloodPressureRepository.INSTANCE.getGetInstance().deleteData();
        PressureRepository.INSTANCE.getGetInstance().deleteData();
        HRVRepository.INSTANCE.getGetInstance().deleteData();
        MuslimRepository.INSTANCE.getGetInstance().deleteData();
        TemperatureRepository.INSTANCE.getGetInstance().deleteData();
        DeviceCmdInit.Companion companion2 = DeviceCmdInit.INSTANCE;
        DeviceSetting deviceSetting = companion2.getGetInstance().getDeviceSetting();
        deviceSetting.setOpen(2);
        deviceSetting.setDisturbSwitch(false);
        deviceSetting.getAlarmList().clear();
        deviceSetting.setMetricUnit(0);
        deviceSetting.setCallSwitch(true);
        companion2.getGetInstance().saveDeviceSetting(deviceSetting);
        XLog.i("-----factory");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showRestart2Dialog$lambda$3(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showRestart2Dialog$lambda$4(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        CommandHandle.getInstance().executeReqCmdNoCallback(new SimpleKeyReq((byte) 8));
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showRestartDialog$lambda$1(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showRestartDialog$lambda$2(Ref.ObjectRef bottomDialog, View view) {
        Intrinsics.checkNotNullParameter(bottomDialog, "$bottomDialog");
        CommandHandle.getInstance().executeReqCmdNoCallback(new SimpleKeyPowerOffReq());
        ((BottomDialog) bottomDialog.element).dismiss();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySystemSettingBinding activitySystemSettingBindingInflate = ActivitySystemSettingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySystemSettingBindingInflate, "inflate(...)");
        this.binding = activitySystemSettingBindingInflate;
        if (activitySystemSettingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySystemSettingBindingInflate = null;
        }
        ConstraintLayout root = activitySystemSettingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivitySystemSettingBinding activitySystemSettingBinding = this.binding;
        if (activitySystemSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySystemSettingBinding = null;
        }
        activitySystemSettingBinding.e.h.setText(getString(R.string.qc_text_6666015));
        activitySystemSettingBinding.c.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.more.SystemSettingActivity$setupViews$1$1
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showRestartDialog();
            }
        });
        activitySystemSettingBinding.b.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.more.SystemSettingActivity$setupViews$1$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showFactoryDialog();
            }
        });
        QSettingItem qcMoreRestart2 = activitySystemSettingBinding.d;
        Intrinsics.checkNotNullExpressionValue(qcMoreRestart2, "qcMoreRestart2");
        qcMoreRestart2.setVisibility(UserConfig.INSTANCE.getInstance().getIsBindBand() ? 0 : 8);
        activitySystemSettingBinding.d.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.more.SystemSettingActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showRestart2Dialog();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showFactoryDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_factory);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemSettingActivity.showFactoryDialog$lambda$5(objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemSettingActivity.showFactoryDialog$lambda$6(objectRef, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showRestart2Dialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_restart);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_title);
        TextView textView3 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        TextView textView4 = (TextView) contentView.findViewById(R.id.tv_content);
        textView2.setText(getString(R.string.qc_text_42));
        textView4.setText(getString(R.string.qc_text_72));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemSettingActivity.showRestart2Dialog$lambda$3(objectRef, view);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemSettingActivity.showRestart2Dialog$lambda$4(objectRef, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.qcwireless.smart.base.dialog.BottomDialog] */
    public final void showRestartDialog() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_restart);
        ?? Create = builder.create();
        objectRef.element = Create;
        Create.show();
        View contentView = ((BottomDialog) objectRef.element).getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemSettingActivity.showRestartDialog$lambda$1(objectRef, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.r5.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemSettingActivity.showRestartDialog$lambda$2(objectRef, view);
            }
        });
    }
}
