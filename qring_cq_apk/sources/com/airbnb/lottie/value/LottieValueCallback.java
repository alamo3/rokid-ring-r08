package com.airbnb.lottie.value;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;

/* JADX INFO: loaded from: classes2.dex */
public class LottieValueCallback<T> {
    public final LottieFrameInfo a;
    public BaseKeyframeAnimation b;
    public Object c;

    public LottieValueCallback() {
        this.a = new LottieFrameInfo();
        this.c = null;
    }

    @Nullable
    public T getValue(LottieFrameInfo<T> lottieFrameInfo) {
        return (T) this.c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final T getValueInternal(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        return getValue(this.a.set(f, f2, t, t2, f3, f4, f5));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void setAnimation(@Nullable BaseKeyframeAnimation<?, ?> baseKeyframeAnimation) {
        this.b = baseKeyframeAnimation;
    }

    public final void setValue(@Nullable T t) {
        this.c = t;
        BaseKeyframeAnimation baseKeyframeAnimation = this.b;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.notifyListeners();
        }
    }

    public LottieValueCallback(@Nullable T t) {
        this.a = new LottieFrameInfo();
        this.c = t;
    }
}
