package com.qcwireless.smart.ui.home.muslim;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimTargetReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimTargetRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.MuslinEditDialog;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityMuslimGoalV2Binding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimGoalV2Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimGoalV2Activity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "getOpenStateValue", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "text", "setCustomDialog", "(Ljava/lang/String;)V", "saveSettingToCmd", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityMuslimGoalV2Binding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMuslimGoalV2Binding;", "binding", "b", "I", "nTargetNum", "", "c", "Z", "isModify", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimGoalV2Activity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimGoalV2Activity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimGoalV2Activity\n+ 2 CharSequence.kt\nandroidx/core/text/CharSequenceKt\n*L\n1#1,177:1\n28#2:178\n*S KotlinDebug\n*F\n+ 1 MuslimGoalV2Activity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimGoalV2Activity\n*L\n110#1:178\n*E\n"})
public final class MuslimGoalV2Activity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMuslimGoalV2Binding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int nTargetNum;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isModify;

    private final int getOpenStateValue() {
        ActivityMuslimGoalV2Binding activityMuslimGoalV2Binding = this.binding;
        if (activityMuslimGoalV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimGoalV2Binding = null;
        }
        byte b = activityMuslimGoalV2Binding.d.isChecked() ? (byte) 1 : (byte) 0;
        if (activityMuslimGoalV2Binding.c.isChecked()) {
            b = (byte) (b | 2);
        }
        if (activityMuslimGoalV2Binding.e.isChecked()) {
            b = (byte) (b | 4);
        }
        XLog.i("open:" + ((int) b));
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveSettingToCmd$lambda$7(MuslimGoalV2Activity this$0, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(muslimTargetRsp));
        this$0.dismissLoadingDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomDialog$lambda$6(MuslimGoalV2Activity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        ActivityMuslimGoalV2Binding activityMuslimGoalV2Binding = null;
        if (str.length() <= 0 || str.length() > 6) {
            String string = this$0.getString(R.string.qc_muslim_80);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        if (TextUtils.isDigitsOnly(str)) {
            int i = Integer.parseInt(str);
            if (10 > i || i >= 65001) {
                String string2 = this$0.getString(R.string.qc_muslim_80);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
                return;
            }
            ActivityMuslimGoalV2Binding activityMuslimGoalV2Binding2 = this$0.binding;
            if (activityMuslimGoalV2Binding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMuslimGoalV2Binding = activityMuslimGoalV2Binding2;
            }
            activityMuslimGoalV2Binding.m.setText(str + "*N");
            this$0.nTargetNum = i;
            this$0.saveSettingToCmd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$0(MuslimGoalV2Activity this$0, ActivityMuslimGoalV2Binding this_run, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        XLog.i(new Gson().toJson(muslimTargetRsp));
        int i = muslimTargetRsp.getnTargetNum();
        this$0.nTargetNum = i;
        this_run.m.setText(i + "*N");
        ActivityMuslimGoalV2Binding activityMuslimGoalV2Binding = this$0.binding;
        ActivityMuslimGoalV2Binding activityMuslimGoalV2Binding2 = null;
        if (activityMuslimGoalV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimGoalV2Binding = null;
        }
        activityMuslimGoalV2Binding.e.setChecked(muslimTargetRsp.isnIsOpen());
        ActivityMuslimGoalV2Binding activityMuslimGoalV2Binding3 = this$0.binding;
        if (activityMuslimGoalV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimGoalV2Binding3 = null;
        }
        activityMuslimGoalV2Binding3.d.setChecked(muslimTargetRsp.isThreeIsOpen());
        ActivityMuslimGoalV2Binding activityMuslimGoalV2Binding4 = this$0.binding;
        if (activityMuslimGoalV2Binding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMuslimGoalV2Binding2 = activityMuslimGoalV2Binding4;
        }
        activityMuslimGoalV2Binding2.c.setChecked(muslimTargetRsp.isHundredIsOpen());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$1(MuslimGoalV2Activity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setCustomDialog(String.valueOf(this$0.nTargetNum));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$2(MuslimGoalV2Activity this$0, ActivityMuslimGoalV2Binding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (z && this$0.nTargetNum == 0) {
            String string = this$0.getString(R.string.qc_muslim_79);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            this_run.e.setChecked(false);
            return;
        }
        if (z) {
            this_run.d.setChecked(false);
            this_run.c.setChecked(false);
        } else if (!this_run.d.isChecked() && !this_run.c.isChecked()) {
            String string2 = this$0.getString(R.string.qc_muslim_78);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
            this_run.e.setChecked(true);
            return;
        }
        this$0.saveSettingToCmd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$3(ActivityMuslimGoalV2Binding this_run, MuslimGoalV2Activity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            this_run.e.setChecked(false);
        } else if (!this_run.e.isChecked() && !this_run.c.isChecked()) {
            String string = this$0.getString(R.string.qc_muslim_78);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            this_run.d.setChecked(true);
            return;
        }
        this$0.saveSettingToCmd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$4(ActivityMuslimGoalV2Binding this_run, MuslimGoalV2Activity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            this_run.e.setChecked(false);
        } else if (!this_run.e.isChecked() && !this_run.d.isChecked()) {
            String string = this$0.getString(R.string.qc_muslim_78);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            this_run.d.setChecked(true);
            return;
        }
        this$0.saveSettingToCmd();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMuslimGoalV2Binding activityMuslimGoalV2BindingInflate = ActivityMuslimGoalV2Binding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMuslimGoalV2BindingInflate, "inflate(...)");
        this.binding = activityMuslimGoalV2BindingInflate;
        if (activityMuslimGoalV2BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimGoalV2BindingInflate = null;
        }
        ConstraintLayout root = activityMuslimGoalV2BindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() {
        /*
            r4 = this;
            super.onDestroy()
            boolean r0 = r4.isModify
            if (r0 == 0) goto L53
            com.qcwireless.smart.databinding.ActivityMuslimGoalV2Binding r0 = r4.binding
            if (r0 != 0) goto L11
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L11:
            com.qcwireless.smart.ui.base.view.QSwitchCompat r1 = r0.d
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto L23
            com.qcwireless.smart.ui.base.view.QSwitchCompat r1 = r0.c
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto L23
            r0 = 2
            goto L45
        L23:
            com.qcwireless.smart.ui.base.view.QSwitchCompat r1 = r0.d
            boolean r1 = r1.isChecked()
            r2 = 0
            if (r1 == 0) goto L2e
        L2c:
            r0 = r2
            goto L45
        L2e:
            com.qcwireless.smart.ui.base.view.QSwitchCompat r1 = r0.c
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto L38
            r0 = 1
            goto L45
        L38:
            com.qcwireless.smart.ui.base.view.QSwitchCompat r0 = r0.e
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L2c
            int r0 = r4.nTargetNum
            if (r0 == 0) goto L2c
            r0 = 3
        L45:
            org.greenrobot.eventbus.EventBus r1 = org.greenrobot.eventbus.EventBus.getDefault()
            com.qcwireless.smart.ui.home.muslim.bean.RefreshGoalEvent r2 = new com.qcwireless.smart.ui.home.muslim.bean.RefreshGoalEvent
            int r3 = r4.nTargetNum
            r2.<init>(r0, r3)
            r1.post(r2)
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.muslim.MuslimGoalV2Activity.onDestroy():void");
    }

    public final void saveSettingToCmd() {
        this.isModify = true;
        showLoadingDialog();
        CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(false, this.nTargetNum, getOpenStateValue()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.q0
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimGoalV2Activity.saveSettingToCmd$lambda$7(this.a, (MuslimTargetRsp) baseRspCmd);
            }
        });
    }

    public final void setCustomDialog(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        MuslinEditDialog muslinEditDialog = new MuslinEditDialog(this, text);
        muslinEditDialog.setOnTextConfirmListener(new MuslinEditDialog.OnTextConfirmListener() { // from class: com.realsil.sdk.bbpro.s6.r0
            @Override // com.qcwireless.smart.base.dialog.MuslinEditDialog.OnTextConfirmListener
            public final void OnConfirm(String str) {
                MuslimGoalV2Activity.setCustomDialog$lambda$6(this.a, str);
            }
        });
        muslinEditDialog.show();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityMuslimGoalV2Binding activityMuslimGoalV2Binding = this.binding;
        if (activityMuslimGoalV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimGoalV2Binding = null;
        }
        CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(true, 0, 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.s0
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimGoalV2Activity.setupViews$lambda$5$lambda$0(this.a, activityMuslimGoalV2Binding, (MuslimTargetRsp) baseRspCmd);
            }
        });
        activityMuslimGoalV2Binding.g.h.setText(getString(R.string.ring_text_mine_24));
        activityMuslimGoalV2Binding.f.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimGoalV2Activity.setupViews$lambda$5$lambda$1(this.a, view);
            }
        });
        activityMuslimGoalV2Binding.e.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.s6.u0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MuslimGoalV2Activity.setupViews$lambda$5$lambda$2(this.a, activityMuslimGoalV2Binding, compoundButton, z);
            }
        });
        activityMuslimGoalV2Binding.d.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.s6.v0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MuslimGoalV2Activity.setupViews$lambda$5$lambda$3(activityMuslimGoalV2Binding, this, compoundButton, z);
            }
        });
        activityMuslimGoalV2Binding.c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.s6.w0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MuslimGoalV2Activity.setupViews$lambda$5$lambda$4(activityMuslimGoalV2Binding, this, compoundButton, z);
            }
        });
    }
}
