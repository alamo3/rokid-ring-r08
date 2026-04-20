package com.qcwireless.smart.ui.config.birthday.dateselector;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public class DrawClock extends View {
    public DisplayMetrics a;
    public int b;
    public int c;
    public Calendar d;
    public long e;
    public int f;
    public int g;
    public int h;
    public Paint i;
    public Paint j;
    public Paint k;
    public Paint l;
    public Paint m;
    public Paint n;

    public DrawClock(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.a = displayMetrics;
        this.b = displayMetrics.widthPixels;
        this.c = displayMetrics.heightPixels;
        this.d = Calendar.getInstance();
        this.e = System.currentTimeMillis();
        this.f = this.d.get(13);
        this.g = this.d.get(12);
        this.h = this.d.get(10);
    }

    private void drawIndicator(Canvas canvas, float f, float f2, float f3, float f4, int i, int i2, Paint paint) {
        canvas.save();
        canvas.drawLine(f, f2, f3, f4, paint);
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float fSqrt = (float) Math.sqrt((f5 * f5) + (f6 * f6));
        float f7 = i2 / fSqrt;
        float f8 = f3 - (f7 * f5);
        float f9 = f4 - (f7 * f6);
        Path path = new Path();
        path.moveTo(f3, f4);
        float f10 = i / fSqrt;
        float f11 = f6 * f10;
        float f12 = f10 * f5;
        path.lineTo(f8 + f11, f9 - f12);
        path.lineTo(f8 - f11, f9 + f12);
        path.close();
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    private void drawTime(Canvas canvas) {
        int i = this.f;
        float f = (i * 6) / 1.0f;
        int i2 = this.g;
        float f2 = (i2 * 6) + ((i * 6) / 60.0f);
        float f3 = (this.h * 30) + ((i2 * 6) / 360.0f);
        Log.d("Tag", "hrRot" + f3 + ", minRot" + f2 + ", secRot" + f);
        Paint paint = new Paint();
        this.l = paint;
        paint.setStrokeWidth(8.0f);
        Paint paint2 = new Paint();
        this.m = paint2;
        paint2.setStrokeWidth(5.0f);
        Paint paint3 = new Paint();
        this.n = paint3;
        paint3.setStrokeWidth(3.0f);
        canvas.save();
        canvas.translate(this.b / 2, this.c / 4);
        canvas.rotate(f3, 0.0f, 0.0f);
        drawIndicator(canvas, 0.0f, 0.0f, 0.0f, -70.0f, 10, 20, this.l);
        canvas.rotate(-f3, 0.0f, 0.0f);
        canvas.rotate(f2, 0.0f, 0.0f);
        drawIndicator(canvas, 0.0f, 0.0f, 0.0f, -160.0f, 10, 30, this.m);
        canvas.rotate(-f2, 0.0f, 0.0f);
        canvas.rotate(f, 0.0f, 0.0f);
        canvas.drawLine(0.0f, 0.0f, 0.0f, -240.0f, this.n);
        canvas.rotate(-f, 0.0f, 0.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Paint paint = new Paint();
        this.i = paint;
        paint.setStrokeWidth(3.0f);
        this.i.setStyle(Paint.Style.STROKE);
        this.i.setAntiAlias(true);
        this.i.setStrokeWidth(5.0f);
        int i = this.b;
        canvas.drawCircle(i / 2, this.c / 4, i / 3, this.i);
        Paint paint2 = new Paint();
        this.j = paint2;
        paint2.setStrokeWidth(10.0f);
        canvas.drawCircle(this.b / 2, this.c / 4, 10.0f, this.j);
        this.k = new Paint();
        int i2 = 0;
        while (i2 < 60) {
            if (i2 == 0 || i2 == 5 || i2 == 10 || i2 == 15 || i2 == 20 || i2 == 25 || i2 == 30 || i2 == 35 || i2 == 40 || i2 == 45 || i2 == 50 || i2 == 55) {
                this.k.setStrokeWidth(5.0f);
                this.k.setTextSize(40.0f);
                int i3 = this.b;
                int i4 = this.c;
                canvas.drawLine(i3 / 2, (i4 / 4) - (i3 / 3), i3 / 2, ((i4 / 4) - (i3 / 3)) + 50, this.k);
                String strValueOf = i2 == 0 ? String.valueOf(12) : String.valueOf(i2 / 5);
                canvas.drawText(strValueOf, (this.b / 2) - (this.k.measureText(strValueOf) / 2.0f), ((this.c / 4) - (this.b / 3)) + 90, this.k);
            } else {
                this.k.setStrokeWidth(3.0f);
                int i5 = this.b;
                int i6 = this.c;
                canvas.drawLine(i5 / 2, (i6 / 4) - (i5 / 3), i5 / 2, ((i6 / 4) - (i5 / 3)) + 30, this.k);
            }
            canvas.rotate(6.0f, this.b / 2, this.c / 4);
            i2++;
        }
        drawTime(canvas);
        new Timer().schedule(new TimerTask() { // from class: com.qcwireless.smart.ui.config.birthday.dateselector.DrawClock.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                DrawClock.this.postInvalidate();
            }
        }, 0L, 1000L);
    }

    public void refreshClock() {
        postInvalidate();
    }
}
