package com.qcwireless.smart.ui.mine.chat;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.qcwireless.smart.R;
import com.qcwireless.smart.databinding.ActivityTouchIndexBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.mine.chat.dialog.GuidePagerFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/TouchGuideActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "text", "setStepText", "(Ljava/lang/String;)V", "Lcom/qcwireless/smart/databinding/ActivityTouchIndexBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityTouchIndexBinding;", "binding", "", "b", "I", "type", "Landroidx/fragment/app/FragmentManager;", "c", "Lkotlin/Lazy;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/qcwireless/smart/ui/mine/chat/dialog/GuidePagerFragment;", "d", "Lcom/qcwireless/smart/ui/mine/chat/dialog/GuidePagerFragment;", "fragment", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TouchGuideActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityTouchIndexBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int type = 100;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy fragmentManager = LazyKt.lazy(new Function0<FragmentManager>() { // from class: com.qcwireless.smart.ui.mine.chat.TouchGuideActivity$fragmentManager$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FragmentManager invoke() {
            FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            return supportFragmentManager;
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public GuidePagerFragment fragment;

    private final FragmentManager getFragmentManager() {
        return (FragmentManager) this.fragmentManager.getValue();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTouchIndexBinding activityTouchIndexBindingInflate = ActivityTouchIndexBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityTouchIndexBindingInflate, "inflate(...)");
        this.binding = activityTouchIndexBindingInflate;
        if (activityTouchIndexBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchIndexBindingInflate = null;
        }
        ConstraintLayout root = activityTouchIndexBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setStepText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ActivityTouchIndexBinding activityTouchIndexBinding = this.binding;
        if (activityTouchIndexBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchIndexBinding = null;
        }
        activityTouchIndexBinding.c.setText(text);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityTouchIndexBinding activityTouchIndexBinding = this.binding;
        if (activityTouchIndexBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTouchIndexBinding = null;
        }
        activityTouchIndexBinding.f.h.setText(getString(R.string.ring_text_mine_148));
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        GuidePagerFragment guidePagerFragmentNewInstance = GuidePagerFragment.INSTANCE.newInstance();
        this.fragment = guidePagerFragmentNewInstance;
        int i = R.id.stepContainer;
        Intrinsics.checkNotNull(guidePagerFragmentNewInstance);
        fragmentTransactionBeginTransaction.add(i, guidePagerFragmentNewInstance);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
