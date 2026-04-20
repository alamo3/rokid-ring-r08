package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes3.dex */
class ImmersionDelegate implements Runnable {
    public ImmersionBar a;
    public BarProperties b;
    public OnBarListener c;
    public int d;

    public ImmersionDelegate(Object obj) {
        if (obj instanceof Activity) {
            if (this.a == null) {
                this.a = new ImmersionBar((Activity) obj);
                return;
            }
            return;
        }
        if (obj instanceof Fragment) {
            if (this.a == null) {
                if (obj instanceof DialogFragment) {
                    this.a = new ImmersionBar((DialogFragment) obj);
                    return;
                } else {
                    this.a = new ImmersionBar((Fragment) obj);
                    return;
                }
            }
            return;
        }
        if ((obj instanceof android.app.Fragment) && this.a == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.a = new ImmersionBar((android.app.DialogFragment) obj);
            } else {
                this.a = new ImmersionBar((android.app.Fragment) obj);
            }
        }
    }

    private void barChanged(Configuration configuration) {
        ImmersionBar immersionBar = this.a;
        if (immersionBar == null || !immersionBar.initialized()) {
            return;
        }
        OnBarListener onBarListener = this.a.getBarParams().N;
        this.c = onBarListener;
        if (onBarListener != null) {
            Activity activity = this.a.getActivity();
            if (this.b == null) {
                this.b = new BarProperties();
            }
            this.b.setPortrait(configuration.orientation == 1);
            int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
            if (rotation == 1) {
                this.b.setLandscapeLeft(true);
                this.b.setLandscapeRight(false);
            } else if (rotation == 3) {
                this.b.setLandscapeLeft(false);
                this.b.setLandscapeRight(true);
            } else {
                this.b.setLandscapeLeft(false);
                this.b.setLandscapeRight(false);
            }
            activity.getWindow().getDecorView().post(this);
        }
    }

    public ImmersionBar get() {
        return this.a;
    }

    public void onActivityCreated(Configuration configuration) {
        barChanged(configuration);
    }

    public void onConfigurationChanged(Configuration configuration) {
        ImmersionBar immersionBar = this.a;
        if (immersionBar != null) {
            immersionBar.onConfigurationChanged(configuration);
            barChanged(configuration);
        }
    }

    public void onDestroy() {
        this.b = null;
        ImmersionBar immersionBar = this.a;
        if (immersionBar != null) {
            immersionBar.onDestroy();
            this.a = null;
        }
    }

    public void onResume() {
        ImmersionBar immersionBar = this.a;
        if (immersionBar != null) {
            immersionBar.onResume();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ImmersionBar immersionBar = this.a;
        if (immersionBar == null || immersionBar.getActivity() == null) {
            return;
        }
        Activity activity = this.a.getActivity();
        BarConfig barConfig = new BarConfig(activity);
        this.b.setStatusBarHeight(barConfig.getStatusBarHeight());
        this.b.setNavigationBar(barConfig.hasNavigationBar());
        this.b.setNavigationBarHeight(barConfig.getNavigationBarHeight());
        this.b.setNavigationBarWidth(barConfig.getNavigationBarWidth());
        this.b.setActionBarHeight(barConfig.getActionBarHeight());
        boolean zHasNotchScreen = NotchUtils.hasNotchScreen(activity);
        this.b.setNotchScreen(zHasNotchScreen);
        if (zHasNotchScreen && this.d == 0) {
            int notchHeight = NotchUtils.getNotchHeight(activity);
            this.d = notchHeight;
            this.b.setNotchHeight(notchHeight);
        }
        this.c.onBarChange(this.b);
    }

    public ImmersionDelegate(Activity activity, Dialog dialog) {
        if (this.a == null) {
            this.a = new ImmersionBar(activity, dialog);
        }
    }
}
