package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.recycleview.SwipeItemLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemMoreDeviceBinding implements ViewBinding {
    public final SwipeItemLayout a;
    public final Button b;
    public final ConstraintLayout c;
    public final ImageView d;
    public final SwipeItemLayout e;
    public final TextView f;
    public final TextView g;
    public final View h;

    private ItemMoreDeviceBinding(@NonNull SwipeItemLayout swipeItemLayout, @NonNull Button button, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull SwipeItemLayout swipeItemLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view) {
        this.a = swipeItemLayout;
        this.b = button;
        this.c = constraintLayout;
        this.d = imageView;
        this.e = swipeItemLayout2;
        this.f = textView;
        this.g = textView2;
        this.h = view;
    }

    @NonNull
    public static ItemMoreDeviceBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.btn_delete;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.csv_click;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
            if (constraintLayout != null) {
                i = R.id.iv_device_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    SwipeItemLayout swipeItemLayout = (SwipeItemLayout) view;
                    i = R.id.tv_mac;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.tv_name;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_1))) != null) {
                            return new ItemMoreDeviceBinding(swipeItemLayout, button, constraintLayout, imageView, swipeItemLayout, textView, textView2, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemMoreDeviceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemMoreDeviceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_more_device, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public SwipeItemLayout getRoot() {
        return this.a;
    }
}
