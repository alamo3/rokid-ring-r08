package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityOtherSoftwareBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final LayoutTitleBarBinding c;

    private ActivityOtherSoftwareBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull LayoutTitleBarBinding layoutTitleBarBinding) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = layoutTitleBarBinding;
    }

    @NonNull
    public static ActivityOtherSoftwareBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.other_push_rcv;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ActivityOtherSoftwareBinding((ConstraintLayout) view, recyclerView, LayoutTitleBarBinding.bind(viewFindChildViewById));
    }

    @NonNull
    public static ActivityOtherSoftwareBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityOtherSoftwareBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_other_software, viewGroup, false);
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
