package com.qcwireless.smart.ui.newy.kpswitch.util;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import com.qcwireless.smart.ui.newy.kpswitch.IPanelHeightTarget;

/* JADX INFO: loaded from: classes4.dex */
public class KeyboardUtil {
    public static int a;
    public static int b;
    public static int c;
    public static int d;

    public static class KeyboardStatusListener implements ViewTreeObserver.OnGlobalLayoutListener {
        public final ViewGroup b;
        public final IPanelHeightTarget c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public boolean h;
        public final OnKeyboardShowingListener i;
        public final int j;
        public int l;
        public int a = 0;
        public boolean k = false;

        public KeyboardStatusListener(boolean z, boolean z2, boolean z3, ViewGroup viewGroup, IPanelHeightTarget iPanelHeightTarget, OnKeyboardShowingListener onKeyboardShowingListener, int i) {
            this.b = viewGroup;
            this.c = iPanelHeightTarget;
            this.d = z;
            this.e = z2;
            this.f = z3;
            this.g = StatusBarHeightUtil.getStatusBarHeight(viewGroup.getContext());
            this.i = onKeyboardShowingListener;
            this.j = i;
        }

        private void calculateKeyboardHeight(int i) {
            int iAbs;
            int validPanelHeight;
            if (this.a == 0) {
                this.a = i;
                this.c.refreshHeight(KeyboardUtil.getValidPanelHeight(getContext()));
                return;
            }
            if (KPSwitchConflictUtil.isHandleByPlaceholder(this.d, this.e, this.f)) {
                iAbs = ((View) this.b.getParent()).getHeight() - i;
                Log.d("KeyboardStatusListener", String.format("action bar over layout %d display height: %d", Integer.valueOf(((View) this.b.getParent()).getHeight()), Integer.valueOf(i)));
            } else {
                iAbs = Math.abs(i - this.a);
            }
            if (iAbs <= KeyboardUtil.getMinKeyboardHeight(getContext())) {
                return;
            }
            Log.d("KeyboardStatusListener", String.format("pre display height: %d display height: %d keyboard: %d ", Integer.valueOf(this.a), Integer.valueOf(i), Integer.valueOf(iAbs)));
            if (iAbs == this.g) {
                Log.w("KeyboardStatusListener", String.format("On global layout change get keyboard height just equal statusBar height %d", Integer.valueOf(iAbs)));
            } else {
                if (!KeyboardUtil.saveKeyboardHeight(getContext(), iAbs) || this.c.getHeight() == (validPanelHeight = KeyboardUtil.getValidPanelHeight(getContext()))) {
                    return;
                }
                this.c.refreshHeight(validPanelHeight);
            }
        }

        private void calculateKeyboardShowing(int i) {
            boolean z;
            View view = (View) this.b.getParent();
            int height = view.getHeight() - view.getPaddingTop();
            if (!KPSwitchConflictUtil.isHandleByPlaceholder(this.d, this.e, this.f)) {
                int i2 = this.b.getResources().getDisplayMetrics().heightPixels;
                if (!this.e && i2 == height) {
                    Log.w("KeyboardStatusListener", String.format("skip the keyboard status calculate, the current activity is paused. and phone-display-height %d, root-height+actionbar-height %d", Integer.valueOf(i2), Integer.valueOf(height)));
                    return;
                }
                int i3 = this.l;
                if (i3 == 0) {
                    z = this.h;
                } else {
                    z = i < i3 - KeyboardUtil.getMinKeyboardHeight(getContext());
                }
                this.l = Math.max(this.l, height);
            } else if (this.e || height - i != this.g) {
                z = height > i;
            } else {
                z = this.h;
            }
            if (this.h != z) {
                Log.d("KeyboardStatusListener", String.format("displayHeight %d actionBarOverlayLayoutHeight %d keyboard status change: %B", Integer.valueOf(i), Integer.valueOf(height), Boolean.valueOf(z)));
                this.c.onKeyboardShowing(z);
                OnKeyboardShowingListener onKeyboardShowingListener = this.i;
                if (onKeyboardShowingListener != null) {
                    onKeyboardShowingListener.onKeyboardShowing(z);
                }
            }
            this.h = z;
        }

        private Context getContext() {
            return this.b.getContext();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @TargetApi(13)
        public void onGlobalLayout() {
            int i;
            View childAt = this.b.getChildAt(0);
            View view = (View) this.b.getParent();
            Rect rect = new Rect();
            if (this.e) {
                view.getWindowVisibleDisplayFrame(rect);
                i = rect.bottom - rect.top;
                if (!this.k) {
                    this.k = i == this.j;
                }
                if (!this.k) {
                    i += this.g;
                }
            } else if (childAt != null) {
                childAt.getWindowVisibleDisplayFrame(rect);
                i = rect.bottom - rect.top;
            } else {
                Log.w("KeyBordUtil", "user root view not ready so ignore global layout changed!");
                i = -1;
            }
            if (i == -1) {
                return;
            }
            calculateKeyboardHeight(i);
            calculateKeyboardShowing(i);
            this.a = i;
        }
    }

    public interface OnKeyboardShowingListener {
        void onKeyboardShowing(boolean z);
    }

    @TargetApi(13)
    public static ViewTreeObserver.OnGlobalLayoutListener attach(Activity activity, IPanelHeightTarget iPanelHeightTarget, OnKeyboardShowingListener onKeyboardShowingListener) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        boolean zIsFullScreen = ViewUtil.isFullScreen(activity);
        boolean zIsTranslucentStatus = ViewUtil.isTranslucentStatus(activity);
        boolean zIsFitsSystemWindows = ViewUtil.isFitsSystemWindows(activity);
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        KeyboardStatusListener keyboardStatusListener = new KeyboardStatusListener(zIsFullScreen, zIsTranslucentStatus, zIsFitsSystemWindows, viewGroup, iPanelHeightTarget, onKeyboardShowingListener, point.y);
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(keyboardStatusListener);
        return keyboardStatusListener;
    }

    @TargetApi(16)
    public static void detach(Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        ((ViewGroup) activity.findViewById(R.id.content)).getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static int getKeyboardHeight(Context context) {
        if (a == 0) {
            a = KeyBoardSharedPreferences.get(context, getMinPanelHeight(context.getResources()));
        }
        return a;
    }

    public static int getMaxPanelHeight(Resources resources) {
        if (b == 0) {
            b = resources.getDimensionPixelSize(com.qcwireless.smart.R.dimen.qc_dp_8);
        }
        return b;
    }

    public static int getMinKeyboardHeight(Context context) {
        if (d == 0) {
            d = context.getResources().getDimensionPixelSize(com.qcwireless.smart.R.dimen.qc_dp_8);
        }
        return d;
    }

    public static int getMinPanelHeight(Resources resources) {
        if (c == 0) {
            c = resources.getDimensionPixelSize(com.qcwireless.smart.R.dimen.qc_dp_8);
        }
        return c;
    }

    public static int getValidPanelHeight(Context context) {
        return Math.min(getMaxPanelHeight(context.getResources()), Math.max(getMinPanelHeight(context.getResources()), getKeyboardHeight(context)));
    }

    public static void hideKeyboard(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean saveKeyboardHeight(Context context, int i) {
        if (a == i || i < 0) {
            return false;
        }
        a = i;
        Log.d("KeyBordUtil", String.format("save keyboard: %d", Integer.valueOf(i)));
        return KeyBoardSharedPreferences.save(context, i);
    }

    public static void showKeyboard(View view) {
        view.requestFocus();
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }

    public static ViewTreeObserver.OnGlobalLayoutListener attach(Activity activity, IPanelHeightTarget iPanelHeightTarget) {
        return attach(activity, iPanelHeightTarget, null);
    }
}
