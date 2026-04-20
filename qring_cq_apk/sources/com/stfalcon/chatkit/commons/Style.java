package com.stfalcon.chatkit.commons;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Style {
    public Context a;
    public Resources b;
    public AttributeSet c;

    public Style(Context context, AttributeSet attributeSet) {
        this.a = context;
        this.b = context.getResources();
        this.c = attributeSet;
    }

    public final int getColor(@ColorRes int i) {
        return ContextCompat.getColor(this.a, i);
    }

    public final int getDimension(@DimenRes int i) {
        return this.b.getDimensionPixelSize(i);
    }

    public final Drawable getDrawable(@DrawableRes int i) {
        return ContextCompat.getDrawable(this.a, i);
    }

    public final int getSystemColor(@AttrRes int i) {
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(new TypedValue().data, new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public final int getSystemHintColor() {
        return getSystemColor(R.attr.textColorHint);
    }

    public final int getSystemPrimaryTextColor() {
        return getSystemColor(R.attr.textColorPrimary);
    }

    public final Drawable getVectorDrawable(@DrawableRes int i) {
        return ContextCompat.getDrawable(this.a, i);
    }
}
