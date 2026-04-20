package com.qcwireless.smart.ui.newy.kpswitch.handler;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.qcwireless.smart.ui.newy.kpswitch.IPanelConflictLayout;
import com.qcwireless.smart.ui.newy.kpswitch.util.KeyboardUtil;

/* JADX INFO: loaded from: classes4.dex */
public class KPSwitchRootLayoutHandler {
    public final View b;
    public final boolean d;
    public IPanelConflictLayout e;
    public int a = -1;
    public final int c = 12;

    public KPSwitchRootLayoutHandler(View view) {
        this.b = view;
        this.d = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private IPanelConflictLayout getPanelLayout(View view) {
        IPanelConflictLayout iPanelConflictLayout = this.e;
        if (iPanelConflictLayout != null) {
            return iPanelConflictLayout;
        }
        if (view instanceof IPanelConflictLayout) {
            IPanelConflictLayout iPanelConflictLayout2 = (IPanelConflictLayout) view;
            this.e = iPanelConflictLayout2;
            return iPanelConflictLayout2;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return null;
            }
            IPanelConflictLayout panelLayout = getPanelLayout(viewGroup.getChildAt(i));
            if (panelLayout != null) {
                this.e = panelLayout;
                return panelLayout;
            }
            i++;
        }
    }

    @TargetApi(16)
    public void handleBeforeMeasure(int i, int i2) {
        if (this.d && this.b.getFitsSystemWindows()) {
            Rect rect = new Rect();
            this.b.getWindowVisibleDisplayFrame(rect);
            i2 = rect.bottom - rect.top;
        }
        Log.d("KPSRootLayoutHandler", "onMeasure, width: " + i + " height: " + i2);
        if (i2 < 0) {
            return;
        }
        int i3 = this.a;
        if (i3 < 0) {
            this.a = i2;
            return;
        }
        int i4 = i3 - i2;
        if (i4 == 0) {
            Log.d("KPSRootLayoutHandler", "" + i4 + " == 0 break;");
            return;
        }
        if (Math.abs(i4) == this.c) {
            Log.w("KPSRootLayoutHandler", String.format("offset just equal statusBar height %d", Integer.valueOf(i4)));
            return;
        }
        this.a = i2;
        IPanelConflictLayout panelLayout = getPanelLayout(this.b);
        if (panelLayout == null) {
            Log.w("KPSRootLayoutHandler", "can't find the valid panel conflict layout, give up!");
            return;
        }
        if (Math.abs(i4) < KeyboardUtil.getMinKeyboardHeight(this.b.getContext())) {
            Log.w("KPSRootLayoutHandler", "system bottom-menu-bar(such as HuaWei Mate7) causes layout changed");
            return;
        }
        if (i4 > 0) {
            panelLayout.handleHide();
        } else if (panelLayout.isKeyboardShowing() && panelLayout.isVisible()) {
            panelLayout.handleShow();
        }
    }
}
