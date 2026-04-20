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
import com.qcwireless.smart.ui.base.view.QSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class QcDeviceItemWithTitleClickSystemBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final ImageView b;
    public final QSwitchCompat c;
    public final ConstraintLayout d;
    public final TextView e;
    public final TextView f;

    private QcDeviceItemWithTitleClickSystemBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull QSwitchCompat qSwitchCompat, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = qSwitchCompat;
        this.d = constraintLayout2;
        this.e = textView;
        this.f = textView2;
    }

    @NonNull
    public static QcDeviceItemWithTitleClickSystemBinding bind(@NonNull View view) {
        int i = R.id.image_text_down;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.rightswitch;
            QSwitchCompat qSwitchCompat = (QSwitchCompat) ViewBindings.findChildViewById(view, i);
            if (qSwitchCompat != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.tv_left_sub_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.tv_lefttext;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new QcDeviceItemWithTitleClickSystemBinding(constraintLayout, imageView, qSwitchCompat, constraintLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static QcDeviceItemWithTitleClickSystemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static QcDeviceItemWithTitleClickSystemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.qc_device_item_with_title_click_system, viewGroup, false);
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
