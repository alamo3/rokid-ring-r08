package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.device.contact.widget.SideBarSortView;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewSidebarLayoutBinding implements ViewBinding {
    public final RelativeLayout a;
    public final SideBarSortView b;
    public final TextView c;

    private ViewSidebarLayoutBinding(@NonNull RelativeLayout relativeLayout, @NonNull SideBarSortView sideBarSortView, @NonNull TextView textView) {
        this.a = relativeLayout;
        this.b = sideBarSortView;
        this.c = textView;
    }

    @NonNull
    public static ViewSidebarLayoutBinding bind(@NonNull View view) {
        int i = R.id.sortView;
        SideBarSortView sideBarSortView = (SideBarSortView) ViewBindings.findChildViewById(view, i);
        if (sideBarSortView != null) {
            i = R.id.tvTips;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new ViewSidebarLayoutBinding((RelativeLayout) view, sideBarSortView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewSidebarLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewSidebarLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_sidebar_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.a;
    }
}
