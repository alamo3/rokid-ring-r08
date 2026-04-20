package com.qcwireless.smart.ui.mine.chat.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.qcwireless.smart.databinding.FragmentPage2Binding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.mine.chat.dialog.Page2Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/dialog/Page2Fragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "Lcom/qcwireless/smart/ui/mine/chat/dialog/OnPage2InteractionListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setListener", "(Lcom/qcwireless/smart/ui/mine/chat/dialog/OnPage2InteractionListener;)V", "Lcom/qcwireless/smart/databinding/FragmentPage2Binding;", "a", "Lcom/qcwireless/smart/databinding/FragmentPage2Binding;", "binding", "b", "Lcom/qcwireless/smart/ui/mine/chat/dialog/OnPage2InteractionListener;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Page2Fragment extends BaseFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentPage2Binding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public OnPage2InteractionListener listener;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$0(Page2Fragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPage2InteractionListener onPage2InteractionListener = this$0.listener;
        if (onPage2InteractionListener != null) {
            onPage2InteractionListener.onClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$1(Page2Fragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPage2InteractionListener onPage2InteractionListener = this$0.listener;
        if (onPage2InteractionListener != null) {
            onPage2InteractionListener.onNavigate();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        FragmentPage2Binding fragmentPage2Binding = this.binding;
        FragmentPage2Binding fragmentPage2Binding2 = null;
        if (fragmentPage2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPage2Binding = null;
        }
        fragmentPage2Binding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t7.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Page2Fragment.loadDataOnce$lambda$0(this.a, view);
            }
        });
        FragmentPage2Binding fragmentPage2Binding3 = this.binding;
        if (fragmentPage2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentPage2Binding2 = fragmentPage2Binding3;
        }
        fragmentPage2Binding2.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t7.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Page2Fragment.loadDataOnce$lambda$1(this.a, view);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentPage2Binding fragmentPage2BindingInflate = FragmentPage2Binding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentPage2BindingInflate, "inflate(...)");
        this.binding = fragmentPage2BindingInflate;
        if (fragmentPage2BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPage2BindingInflate = null;
        }
        return fragmentPage2BindingInflate.getRoot();
    }

    public final void setListener(@NotNull OnPage2InteractionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
