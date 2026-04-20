package com.qcwireless.smart.ui.base.view.recycleview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeItemLayout extends ViewGroup {
    public static final Interpolator i = new Interpolator() { // from class: com.qcwireless.smart.ui.base.view.recycleview.SwipeItemLayout.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public Mode a;
    public ViewGroup b;
    public ViewGroup c;
    public ScrollRunnable d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;

    public enum Mode {
        RESET,
        DRAG,
        FLING,
        TAP
    }

    public static class OnSwipeItemTouchListener implements RecyclerView.OnItemTouchListener {
        public SwipeItemLayout a;
        public float b;
        public float c;
        public VelocityTracker d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;

        public OnSwipeItemTouchListener(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f = viewConfiguration.getScaledTouchSlop();
            this.g = viewConfiguration.getScaledMaximumFlingVelocity();
            this.e = -1;
            this.h = false;
            this.i = false;
        }

        public void cancel() {
            this.h = false;
            this.e = -1;
            VelocityTracker velocityTracker = this.d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.d = null;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            boolean z;
            SwipeItemLayout swipeItemLayout;
            boolean z2;
            boolean z3;
            boolean z4;
            ViewParent parent;
            SwipeItemLayout swipeItemLayout2;
            boolean z5 = false;
            if (this.i) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (this.d == null) {
                this.d = VelocityTracker.obtain();
            }
            this.d.addMovement(motionEvent);
            if (actionMasked == 0) {
                this.e = motionEvent.getPointerId(0);
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.b = x;
                this.c = y;
                View viewFindTopChildUnder = SwipeItemLayout.findTopChildUnder(recyclerView, (int) x, (int) y);
                if (viewFindTopChildUnder == null || !(viewFindTopChildUnder instanceof SwipeItemLayout)) {
                    z = true;
                    swipeItemLayout = null;
                } else {
                    swipeItemLayout = (SwipeItemLayout) viewFindTopChildUnder;
                    z = false;
                }
                if (!z && ((swipeItemLayout2 = this.a) == null || swipeItemLayout2 != swipeItemLayout)) {
                    z = true;
                }
                if (z) {
                    SwipeItemLayout swipeItemLayout3 = this.a;
                    if (swipeItemLayout3 == null || !swipeItemLayout3.isOpen()) {
                        z2 = false;
                    } else {
                        this.a.close();
                        this.a = null;
                        z2 = true;
                    }
                    if (swipeItemLayout != null) {
                        this.a = swipeItemLayout;
                        swipeItemLayout.setTouchMode(Mode.TAP);
                    } else {
                        this.a = null;
                    }
                    z3 = z2;
                } else {
                    if (this.a.getTouchMode() == Mode.FLING) {
                        this.a.setTouchMode(Mode.DRAG);
                        z4 = true;
                    } else {
                        this.a.setTouchMode(Mode.TAP);
                        if (this.a.isOpen()) {
                            z3 = false;
                            z4 = true;
                            if (z4 && (parent = recyclerView.getParent()) != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = z4;
                    if (z4) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                this.i = true;
                boolean zOnInterceptTouchEvent = recyclerView.onInterceptTouchEvent(motionEvent);
                this.h = zOnInterceptTouchEvent;
                this.i = false;
                if (zOnInterceptTouchEvent) {
                    return false;
                }
                return z3;
            }
            if (actionMasked == 1) {
                SwipeItemLayout swipeItemLayout4 = this.a;
                if (swipeItemLayout4 != null && swipeItemLayout4.getTouchMode() == Mode.DRAG) {
                    VelocityTracker velocityTracker = this.d;
                    velocityTracker.computeCurrentVelocity(1000, this.g);
                    this.a.fling((int) velocityTracker.getXVelocity(this.e));
                    z5 = true;
                }
                cancel();
                return z5;
            }
            if (actionMasked != 2) {
                if (actionMasked == 3) {
                    SwipeItemLayout swipeItemLayout5 = this.a;
                    if (swipeItemLayout5 != null) {
                        swipeItemLayout5.revise();
                    }
                    cancel();
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.e = motionEvent.getPointerId(actionIndex);
                    this.b = motionEvent.getX(actionIndex);
                    this.c = motionEvent.getY(actionIndex);
                    return false;
                }
                if (actionMasked != 6) {
                    return false;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex2) != this.e) {
                    return false;
                }
                int i = actionIndex2 != 0 ? 0 : 1;
                this.e = motionEvent.getPointerId(i);
                this.b = motionEvent.getX(i);
                this.c = motionEvent.getY(i);
                return false;
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(this.e);
            if (iFindPointerIndex == -1) {
                return false;
            }
            if (this.h) {
                SwipeItemLayout swipeItemLayout6 = this.a;
                if (swipeItemLayout6 != null && swipeItemLayout6.isOpen()) {
                    this.a.close();
                }
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            float f = x2;
            int i2 = (int) (f - this.b);
            float y2 = (int) (((int) motionEvent.getY(iFindPointerIndex)) + 0.5f);
            int i3 = (int) (y2 - this.c);
            int iAbs = Math.abs(i2);
            int iAbs2 = Math.abs(i3);
            SwipeItemLayout swipeItemLayout7 = this.a;
            if (swipeItemLayout7 == null || this.h) {
                return false;
            }
            if (swipeItemLayout7.getTouchMode() == Mode.TAP) {
                if (iAbs <= this.f || iAbs <= iAbs2) {
                    this.i = true;
                    boolean zOnInterceptTouchEvent2 = recyclerView.onInterceptTouchEvent(motionEvent);
                    this.i = false;
                    if (zOnInterceptTouchEvent2) {
                        this.h = true;
                        this.a.close();
                    }
                } else {
                    this.a.setTouchMode(Mode.DRAG);
                    recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
                    int i4 = this.f;
                    i2 = i2 > 0 ? i2 - i4 : i2 + i4;
                }
            }
            if (this.a.getTouchMode() != Mode.DRAG) {
                return false;
            }
            this.b = f;
            this.c = y2;
            this.a.trackMotionScroll(i2);
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            if (this.d == null) {
                this.d = VelocityTracker.obtain();
            }
            this.d.addMovement(motionEvent);
            if (actionMasked == 1) {
                SwipeItemLayout swipeItemLayout = this.a;
                if (swipeItemLayout != null && swipeItemLayout.getTouchMode() == Mode.DRAG) {
                    VelocityTracker velocityTracker = this.d;
                    velocityTracker.computeCurrentVelocity(1000, this.g);
                    this.a.fling((int) velocityTracker.getXVelocity(this.e));
                }
                cancel();
                return;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.e);
                if (iFindPointerIndex == -1) {
                    return;
                }
                float x = motionEvent.getX(iFindPointerIndex);
                float y = (int) motionEvent.getY(iFindPointerIndex);
                int i = (int) (x - this.b);
                SwipeItemLayout swipeItemLayout2 = this.a;
                if (swipeItemLayout2 == null || swipeItemLayout2.getTouchMode() != Mode.DRAG) {
                    return;
                }
                this.b = x;
                this.c = y;
                this.a.trackMotionScroll(i);
                return;
            }
            if (actionMasked == 3) {
                SwipeItemLayout swipeItemLayout3 = this.a;
                if (swipeItemLayout3 != null) {
                    swipeItemLayout3.revise();
                }
                cancel();
                return;
            }
            if (actionMasked == 5) {
                this.e = motionEvent.getPointerId(actionIndex);
                this.b = motionEvent.getX(actionIndex);
                this.c = motionEvent.getY(actionIndex);
            } else if (actionMasked == 6 && motionEvent.getPointerId(actionIndex) == this.e) {
                int i2 = actionIndex != 0 ? 0 : 1;
                this.e = motionEvent.getPointerId(i2);
                this.b = motionEvent.getX(i2);
                this.c = motionEvent.getY(i2);
            }
        }
    }

    public class ScrollRunnable implements Runnable {
        public Scroller a;
        public int c;
        public boolean b = false;
        public boolean d = false;

        public ScrollRunnable(Context context) {
            this.a = new Scroller(context, SwipeItemLayout.i);
            this.c = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        }

        public void abort() {
            if (this.b) {
                return;
            }
            this.b = true;
            if (this.a.isFinished()) {
                return;
            }
            this.a.abortAnimation();
            SwipeItemLayout.this.removeCallbacks(this);
        }

        public boolean isScrollToLeft() {
            return this.d;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b) {
                return;
            }
            boolean zComputeScrollOffset = this.a.computeScrollOffset();
            int currX = this.a.getCurrX();
            SwipeItemLayout swipeItemLayout = SwipeItemLayout.this;
            boolean zTrackMotionScroll = swipeItemLayout.trackMotionScroll(currX - swipeItemLayout.e);
            if (zComputeScrollOffset && !zTrackMotionScroll) {
                ViewCompat.postOnAnimation(SwipeItemLayout.this, this);
                return;
            }
            if (zTrackMotionScroll) {
                SwipeItemLayout.this.removeCallbacks(this);
                if (!this.a.isFinished()) {
                    this.a.abortAnimation();
                }
                SwipeItemLayout.this.setTouchMode(Mode.RESET);
            }
            if (zComputeScrollOffset) {
                return;
            }
            SwipeItemLayout.this.setTouchMode(Mode.RESET);
            if (SwipeItemLayout.this.e != 0) {
                if (Math.abs(SwipeItemLayout.this.e) > SwipeItemLayout.this.f / 2) {
                    SwipeItemLayout swipeItemLayout2 = SwipeItemLayout.this;
                    swipeItemLayout2.e = -swipeItemLayout2.f;
                } else {
                    SwipeItemLayout.this.e = 0;
                }
                ViewCompat.postOnAnimation(SwipeItemLayout.this, this);
            }
        }

        public void startFling(int i, int i2) {
            int i3 = this.c;
            if (i2 > i3 && i != 0) {
                startScroll(i, 0);
            } else if (i2 >= (-i3) || i == (-SwipeItemLayout.this.f)) {
                startScroll(i, i <= (-SwipeItemLayout.this.f) / 2 ? -SwipeItemLayout.this.f : 0);
            } else {
                startScroll(i, -SwipeItemLayout.this.f);
            }
        }

        public void startScroll(int i, int i2) {
            if (i != i2) {
                SwipeItemLayout.this.setTouchMode(Mode.FLING);
                this.b = false;
                this.d = i2 < i;
                this.a.startScroll(i, 0, i2 - i, 0, 400);
                ViewCompat.postOnAnimation(SwipeItemLayout.this, this);
            }
        }
    }

    public SwipeItemLayout(Context context) {
        this(context, null);
    }

    public static void closeAllItems(RecyclerView recyclerView) {
        for (int i2 = 0; i2 < recyclerView.getChildCount(); i2++) {
            View childAt = recyclerView.getChildAt(i2);
            if (childAt instanceof SwipeItemLayout) {
                SwipeItemLayout swipeItemLayout = (SwipeItemLayout) childAt;
                if (swipeItemLayout.isOpen()) {
                    swipeItemLayout.close();
                }
            }
        }
    }

    private boolean ensureChildren() {
        if (getChildCount() != 2) {
            return false;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof ViewGroup)) {
            return false;
        }
        this.b = (ViewGroup) childAt;
        View childAt2 = getChildAt(1);
        if (!(childAt2 instanceof ViewGroup)) {
            return false;
        }
        this.c = (ViewGroup) childAt2;
        return true;
    }

    public static View findTopChildUnder(ViewGroup viewGroup, int i2, int i3) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (i2 >= childAt.getLeft() && i2 < childAt.getRight() && i3 >= childAt.getTop() && i3 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof ViewGroup.MarginLayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public void close() {
        if (this.e != 0) {
            Mode mode = this.a;
            Mode mode2 = Mode.FLING;
            if (mode != mode2 || this.d.isScrollToLeft()) {
                if (this.a == mode2) {
                    this.d.abort();
                }
                this.d.startScroll(this.e, 0);
            }
        }
    }

    public void fling(int i2) {
        this.d.startFling(this.e, i2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? layoutParams : new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public Mode getTouchMode() {
        return this.a;
    }

    public boolean isOpen() {
        return this.e != 0;
    }

    public void offsetChildrenLeftAndRight(int i2) {
        ViewCompat.offsetLeftAndRight(this.b, i2);
        ViewCompat.offsetLeftAndRight(this.c, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i2 = this.e;
        if (i2 == 0 || !this.h) {
            this.e = 0;
        } else {
            offsetChildrenLeftAndRight(-i2);
            this.e = 0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i2 = this.e;
        if (i2 == 0 || !this.h) {
            this.e = 0;
        } else {
            offsetChildrenLeftAndRight(-i2);
            this.e = 0;
        }
        removeCallbacks(this.d);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View viewFindTopChildUnder;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            return actionMasked == 1 && (viewFindTopChildUnder = findTopChildUnder(this, (int) motionEvent.getX(), (int) motionEvent.getY())) != null && viewFindTopChildUnder == this.b && this.a == Mode.TAP && this.e != 0;
        }
        View viewFindTopChildUnder2 = findTopChildUnder(this, (int) motionEvent.getX(), (int) motionEvent.getY());
        return (viewFindTopChildUnder2 == null || viewFindTopChildUnder2 != this.b || this.e == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (!ensureChildren()) {
            throw new RuntimeException("SwipeItemLayout的子视图不符合规定");
        }
        this.g = true;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        int i6 = paddingLeft + marginLayoutParams.leftMargin;
        int i7 = marginLayoutParams.topMargin + paddingTop;
        int width = getWidth() - (paddingRight + marginLayoutParams.rightMargin);
        this.b.layout(i6, i7, width, getHeight() - (marginLayoutParams.bottomMargin + paddingBottom));
        int i8 = marginLayoutParams2.leftMargin;
        int i9 = width + i8;
        this.c.layout(i9, paddingTop + marginLayoutParams2.topMargin, i8 + i9 + marginLayoutParams2.rightMargin + this.c.getMeasuredWidth(), getHeight() - (marginLayoutParams2.bottomMargin + paddingBottom));
        int width2 = this.c.getWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
        this.f = width2;
        int i10 = this.e < (-width2) / 2 ? -width2 : 0;
        this.e = i10;
        offsetChildrenLeftAndRight(i10);
        this.g = false;
        this.h = true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        if (!ensureChildren()) {
            throw new RuntimeException("SwipeItemLayout的子视图不符合规定");
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        int i4 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        int i5 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        measureChildWithMargins(this.b, i2, i4 + paddingLeft, i3, i5 + paddingTop);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, this.b.getMeasuredWidth() + i4 + paddingLeft);
        } else if (mode == 0) {
            size = this.b.getMeasuredWidth() + i4 + paddingLeft;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, this.b.getMeasuredHeight() + i5 + paddingTop);
        } else if (mode2 == 0) {
            size2 = this.b.getMeasuredHeight() + i5 + paddingTop;
        }
        setMeasuredDimension(size, size2);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        this.c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - (marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin)) - paddingTop, 1073741824));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View viewFindTopChildUnder;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            View viewFindTopChildUnder2 = findTopChildUnder(this, (int) motionEvent.getX(), (int) motionEvent.getY());
            return (viewFindTopChildUnder2 == null || viewFindTopChildUnder2 != this.b || this.e == 0) ? false : true;
        }
        if (actionMasked != 1 || (viewFindTopChildUnder = findTopChildUnder(this, (int) motionEvent.getX(), (int) motionEvent.getY())) == null || viewFindTopChildUnder != this.b || this.a != Mode.TAP || this.e == 0) {
            return false;
        }
        close();
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (getVisibility() != 0) {
            this.e = 0;
            invalidate();
        }
    }

    public void open() {
        if (this.e != (-this.f)) {
            Mode mode = this.a;
            Mode mode2 = Mode.FLING;
            if (mode == mode2 && this.d.isScrollToLeft()) {
                return;
            }
            if (this.a == mode2) {
                this.d.abort();
            }
            this.d.startScroll(this.e, -this.f);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.g) {
            return;
        }
        super.requestLayout();
    }

    public void revise() {
        if (this.e < (-this.f) / 2) {
            open();
        } else {
            close();
        }
    }

    public void setTouchMode(Mode mode) {
        if (this.a.ordinal() == 2) {
            this.d.abort();
        }
        this.a = mode;
    }

    public boolean trackMotionScroll(int i2) {
        boolean z = false;
        if (i2 == 0) {
            return false;
        }
        int iMax = this.e + i2;
        if ((i2 > 0 && iMax > 0) || (i2 < 0 && iMax < (-this.f))) {
            iMax = Math.max(Math.min(iMax, 0), -this.f);
            z = true;
        }
        offsetChildrenLeftAndRight(iMax - this.e);
        this.e = iMax;
        return z;
    }

    public SwipeItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = Mode.RESET;
        this.e = 0;
        this.h = false;
        this.d = new ScrollRunnable(context);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }
}
