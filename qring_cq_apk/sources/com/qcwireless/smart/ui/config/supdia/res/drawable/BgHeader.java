package com.qcwireless.smart.ui.config.supdia.res.drawable;

import android.graphics.drawable.ShapeDrawable;
import com.qcwireless.smart.ui.config.supdia.view.Controller;

/* JADX INFO: loaded from: classes4.dex */
public class BgHeader extends ShapeDrawable {
    public BgHeader(Controller.Params params) {
        getPaint().setColor(params.mBackgroundColor);
        int i = params.mRadius;
        setShape(new BgRoundRectShape(i, i, 0, 0).getRoundRectShape());
    }
}
