package com.qcwireless.smart.ui.config.birthday.dateselector;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
public class DateSelectorView extends View {
    public Context a;
    public Paint b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public ObjectAnimator h;
    public List i;
    public int j;
    public float k;
    public TimerTask l;
    public Timer m;
    public OnSelectListener n;
    public Handler o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;

    public interface OnSelectListener {
        void onSelect(View view, String str);
    }

    public class ScrollHandler extends Handler {
        public WeakReference a;

        public ScrollHandler(DateSelectorView dateSelectorView) {
            this.a = new WeakReference(dateSelectorView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            DateSelectorView dateSelectorView = (DateSelectorView) this.a.get();
            if (dateSelectorView == null) {
                return;
            }
            dateSelectorView.keepScrolling();
        }
    }

    public static class ScrollTimerTask extends TimerTask {
        public WeakReference a;

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Handler handler = (Handler) this.a.get();
            if (handler == null) {
                return;
            }
            handler.sendEmptyMessage(0);
        }

        private ScrollTimerTask(Handler handler) {
            this.a = new WeakReference(handler);
        }
    }

    public DateSelectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = true;
        this.f = true;
        this.g = true;
        this.i = new ArrayList();
        this.m = new Timer();
        this.o = new ScrollHandler(this);
        this.a = context;
        initPaint();
    }

    private void cancelTimerTask() {
        TimerTask timerTask = this.l;
        if (timerTask != null) {
            timerTask.cancel();
            this.l = null;
        }
        Timer timer = this.m;
        if (timer != null) {
            timer.purge();
        }
    }

    private void drawText(Canvas canvas, int i, float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        float fPow = 1.0f - ((float) Math.pow(f / this.u, 2.0d));
        if (fPow < 0.0f) {
            fPow = 0.0f;
        }
        this.b.setTextSize(this.v + (this.w * fPow));
        this.b.setColor(i);
        this.b.setAlpha(((int) (fPow * 135.0f)) + 120);
        Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
        canvas.drawText(str, this.s, (this.t + f) - ((fontMetrics.top + fontMetrics.bottom) / 2.0f), this.b);
    }

    private void initPaint() {
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.b.setTextAlign(Paint.Align.CENTER);
        this.c = ContextCompat.getColor(this.a, R.color.q_view_circle_pie_1);
        this.d = ContextCompat.getColor(this.a, R.color.q_view_circle_pie_1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void keepScrolling() {
        if (Math.abs(this.k) < 10.0f) {
            this.k = 0.0f;
            if (this.l != null) {
                cancelTimerTask();
                if (this.n != null && this.j < this.i.size()) {
                    this.n.onSelect(this, (String) this.i.get(this.j));
                }
            }
        } else {
            float f = this.k;
            if (f > 0.0f) {
                this.k = f - 10.0f;
            } else {
                this.k = f + 10.0f;
            }
        }
        invalidate();
    }

    private void moveHeadToTail() {
        if (!this.f || this.i.isEmpty()) {
            return;
        }
        String str = (String) this.i.get(0);
        this.i.remove(0);
        this.i.add(str);
    }

    private void moveTailToHead() {
        if (!this.f || this.i.isEmpty()) {
            return;
        }
        String str = (String) this.i.get(r0.size() - 1);
        this.i.remove(r1.size() - 1);
        this.i.add(str);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.e && super.dispatchTouchEvent(motionEvent);
    }

    public void onDestroy() {
        this.n = null;
        this.o.removeCallbacksAndMessages(null);
        ObjectAnimator objectAnimator = this.h;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.h.cancel();
        }
        cancelTimerTask();
        Timer timer = this.m;
        if (timer != null) {
            timer.cancel();
            this.m = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.j >= this.i.size()) {
            return;
        }
        drawText(canvas, this.c, this.k, (String) this.i.get(this.j));
        int i = 1;
        while (true) {
            int i2 = this.j;
            if (i > i2) {
                break;
            }
            drawText(canvas, this.d, this.k - (i * this.q), (String) this.i.get(i2 - i));
            i++;
        }
        int size = this.i.size() - this.j;
        for (int i3 = 1; i3 < size; i3++) {
            drawText(canvas, this.d, this.k + (i3 * this.q), (String) this.i.get(this.j + i3));
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.s = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight();
        this.t = measuredHeight / 2.0f;
        this.u = measuredHeight / 4.0f;
        float f = measuredHeight / 7.0f;
        float f2 = f / 2.2f;
        this.v = f2;
        this.w = f - f2;
        float f3 = f2 * 2.8f;
        this.q = f3;
        this.r = f3 / 2.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            cancelTimerTask();
            this.p = motionEvent.getY();
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                float y = motionEvent.getY();
                float f = this.k + (y - this.p);
                this.k = f;
                float f2 = this.r;
                if (f > f2) {
                    if (this.f) {
                        moveTailToHead();
                    } else {
                        int i = this.j;
                        if (i == 0) {
                            this.p = y;
                            invalidate();
                        } else {
                            this.j = i - 1;
                        }
                    }
                    this.k -= this.q;
                    this.p = y;
                    invalidate();
                } else if (f >= (-f2)) {
                    this.p = y;
                    invalidate();
                } else {
                    if (this.f) {
                        moveHeadToTail();
                    } else if (this.j == this.i.size() - 1) {
                        this.p = y;
                        invalidate();
                    } else {
                        this.j++;
                    }
                    this.k += this.q;
                    this.p = y;
                    invalidate();
                }
            }
        } else if (Math.abs(this.k) < 0.01d) {
            this.k = 0.0f;
        } else {
            cancelTimerTask();
            ScrollTimerTask scrollTimerTask = new ScrollTimerTask(this.o);
            this.l = scrollTimerTask;
            this.m.schedule(scrollTimerTask, 0L, 10L);
        }
        return true;
    }

    public void setCanScroll(boolean z) {
        this.e = z;
    }

    public void setCanScrollLoop(boolean z) {
        this.f = z;
    }

    public void setCanShowAnim(boolean z) {
        this.g = z;
    }

    public void setDataList(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.i = list;
        this.j = 0;
        invalidate();
    }

    public void setOnSelectListener(OnSelectListener onSelectListener) {
        this.n = onSelectListener;
    }

    public void setSelected(int i) {
        if (i >= this.i.size()) {
            return;
        }
        this.j = i;
        if (this.f) {
            int size = (this.i.size() / 2) - this.j;
            int i2 = 0;
            if (size < 0) {
                while (i2 < (-size)) {
                    moveHeadToTail();
                    this.j--;
                    i2++;
                }
                return;
            }
            if (size > 0) {
                while (i2 < size) {
                    moveTailToHead();
                    this.j++;
                    i2++;
                }
            }
        }
    }

    public void startAnim() {
        if (this.g) {
            if (this.h == null) {
                this.h = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f, 1.0f), PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.3f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.3f, 1.0f)).setDuration(200L);
            }
            if (this.h.isRunning()) {
                return;
            }
            this.h.start();
        }
    }
}
