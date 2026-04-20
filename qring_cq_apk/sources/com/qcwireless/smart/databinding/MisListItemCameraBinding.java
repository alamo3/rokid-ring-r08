package com.qcwireless.smart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.newy.multiimage.view.SquareFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class MisListItemCameraBinding implements ViewBinding {
    public final SquareFrameLayout a;

    private MisListItemCameraBinding(@NonNull SquareFrameLayout squareFrameLayout) {
        this.a = squareFrameLayout;
    }

    @NonNull
    public static MisListItemCameraBinding bind(@NonNull View view) {
        if (view != null) {
            return new MisListItemCameraBinding((SquareFrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static MisListItemCameraBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MisListItemCameraBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mis_list_item_camera, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public SquareFrameLayout getRoot() {
        return this.a;
    }
}
