package com.contrarywind.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.contrarywind.adapter.WheelAdapter;
import com.contrarywind.interfaces.IPickerViewData;
import com.contrarywind.listener.LoopViewGestureListener;
import com.contrarywind.listener.OnItemSelectedListener;
import com.contrarywind.timer.InertiaTimerTask;
import com.contrarywind.timer.MessageHandler;
import com.contrarywind.timer.SmoothScrollTimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class WheelView extends View {
    public static final String[] U = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};
    public float A;
    public float B;
    public float C;
    public float D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public float M;
    public long N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public float S;
    public boolean T;
    public DividerType a;
    public Context b;
    public Handler c;
    public GestureDetector d;
    public OnItemSelectedListener e;
    public boolean f;
    public boolean g;
    public ScheduledExecutorService h;
    public ScheduledFuture i;
    public Paint j;
    public Paint k;
    public Paint l;
    public WheelAdapter m;
    public String n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public Typeface t;
    public int u;
    public int v;
    public int w;
    public int x;
    public float y;
    public boolean z;

    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    public WheelView(Context context) {
        this(context, null);
    }

    private String getContentText(Object obj) {
        return obj == null ? "" : obj instanceof IPickerViewData ? ((IPickerViewData) obj).getPickerViewText() : obj instanceof Integer ? getFixNum(((Integer) obj).intValue()) : obj.toString();
    }

    private String getFixNum(int i) {
        return (i < 0 || i >= 10) ? String.valueOf(i) : U[i];
    }

    private int getLoopMappingIndex(int i) {
        return i < 0 ? getLoopMappingIndex(i + this.m.getItemsCount()) : i > this.m.getItemsCount() + (-1) ? getLoopMappingIndex(i - this.m.getItemsCount()) : i;
    }

    private void initLoopView(Context context) {
        this.b = context;
        this.c = new MessageHandler(this);
        GestureDetector gestureDetector = new GestureDetector(context, new LoopViewGestureListener(this));
        this.d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.z = true;
        this.D = 0.0f;
        this.E = -1;
        initPaints();
    }

    private void initPaints() {
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(this.u);
        this.j.setAntiAlias(true);
        this.j.setTypeface(this.t);
        this.j.setTextSize(this.o);
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setColor(this.v);
        this.k.setAntiAlias(true);
        this.k.setTextScaleX(1.1f);
        this.k.setTypeface(this.t);
        this.k.setTextSize(this.o);
        Paint paint3 = new Paint();
        this.l = paint3;
        paint3.setColor(this.w);
        this.l.setAntiAlias(true);
        setLayerType(1, null);
    }

    private void judgeLineSpace() {
        float f = this.y;
        if (f < 1.0f) {
            this.y = 1.0f;
        } else if (f > 4.0f) {
            this.y = 4.0f;
        }
    }

    private void measureTextWidthHeight() {
        Rect rect = new Rect();
        for (int i = 0; i < this.m.getItemsCount(); i++) {
            String contentText = getContentText(this.m.getItem(i));
            this.k.getTextBounds(contentText, 0, contentText.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.p) {
                this.p = iWidth;
            }
        }
        this.k.getTextBounds("星期", 0, 2, rect);
        int iHeight = rect.height() + 2;
        this.q = iHeight;
        this.s = this.y * iHeight;
    }

    private void measuredCenterContentStart(String str) {
        String str2;
        Rect rect = new Rect();
        this.k.getTextBounds(str, 0, str.length(), rect);
        int i = this.P;
        if (i == 3) {
            this.Q = 0;
            return;
        }
        if (i == 5) {
            this.Q = (this.J - rect.width()) - ((int) this.S);
            return;
        }
        if (i != 17) {
            return;
        }
        if (this.f || (str2 = this.n) == null || str2.equals("") || !this.g) {
            this.Q = (int) (((double) (this.J - rect.width())) * 0.5d);
        } else {
            this.Q = (int) (((double) (this.J - rect.width())) * 0.25d);
        }
    }

    private void measuredOutContentStart(String str) {
        String str2;
        Rect rect = new Rect();
        this.j.getTextBounds(str, 0, str.length(), rect);
        int i = this.P;
        if (i == 3) {
            this.R = 0;
            return;
        }
        if (i == 5) {
            this.R = (this.J - rect.width()) - ((int) this.S);
            return;
        }
        if (i != 17) {
            return;
        }
        if (this.f || (str2 = this.n) == null || str2.equals("") || !this.g) {
            this.R = (int) (((double) (this.J - rect.width())) * 0.5d);
        } else {
            this.R = (int) (((double) (this.J - rect.width())) * 0.25d);
        }
    }

    private void reMeasure() {
        if (this.m == null) {
            return;
        }
        measureTextWidthHeight();
        int i = (int) (this.s * (this.H - 1));
        this.I = (int) (((double) (i * 2)) / 3.141592653589793d);
        this.K = (int) (((double) i) / 3.141592653589793d);
        this.J = View.MeasureSpec.getSize(this.O);
        int i2 = this.I;
        float f = this.s;
        this.A = (i2 - f) / 2.0f;
        float f2 = (i2 + f) / 2.0f;
        this.B = f2;
        this.C = (f2 - ((f - this.q) / 2.0f)) - this.S;
        if (this.E == -1) {
            if (this.z) {
                this.E = (this.m.getItemsCount() + 1) / 2;
            } else {
                this.E = 0;
            }
        }
        this.G = this.E;
    }

    private void reMeasureTextSize(String str) {
        Rect rect = new Rect();
        this.k.getTextBounds(str, 0, str.length(), rect);
        int i = this.o;
        for (int iWidth = rect.width(); iWidth > this.J; iWidth = rect.width()) {
            i--;
            this.k.setTextSize(i);
            this.k.getTextBounds(str, 0, str.length(), rect);
        }
        this.j.setTextSize(i);
    }

    private void setOutPaintStyle(float f, float f2) {
        int i = this.r;
        this.j.setTextSkewX((i > 0 ? 1 : i < 0 ? -1 : 0) * (f2 <= 0.0f ? 1 : -1) * 0.5f * f);
        this.j.setAlpha(this.T ? (int) (((90.0f - Math.abs(f2)) / 90.0f) * 255.0f) : 255);
    }

    public void cancelFuture() {
        ScheduledFuture scheduledFuture = this.i;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.i.cancel(true);
        this.i = null;
    }

    public final WheelAdapter getAdapter() {
        return this.m;
    }

    public final int getCurrentItem() {
        int i;
        WheelAdapter wheelAdapter = this.m;
        if (wheelAdapter == null) {
            return 0;
        }
        return (!this.z || ((i = this.F) >= 0 && i < wheelAdapter.getItemsCount())) ? Math.max(0, Math.min(this.F, this.m.getItemsCount() - 1)) : Math.max(0, Math.min(Math.abs(Math.abs(this.F) - this.m.getItemsCount()), this.m.getItemsCount() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.c;
    }

    public int getInitPosition() {
        return this.E;
    }

    public float getItemHeight() {
        return this.s;
    }

    public int getItemsCount() {
        WheelAdapter wheelAdapter = this.m;
        if (wheelAdapter != null) {
            return wheelAdapter.getItemsCount();
        }
        return 0;
    }

    public int getTextWidth(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        paint.getTextWidths(str, new float[length]);
        int iCeil = 0;
        for (int i = 0; i < length; i++) {
            iCeil += (int) Math.ceil(r2[i]);
        }
        return iCeil;
    }

    public float getTotalScrollY() {
        return this.D;
    }

    public void isCenterLabel(boolean z) {
        this.g = z;
    }

    public boolean isLoop() {
        return this.z;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Object item;
        boolean z;
        float f;
        String contentText;
        if (this.m == null) {
            return;
        }
        boolean z2 = false;
        int iMin = Math.min(Math.max(0, this.E), this.m.getItemsCount() - 1);
        this.E = iMin;
        try {
            this.G = iMin + (((int) (this.D / this.s)) % this.m.getItemsCount());
        } catch (ArithmeticException unused) {
            Log.e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
        }
        if (this.z) {
            if (this.G < 0) {
                this.G = this.m.getItemsCount() + this.G;
            }
            if (this.G > this.m.getItemsCount() - 1) {
                this.G -= this.m.getItemsCount();
            }
        } else {
            if (this.G < 0) {
                this.G = 0;
            }
            if (this.G > this.m.getItemsCount() - 1) {
                this.G = this.m.getItemsCount() - 1;
            }
        }
        float f2 = this.D % this.s;
        DividerType dividerType = this.a;
        if (dividerType == DividerType.WRAP) {
            float f3 = (TextUtils.isEmpty(this.n) ? (this.J - this.p) / 2 : (this.J - this.p) / 4) - 12;
            float f4 = f3 <= 0.0f ? 10.0f : f3;
            float f5 = this.J - f4;
            float f6 = this.A;
            float f7 = f4;
            canvas.drawLine(f7, f6, f5, f6, this.l);
            float f8 = this.B;
            canvas.drawLine(f7, f8, f5, f8, this.l);
        } else if (dividerType == DividerType.CIRCLE) {
            this.l.setStyle(Paint.Style.STROKE);
            this.l.setStrokeWidth(this.x);
            float f9 = (TextUtils.isEmpty(this.n) ? (this.J - this.p) / 2.0f : (this.J - this.p) / 4.0f) - 12.0f;
            float f10 = f9 > 0.0f ? f9 : 10.0f;
            canvas.drawCircle(this.J / 2.0f, this.I / 2.0f, Math.max((this.J - f10) - f10, this.s) / 1.8f, this.l);
        } else {
            float f11 = this.A;
            canvas.drawLine(0.0f, f11, this.J, f11, this.l);
            float f12 = this.B;
            canvas.drawLine(0.0f, f12, this.J, f12, this.l);
        }
        if (!TextUtils.isEmpty(this.n) && this.g) {
            canvas.drawText(this.n, (this.J - getTextWidth(this.k, this.n)) - this.S, this.C, this.k);
        }
        int i = 0;
        while (true) {
            int i2 = this.H;
            if (i >= i2) {
                return;
            }
            int i3 = this.G - ((i2 / 2) - i);
            if (this.z) {
                item = this.m.getItem(getLoopMappingIndex(i3));
            } else {
                item = "";
                if (i3 >= 0 && i3 <= this.m.getItemsCount() - 1) {
                    item = this.m.getItem(i3);
                }
            }
            canvas.save();
            double d = ((this.s * i) - f2) / this.K;
            float f13 = (float) (90.0d - ((d / 3.141592653589793d) * 180.0d));
            if (f13 > 90.0f || f13 < -90.0f) {
                z = z2;
                f = f2;
                canvas.restore();
            } else {
                if (this.g || TextUtils.isEmpty(this.n) || TextUtils.isEmpty(getContentText(item))) {
                    contentText = getContentText(item);
                } else {
                    contentText = getContentText(item) + this.n;
                }
                float fPow = (float) Math.pow(Math.abs(f13) / 90.0f, 2.2d);
                reMeasureTextSize(contentText);
                measuredCenterContentStart(contentText);
                measuredOutContentStart(contentText);
                f = f2;
                float fCos = (float) ((((double) this.K) - (Math.cos(d) * ((double) this.K))) - ((Math.sin(d) * ((double) this.q)) / 2.0d));
                canvas.translate(0.0f, fCos);
                float f14 = this.A;
                if (fCos > f14 || this.q + fCos < f14) {
                    float f15 = this.B;
                    if (fCos > f15 || this.q + fCos < f15) {
                        if (fCos >= f14) {
                            int i4 = this.q;
                            if (i4 + fCos <= f15) {
                                canvas.drawText(contentText, this.Q, i4 - this.S, this.k);
                                this.F = this.G - ((this.H / 2) - i);
                            }
                        }
                        canvas.save();
                        z = false;
                        canvas.clipRect(0, 0, this.J, (int) this.s);
                        canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                        setOutPaintStyle(fPow, f13);
                        canvas.drawText(contentText, this.R + (this.r * fPow), this.q, this.j);
                        canvas.restore();
                        canvas.restore();
                        this.k.setTextSize(this.o);
                    } else {
                        canvas.save();
                        canvas.clipRect(0.0f, 0.0f, this.J, this.B - fCos);
                        canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                        canvas.drawText(contentText, this.Q, this.q - this.S, this.k);
                        canvas.restore();
                        canvas.save();
                        canvas.clipRect(0.0f, this.B - fCos, this.J, (int) this.s);
                        canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                        setOutPaintStyle(fPow, f13);
                        canvas.drawText(contentText, this.R, this.q, this.j);
                        canvas.restore();
                    }
                } else {
                    canvas.save();
                    canvas.clipRect(0.0f, 0.0f, this.J, this.A - fCos);
                    canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                    setOutPaintStyle(fPow, f13);
                    canvas.drawText(contentText, this.R, this.q, this.j);
                    canvas.restore();
                    canvas.save();
                    canvas.clipRect(0.0f, this.A - fCos, this.J, (int) this.s);
                    canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                    canvas.drawText(contentText, this.Q, this.q - this.S, this.k);
                    canvas.restore();
                }
                z = false;
                canvas.restore();
                this.k.setTextSize(this.o);
            }
            i++;
            z2 = z;
            f2 = f;
        }
    }

    public final void onItemSelected() {
        if (this.e != null) {
            postDelayed(new Runnable() { // from class: com.contrarywind.view.WheelView.1
                @Override // java.lang.Runnable
                public void run() {
                    WheelView.this.e.onItemSelected(WheelView.this.getCurrentItem());
                }
            }, 200L);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.O = i;
        reMeasure();
        setMeasuredDimension(this.J, this.I);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = this.d.onTouchEvent(motionEvent);
        float f = (-this.E) * this.s;
        float itemsCount = ((this.m.getItemsCount() - 1) - this.E) * this.s;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.N = System.currentTimeMillis();
            cancelFuture();
            this.M = motionEvent.getRawY();
        } else {
            if (action == 2) {
                float rawY = this.M - motionEvent.getRawY();
                this.M = motionEvent.getRawY();
                float f2 = this.D + rawY;
                this.D = f2;
                if (!this.z) {
                    float f3 = this.s;
                    if ((f2 - (f3 * 0.25f) < f && rawY < 0.0f) || ((f3 * 0.25f) + f2 > itemsCount && rawY > 0.0f)) {
                        this.D = f2 - rawY;
                    }
                }
                return true;
            }
            if (!zOnTouchEvent) {
                float y = motionEvent.getY();
                int i = this.K;
                double dAcos = Math.acos((i - y) / i) * ((double) this.K);
                float f4 = this.s;
                this.L = (int) (((((int) ((dAcos + ((double) (f4 / 2.0f))) / ((double) f4))) - (this.H / 2)) * f4) - (((this.D % f4) + f4) % f4));
                if (System.currentTimeMillis() - this.N > 120) {
                    smoothScroll(ACTION.DAGGLE);
                } else {
                    smoothScroll(ACTION.CLICK);
                }
            }
        }
        if (motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public final void scrollBy(float f) {
        cancelFuture();
        this.i = this.h.scheduleWithFixedDelay(new InertiaTimerTask(this, f), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    public final void setAdapter(WheelAdapter wheelAdapter) {
        this.m = wheelAdapter;
        reMeasure();
        invalidate();
    }

    public void setAlphaGradient(boolean z) {
        this.T = z;
    }

    public final void setCurrentItem(int i) {
        this.F = i;
        this.E = i;
        this.D = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z) {
        this.z = z;
    }

    public void setDividerColor(int i) {
        this.w = i;
        this.l.setColor(i);
    }

    public void setDividerType(DividerType dividerType) {
        this.a = dividerType;
    }

    public void setDividerWidth(int i) {
        this.x = i;
        this.l.setStrokeWidth(i);
    }

    public void setGravity(int i) {
        this.P = i;
    }

    public void setIsOptions(boolean z) {
        this.f = z;
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        this.H = i + 2;
    }

    public void setLabel(String str) {
        this.n = str;
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.y = f;
            judgeLineSpace();
        }
    }

    public final void setOnItemSelectedListener(OnItemSelectedListener onItemSelectedListener) {
        this.e = onItemSelectedListener;
    }

    public void setTextColorCenter(int i) {
        this.v = i;
        this.k.setColor(i);
    }

    public void setTextColorOut(int i) {
        this.u = i;
        this.j.setColor(i);
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            int i = (int) (this.b.getResources().getDisplayMetrics().density * f);
            this.o = i;
            this.j.setTextSize(i);
            this.k.setTextSize(this.o);
        }
    }

    public void setTextXOffset(int i) {
        this.r = i;
        if (i != 0) {
            this.k.setTextScaleX(1.0f);
        }
    }

    public void setTotalScrollY(float f) {
        this.D = f;
    }

    public final void setTypeface(Typeface typeface) {
        this.t = typeface;
        this.j.setTypeface(typeface);
        this.k.setTypeface(this.t);
    }

    public void smoothScroll(ACTION action) {
        cancelFuture();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f = this.D;
            float f2 = this.s;
            int i = (int) (((f % f2) + f2) % f2);
            this.L = i;
            if (i > f2 / 2.0f) {
                this.L = (int) (f2 - i);
            } else {
                this.L = -i;
            }
        }
        this.i = this.h.scheduleWithFixedDelay(new SmoothScrollTimerTask(this, this.L), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = false;
        this.g = true;
        this.h = Executors.newSingleThreadScheduledExecutor();
        this.t = Typeface.MONOSPACE;
        this.y = 1.6f;
        this.H = 11;
        this.L = 0;
        this.M = 0.0f;
        this.N = 0L;
        this.P = 17;
        this.Q = 0;
        this.R = 0;
        this.T = false;
        this.o = getResources().getDimensionPixelSize(R.dimen.pickerview_textsize);
        float f = getResources().getDisplayMetrics().density;
        if (f < 1.0f) {
            this.S = 2.4f;
        } else if (1.0f <= f && f < 2.0f) {
            this.S = 4.0f;
        } else if (2.0f <= f && f < 3.0f) {
            this.S = 6.0f;
        } else if (f >= 3.0f) {
            this.S = f * 2.5f;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.pickerview, 0, 0);
            this.P = typedArrayObtainStyledAttributes.getInt(R.styleable.pickerview_wheelview_gravity, 17);
            this.u = typedArrayObtainStyledAttributes.getColor(R.styleable.pickerview_wheelview_textColorOut, -5723992);
            this.v = typedArrayObtainStyledAttributes.getColor(R.styleable.pickerview_wheelview_textColorCenter, -14013910);
            this.w = typedArrayObtainStyledAttributes.getColor(R.styleable.pickerview_wheelview_dividerColor, -2763307);
            this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.pickerview_wheelview_dividerWidth, 2);
            this.o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.pickerview_wheelview_textSize, this.o);
            this.y = typedArrayObtainStyledAttributes.getFloat(R.styleable.pickerview_wheelview_lineSpacingMultiplier, this.y);
            typedArrayObtainStyledAttributes.recycle();
        }
        judgeLineSpace();
        initLoopView(context);
    }
}
