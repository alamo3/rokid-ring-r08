package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QSettingItem;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityAiReminderBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final ImageView b;
    public final View c;
    public final QSettingItem d;
    public final QSettingItem e;
    public final RecyclerView f;
    public final TextView g;
    public final LayoutTitleBarBinding h;
    public final TextView i;

    private ActivityAiReminderBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull View view, @NonNull QSettingItem qSettingItem, @NonNull QSettingItem qSettingItem2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull LayoutTitleBarBinding layoutTitleBarBinding, @NonNull TextView textView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = view;
        this.d = qSettingItem;
        this.e = qSettingItem2;
        this.f = recyclerView;
        this.g = textView;
        this.h = layoutTitleBarBinding;
        this.i = textView2;
    }

    @NonNull
    public static ActivityAiReminderBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.add_alarm;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dot_2))) != null) {
            i = R.id.qc_drink_1;
            QSettingItem qSettingItem = (QSettingItem) ViewBindings.findChildViewById(view, i);
            if (qSettingItem != null) {
                i = R.id.qc_long_sit_1;
                QSettingItem qSettingItem2 = (QSettingItem) ViewBindings.findChildViewById(view, i);
                if (qSettingItem2 != null) {
                    i = R.id.rcv_alarm;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null) {
                        i = R.id.sub_title_1;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                            LayoutTitleBarBinding layoutTitleBarBindingBind = LayoutTitleBarBinding.bind(viewFindChildViewById2);
                            i = R.id.tv_reminder_title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new ActivityAiReminderBinding((ConstraintLayout) view, imageView, viewFindChildViewById, qSettingItem, qSettingItem2, recyclerView, textView, layoutTitleBarBindingBind, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityAiReminderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityAiReminderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_ai_reminder, viewGroup, false);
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
