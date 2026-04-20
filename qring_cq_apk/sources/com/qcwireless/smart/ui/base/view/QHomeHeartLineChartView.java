package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QHomeHeartLineChartView extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Path f;
    public Path g;
    public Path h;
    public int i;
    public int j;
    public QHeartLineChartView.HeartDataBean k;
    public int[] l;
    public List m;
    public int n;
    public float[] o;
    public int[] p;
    public int[] q;
    public int r;
    public int s;
    public int t;
    public int u;
    public Context v;
    public int w;
    public List x;
    public int y;
    public Map z;

    public class XTextChange {
        public int a;
        public int b;
        public String c;
        public float d;
        public float e;

        public XTextChange() {
        }

        public String getLabel() {
            return this.c;
        }

        public int getMax() {
            return this.b;
        }

        public int getMin() {
            return this.a;
        }

        public float getX() {
            return this.d;
        }

        public float getY() {
            return this.e;
        }

        public void setLabel(String str) {
            this.c = str;
        }

        public void setMax(int i) {
            this.b = i;
        }

        public void setMin(int i) {
            this.a = i;
        }

        public void setX(float f) {
            this.d = f;
        }

        public void setY(float f) {
            this.e = f;
        }
    }

    public QHomeHeartLineChartView(Context context) {
        super(context);
        this.i = 1440;
        this.j = 200;
        this.m = new ArrayList();
        this.n = 10;
        this.o = new float[]{0.01f, 0.1f, 5.0f};
        this.p = new int[0];
        this.q = new int[0];
        this.t = 30;
        this.u = 120;
        this.w = 5;
        this.x = new ArrayList();
        this.y = 30;
        this.z = new ArrayMap();
        this.v = context;
        init(context, null);
    }

    private void filterData(List<QHeartLineChartView.HeartDataBean> list) {
        for (int i = 0; i < list.size(); i++) {
            QHeartLineChartView.HeartDataBean heartDataBean = list.get(i);
            heartDataBean.c = (this.y + ((heartDataBean.getMin() * (this.r - (this.y * 2))) / this.i)) - this.n;
            heartDataBean.d = (this.u - this.t) - ((heartDataBean.getValue() * (this.s - this.t)) / this.j);
            if (i <= 0) {
                heartDataBean.setBegin(true);
            }
            this.z.put(heartDataBean.getMin() + "", heartDataBean);
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            QHeartLineChartView.HeartDataBean heartDataBean2 = (QHeartLineChartView.HeartDataBean) this.m.get(i2);
            this.z.put(heartDataBean2.getMin() + "", heartDataBean2);
            if (heartDataBean2.isBegin()) {
                this.k = heartDataBean2;
                this.f.moveTo(heartDataBean2.c, heartDataBean2.d);
                this.g.moveTo(heartDataBean2.c, heartDataBean2.d);
                this.f.lineTo(heartDataBean2.c, heartDataBean2.d);
                this.g.lineTo(heartDataBean2.c, heartDataBean2.d);
            } else {
                this.f.lineTo(heartDataBean2.c, heartDataBean2.d);
                this.g.lineTo(heartDataBean2.c, heartDataBean2.d);
                if ((i2 < this.m.size() - 1 && ((QHeartLineChartView.HeartDataBean) this.m.get(i2 + 1)).isBegin()) || i2 == this.m.size() - 1) {
                    this.g.lineTo(heartDataBean2.c, this.s - this.t);
                    this.g.lineTo(this.k.c, this.s - this.t);
                    this.g.lineTo(this.k.c, heartDataBean2.d);
                    this.g.close();
                }
            }
        }
        Path path = this.h;
        float f = this.n;
        int i3 = this.u;
        int i4 = this.t;
        path.moveTo(f, (i3 - i4) - ((this.s - i4) / this.j));
        Path path2 = this.h;
        float textWidth = (this.r - (this.n * 2)) - getTextWidth(this.e, "00");
        int i5 = this.u;
        int i6 = this.t;
        path2.lineTo(textWidth, (i5 - i6) - ((this.s - i6) / this.j));
        Path path3 = this.h;
        float f2 = this.n;
        int i7 = this.u;
        int i8 = this.t;
        path3.moveTo(f2, (i7 - i8) - (((this.s - i8) * 40) / this.j));
        Path path4 = this.h;
        float textWidth2 = (this.r - (this.n * 2)) - getTextWidth(this.e, "00");
        int i9 = this.u;
        int i10 = this.t;
        path4.lineTo(textWidth2, (i9 - i10) - (((this.s - i10) * 40) / this.j));
        Path path5 = this.h;
        float f3 = this.n;
        int i11 = this.u;
        int i12 = this.t;
        path5.moveTo(f3, (i11 - i12) - (((this.s - i12) * 85) / this.j));
        Path path6 = this.h;
        float textWidth3 = (this.r - (this.n * 2)) - getTextWidth(this.e, "00");
        int i13 = this.u;
        int i14 = this.t;
        path6.lineTo(textWidth3, (i13 - i14) - (((this.s - i14) * 85) / this.j));
        Path path7 = this.h;
        float f4 = this.n;
        int i15 = this.u;
        int i16 = this.t;
        path7.moveTo(f4, (i15 - i16) - (((this.s - i16) * GattError.GATT_WRONG_STATE) / this.j));
        Path path8 = this.h;
        float textWidth4 = (this.r - (this.n * 2)) - getTextWidth(this.e, "00");
        int i17 = this.u;
        int i18 = this.t;
        path8.lineTo(textWidth4, (i17 - i18) - (((this.s - i18) * GattError.GATT_WRONG_STATE) / this.j));
        Path path9 = this.h;
        float f5 = this.n;
        int i19 = this.u;
        int i20 = this.t;
        path9.moveTo(f5, (i19 - i20) - (((this.s - i20) * 175) / this.j));
        Path path10 = this.h;
        float textWidth5 = (this.r - (this.n * 2)) - getTextWidth(this.e, "00");
        int i21 = this.u;
        int i22 = this.t;
        path10.lineTo(textWidth5, (i21 - i22) - (((this.s - i22) * 175) / this.j));
        postInvalidate();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.p = new int[]{ContextCompat.getColor(context, R.color.q_view_heart_10), ContextCompat.getColor(context, R.color.q_view_heart_11), ContextCompat.getColor(context, R.color.q_view_heart_6)};
        this.q = new int[]{ContextCompat.getColor(context, R.color.q_view_heart_6), ContextCompat.getColor(context, R.color.q_view_heart_10), ContextCompat.getColor(context, R.color.q_view_heart_6)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint.Join join = Paint.Join.ROUND;
        paint2.setStrokeJoin(join);
        this.a.setPathEffect(new CornerPathEffect(10.0f));
        this.a.setColor(ContextCompat.getColor(context, R.color.q_view_heart_10));
        this.a.setStrokeWidth(dp2px(context, 0.5f));
        Paint paint3 = new Paint();
        this.b = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        this.b.setAntiAlias(true);
        this.b.setPathEffect(new CornerPathEffect(10.0f));
        Paint paint4 = new Paint();
        this.c = paint4;
        paint4.setAntiAlias(true);
        this.c.setColor(ContextCompat.getColor(context, R.color.q_view_heart_9));
        this.c.setStrokeWidth(dp2px(context, 0.05f));
        this.c.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.c.setStyle(style);
        this.f = new Path();
        this.g = new Path();
        this.h = new Path();
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setAntiAlias(true);
        this.e.setStyle(style2);
        this.e.setStrokeWidth(2.0f);
        this.e.setTextSize(dp2px(context, 8.0f));
        this.e.setColor(SkinCompatResources.getColor(context, R.color.q_view_heart_9));
        Paint paint6 = new Paint();
        this.d = paint6;
        paint6.setStyle(style2);
        this.d.setStrokeJoin(join);
        this.d.setAntiAlias(true);
        this.d.setStrokeWidth(dp2px(context, 1.0f));
        this.d.setColor(SkinCompatResources.getColor(context, R.color.q_view_heart_10));
        this.u = (int) dp2px(context, 185.0f);
        initTimeStamp();
    }

    private void initTimeStamp() {
        if (this.w <= 0) {
            this.w = 5;
        }
        this.l = new int[1440 / this.w];
        int i = 0;
        while (true) {
            int i2 = this.w;
            if (i >= 1440 / i2) {
                break;
            }
            this.l[i] = i2 * i;
            i++;
        }
        for (int i3 = 0; i3 < 1440 / this.w; i3++) {
            this.z.put(i3 + "", null);
        }
    }

    private void initXLabels() {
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

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.r;
        this.b.setShader(new LinearGradient(i, 0.0f, i, this.s - (this.t * 2), this.p, this.o, Shader.TileMode.CLAMP));
        if (this.m.size() > 1) {
            canvas.drawPath(this.g, this.b);
            canvas.drawPath(this.f, this.a);
        }
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            if (((QHeartLineChartView.HeartDataBean) this.m.get(i2)).isBegin()) {
                canvas.drawCircle(r1.c, r1.d, dp2px(this.v, 0.1f), this.a);
            }
        }
        canvas.drawPath(this.h, this.c);
        this.e.setTextSize(dp2px(this.v, 10.0f));
        float textWidth = this.r - getTextWidth(this.e, "0");
        int i3 = this.u;
        int i4 = this.t;
        canvas.drawText("0", textWidth, ((i3 - i4) - ((this.s - i4) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
        float textWidth2 = this.r - getTextWidth(this.e, "00");
        int i5 = this.u;
        int i6 = this.t;
        canvas.drawText("40", textWidth2, ((i5 - i6) - (((this.s - i6) * 40) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
        float textWidth3 = this.r - getTextWidth(this.e, "00");
        int i7 = this.u;
        int i8 = this.t;
        canvas.drawText("85", textWidth3, ((i7 - i8) - (((this.s - i8) * 85) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
        float textWidth4 = this.r - getTextWidth(this.e, "000");
        int i9 = this.u;
        int i10 = this.t;
        canvas.drawText("130", textWidth4, ((i9 - i10) - (((this.s - i10) * GattError.GATT_WRONG_STATE) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
        float textWidth5 = this.r - getTextWidth(this.e, "000");
        int i11 = this.u;
        int i12 = this.t;
        canvas.drawText("175", textWidth5, ((i11 - i12) - (((this.s - i12) * 175) / this.j)) + (getTextHeight(this.e, "00") / 2.0f), this.e);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.r = getMySize(200, i);
        if (getLayoutParams().height == -2) {
            this.s = (int) dp2px(this.v, 200.0f);
        } else {
            this.s = getMySize(200, i2);
        }
        setMeasuredDimension(this.r, this.s);
        filterData(this.m);
        initXLabels();
        postInvalidate();
    }

    public void setData(List<QHeartLineChartView.HeartDataBean> list) {
        initTimeStamp();
        this.m = list;
        this.f.reset();
        this.g.reset();
        this.z.clear();
        if (this.r > 0) {
            filterData(list);
        }
        postInvalidate();
    }

    public QHomeHeartLineChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 1440;
        this.j = 200;
        this.m = new ArrayList();
        this.n = 10;
        this.o = new float[]{0.01f, 0.1f, 5.0f};
        this.p = new int[0];
        this.q = new int[0];
        this.t = 30;
        this.u = 120;
        this.w = 5;
        this.x = new ArrayList();
        this.y = 30;
        this.z = new ArrayMap();
        this.v = context;
        init(context, attributeSet);
    }

    public QHomeHeartLineChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 1440;
        this.j = 200;
        this.m = new ArrayList();
        this.n = 10;
        this.o = new float[]{0.01f, 0.1f, 5.0f};
        this.p = new int[0];
        this.q = new int[0];
        this.t = 30;
        this.u = 120;
        this.w = 5;
        this.x = new ArrayList();
        this.y = 30;
        this.z = new ArrayMap();
        this.v = context;
        init(context, attributeSet);
    }

    public QHomeHeartLineChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = 1440;
        this.j = 200;
        this.m = new ArrayList();
        this.n = 10;
        this.o = new float[]{0.01f, 0.1f, 5.0f};
        this.p = new int[0];
        this.q = new int[0];
        this.t = 30;
        this.u = 120;
        this.w = 5;
        this.x = new ArrayList();
        this.y = 30;
        this.z = new ArrayMap();
        this.v = context;
        init(context, attributeSet);
    }
}
