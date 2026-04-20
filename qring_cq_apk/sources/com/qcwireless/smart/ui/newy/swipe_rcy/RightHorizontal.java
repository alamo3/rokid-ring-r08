package com.qcwireless.smart.ui.newy.swipe_rcy;

import android.view.View;
import android.widget.OverScroller;
import com.qcwireless.smart.ui.newy.swipe_rcy.Horizontal;

/* JADX INFO: loaded from: classes4.dex */
class RightHorizontal extends Horizontal {
    public RightHorizontal(View view) {
        super(-1, view);
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.Horizontal
    public void autoCloseMenu(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(-Math.abs(i), 0, Math.abs(i), 0, i2);
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.Horizontal
    public void autoOpenMenu(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(Math.abs(i), 0, getMenuView().getWidth() - Math.abs(i), 0, i2);
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.Horizontal
    public Horizontal.Checker checkXY(int i, int i2) {
        Horizontal.Checker checker = this.c;
        checker.a = i;
        checker.b = i2;
        checker.c = false;
        if (i == 0) {
            checker.c = true;
        }
        if (i < 0) {
            checker.a = 0;
        }
        if (checker.a > getMenuView().getWidth()) {
            this.c.a = getMenuView().getWidth();
        }
        return this.c;
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.Horizontal
    public boolean isClickOnContentView(int i, float f) {
        return f < ((float) (i - getMenuView().getWidth()));
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.Horizontal
    public boolean isMenuOpen(int i) {
        int direction = (-getMenuView().getWidth()) * getDirection();
        return i >= direction && direction != 0;
    }

    @Override // com.qcwireless.smart.ui.newy.swipe_rcy.Horizontal
    public boolean isMenuOpenNotEqual(int i) {
        return i > (-getMenuView().getWidth()) * getDirection();
    }
}
