package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public final class MenstruationWeekBarBinding implements ViewBinding {
    public final View a;

    private MenstruationWeekBarBinding(@NonNull View view) {
        this.a = view;
    }

    @NonNull
    public static MenstruationWeekBarBinding bind(@NonNull View view) {
        if (view != null) {
            return new MenstruationWeekBarBinding(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static MenstruationWeekBarBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.menstruation_week_bar, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
