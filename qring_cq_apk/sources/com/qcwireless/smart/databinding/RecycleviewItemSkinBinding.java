package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.skin.QSkinItemView;

/* JADX INFO: loaded from: classes4.dex */
public final class RecycleviewItemSkinBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final QSkinItemView b;

    private RecycleviewItemSkinBinding(@NonNull ConstraintLayout constraintLayout, @NonNull QSkinItemView qSkinItemView) {
        this.a = constraintLayout;
        this.b = qSkinItemView;
    }

    @NonNull
    public static RecycleviewItemSkinBinding bind(@NonNull View view) {
        int i = R.id.skin_item;
        QSkinItemView qSkinItemView = (QSkinItemView) ViewBindings.findChildViewById(view, i);
        if (qSkinItemView != null) {
            return new RecycleviewItemSkinBinding((ConstraintLayout) view, qSkinItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleviewItemSkinBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleviewItemSkinBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycleview_item_skin, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
