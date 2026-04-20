package com.luck.picture.lib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class SlideSelectTouchListener implements RecyclerView.OnItemTouchListener {
    public boolean a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public int f;
    public float g;
    public float h;
    public int i;
    public int j;
    public OnSlideSelectListener k;
    public RecyclerView l;
    public OverScroller m;
    public int o;
    public int p;
    public int q;
    public int r;
    public int y;
    public final Runnable n = new Runnable() { // from class: com.luck.picture.lib.widget.SlideSelectTouchListener.1
        @Override // java.lang.Runnable
        public void run() {
            if (SlideSelectTouchListener.this.m == null || !SlideSelectTouchListener.this.m.computeScrollOffset()) {
                return;
            }
            SlideSelectTouchListener slideSelectTouchListener = SlideSelectTouchListener.this;
            slideSelectTouchListener.scrollBy(slideSelectTouchListener.f);
            ViewCompat.postOnAnimation(SlideSelectTouchListener.this.l, SlideSelectTouchListener.this.n);
        }
    };
    public int s = 16;
    public int t = (int) (Resources.getSystem().getDisplayMetrics().density * 56.0f);
    public int u = 0;
    public int v = 0;
    public boolean w = true;
    public boolean x = true;

    public interface OnAdvancedSlideSelectListener extends OnSlideSelectListener {
        @Override // com.luck.picture.lib.widget.SlideSelectTouchListener.OnSlideSelectListener
        /* synthetic */ void onSelectChange(int i, int i2, boolean z);

        void onSelectionFinished(int i);

        void onSelectionStarted(int i);
    }

    public interface OnSlideSelectListener {
        void onSelectChange(int i, int i2, boolean z);
    }

    public SlideSelectTouchListener() {
        reset();
    }

    private void changeSelectedRange(RecyclerView recyclerView, MotionEvent motionEvent) {
        changeSelectedRange(recyclerView, motionEvent.getX(), motionEvent.getY());
    }

    private void initScroller(Context context) {
        if (this.m == null) {
            this.m = new OverScroller(context, new LinearInterpolator());
        }
    }

    private void notifySelectRangeChange() {
        int i;
        int i2;
        if (this.k == null || (i = this.b) == -1 || (i2 = this.c) == -1) {
            return;
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(this.b, this.c);
        if (iMin < 0) {
            return;
        }
        int i3 = this.i;
        if (i3 != -1 && this.j != -1) {
            if (iMin > i3) {
                this.k.onSelectChange(i3, iMin - 1, false);
            } else if (iMin < i3) {
                this.k.onSelectChange(iMin, i3 - 1, true);
            }
            int i4 = this.j;
            if (iMax > i4) {
                this.k.onSelectChange(i4 + 1, iMax, true);
            } else if (iMax < i4) {
                this.k.onSelectChange(iMax + 1, i4, false);
            }
        } else if (iMax - iMin == 1) {
            this.k.onSelectChange(iMin, iMin, true);
        } else {
            this.k.onSelectChange(iMin, iMax, true);
        }
        this.i = iMin;
        this.j = iMax;
    }

    private void processAutoScroll(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        int i = this.o;
        if (y >= i && y <= this.p) {
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
            int i2 = this.p;
            int i3 = this.o;
            this.f = (int) (this.s * (((i2 - i3) - (y - i3)) / (i2 - i3)) * (-1.0f));
            if (this.d) {
                return;
            }
            this.d = true;
            startAutoScroll();
            return;
        }
        if (this.w && y < i) {
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
            this.f = this.s * (-1);
            if (this.d) {
                return;
            }
            this.d = true;
            startAutoScroll();
            return;
        }
        if (y >= this.q && y <= this.r) {
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
            float f = y;
            int i4 = this.q;
            this.f = (int) (this.s * ((f - i4) / (this.r - i4)));
            if (this.e) {
                return;
            }
            this.e = true;
            startAutoScroll();
            return;
        }
        if (!this.x || y <= this.r) {
            this.e = false;
            this.d = false;
            this.g = Float.MIN_VALUE;
            this.h = Float.MIN_VALUE;
            stopAutoScroll();
            return;
        }
        this.g = motionEvent.getX();
        this.h = motionEvent.getY();
        this.f = this.s;
        if (this.d) {
            return;
        }
        this.d = true;
        startAutoScroll();
    }

    private void reset() {
        setActive(false);
        OnSlideSelectListener onSlideSelectListener = this.k;
        if (onSlideSelectListener != null && (onSlideSelectListener instanceof OnAdvancedSlideSelectListener)) {
            ((OnAdvancedSlideSelectListener) onSlideSelectListener).onSelectionFinished(this.c);
        }
        this.b = -1;
        this.c = -1;
        this.i = -1;
        this.j = -1;
        this.d = false;
        this.e = false;
        this.g = Float.MIN_VALUE;
        this.h = Float.MIN_VALUE;
        stopAutoScroll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollBy(int i) {
        this.l.scrollBy(0, i > 0 ? Math.min(i, this.s) : Math.max(i, -this.s));
        float f = this.g;
        if (f != Float.MIN_VALUE) {
            float f2 = this.h;
            if (f2 != Float.MIN_VALUE) {
                changeSelectedRange(this.l, f, f2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (!this.a || recyclerView.getAdapter() == null || recyclerView.getAdapter().getItemCount() == 0) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0 || action == 5) {
            reset();
        }
        this.l = recyclerView;
        int height = recyclerView.getHeight();
        int i = this.u;
        this.o = i;
        int i2 = this.t;
        this.p = i + i2;
        int i3 = this.v;
        this.q = (height + i3) - i2;
        this.r = height + i3;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (!this.a) {
            reset();
            return;
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                if (!this.d && !this.e) {
                    changeSelectedRange(recyclerView, motionEvent);
                }
                processAutoScroll(motionEvent);
                return;
            }
            if (action != 3 && action != 6) {
                return;
            }
        }
        reset();
    }

    public void setActive(boolean z) {
        this.a = z;
    }

    public SlideSelectTouchListener setRecyclerViewHeaderCount(int i) {
        this.y = i;
        return this;
    }

    public void startAutoScroll() {
        RecyclerView recyclerView = this.l;
        if (recyclerView == null) {
            return;
        }
        initScroller(recyclerView.getContext());
        if (this.m.isFinished()) {
            this.l.removeCallbacks(this.n);
            OverScroller overScroller = this.m;
            overScroller.startScroll(0, overScroller.getCurrY(), 0, 5000, 100000);
            ViewCompat.postOnAnimation(this.l, this.n);
        }
    }

    public void startSlideSelection(int i) {
        setActive(true);
        this.b = i;
        this.c = i;
        this.i = i;
        this.j = i;
        OnSlideSelectListener onSlideSelectListener = this.k;
        if (onSlideSelectListener == null || !(onSlideSelectListener instanceof OnAdvancedSlideSelectListener)) {
            return;
        }
        ((OnAdvancedSlideSelectListener) onSlideSelectListener).onSelectionStarted(i);
    }

    public void stopAutoScroll() {
        try {
            OverScroller overScroller = this.m;
            if (overScroller == null || overScroller.isFinished()) {
                return;
            }
            this.l.removeCallbacks(this.n);
            this.m.abortAnimation();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public SlideSelectTouchListener withBottomOffset(int i) {
        this.v = i;
        return this;
    }

    public SlideSelectTouchListener withMaxScrollDistance(int i) {
        this.s = i;
        return this;
    }

    public SlideSelectTouchListener withScrollAboveTopRegion(boolean z) {
        this.w = z;
        return this;
    }

    public SlideSelectTouchListener withScrollBelowTopRegion(boolean z) {
        this.x = z;
        return this;
    }

    public SlideSelectTouchListener withSelectListener(OnSlideSelectListener onSlideSelectListener) {
        this.k = onSlideSelectListener;
        return this;
    }

    public SlideSelectTouchListener withTopOffset(int i) {
        this.u = i;
        return this;
    }

    public SlideSelectTouchListener withTouchRegion(int i) {
        this.t = i;
        return this;
    }

    private void changeSelectedRange(RecyclerView recyclerView, float f, float f2) {
        int childAdapterPosition;
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(f, f2);
        if (viewFindChildViewUnder == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindChildViewUnder) - this.y) == -1 || this.c == childAdapterPosition) {
            return;
        }
        this.c = childAdapterPosition;
        notifySelectRangeChange();
    }
}
