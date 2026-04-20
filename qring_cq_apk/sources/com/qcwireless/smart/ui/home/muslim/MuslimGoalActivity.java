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
import com.qcwireless.smart.base.event.MuslimTargetDataEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityMuslimGoalBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.QSwitchCompat;
import com.qcwireless.smart.ui.home.muslim.MuslimGoalActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimGoalActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "text", "setCustomDialog", "(Ljava/lang/String;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityMuslimGoalBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMuslimGoalBinding;", "binding", "", "b", "Ljava/util/List;", "muslimList", "", "c", "I", "deviceTarget", "", "d", "Z", "targetEnable", "e", "deviceSupport", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimGoalActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimGoalActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimGoalActivity\n+ 2 CharSequence.kt\nandroidx/core/text/CharSequenceKt\n*L\n1#1,169:1\n28#2:170\n*S KotlinDebug\n*F\n+ 1 MuslimGoalActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimGoalActivity\n*L\n133#1:170\n*E\n"})
public final class MuslimGoalActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMuslimGoalBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List muslimList = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int deviceTarget = 3000;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean targetEnable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean deviceSupport;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomDialog$lambda$4(MuslimGoalActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        ActivityMuslimGoalBinding activityMuslimGoalBinding = null;
        if (str.length() <= 0 || str.length() > 6) {
            String string = this$0.getString(R.string.ring_text_mine_26);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        if (TextUtils.isDigitsOnly(str)) {
            int i = Integer.parseInt(str);
            if (1 > i || i >= 65001) {
                String string2 = this$0.getString(R.string.ring_text_mine_26);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                GlobalKt.showToast$default(string2, 0, 1, null);
                return;
            }
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setMuslimCustomTarget(Integer.parseInt(str));
            companion.getInstance().setMuslimDefaultTarget(Integer.parseInt(str));
            ActivityMuslimGoalBinding activityMuslimGoalBinding2 = this$0.binding;
            if (activityMuslimGoalBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMuslimGoalBinding = activityMuslimGoalBinding2;
            }
            activityMuslimGoalBinding.k.setText(str);
            int i2 = Integer.parseInt(str);
            this$0.deviceTarget = i2;
            XLog.i(i2 + "----" + this$0.deviceSupport);
            if (this$0.deviceSupport) {
                CommandHandle.getInstance().executeReqCmdNoCallback(new MuslimTargetReq(this$0.deviceTarget, this$0.targetEnable));
            } else {
                CommandHandle.getInstance().executeReqCmdNoCallback(new MuslimTargetReq(this$0.deviceTarget));
            }
            companion.getInstance().setMuslimNotification("");
            companion.getInstance().save();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$0(MuslimGoalActivity this$0, ActivityMuslimGoalBinding this_run, MuslimTargetRsp muslimTargetRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        XLog.i(new Gson().toJson(muslimTargetRsp));
        if (muslimTargetRsp.getMuslimTarget() == 0) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setMuslimCustomTarget(3000);
            companion.getInstance().setMuslimDefaultTarget(3000);
            companion.getInstance().save();
        } else {
            this$0.deviceTarget = muslimTargetRsp.getMuslimTarget();
            UserConfig.Companion companion2 = UserConfig.INSTANCE;
            companion2.getInstance().setMuslimDefaultTarget(muslimTargetRsp.getMuslimTarget());
            companion2.getInstance().setMuslimCustomTarget(muslimTargetRsp.getMuslimTarget());
            companion2.getInstance().save();
        }
        if (muslimTargetRsp.isMuslimTargetEnable() > 0) {
            this$0.deviceSupport = true;
            this$0.targetEnable = muslimTargetRsp.isMuslimTargetEnable() == 1;
            this_run.c.setChecked(muslimTargetRsp.isMuslimTargetEnable() == 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$1(MuslimGoalActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setCustomDialog(String.valueOf(UserConfig.INSTANCE.getInstance().getMuslimCustomTarget()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$2(MuslimGoalActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setMuslimUserTarget(z);
        companion.getInstance().save();
        XLog.i(Boolean.valueOf(z));
        if (!this$0.deviceSupport) {
            CommandHandle.getInstance().executeReqCmdNoCallback(new MuslimTargetReq(this$0.deviceTarget));
        } else {
            this$0.targetEnable = z;
            CommandHandle.getInstance().executeReqCmdNoCallback(new MuslimTargetReq(this$0.deviceTarget, z));
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMuslimGoalBinding activityMuslimGoalBindingInflate = ActivityMuslimGoalBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMuslimGoalBindingInflate, "inflate(...)");
        this.binding = activityMuslimGoalBindingInflate;
        if (activityMuslimGoalBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimGoalBindingInflate = null;
        }
        ConstraintLayout root = activityMuslimGoalBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().post(new MuslimTargetDataEvent());
    }

    public final void setCustomDialog(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        MuslinEditDialog muslinEditDialog = new MuslinEditDialog(this, text);
        muslinEditDialog.setOnTextConfirmListener(new MuslinEditDialog.OnTextConfirmListener() { // from class: com.realsil.sdk.bbpro.s6.c0
            @Override // com.qcwireless.smart.base.dialog.MuslinEditDialog.OnTextConfirmListener
            public final void OnConfirm(String str) {
                MuslimGoalActivity.setCustomDialog$lambda$4(this.a, str);
            }
        });
        muslinEditDialog.show();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityMuslimGoalBinding activityMuslimGoalBinding = this.binding;
        if (activityMuslimGoalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimGoalBinding = null;
        }
        CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.z
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimGoalActivity.setupViews$lambda$3$lambda$0(this.a, activityMuslimGoalBinding, (MuslimTargetRsp) baseRspCmd);
            }
        });
        activityMuslimGoalBinding.f.h.setText(getString(R.string.ring_text_mine_24));
        QSwitchCompat qSwitchCompat = activityMuslimGoalBinding.c;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        qSwitchCompat.setChecked(companion.getInstance().getMuslimUserTarget());
        activityMuslimGoalBinding.j.setText(String.valueOf(companion.getInstance().getMuslimDefaultTarget()));
        activityMuslimGoalBinding.k.setText(String.valueOf(companion.getInstance().getMuslimCustomTarget()));
        activityMuslimGoalBinding.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimGoalActivity.setupViews$lambda$3$lambda$1(this.a, view);
            }
        });
        activityMuslimGoalBinding.c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.s6.b0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MuslimGoalActivity.setupViews$lambda$3$lambda$2(this.a, compoundButton, z);
            }
        });
        int i = 3000;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(3000, 30000, 1000);
        if (3000 > progressionLastElement) {
            return;
        }
        while (true) {
            this.muslimList.add(String.valueOf(i));
            if (i == progressionLastElement) {
                return;
            } else {
                i += 1000;
            }
        }
    }
}
