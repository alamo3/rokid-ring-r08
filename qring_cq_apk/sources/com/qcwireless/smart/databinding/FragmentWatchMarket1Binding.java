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
import com.qcwireless.smart.ui.base.view.MyRecycleView;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentWatchMarket1Binding implements ViewBinding {
    public final ConstraintLayout a;
    public final RecyclerView b;
    public final MyRecycleView c;

    private FragmentWatchMarket1Binding(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull MyRecycleView myRecycleView) {
        this.a = constraintLayout;
        this.b = recyclerView;
        this.c = myRecycleView;
    }

    @NonNull
    public static FragmentWatchMarket1Binding bind(@NonNull View view) {
        int i = R.id.rcv_local_view;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
        if (recyclerView != null) {
            i = R.id.rcv_network_view;
            MyRecycleView myRecycleView = (MyRecycleView) ViewBindings.findChildViewById(view, i);
            if (myRecycleView != null) {
                return new FragmentWatchMarket1Binding((ConstraintLayout) view, recyclerView, myRecycleView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentWatchMarket1Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentWatchMarket1Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_watch_market_1, viewGroup, false);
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
