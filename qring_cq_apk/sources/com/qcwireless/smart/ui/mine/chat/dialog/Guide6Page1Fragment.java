package com.qcwireless.smart.ui.mine.chat.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.qcwireless.smart.databinding.FragmentGuide6Page1Binding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.mine.chat.dialog.Guide6Page1Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/dialog/Guide6Page1Fragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "Lcom/qcwireless/smart/ui/mine/chat/dialog/OnPage2InteractionListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setListener", "(Lcom/qcwireless/smart/ui/mine/chat/dialog/OnPage2InteractionListener;)V", "Lcom/qcwireless/smart/databinding/FragmentGuide6Page1Binding;", "a", "Lcom/qcwireless/smart/databinding/FragmentGuide6Page1Binding;", "binding", "b", "Lcom/qcwireless/smart/ui/mine/chat/dialog/OnPage2InteractionListener;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Guide6Page1Fragment extends BaseFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentGuide6Page1Binding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public OnPage2InteractionListener listener;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$0(Guide6Page1Fragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPage2InteractionListener onPage2InteractionListener = this$0.listener;
        Intrinsics.checkNotNull(onPage2InteractionListener);
        onPage2InteractionListener.onClose();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        FragmentGuide6Page1Binding fragmentGuide6Page1Binding = this.binding;
        if (fragmentGuide6Page1Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentGuide6Page1Binding = null;
        }
        fragmentGuide6Page1Binding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Guide6Page1Fragment.loadDataOnce$lambda$0(this.a, view);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentGuide6Page1Binding fragmentGuide6Page1BindingInflate = FragmentGuide6Page1Binding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentGuide6Page1BindingInflate, "inflate(...)");
        this.binding = fragmentGuide6Page1BindingInflate;
        if (fragmentGuide6Page1BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentGuide6Page1BindingInflate = null;
        }
        return fragmentGuide6Page1BindingInflate.getRoot();
    }

    public final void setListener(@NotNull OnPage2InteractionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
