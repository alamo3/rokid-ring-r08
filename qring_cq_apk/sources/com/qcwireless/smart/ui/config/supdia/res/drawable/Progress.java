package com.qcwireless.smart.ui.config.supdia.res.drawable;

import android.R;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: loaded from: classes4.dex */
public final class Progress {
    public static final int[] b = {-4276546, -657931};
    public static final int[] c = {-8015639, -15311684};
    public static final int[] d = {-8015639, -15311684};
    public LayerDrawable a;

    public Progress() {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{createBackground(), createSecondaryProgress(), createProgress()});
        this.a = layerDrawable;
        layerDrawable.setId(0, R.id.background);
        this.a.setId(1, R.id.secondaryProgress);
        this.a.setId(2, R.id.progress);
    }

    private GradientDrawable createBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b);
        gradientDrawable.setCornerRadius(5.0f);
        gradientDrawable.setGradientCenter(0.5f, 0.75f);
        return gradientDrawable;
    }

    private ClipDrawable createProgress() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, d);
        gradientDrawable.setCornerRadius(5.0f);
        gradientDrawable.setGradientCenter(0.5f, 0.75f);
        return new ClipDrawable(gradientDrawable, 3, 1);
    }

    private ClipDrawable createSecondaryProgress() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, c);
        gradientDrawable.setGradientCenter(0.5f, 0.75f);
        return new ClipDrawable(gradientDrawable, 3, 1);
    }

    public LayerDrawable getLayerDrawable() {
        return this.a;
    }
}
