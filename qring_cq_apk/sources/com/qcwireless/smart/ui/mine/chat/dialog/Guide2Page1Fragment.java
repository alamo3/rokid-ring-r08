package com.qcwireless.smart.ui.mine.chat.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.qcwireless.smart.databinding.FragmentGuide2Page1Binding;
import com.qcwireless.smart.ui.base.BaseFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/mine/chat/dialog/Guide2Page1Fragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "Lcom/qcwireless/smart/databinding/FragmentGuide2Page1Binding;", "a", "Lcom/qcwireless/smart/databinding/FragmentGuide2Page1Binding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Guide2Page1Fragment extends BaseFragment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentGuide2Page1Binding binding;

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentGuide2Page1Binding fragmentGuide2Page1BindingInflate = FragmentGuide2Page1Binding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentGuide2Page1BindingInflate, "inflate(...)");
        this.binding = fragmentGuide2Page1BindingInflate;
        if (fragmentGuide2Page1BindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentGuide2Page1BindingInflate = null;
        }
        return fragmentGuide2Page1BindingInflate.getRoot();
    }
}
