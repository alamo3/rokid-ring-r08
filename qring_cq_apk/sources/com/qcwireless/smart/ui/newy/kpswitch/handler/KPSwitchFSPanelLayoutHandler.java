package com.qcwireless.smart.ui.newy.kpswitch.handler;

import android.view.View;
import android.view.Window;
import com.qcwireless.smart.ui.newy.kpswitch.IFSPanelConflictLayout;
import com.qcwireless.smart.ui.newy.kpswitch.util.KeyboardUtil;

/* JADX INFO: loaded from: classes4.dex */
public class KPSwitchFSPanelLayoutHandler implements IFSPanelConflictLayout {
    public final View a;
    public boolean b;
    public View c;

    public KPSwitchFSPanelLayoutHandler(View view) {
        this.a = view;
    }

    private void restoreFocusView() {
        this.a.setVisibility(4);
        KeyboardUtil.showKeyboard(this.c);
    }

    private void saveFocusView(View view) {
        this.c = view;
        view.clearFocus();
        this.a.setVisibility(8);
    }

    public void onKeyboardShowing(boolean z) {
        this.b = z;
        if (!z && this.a.getVisibility() == 4) {
            this.a.setVisibility(8);
        }
        if (z || this.c == null) {
            return;
        }
        restoreFocusView();
        this.c = null;
    }

    @Override // com.qcwireless.smart.ui.newy.kpswitch.IFSPanelConflictLayout
    public void recordKeyboardStatus(Window window) {
        View currentFocus = window.getCurrentFocus();
        if (currentFocus == null) {
            return;
        }
        if (this.b) {
            saveFocusView(currentFocus);
        } else {
            currentFocus.clearFocus();
        }
    }
}
