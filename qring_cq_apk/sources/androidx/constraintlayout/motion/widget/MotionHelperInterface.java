package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public interface MotionHelperInterface extends Animatable, MotionLayout.TransitionListener {
    @Override // androidx.constraintlayout.motion.widget.Animatable
    /* synthetic */ float getProgress();

    boolean isDecorator();

    boolean isUseOnHide();

    boolean isUsedOnShow();

    void onFinishedMotionScene(MotionLayout motionLayout);

    void onPostDraw(Canvas canvas);

    void onPreDraw(Canvas canvas);

    void onPreSetup(MotionLayout motionLayout, HashMap<View, MotionController> map);

    /* synthetic */ void onTransitionChange(MotionLayout motionLayout, int i, int i2, float f);

    /* synthetic */ void onTransitionCompleted(MotionLayout motionLayout, int i);

    /* synthetic */ void onTransitionStarted(MotionLayout motionLayout, int i, int i2);

    /* synthetic */ void onTransitionTrigger(MotionLayout motionLayout, int i, boolean z, float f);

    @Override // androidx.constraintlayout.motion.widget.Animatable
    /* synthetic */ void setProgress(float f);
}
