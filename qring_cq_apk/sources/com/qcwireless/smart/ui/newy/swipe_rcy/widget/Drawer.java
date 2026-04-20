package com.qcwireless.smart.ui.newy.swipe_rcy.widget;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
class Drawer {
    public final Drawable a;
    public final int b;
    public final int c;

    public Drawer(Drawable drawable, int i, int i2) {
        this.a = drawable;
        this.b = i;
        this.c = i2;
    }

    public void drawBottom(View view, Canvas canvas) {
        int left = view.getLeft() - this.b;
        int bottom = view.getBottom();
        this.a.setBounds(left, bottom, view.getRight() + this.b, this.c + bottom);
        this.a.draw(canvas);
    }

    public void drawLeft(View view, Canvas canvas) {
        int left = view.getLeft() - this.b;
        this.a.setBounds(left, view.getTop() - this.c, this.b + left, view.getBottom() + this.c);
        this.a.draw(canvas);
    }

    public void drawRight(View view, Canvas canvas) {
        int right = view.getRight();
        this.a.setBounds(right, view.getTop() - this.c, this.b + right, view.getBottom() + this.c);
        this.a.draw(canvas);
    }

    public void drawTop(View view, Canvas canvas) {
        int left = view.getLeft() - this.b;
        int top2 = view.getTop() - this.c;
        this.a.setBounds(left, top2, view.getRight() + this.b, this.c + top2);
        this.a.draw(canvas);
    }
}
