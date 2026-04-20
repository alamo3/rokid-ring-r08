package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import skin.support.widget.SkinCompatCheckBox;

/* JADX INFO: loaded from: classes4.dex */
public final class DragItemRcvBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final ImageView b;
    public final SkinCompatCheckBox c;
    public final TextView d;
    public final View e;

    private DragItemRcvBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull SkinCompatCheckBox skinCompatCheckBox, @NonNull TextView textView, @NonNull View view) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = skinCompatCheckBox;
        this.d = textView;
        this.e = view;
    }

    @NonNull
    public static DragItemRcvBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i = R.id.item_list_menu_imageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.item_list_switchCompat;
            SkinCompatCheckBox skinCompatCheckBox = (SkinCompatCheckBox) ViewBindings.findChildViewById(view, i);
            if (skinCompatCheckBox != null) {
                i = R.id.item_list_text_textView;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_1))) != null) {
                    return new DragItemRcvBinding((ConstraintLayout) view, imageView, skinCompatCheckBox, textView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DragItemRcvBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DragItemRcvBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.drag_item_rcv, viewGroup, false);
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
