package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.MyRecycleView;
import com.qcwireless.smart.ui.base.view.pullrefresh.ClassicsHeader;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeMuslimBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final ClassicsHeader b;
    public final View c;
    public final NestedScrollView d;
    public final MyRecycleView e;
    public final TextView f;
    public final SmartRefreshLayout g;

    private FragmentHomeMuslimBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ClassicsHeader classicsHeader, @NonNull View view, @NonNull NestedScrollView nestedScrollView, @NonNull MyRecycleView myRecycleView, @NonNull TextView textView, @NonNull SmartRefreshLayout smartRefreshLayout) {
        this.a = constraintLayout;
        this.b = classicsHeader;
        this.c = view;
        this.d = nestedScrollView;
        this.e = myRecycleView;
        this.f = textView;
        this.g = smartRefreshLayout;
    }

    @NonNull
    public static FragmentHomeMuslimBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.class_header;
        ClassicsHeader classicsHeader = (ClassicsHeader) ViewBindings.findChildViewById(view, i);
        if (classicsHeader != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.healthy_bottom_1))) != null) {
            i = R.id.healthy_card_net;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
            if (nestedScrollView != null) {
                i = R.id.healthy_card_rcv;
                MyRecycleView myRecycleView = (MyRecycleView) ViewBindings.findChildViewById(view, i);
                if (myRecycleView != null) {
                    i = R.id.healthy_top_1;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.refreshLayout;
                        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(view, i);
                        if (smartRefreshLayout != null) {
                            return new FragmentHomeMuslimBinding((ConstraintLayout) view, classicsHeader, viewFindChildViewById, nestedScrollView, myRecycleView, textView, smartRefreshLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentHomeMuslimBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentHomeMuslimBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_home_muslim, viewGroup, false);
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
