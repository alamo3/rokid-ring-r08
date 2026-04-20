package com.qcwireless.smart.ui.newy.swipe_rcy;

import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes4.dex */
abstract class Horizontal {
    public int a;
    public View b;
    public Checker c = new Checker();

    public static final class Checker {
        public int a;
        public int b;
        public boolean c;
    }

    public Horizontal(int i, View view) {
        this.a = i;
        this.b = view;
    }

    public abstract void autoCloseMenu(OverScroller overScroller, int i, int i2);

    public abstract void autoOpenMenu(OverScroller overScroller, int i, int i2);

    public boolean canSwipe() {
        View view = this.b;
        return (view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0;
    }

    public abstract Checker checkXY(int i, int i2);

    public int getDirection() {
        return this.a;
    }

    public View getMenuView() {
        return this.b;
    }

    public int getMenuWidth() {
        return this.b.getWidth();
    }

    public abstract boolean isClickOnContentView(int i, float f);

    public boolean isCompleteClose(int i) {
        return i == 0 && (-getMenuView().getWidth()) * getDirection() != 0;
    }

    public abstract boolean isMenuOpen(int i);

    public abstract boolean isMenuOpenNotEqual(int i);
}
