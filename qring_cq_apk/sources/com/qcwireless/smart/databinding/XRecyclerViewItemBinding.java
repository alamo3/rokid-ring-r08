package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.newy.swipe_rcy.SwipeMenuLayout;
import com.qcwireless.smart.ui.newy.swipe_rcy.SwipeMenuView;

/* JADX INFO: loaded from: classes4.dex */
public final class XRecyclerViewItemBinding implements ViewBinding {
    public final SwipeMenuLayout a;
    public final FrameLayout b;
    public final SwipeMenuView c;
    public final SwipeMenuView d;

    private XRecyclerViewItemBinding(@NonNull SwipeMenuLayout swipeMenuLayout, @NonNull FrameLayout frameLayout, @NonNull SwipeMenuView swipeMenuView, @NonNull SwipeMenuView swipeMenuView2) {
        this.a = swipeMenuLayout;
        this.b = frameLayout;
        this.c = swipeMenuView;
        this.d = swipeMenuView2;
    }

    @NonNull
    public static XRecyclerViewItemBinding bind(@NonNull View view) {
        int i = R.id.swipe_content;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.swipe_left;
            SwipeMenuView swipeMenuView = (SwipeMenuView) ViewBindings.findChildViewById(view, i);
            if (swipeMenuView != null) {
                i = R.id.swipe_right;
                SwipeMenuView swipeMenuView2 = (SwipeMenuView) ViewBindings.findChildViewById(view, i);
                if (swipeMenuView2 != null) {
                    return new XRecyclerViewItemBinding((SwipeMenuLayout) view, frameLayout, swipeMenuView, swipeMenuView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static XRecyclerViewItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static XRecyclerViewItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.x_recycler_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public SwipeMenuLayout getRoot() {
        return this.a;
    }
}
