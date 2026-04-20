package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import com.baidu.location.BDLocation;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class QPressureLineChartHomeView extends View {
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g;
    public int[] h;
    public List i;
    public int j;
    public int[] k;
    public int[] l;
    public int[] m;
    public int n;
    public int o;
    public int p;
    public int q;
    public Context r;
    public int s;
    public Map t;

    public interface OnSelectedListener {
        void onSelected(DataBean dataBean);
    }

    public QPressureLineChartHomeView(Context context) {
        super(context);
        this.h = new int[48];
        this.i = new ArrayList();
        this.j = 30;
        this.k = new int[0];
        this.l = new int[0];
        this.m = new int[0];
        this.p = 30;
        this.q = 200;
        this.s = 100;
        this.t = new ArrayMap();
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.r = context;
        for (int i = 0; i < 48; i++) {
            this.h[i] = i * 3600;
        }
        this.k = new int[]{ContextCompat.getColor(context, R.color.pressure_common_1), ContextCompat.getColor(context, R.color.pressure_common_1), ContextCompat.getColor(context, R.color.pressure_common_1)};
        this.m = new int[]{ContextCompat.getColor(context, R.color.pressure_common_1), ContextCompat.getColor(context, R.color.pressure_common_1), ContextCompat.getColor(context, R.color.pressure_common_1)};
        this.l = new int[]{ContextCompat.getColor(context, R.color.pressure_common_1), ContextCompat.getColor(context, R.color.pressure_common_1), ContextCompat.getColor(context, R.color.pressure_common_1)};
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.a.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint.Join join = Paint.Join.ROUND;
        paint2.setStrokeJoin(join);
        this.a.setStrokeJoin(join);
        this.a.setPathEffect(new CornerPathEffect(30.0f));
        this.a.setColor(ContextCompat.getColor(context, R.color.q_view_blood_oxygen_7));
        this.a.setStrokeWidth(DpUtils.dp2px(context, 0.5f));
        Paint paint3 = new Paint();
        this.f = paint3;
        paint3.setAntiAlias(true);
        this.f.setStyle(style);
        Paint paint4 = this.f;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        this.f.setColor(ContextCompat.getColor(context, R.color.pressure_common_1));
        this.f.setStrokeWidth(DpUtils.dp2px(context, 1.0f));
        Paint paint5 = new Paint();
        this.b = paint5;
        Paint.Style style2 = Paint.Style.FILL;
        paint5.setStyle(style2);
        this.b.setAntiAlias(true);
        this.b.setPathEffect(new CornerPathEffect(30.0f));
        Paint paint6 = new Paint();
        this.c = paint6;
        paint6.setAntiAlias(true);
        this.c.setColor(ContextCompat.getColor(context, R.color.q_view_blood_oxygen_8));
        this.c.setStrokeWidth(DpUtils.dp2px(context, 0.05f));
        this.c.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f));
        this.c.setStyle(style);
        Paint paint7 = new Paint();
        this.d = paint7;
        paint7.setAntiAlias(true);
        this.d.setStyle(style2);
        this.d.setStrokeCap(cap);
        Paint paint8 = new Paint();
        this.g = paint8;
        paint8.setAntiAlias(true);
        this.g.setStyle(style2);
        this.g.setStrokeWidth(2.0f);
        this.g.setTextSize(DpUtils.dp2px(context, 8.0f));
        this.g.setColor(SkinCompatResources.getColor(context, R.color.pressure_common_2));
        Paint paint9 = new Paint();
        this.e = paint9;
        paint9.setAntiAlias(true);
        this.e.setStyle(style2);
        this.e.setStyle(style);
        this.e.setStrokeWidth(2.0f);
        this.q = (int) DpUtils.dp2px(context, 60.0f);
        this.p = (int) DpUtils.dp2px(context, 10.0f);
        this.e.setStrokeCap(cap);
        int i2 = this.n;
        this.e.setShader(new LinearGradient(i2, this.q - this.p, i2, 90.0f, this.m, (float[]) null, Shader.TileMode.CLAMP));
        this.e.setStrokeWidth(DpUtils.dp2px(context, 3.0f));
    }

    public int getMySize(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i2) : i;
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
        canvas.drawText("00:00", this.j, this.q + this.p, this.g);
        canvas.drawText("23:59", this.n - (getTextWidth(this.g, "00:00") * 2.0f), this.q + this.p, this.g);
        if (this.i.size() <= 0) {
            XLog.i("size 0");
            return;
        }
        if (this.n <= 0) {
            XLog.i("width=0");
            return;
        }
        for (DataBean dataBean : this.i) {
            this.t.put(dataBean.a + "", dataBean);
            if (dataBean.getMinValue() > 0 && dataBean.getMaxValue() > 0) {
                int seconds = dataBean.getSeconds();
                int i = this.n;
                int i2 = this.j;
                float f = ((seconds * (i - (i2 * 2))) / 86400) + i2;
                float f2 = this.q - this.p;
                int seconds2 = dataBean.getSeconds();
                int i3 = this.n;
                int i4 = this.j;
                canvas.drawLine(f, f2, ((seconds2 * (i3 - (i4 * 2))) / 86400) + i4, (this.q - this.p) - ((dataBean.getMaxValue() * (this.q - this.p)) / this.s), this.f);
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.n = getMySize(BDLocation.TypeCoarseLocation, i);
        if (getLayoutParams().height == -2) {
            this.o = (int) DpUtils.dp2px(this.r, 160.0f);
        } else {
            this.o = getMySize(BDLocation.TypeCoarseLocation, i2);
        }
        if (this.i.size() > 0) {
            setData(this.i);
        }
        setMeasuredDimension(this.n, this.o);
        postInvalidate();
    }

    public void setData(List<DataBean> list) {
        this.i = list;
        this.t.clear();
        postInvalidate();
    }

    public static class DataBean {
        public int a;
        public int b;
        public int c;
        public int d;

        public DataBean(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public int getMaxValue() {
            return this.c;
        }

        public int getMinValue() {
            return this.b;
        }

        public int getSeconds() {
            return this.a;
        }

        public int getUnixTime() {
            return this.d;
        }

        public void setMaxValue(int i) {
            this.c = i;
        }

        public void setMinValue(int i) {
            this.b = i;
        }

        public void setSeconds(int i) {
            this.a = i;
        }

        public void setUnixTime(int i) {
            this.d = i;
        }

        public DataBean(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }

    public QPressureLineChartHomeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new int[48];
        this.i = new ArrayList();
        this.j = 30;
        this.k = new int[0];
        this.l = new int[0];
        this.m = new int[0];
        this.p = 30;
        this.q = 200;
        this.s = 100;
        this.t = new ArrayMap();
        init(context, attributeSet);
    }

    public QPressureLineChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new int[48];
        this.i = new ArrayList();
        this.j = 30;
        this.k = new int[0];
        this.l = new int[0];
        this.m = new int[0];
        this.p = 30;
        this.q = 200;
        this.s = 100;
        this.t = new ArrayMap();
        init(context, attributeSet);
    }

    public QPressureLineChartHomeView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.h = new int[48];
        this.i = new ArrayList();
        this.j = 30;
        this.k = new int[0];
        this.l = new int[0];
        this.m = new int[0];
        this.p = 30;
        this.q = 200;
        this.s = 100;
        this.t = new ArrayMap();
        init(context, attributeSet);
    }
}
