package com.gyf.immersionbar;

/* JADX INFO: loaded from: classes3.dex */
public class BarProperties {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;

    public int getActionBarHeight() {
        return this.j;
    }

    public int getNavigationBarHeight() {
        return this.g;
    }

    public int getNavigationBarWidth() {
        return this.h;
    }

    public int getNotchHeight() {
        return this.i;
    }

    public int getStatusBarHeight() {
        return this.f;
    }

    public boolean hasNavigationBar() {
        return this.e;
    }

    public boolean isLandscapeLeft() {
        return this.b;
    }

    public boolean isLandscapeRight() {
        return this.c;
    }

    public boolean isNotchScreen() {
        return this.d;
    }

    public boolean isPortrait() {
        return this.a;
    }

    public void setActionBarHeight(int i) {
        this.j = i;
    }

    public void setLandscapeLeft(boolean z) {
        this.b = z;
    }

    public void setLandscapeRight(boolean z) {
        this.c = z;
    }

    public void setNavigationBar(boolean z) {
        this.e = z;
    }

    public void setNavigationBarHeight(int i) {
        this.g = i;
    }

    public void setNavigationBarWidth(int i) {
        this.h = i;
    }

    public void setNotchHeight(int i) {
        this.i = i;
    }

    public void setNotchScreen(boolean z) {
        this.d = z;
    }

    public void setPortrait(boolean z) {
        this.a = z;
    }

    public void setStatusBarHeight(int i) {
        this.f = i;
    }
}
