package com.luck.picture.lib.magical;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes4.dex */
public class MagicalViewWrapper {
    public final ViewGroup.MarginLayoutParams a;
    public final View b;

    public MagicalViewWrapper(View view) {
        this.b = view;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.a = marginLayoutParams;
        if (marginLayoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) marginLayoutParams).gravity = 8388611;
        }
    }

    public int getHeight() {
        return this.a.height;
    }

    public int getMarginBottom() {
        return this.a.bottomMargin;
    }

    public int getMarginLeft() {
        return this.a.leftMargin;
    }

    public int getMarginRight() {
        return this.a.rightMargin;
    }

    public int getMarginTop() {
        return this.a.topMargin;
    }

    public int getWidth() {
        return this.a.width;
    }

    public void setHeight(float f) {
        this.a.height = Math.round(f);
        this.b.setLayoutParams(this.a);
    }

    public void setMarginBottom(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
        marginLayoutParams.bottomMargin = i;
        this.b.setLayoutParams(marginLayoutParams);
    }

    public void setMarginLeft(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
        marginLayoutParams.leftMargin = i;
        this.b.setLayoutParams(marginLayoutParams);
    }

    public void setMarginRight(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
        marginLayoutParams.rightMargin = i;
        this.b.setLayoutParams(marginLayoutParams);
    }

    public void setMarginTop(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.a;
        marginLayoutParams.topMargin = i;
        this.b.setLayoutParams(marginLayoutParams);
    }

    public void setWidth(float f) {
        this.a.width = Math.round(f);
        this.b.setLayoutParams(this.a);
    }
}
