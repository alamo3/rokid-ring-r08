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

/* JADX INFO: loaded from: classes4.dex */
public final class XklComCxxyuekAppUtyiHdxcirb43ActivityScsyda0Binding implements ViewBinding {
    public final LinearLayout a;
    public final TextView b;

    private XklComCxxyuekAppUtyiHdxcirb43ActivityScsyda0Binding(@NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.a = linearLayout;
        this.b = textView;
    }

    @NonNull
    public static XklComCxxyuekAppUtyiHdxcirb43ActivityScsyda0Binding bind(@NonNull View view) {
        int i = R.id.tv_text_btbgmc;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            return new XklComCxxyuekAppUtyiHdxcirb43ActivityScsyda0Binding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static XklComCxxyuekAppUtyiHdxcirb43ActivityScsyda0Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static XklComCxxyuekAppUtyiHdxcirb43ActivityScsyda0Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.xkl_com_cxxyuek_app_utyi_hdxcirb43_activity_scsyda0, viewGroup, false);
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
