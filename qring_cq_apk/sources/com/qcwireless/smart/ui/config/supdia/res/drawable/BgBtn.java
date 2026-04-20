package com.qcwireless.smart.ui.config.supdia.res.drawable;

import android.R;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class BgBtn extends StateListDrawable {
    public BgBtn(int i, int i2, int i3, int i4, int i5) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new BgRoundRectShape(i, i2, i3, i4).getRoundRectShape());
        shapeDrawable.getPaint().setColor(-1381654);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new BgRoundRectShape(i, i2, i3, i4).getRoundRectShape());
        shapeDrawable2.getPaint().setColor(i5);
        addState(new int[]{R.attr.state_pressed}, shapeDrawable);
        addState(new int[]{-16842919}, shapeDrawable2);
    }
}
