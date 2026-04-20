package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class PGHeartSportDetailLineChartView extends View implements SkinCompatSupportable {
    public float A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public long H;
    public long I;
    public int J;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Path e;
    public Path f;
    public Path g;
    public int h;
    public int i;
    public int j;
    public HeartDataBean k;
    public List l;
    public List m;
    public int n;
    public float[] o;
    public int[] p;
    public int[] q;
    public Paint r;
    public Paint s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public Context y;
    public float z;

    public static class HeartDataBean {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;

        public HeartDataBean(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.e = z;
        }

        public int getMin() {
            return this.a;
        }

        public int getValue() {
            return this.b;
        }

        public int getX() {
            return this.c;
        }

        public int getY() {
            return this.d;
        }

        public boolean isBegin() {
            return this.e;
        }

        public void setBegin(boolean z) {
            this.e = z;
        }

        public void setMin(int i) {
            this.a = i;
        }

        public void setValue(int i) {
            this.b = i;
        }

        public void setX(int i) {
            this.c = i;
        }

        public void setY(int i) {
            this.d = i;
        }
    }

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

    public PGHeartSportDetailLineChartView(Context context) {
        super(context);
        this.h = 1440;
        this.i = 0;
        this.j = 220;
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = 30;
        this.o = new float[]{0.1f, 0.5f, 2.0f};
        this.p = new int[0];
        this.q = new int[0];
        this.u = 50;
        this.x = 30;
        this.z = 12.0f;
        this.A = 14.0f;
        this.y = context;
        init(context, null);
    }

    private void applyTextColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.J);
        if (iCheckResourceId != 0) {
            this.r.setColor(SkinCompatResources.getColor(this.y, iCheckResourceId));
        }
    }

    private void filterData(List<HeartDataBean> list) {
        for (int i = 0; i < list.size(); i++) {
            HeartDataBean heartDataBean = list.get(i);
            int min = heartDataBean.getMin();
            int i2 = this.i;
            int i3 = this.v;
            int i4 = this.n;
            heartDataBean.c = (((min - i2) * (i3 - (i4 * 2))) / (this.h - i2)) + i4;
            heartDataBean.d = (this.t - this.u) - ((heartDataBean.getValue() * (this.w - this.u)) / this.j);
            if (i <= 0) {
                heartDataBean.setBegin(true);
            } else if (list.get(i - 1).b == 0 && list.get(i).b > 0) {
                heartDataBean.e = true;
            }
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.m.size(); i6++) {
            HeartDataBean heartDataBean2 = (HeartDataBean) this.m.get(0);
            HeartDataBean heartDataBean3 = (HeartDataBean) this.m.get(i6);
            if (heartDataBean3.e) {
                this.k = heartDataBean3;
                this.e.moveTo(heartDataBean3.c, heartDataBean3.d);
                this.f.moveTo(heartDataBean3.c, heartDataBean3.d);
                this.e.lineTo(heartDataBean3.c, heartDataBean3.d);
                this.f.lineTo(heartDataBean3.c, heartDataBean3.d);
            } else {
                if (heartDataBean3.b > 0) {
                    this.e.lineTo(heartDataBean3.c, heartDataBean3.d);
                    this.f.lineTo(heartDataBean3.c, heartDataBean3.d);
                    i5 = heartDataBean3.c;
                }
                if ((i6 > 0 && i6 < this.m.size() - 1 && list.get(i6 - 1).b > 0 && list.get(i6).b == 0) || i6 == this.m.size() - 1) {
                    int i7 = i6 - 1;
                    HeartDataBean heartDataBean4 = (list.get(i7).b <= 0 || list.get(i6).b != 0) ? heartDataBean3 : list.get(i7);
                    if (heartDataBean4.b == 0 && this.k.getX() != heartDataBean2.getX()) {
                        heartDataBean4 = this.k;
                        this.f.lineTo(heartDataBean4.c + 5, heartDataBean4.d);
                    }
                    if (heartDataBean3.b > 0) {
                        this.f.lineTo(heartDataBean4.c, this.w + this.u);
                    } else if (heartDataBean4.c > this.k.c) {
                        this.f.lineTo(i5, this.w + this.u);
                    }
                    this.f.lineTo(this.k.c, this.w + this.u);
                    this.f.lineTo(this.k.c, heartDataBean4.d);
                    this.f.close();
                }
            }
        }
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.p = new int[]{ContextCompat.getColor(context, R.color.q_view_sport_detail_1), ContextCompat.getColor(context, R.color.q_view_sport_detail_2), ContextCompat.getColor(context, R.color.q_view_sport_detail_3)};
        this.q = new int[]{ContextCompat.getColor(context, R.color.q_view_sport_detail_3), ContextCompat.getColor(context, R.color.q_view_sport_detail_1), ContextCompat.getColor(context, R.color.q_view_sport_detail_3)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint.Join join = Paint.Join.ROUND;
        paint2.setStrokeJoin(join);
        this.a.setPathEffect(new CornerPathEffect(10.0f));
        this.a.setColor(ContextCompat.getColor(context, R.color.q_view_sport_detail_2));
        this.a.setStrokeWidth(dp2px(context, 0.5f));
        Paint paint3 = new Paint();
        this.b = paint3;
        paint3.setStyle(style);
        Paint paint4 = this.b;
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        this.b.setStrokeJoin(join);
        this.b.setPathEffect(new CornerPathEffect(10.0f));
        this.b.setAntiAlias(true);
        Paint paint5 = new Paint();
        this.d = paint5;
        paint5.setStyle(style2);
        this.d.setStrokeJoin(join);
        this.d.setAntiAlias(true);
        this.d.setStrokeWidth(dp2px(context, 1.0f));
        if (isInEditMode()) {
            this.d.setColor(ContextCompat.getColor(context, R.color.pg_home_heart_14));
        } else {
            this.d.setColor(SkinCompatResources.getColor(context, R.color.pg_home_heart_14));
        }
        Paint paint6 = new Paint();
        this.c = paint6;
        paint6.setAntiAlias(true);
        this.c.setStyle(style2);
        this.c.setStrokeCap(Paint.Cap.ROUND);
        this.e = new Path();
        this.f = new Path();
        this.g = new Path();
        initAttr(context, attributeSet);
        initPublic(context, attributeSet);
        applyTextColor();
    }

    private void initAttr(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.qc_chart);
            this.E = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_ball, -16777216);
            this.D = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_line, -16777216);
            this.G = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_text_down_value, -16777216);
            this.J = typedArrayObtainStyledAttributes.getResourceId(R.styleable.qc_chart_qc_text_down_value, 0);
            this.B = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_value, -16777216);
            this.C = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_value_selected, -1);
            this.F = typedArrayObtainStyledAttributes.getColor(R.styleable.qc_chart_qc_color_bg_selected, -16777216);
            this.t = (int) dp2px(context, typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_line_height, 185));
            this.u = (int) dp2px(context, typedArrayObtainStyledAttributes.getInteger(R.styleable.qc_chart_qc_bottom_offset, 20));
            typedArrayObtainStyledAttributes.recycle();
            initPublic(context, attributeSet);
            applyTextColor();
        }
    }

    private void initXLabels() {
        if (this.H <= 0 || this.I <= 0) {
            return;
        }
        this.l.clear();
        XTextChange xTextChange = new XTextChange();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        xTextChange.setLabel(simpleDateFormat.format(new Date(this.H * 1000)));
        xTextChange.setX(this.n);
        xTextChange.setY(this.w);
        this.l.add(xTextChange);
        XTextChange xTextChange2 = new XTextChange();
        xTextChange2.setLabel(simpleDateFormat.format(new Date(this.I * 1000)));
        xTextChange2.setX((this.v - getTextWidth(this.r, "00:00")) - this.n);
        xTextChange2.setY(this.w);
        this.l.add(xTextChange2);
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyTextColor();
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

    public void initPublic(Context context, AttributeSet attributeSet) {
        this.y = context;
        Paint paint = new Paint();
        this.s = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.s;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.s.setColor(this.B);
        this.s.setStrokeWidth(2.0f);
        this.s.setTextSize(this.A);
        Paint paint3 = new Paint();
        this.r = paint3;
        paint3.setAntiAlias(true);
        this.r.setStyle(style);
        this.r.setStrokeWidth(2.0f);
        this.r.setTextSize(dp2px(context, 8.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (XTextChange xTextChange : this.l) {
            canvas.drawText(xTextChange.c, xTextChange.d, xTextChange.e, this.r);
        }
        int i = this.v;
        this.b.setShader(new LinearGradient(i, 0.0f, i, this.w - (this.u * 2), this.p, this.o, Shader.TileMode.CLAMP));
        canvas.drawPath(this.f, this.b);
        canvas.drawPath(this.e, this.a);
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            if (((HeartDataBean) this.m.get(i2)).isBegin()) {
                canvas.drawCircle(r1.c, r1.d, dp2px(this.y, 0.05f), this.a);
            }
        }
        int i3 = this.n;
        int i4 = this.w;
        int i5 = this.u;
        canvas.drawLine(i3, i4 - i5, this.v - i3, i4 - i5, this.d);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.v = getMySize(this.x, i);
        if (getLayoutParams().height == -2) {
            this.w = this.x;
        } else {
            this.w = getMySize(this.x, i2);
        }
        setMeasuredDimension(this.v, this.w);
        this.x = (int) dp2px(this.y, 100.0f);
        filterData(this.m);
        initXLabels();
        postInvalidate();
    }

    public void setData(long j, long j2, List<HeartDataBean> list) {
        this.m = list;
        this.H = j;
        this.I = j2;
        initXLabels();
        if (list.size() > 0) {
            this.i = list.get(0).getMin();
            int min = list.get(list.size() - 1).getMin();
            this.h = min;
            if (this.i == min) {
                this.h = 2;
                this.i = 1;
            }
            this.e.reset();
            this.f.reset();
            if (this.v > 0) {
                filterData(list);
            }
        } else {
            this.e.reset();
            this.f.reset();
            this.H = 0L;
            this.I = 0L;
            this.l.clear();
        }
        postInvalidate();
    }

    public PGHeartSportDetailLineChartView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = 1440;
        this.i = 0;
        this.j = 220;
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = 30;
        this.o = new float[]{0.1f, 0.5f, 2.0f};
        this.p = new int[0];
        this.q = new int[0];
        this.u = 50;
        this.x = 30;
        this.z = 12.0f;
        this.A = 14.0f;
        this.y = context;
        init(context, attributeSet);
    }

    public PGHeartSportDetailLineChartView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = 1440;
        this.i = 0;
        this.j = 220;
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = 30;
        this.o = new float[]{0.1f, 0.5f, 2.0f};
        this.p = new int[0];
        this.q = new int[0];
        this.u = 50;
        this.x = 30;
        this.z = 12.0f;
        this.A = 14.0f;
        this.y = context;
        init(context, attributeSet);
    }

    public PGHeartSportDetailLineChartView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.h = 1440;
        this.i = 0;
        this.j = 220;
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = 30;
        this.o = new float[]{0.1f, 0.5f, 2.0f};
        this.p = new int[0];
        this.q = new int[0];
        this.u = 50;
        this.x = 30;
        this.z = 12.0f;
        this.A = 14.0f;
        this.y = context;
        init(context, attributeSet);
    }
}
