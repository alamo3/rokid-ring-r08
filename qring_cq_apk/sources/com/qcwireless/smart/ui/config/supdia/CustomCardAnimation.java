package com.qcwireless.smart.ui.config.supdia;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.os.CountDownTimer;
import android.view.Display;
import android.view.WindowManager;
import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes4.dex */
public class CustomCardAnimation {
    public Context a;
    public CardView b;
    public int c;
    public long d;

    public CustomCardAnimation(Context context, CardView cardView, int i) {
        this.d = 500L;
        if (cardView == null) {
            throw new IllegalArgumentException("CardView can not be null, please check it!");
        }
        if (context == null) {
            throw new IllegalArgumentException("Context can not be null, please check it!");
        }
        if (i <= 0) {
            throw new IllegalArgumentException("Start Card Position can not be <= 0, please check it!");
        }
        this.b = cardView;
        this.a = context;
        this.c = i;
        animationCustomCardStart();
    }

    @TargetApi(14)
    private void animationCustomCardStart() {
        final int screenSize = getScreenSize(this.a);
        new CountDownTimer(300L, 1L) { // from class: com.qcwireless.smart.ui.config.supdia.CustomCardAnimation.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                CustomCardAnimation.this.b.setTranslationY(screenSize - ((int) (((double) CustomCardAnimation.this.c) * 1.7d)));
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                CustomCardAnimation.this.b.setTranslationY(screenSize - ((int) (((double) CustomCardAnimation.this.c) * 1.7d)));
            }
        }.start();
    }

    private int getScreenSize(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.y;
    }

    @TargetApi(14)
    public void animationCustomCardDown() {
        final int screenSize = getScreenSize(this.a);
        new CountDownTimer(1L, 1L) { // from class: com.qcwireless.smart.ui.config.supdia.CustomCardAnimation.2
            @Override // android.os.CountDownTimer
            public void onFinish() {
                CustomCardAnimation.this.b.animate().translationY(screenSize - ((int) (((double) CustomCardAnimation.this.c) * 1.7d))).setDuration(CustomCardAnimation.this.d).start();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        }.start();
    }

    @TargetApi(14)
    public void animationCustomCardUp() {
        final int screenSize = getScreenSize(this.a);
        new CountDownTimer(1L, 1L) { // from class: com.qcwireless.smart.ui.config.supdia.CustomCardAnimation.3
            @Override // android.os.CountDownTimer
            public void onFinish() {
                CustomCardAnimation.this.b.animate().translationY(screenSize - (CustomCardAnimation.this.b.getHeight() + CustomCardAnimation.this.c)).setDuration(CustomCardAnimation.this.d).start();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        }.start();
    }

    public CustomCardAnimation(Context context, CardView cardView, int i, long j) {
        this.d = 500L;
        if (cardView == null) {
            throw new IllegalArgumentException("CardView can not be null, please check it!");
        }
        if (context == null) {
            throw new IllegalArgumentException("Context can not be null, please check it!");
        }
        if (i > 0) {
            this.b = cardView;
            this.a = context;
            this.c = i;
            this.d = j;
            animationCustomCardStart();
            return;
        }
        throw new IllegalArgumentException("Start Card Position can not be <= 0, please check it!");
    }
}
