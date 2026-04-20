package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.config.birthday.dateselector.DateSelectorView;

/* JADX INFO: loaded from: classes4.dex */
public final class DateSelectorBinding implements ViewBinding {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final DateSelectorView e;
    public final DateSelectorView f;
    public final DateSelectorView g;

    private DateSelectorBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull DateSelectorView dateSelectorView, @NonNull DateSelectorView dateSelectorView2, @NonNull DateSelectorView dateSelectorView3) {
        this.a = linearLayout;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = dateSelectorView;
        this.f = dateSelectorView2;
        this.g = dateSelectorView3;
    }

    @NonNull
    public static DateSelectorBinding bind(@NonNull View view) {
        int i = R.id.choose_title;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.ds_cancel;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.ds_commit;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.ds_day;
                    DateSelectorView dateSelectorView = (DateSelectorView) ViewBindings.findChildViewById(view, i);
                    if (dateSelectorView != null) {
                        i = R.id.ds_month;
                        DateSelectorView dateSelectorView2 = (DateSelectorView) ViewBindings.findChildViewById(view, i);
                        if (dateSelectorView2 != null) {
                            i = R.id.ds_year;
                            DateSelectorView dateSelectorView3 = (DateSelectorView) ViewBindings.findChildViewById(view, i);
                            if (dateSelectorView3 != null) {
                                return new DateSelectorBinding((LinearLayout) view, textView, textView2, textView3, dateSelectorView, dateSelectorView2, dateSelectorView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DateSelectorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DateSelectorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.date_selector, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.a;
    }
}
