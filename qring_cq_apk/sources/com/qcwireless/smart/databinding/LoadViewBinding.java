package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.ShapeLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public final class LoadViewBinding implements ViewBinding {
    public final View a;
    public final ImageView b;
    public final TextView c;
    public final ShapeLoadingView d;

    private LoadViewBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ShapeLoadingView shapeLoadingView) {
        this.a = view;
        this.b = imageView;
        this.c = textView;
        this.d = shapeLoadingView;
    }

    @NonNull
    public static LoadViewBinding bind(@NonNull View view) {
        int i = R.id.indication;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.promptTV;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.shapeLoadingView;
                ShapeLoadingView shapeLoadingView = (ShapeLoadingView) ViewBindings.findChildViewById(view, i);
                if (shapeLoadingView != null) {
                    return new LoadViewBinding(view, imageView, textView, shapeLoadingView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LoadViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.load_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
