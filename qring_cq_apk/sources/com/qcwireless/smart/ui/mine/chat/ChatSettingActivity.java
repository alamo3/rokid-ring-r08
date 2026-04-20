package com.qcwireless.smart.ui.mine.chat;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.location.LocationConst;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityChatSettingBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.mine.chat.ChatSettingActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/ChatSettingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "showCleanDialog", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityChatSettingBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityChatSettingBinding;", "binding", "", "b", "I", "type", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ChatSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityChatSettingBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int type = 100;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(CompoundButton compoundButton, boolean z) {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setDisturbFlag(z);
        companion.getInstance().save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(ChatSettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (NetWorkUtils.INSTANCE.isNetworkAvailable(this$0)) {
            this$0.showCleanDialog();
            return;
        }
        String string = this$0.getString(R.string.qc_text_223);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    private final void showCleanDialog() {
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_clean_chat);
        final BottomDialog bottomDialogCreate = builder.create();
        bottomDialogCreate.show();
        View contentView = bottomDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomDialogCreate.dismiss();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSettingActivity.showCleanDialog$lambda$3(bottomDialogCreate, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCleanDialog$lambda$3(BottomDialog bottomDialog, ChatSettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        bottomDialog.dismiss();
        this$0.showLoadingDialog();
        this$0.type = LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new ChatSettingActivity$showCleanDialog$2$1(this$0, null), 3, null);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityChatSettingBinding activityChatSettingBindingInflate = ActivityChatSettingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityChatSettingBindingInflate, "inflate(...)");
        this.binding = activityChatSettingBindingInflate;
        if (activityChatSettingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatSettingBindingInflate = null;
        }
        ConstraintLayout root = activityChatSettingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        setResult(this.type);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityChatSettingBinding activityChatSettingBinding = this.binding;
        ActivityChatSettingBinding activityChatSettingBinding2 = null;
        if (activityChatSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatSettingBinding = null;
        }
        activityChatSettingBinding.f.h.setText(getString(R.string.ring_text_mine_124));
        ActivityChatSettingBinding activityChatSettingBinding3 = this.binding;
        if (activityChatSettingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatSettingBinding3 = null;
        }
        activityChatSettingBinding3.e.setChecked(UserConfig.INSTANCE.getInstance().getDisturbFlag());
        ActivityChatSettingBinding activityChatSettingBinding4 = this.binding;
        if (activityChatSettingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatSettingBinding4 = null;
        }
        activityChatSettingBinding4.e.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.s7.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ChatSettingActivity.setupViews$lambda$0(compoundButton, z);
            }
        });
        ActivityChatSettingBinding activityChatSettingBinding5 = this.binding;
        if (activityChatSettingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatSettingBinding2 = activityChatSettingBinding5;
        }
        activityChatSettingBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s7.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSettingActivity.setupViews$lambda$1(this.a, view);
            }
        });
    }
}
