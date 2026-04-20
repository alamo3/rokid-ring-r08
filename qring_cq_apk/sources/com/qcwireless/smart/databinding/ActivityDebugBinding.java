package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityDebugBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final Button b;
    public final QSettingItemWithClickSystem c;
    public final QSettingItemWithClickSystem d;
    public final TextView e;
    public final TextView f;
    public final TextView g;

    private ActivityDebugBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem, @NonNull QSettingItemWithClickSystem qSettingItemWithClickSystem2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = constraintLayout;
        this.b = button;
        this.c = qSettingItemWithClickSystem;
        this.d = qSettingItemWithClickSystem2;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
    }

    @NonNull
    public static ActivityDebugBinding bind(@NonNull View view) {
        int i = R.id.btn_copy;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.qc_debug;
            QSettingItemWithClickSystem qSettingItemWithClickSystem = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
            if (qSettingItemWithClickSystem != null) {
                i = R.id.qc_test;
                QSettingItemWithClickSystem qSettingItemWithClickSystem2 = (QSettingItemWithClickSystem) ViewBindings.findChildViewById(view, i);
                if (qSettingItemWithClickSystem2 != null) {
                    i = R.id.text_3;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.text_4;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.tv_show;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new ActivityDebugBinding((ConstraintLayout) view, button, qSettingItemWithClickSystem, qSettingItemWithClickSystem2, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityDebugBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityDebugBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_debug, viewGroup, false);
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
