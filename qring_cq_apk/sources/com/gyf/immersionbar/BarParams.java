package com.gyf.immersionbar;

import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class BarParams implements Cloneable {
    public View A;
    public int C;
    public int D;
    public OnKeyboardListener L;
    public OnNavigationBarListener M;
    public OnBarListener N;
    public View z;
    public int a = 0;
    public int b = -16777216;
    public int c = -16777216;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public boolean h = false;
    public boolean i = false;
    public BarHide j = BarHide.FLAG_SHOW_BAR;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public float o = 0.0f;
    public float p = 0.0f;
    public boolean q = true;
    public int r = -16777216;
    public int s = -16777216;
    public Map t = new HashMap();
    public float u = 0.0f;
    public int v = 0;
    public int w = -16777216;
    public float x = 0.0f;
    public boolean y = false;
    public boolean B = true;
    public boolean E = false;
    public boolean F = false;
    public int G = 18;
    public boolean H = true;
    public boolean I = true;
    public boolean J = true;
    public boolean K = true;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BarParams m44clone() {
        try {
            return (BarParams) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
