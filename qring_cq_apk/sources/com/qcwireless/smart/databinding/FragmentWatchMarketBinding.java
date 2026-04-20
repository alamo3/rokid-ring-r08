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
import com.qcwireless.smart.ui.base.view.MyRecycleView;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentWatchMarketBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final MyRecycleView b;

    private FragmentWatchMarketBinding(@NonNull ConstraintLayout constraintLayout, @NonNull MyRecycleView myRecycleView) {
        this.a = constraintLayout;
        this.b = myRecycleView;
    }

    @NonNull
    public static FragmentWatchMarketBinding bind(@NonNull View view) {
        int i = R.id.rcv_network_view;
        MyRecycleView myRecycleView = (MyRecycleView) ViewBindings.findChildViewById(view, i);
        if (myRecycleView != null) {
            return new FragmentWatchMarketBinding((ConstraintLayout) view, myRecycleView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentWatchMarketBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentWatchMarketBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_watch_market, viewGroup, false);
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
