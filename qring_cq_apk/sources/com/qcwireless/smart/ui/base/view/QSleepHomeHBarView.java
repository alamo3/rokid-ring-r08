package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QSleepHomeHBarView extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public int d;
    public int e;
    public SleepDataBean f;
    public Context g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public String m;
    public String n;

    public static class SleepDataBean {
        public long a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public float g;
        public float h;
        public float i;
        public float j;
        public float k;
        public float l;

        public SleepDataBean(long j, int i, int i2, int i3, int i4, int i5, float f, float f2, float f3, float f4) {
            this.a = j;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = f;
            this.h = f2;
            this.i = f3;
            this.j = f4;
        }

        public int getAwake() {
            return this.e;
        }

        public float getAwakeScale() {
            return this.i;
        }

        public float getDeepScale() {
            return this.g;
        }

        public int getDeepTime() {
            return this.c;
        }

        public float getLightScale() {
            return this.h;
        }

        public int getLightTime() {
            return this.d;
        }

        public float getRadipScale() {
            return this.j;
        }

        public int getRadipTime() {
            return this.f;
        }

        public int getTotalTime() {
            return this.b;
        }

        public long getUnixTime() {
            return this.a;
        }

        public float getX() {
            return this.k;
        }

        public float getY() {
            return this.l;
        }

        public void setAwake(int i) {
            this.e = i;
        }

        public void setAwakeScale(float f) {
            this.i = f;
        }

        public void setDeepScale(float f) {
            this.g = f;
        }

        public void setDeepTime(int i) {
            this.c = i;
        }

        public void setLightScale(float f) {
            this.h = f;
        }

        public void setLightTime(int i) {
            this.d = i;
        }

        public void setRadipScale(float f) {
            this.j = f;
        }

        public void setRadipTime(int i) {
            this.f = i;
        }

        public void setTotalTime(int i) {
            this.b = i;
        }

        public void setUnixTime(long j) {
            this.a = j;
        }

        public void setX(float f) {
            this.k = f;
        }

        public void setY(float f) {
            this.l = f;
        }
    }

    public QSleepHomeHBarView(Context context) {
        super(context);
        this.d = 20;
        this.e = 720;
        this.h = 1080;
        this.i = 60;
        this.j = 30;
        this.m = "";
        this.n = "";
        this.g = context;
        initPaint(context, null);
    }

    private void initAttr(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            context.obtainStyledAttributes(attributeSet, R.styleable.qc_chart).recycle();
        }
    }

    public float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
    }

    public float getTextHeight(Paint paint, String str) {
        paint.getTextBounds(str, 0, str.length(), new Rect());
        return r0.height();
    }

    public float getTextWidth(Paint paint, String str) {
        float fCeil = 0.0f;
        if (str != null && str.length() > 0) {
            int length = str.length();
            paint.getTextWidths(str, new float[length]);
            for (int i = 0; i < length; i++) {
                fCeil += (float) Math.ceil(r2[i]);
            }
        }
        return fCeil;
    }

    public void initPaint(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.a.setStrokeWidth(dp2px(context, 12.0f));
        this.a.setColor(SkinCompatResources.getColor(context, R.color.sleep_item_home_progress_1));
        this.a.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint();
        this.b = paint3;
        paint3.setAntiAlias(true);
        this.b.setStyle(style);
        this.b.setStrokeWidth(dp2px(context, 2.0f));
        this.b.setColor(SkinCompatResources.getColor(context, R.color.sleep_item_home_progress_1));
        Paint paint4 = new Paint();
        this.c = paint4;
        paint4.setAntiAlias(true);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setColor(SkinCompatResources.getColor(context, R.color.sleep_item_home_progress_1));
        this.c.setStrokeWidth(2.0f);
        this.c.setTextSize(dp2px(context, 10.0f));
        initAttr(context, attributeSet);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        SleepDataBean sleepDataBean = this.f;
        if (sleepDataBean == null) {
            XLog.i("currBean=null");
            return;
        }
        if (this.e <= 540) {
            this.e = sleepDataBean.b + 60;
        } else {
            this.e = sleepDataBean.b + 90;
        }
        float totalTime = (int) ((this.f.getTotalTime() * ((this.h - this.d) + dp2px(this.g, 20.0f))) / this.e);
        int lightScale = (int) ((this.f.getLightScale() * totalTime) - dp2px(this.g, 20.0f));
        int deepScale = (int) ((this.f.getDeepScale() * totalTime) - dp2px(this.g, 10.0f));
        int awakeScale = (int) (this.f.getAwakeScale() * totalTime);
        int radipScale = (int) ((this.f.getRadipScale() * totalTime) - dp2px(this.g, 10.0f));
        canvas.drawLine(this.d + lightScale, dp2px(this.g, 14.0f), dp2px(this.g, 14.0f) + this.d + lightScale, dp2px(this.g, 14.0f), this.b);
        canvas.drawLine(this.d, dp2px(this.g, 14.0f), this.d + lightScale, dp2px(this.g, 14.0f), this.a);
        canvas.drawLine(dp2px(this.g, 14.0f) + this.d + lightScale, dp2px(this.g, 14.0f), dp2px(this.g, 14.0f) + this.d + lightScale + deepScale, dp2px(this.g, 14.0f), this.a);
        if (radipScale > 0) {
            if (radipScale > 0) {
                canvas.drawLine(dp2px(this.g, 5.0f) + this.d + lightScale + deepScale + dp2px(this.g, 14.0f), dp2px(this.g, 14.0f), (dp2px(this.g, 14.0f) * 2.0f) + this.d + lightScale + deepScale, dp2px(this.g, 14.0f), this.b);
                canvas.drawLine((dp2px(this.g, 14.0f) * 2.0f) + this.d + lightScale + deepScale, dp2px(this.g, 14.0f), radipScale + this.d + lightScale + deepScale + (dp2px(this.g, 14.0f) * 2.0f), dp2px(this.g, 14.0f), this.a);
            }
            if (awakeScale > 0) {
                float f = radipScale;
                canvas.drawLine(dp2px(this.g, 5.0f) + this.d + lightScale + deepScale + (dp2px(this.g, 14.0f) * 2.0f) + f, dp2px(this.g, 14.0f), this.d + lightScale + deepScale + (dp2px(this.g, 14.0f) * 3.0f) + f, dp2px(this.g, 14.0f), this.b);
                canvas.drawLine((dp2px(this.g, 14.0f) * 3.0f) + this.d + lightScale + deepScale + radipScale, dp2px(this.g, 14.0f), awakeScale + this.d + lightScale + deepScale + radipScale + (dp2px(this.g, 14.0f) * 3.0f), dp2px(this.g, 14.0f), this.a);
            }
        } else if (awakeScale > 0) {
            canvas.drawLine(dp2px(this.g, 14.0f) + this.d + lightScale + deepScale, dp2px(this.g, 14.0f), (dp2px(this.g, 14.0f) * 2.0f) + this.d + lightScale + deepScale, dp2px(this.g, 14.0f), this.b);
            canvas.drawLine((dp2px(this.g, 14.0f) * 2.0f) + this.d + lightScale + deepScale, dp2px(this.g, 14.0f), awakeScale + this.d + lightScale + deepScale + (dp2px(this.g, 14.0f) * 2.0f), dp2px(this.g, 14.0f), this.a);
        }
        float textWidth = this.d - (getTextWidth(this.a, "00:00") / 2.0f);
        float textWidth2 = (this.h - (this.d * 2)) - (getTextWidth(this.a, "00:00") * 2.0f);
        canvas.drawText(this.m, textWidth, dp2px(this.g, 30.0f), this.c);
        canvas.drawText(this.n, textWidth2, dp2px(this.g, 30.0f), this.c);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.h = getMySize(this.j, i);
        if (getLayoutParams().height == -2) {
            this.i = this.j;
        } else {
            this.i = getMySize(this.j, i2);
        }
        setMeasuredDimension(this.h, this.i);
        this.j = (int) dp2px(this.g, 60.0f);
        setMeasuredDimension(this.h, this.i);
        SleepDataBean sleepDataBean = this.f;
        if (sleepDataBean != null) {
            setData(sleepDataBean, this.k, this.l);
        }
        postInvalidate();
    }

    public float px2dp(Context context, float f) {
        return (f / context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public void setData(SleepDataBean sleepDataBean, int i, int i2) {
        this.f = sleepDataBean;
        this.k = i;
        this.l = i2;
        if (this.e <= 540) {
            this.e = (int) (sleepDataBean.b + dp2px(this.g, 30.0f));
        } else {
            this.e = (int) (sleepDataBean.b + dp2px(this.g, 60.0f));
        }
        this.m = new DateUtil(i, true).getHHmmDate();
        this.n = new DateUtil(i2, true).getHHmmDate();
        postInvalidate();
    }

    public QSleepHomeHBarView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 20;
        this.e = 720;
        this.h = 1080;
        this.i = 60;
        this.j = 30;
        this.m = "";
        this.n = "";
        this.g = context;
        initPaint(context, attributeSet);
    }

    public QSleepHomeHBarView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = 20;
        this.e = 720;
        this.h = 1080;
        this.i = 60;
        this.j = 30;
        this.m = "";
        this.n = "";
        this.g = context;
        initPaint(context, attributeSet);
    }

    public QSleepHomeHBarView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.d = 20;
        this.e = 720;
        this.h = 1080;
        this.i = 60;
        this.j = 30;
        this.m = "";
        this.n = "";
        this.g = context;
        initPaint(context, attributeSet);
    }
}
