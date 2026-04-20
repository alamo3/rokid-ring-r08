package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.LoadSendView;

/* JADX INFO: loaded from: classes4.dex */
public final class RecycleviewItemWatchFaceMarketBinding implements ViewBinding {
    public final ConstraintLayout a;
    public final ImageView b;
    public final LoadSendView c;

    private RecycleviewItemWatchFaceMarketBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull LoadSendView loadSendView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = loadSendView;
    }

    @NonNull
    public static RecycleviewItemWatchFaceMarketBinding bind(@NonNull View view) {
        int i = R.id.image_watch_face;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.lsv_loading;
            LoadSendView loadSendView = (LoadSendView) ViewBindings.findChildViewById(view, i);
            if (loadSendView != null) {
                return new RecycleviewItemWatchFaceMarketBinding((ConstraintLayout) view, imageView, loadSendView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static RecycleviewItemWatchFaceMarketBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RecycleviewItemWatchFaceMarketBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycleview_item_watch_face_market, viewGroup, false);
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
