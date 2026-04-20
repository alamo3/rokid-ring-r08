package com.qcwireless.smart.ui.newy.swipe_rcy;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeMenuBridge {
    public final Controller a;
    public final int b;
    public final int c;

    public SwipeMenuBridge(Controller controller, int i, int i2) {
        this.a = controller;
        this.b = i;
        this.c = i2;
    }

    public void closeMenu() {
        this.a.smoothCloseMenu();
    }

    public int getDirection() {
        return this.b;
    }

    public int getPosition() {
        return this.c;
    }
}
