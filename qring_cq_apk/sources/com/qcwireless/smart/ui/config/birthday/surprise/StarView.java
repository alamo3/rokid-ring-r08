package com.qcwireless.smart.ui.config.birthday.surprise;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import com.qcwireless.smart.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class StarView extends View {
    public Context a;
    public int b;
    public ArrayList c;
    public ValueAnimator d;
    public long e;
    public long f;
    public Matrix g;
    public int[] h;

    public StarView(Context context) {
        super(context);
        this.b = 0;
        this.c = new ArrayList();
        this.g = new Matrix();
        int i = R.drawable.bg_10_muslim_item_shape;
        this.h = new int[]{i, i, i, i, i, i};
        this.a = context;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatCount(-1);
        this.d.setDuration(500L);
        this.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.qcwireless.smart.ui.config.birthday.surprise.StarView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Log.d("123", "--------onAnimationUpdate--------");
                float f = (r0 - r6.f) / 1000.0f;
                StarView.this.f = System.currentTimeMillis();
                for (int i2 = 0; i2 < StarView.this.b; i2++) {
                    Star star = (Star) StarView.this.c.get(i2);
                    float f2 = star.b + (star.d * f);
                    star.b = f2;
                    if (f2 > StarView.this.getHeight()) {
                        star.b = 0 - star.g;
                    }
                    star.c += star.e * f;
                }
                StarView.this.invalidate();
            }
        });
    }

    public void addStars(int i) {
        if (this.b <= 100) {
            for (int i2 = 0; i2 < i; i2++) {
                ArrayList arrayList = this.c;
                float width = getWidth();
                int[] iArr = this.h;
                arrayList.add(Star.createStar(width, iArr[i2 % iArr.length], this.a));
            }
            this.b += i;
        }
    }

    public int getStarNums() {
        return this.b;
    }

    public boolean isRunning() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator == null) {
            return false;
        }
        return valueAnimator.isRunning();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Log.e("123", "--------onDraw--------");
        for (int i = 0; i < this.b; i++) {
            Star star = (Star) this.c.get(i);
            this.g.setTranslate((-star.f) / 2, (-star.g) / 2);
            this.g.postRotate(star.c);
            this.g.postTranslate((star.f / 2) + star.a, (star.g / 2) + star.b);
            canvas.drawBitmap(star.h, this.g, null);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c.clear();
        this.b = 0;
        addStars(0);
        this.d.cancel();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.e = jCurrentTimeMillis;
        this.f = jCurrentTimeMillis;
        this.d.start();
    }

    public void pause() {
        if (this.d.isRunning()) {
            this.d.cancel();
        }
    }

    public void start() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.e = jCurrentTimeMillis;
        this.f = jCurrentTimeMillis;
        if (this.d.isRunning()) {
            return;
        }
        this.d.start();
    }

    public void stop() {
        if (this.d.isRunning()) {
            this.d.cancel();
        }
        this.d.removeAllUpdateListeners();
        this.d = null;
    }
}
