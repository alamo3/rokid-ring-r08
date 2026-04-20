package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.recycleview.SwipeItemLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class ContactItemRcvBinding implements ViewBinding {
    public final SwipeItemLayout a;
    public final Button b;
    public final ImageView c;
    public final TextView d;
    public final View e;

    private ContactItemRcvBinding(@NonNull SwipeItemLayout swipeItemLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull View view) {
        this.a = swipeItemLayout;
        this.b = button;
        this.c = imageView;
        this.d = textView;
        this.e = view;
    }

    @NonNull
    public static ContactItemRcvBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.btn_delete;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.item_list_menu_imageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.item_list_text_textView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null) {
                    return new ContactItemRcvBinding((SwipeItemLayout) view, button, imageView, textView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ContactItemRcvBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ContactItemRcvBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.contact_item_rcv, viewGroup, false);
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
