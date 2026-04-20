package com.qcwireless.smart.ui.config.ninepic;

import com.qcwireless.smart.ui.config.ninepic.effects.BaseEffects;
import com.qcwireless.smart.ui.config.ninepic.effects.FadeIn;
import com.qcwireless.smart.ui.config.ninepic.effects.Fall;
import com.qcwireless.smart.ui.config.ninepic.effects.FlipH;
import com.qcwireless.smart.ui.config.ninepic.effects.FlipV;
import com.qcwireless.smart.ui.config.ninepic.effects.NewsPaper;
import com.qcwireless.smart.ui.config.ninepic.effects.RotateBottom;
import com.qcwireless.smart.ui.config.ninepic.effects.RotateLeft;
import com.qcwireless.smart.ui.config.ninepic.effects.Shake;
import com.qcwireless.smart.ui.config.ninepic.effects.SideFall;
import com.qcwireless.smart.ui.config.ninepic.effects.SlideBottom;
import com.qcwireless.smart.ui.config.ninepic.effects.SlideLeft;
import com.qcwireless.smart.ui.config.ninepic.effects.SlideRight;
import com.qcwireless.smart.ui.config.ninepic.effects.SlideTop;
import com.qcwireless.smart.ui.config.ninepic.effects.Slit;

/* JADX INFO: loaded from: classes4.dex */
public enum Effectstype {
    Fadein(FadeIn.class),
    Slideleft(SlideLeft.class),
    Slidetop(SlideTop.class),
    SlideBottom(SlideBottom.class),
    Slideright(SlideRight.class),
    Fall(Fall.class),
    Newspager(NewsPaper.class),
    Fliph(FlipH.class),
    Flipv(FlipV.class),
    RotateBottom(RotateBottom.class),
    RotateLeft(RotateLeft.class),
    Slit(Slit.class),
    Shake(Shake.class),
    Sidefill(SideFall.class);

    private Class<? extends BaseEffects> effectsClazz;

    Effectstype(Class cls) {
        this.effectsClazz = cls;
    }

    public BaseEffects getAnimator() {
        try {
            return this.effectsClazz.newInstance();
        } catch (ClassCastException unused) {
            throw new Error("Can not init animatorClazz instance");
        } catch (IllegalAccessException unused2) {
            throw new Error("Can not init animatorClazz instance");
        } catch (InstantiationException unused3) {
            throw new Error("Can not init animatorClazz instance");
        }
    }
}
