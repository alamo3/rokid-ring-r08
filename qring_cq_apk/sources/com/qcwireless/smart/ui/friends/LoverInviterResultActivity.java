package com.qcwireless.smart.ui.friends;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityLoverInviterResultBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.friends.LoverInviterResultActivity;
import com.qcwireless.smart.ui.friends.vm.LoverInviteVM;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/friends/LoverInviterResultActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "account", "", "binding", "Lcom/qcwireless/smart/databinding/ActivityLoverInviterResultBinding;", "mInviteType", "", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverInviteVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "isFullScreen", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupViews", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoverInviterResultActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoverInviterResultActivity.kt\ncom/qcwireless/smart/ui/friends/LoverInviterResultActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,54:1\n54#2,3:55\n*S KotlinDebug\n*F\n+ 1 LoverInviterResultActivity.kt\ncom/qcwireless/smart/ui/friends/LoverInviterResultActivity\n*L\n15#1:55,3\n*E\n"})
public final class LoverInviterResultActivity extends BaseActivity {

    @NotNull
    public static final String INVITE_ACCOUNT = "invite_account";

    @NotNull
    public static final String INVITE_TYPE = "invite_type";
    public static final int INVITE_TYPE_FRIENDS = 1;
    public static final int INVITE_TYPE_LOVER = 0;

    @NotNull
    private String account;
    private ActivityLoverInviterResultBinding binding;
    private int mInviteType;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    public LoverInviterResultActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverInviteVM>() { // from class: com.qcwireless.smart.ui.friends.LoverInviterResultActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.LoverInviteVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoverInviteVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LoverInviteVM.class), qualifier, b);
            }
        });
        this.account = "";
    }

    private final LoverInviteVM getMViewModel() {
        return (LoverInviteVM) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(LoverInviterResultActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLoverInviterResultBinding activityLoverInviterResultBindingInflate = ActivityLoverInviterResultBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLoverInviterResultBindingInflate, "inflate(...)");
        this.binding = activityLoverInviterResultBindingInflate;
        if (activityLoverInviterResultBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverInviterResultBindingInflate = null;
        }
        ConstraintLayout root = activityLoverInviterResultBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        this.mInviteType = getIntent().getIntExtra("invite_type", 0);
        ActivityLoverInviterResultBinding activityLoverInviterResultBinding = this.binding;
        if (activityLoverInviterResultBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLoverInviterResultBinding = null;
        }
        activityLoverInviterResultBinding.f.setText(getIntent().getStringExtra(INVITE_ACCOUNT));
        activityLoverInviterResultBinding.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoverInviterResultActivity.setupViews$lambda$1$lambda$0(this.a, view);
            }
        });
        activityLoverInviterResultBinding.d.setText(getString(this.mInviteType == 1 ? R.string.friends_text_44 : R.string.friends_text_21));
    }
}
