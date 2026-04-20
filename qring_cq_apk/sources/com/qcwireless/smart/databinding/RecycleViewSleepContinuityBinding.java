package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.RingSleepLineView;

/* JADX INFO: loaded from: classes4.dex */
public final class RecycleViewSleepContinuityBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final RingSleepLineView b;
    public final TextView c;

    private RecycleViewSleepContinuityBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RingSleepLineView ringSleepLineView, @NonNull TextView textView) {
        this.a = constraintLayout;
        this.b = ringSleepLineView;
        this.c = textView;
    }

    @NonNull
    public static RecycleViewSleepContinuityBinding bind(@NonNull View view) {
        int i = R.id.progress_1;
        RingSleepLineView ringSleepLineView = (RingSleepLineView) ViewBindings.findChildViewById(view, i);
        if (ringSleepLineView != null) {
            i = R.id.tv_date;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new RecycleViewSleepContinuityBinding((ConstraintLayout) view, ringSleepLineView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleViewSleepContinuityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleViewSleepContinuityBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycle_view_sleep_continuity, viewGroup, false);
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
