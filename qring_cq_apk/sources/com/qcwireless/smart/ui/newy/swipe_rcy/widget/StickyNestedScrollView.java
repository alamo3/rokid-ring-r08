package com.qcwireless.smart.ui.newy.swipe_rcy.widget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class StickyNestedScrollView extends NestedScrollView {
    public ArrayList E;
    public View F;
    public float G;
    public final Runnable H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public Drawable N;
    public boolean O;
    public List P;

    public interface OnViewStickyListener {
        void onSticky(View view);

        void onUnSticky(View view);
    }

    public StickyNestedScrollView(Context context) {
        this(context, null);
    }

    private boolean detainStickyView(View view) {
        if (!getStringTagForView(view).contains("sticky")) {
            return false;
        }
        this.E.add(view);
        return true;
    }

    private void doTheStickyThing() {
        float fMin;
        Iterator it = this.E.iterator();
        View view = null;
        View view2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View view3 = (View) it.next();
            int topForViewRelativeOnlyChild = (getTopForViewRelativeOnlyChild(view3) - getScrollY()) + (this.K ? 0 : getPaddingTop());
            if (topForViewRelativeOnlyChild <= 0) {
                if (view != null) {
                    if (topForViewRelativeOnlyChild > (getTopForViewRelativeOnlyChild(view) - getScrollY()) + (this.K ? 0 : getPaddingTop())) {
                    }
                }
                view = view3;
            } else {
                if (view2 != null) {
                    if (topForViewRelativeOnlyChild < (getTopForViewRelativeOnlyChild(view2) - getScrollY()) + (this.K ? 0 : getPaddingTop())) {
                    }
                }
                view2 = view3;
            }
        }
        if (view == null) {
            if (this.F != null) {
                List list = this.P;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((OnViewStickyListener) it2.next()).onUnSticky(this.F);
                    }
                }
                stopStickingCurrentlyStickingView();
                return;
            }
            return;
        }
        if (view2 == null) {
            fMin = 0.0f;
        } else {
            fMin = Math.min(0, ((getTopForViewRelativeOnlyChild(view2) - getScrollY()) + (this.K ? 0 : getPaddingTop())) - view.getHeight());
        }
        this.G = fMin;
        View view4 = this.F;
        if (view != view4) {
            if (view4 != null) {
                List list2 = this.P;
                if (list2 != null) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        ((OnViewStickyListener) it3.next()).onUnSticky(this.F);
                    }
                }
                stopStickingCurrentlyStickingView();
            }
            this.I = getLeftForViewRelativeOnlyChild(view);
            startStickingView(view);
            List list3 = this.P;
            if (list3 != null) {
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    ((OnViewStickyListener) it4.next()).onSticky(this.F);
                }
            }
        }
    }

    private void findStickyViews(View view) {
        if (detainStickyView(view) || !(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            findStickyViews(viewGroup.getChildAt(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomForViewRelativeOnlyChild(View view) {
        int bottom = view.getBottom();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            bottom += view.getBottom();
        }
        return bottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftForViewRelativeOnlyChild(View view) {
        int left = view.getLeft();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            left += view.getLeft();
        }
        return left;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightForViewRelativeOnlyChild(View view) {
        int right = view.getRight();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            right += view.getRight();
        }
        return right;
    }

    private String getStringTagForView(View view) {
        return String.valueOf(view.getTag());
    }

    private int getTopForViewRelativeOnlyChild(View view) {
        int top2 = view.getTop();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top2 += view.getTop();
        }
        return top2;
    }

    private void hideView(View view) {
        view.setAlpha(0.0f);
    }

    private void notifyHierarchyChanged() {
        if (this.F != null) {
            stopStickingCurrentlyStickingView();
        }
        this.E.clear();
        findStickyViews(getChildAt(0));
        doTheStickyThing();
        invalidate();
    }

    private void showView(View view) {
        view.setAlpha(1.0f);
    }

    private void startStickingView(View view) {
        this.F = view;
        if (view != null) {
            if (getStringTagForView(view).contains("-hastransparency")) {
                hideView(this.F);
            }
            if (getStringTagForView(this.F).contains("-nonconstant")) {
                post(this.H);
            }
        }
    }

    private void stopStickingCurrentlyStickingView() {
        if (getStringTagForView(this.F).contains("-hastransparency")) {
            showView(this.F);
        }
        this.F = null;
        removeCallbacks(this.H);
    }

    public void addOnViewStickyListener(OnViewStickyListener onViewStickyListener) {
        if (this.P == null) {
            this.P = new ArrayList();
        }
        this.P.add(onViewStickyListener);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        findStickyViews(view);
    }

    public void clearOnViewStickyListener() {
        List list = this.P;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.F != null) {
            canvas.save();
            canvas.translate(getPaddingLeft() + this.I, getScrollY() + this.G + (this.K ? getPaddingTop() : 0));
            canvas.clipRect(0.0f, this.K ? -this.G : 0.0f, getWidth() - this.I, this.F.getHeight() + this.M + 1);
            if (this.N != null) {
                this.N.setBounds(0, this.F.getHeight(), this.F.getWidth(), this.F.getHeight() + this.M);
                this.N.draw(canvas);
            }
            canvas.clipRect(0.0f, this.K ? -this.G : 0.0f, getWidth(), this.F.getHeight());
            if (getStringTagForView(this.F).contains("-hastransparency")) {
                showView(this.F);
                this.F.draw(canvas);
                hideView(this.F);
            } else {
                this.F.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.J = true;
        }
        if (this.J) {
            boolean z = this.F != null;
            this.J = z;
            if (z) {
                this.J = motionEvent.getY() <= ((float) this.F.getHeight()) + this.G && motionEvent.getX() >= ((float) getLeftForViewRelativeOnlyChild(this.F)) && motionEvent.getX() <= ((float) getRightForViewRelativeOnlyChild(this.F));
            }
        } else if (this.F == null) {
            this.J = false;
        }
        if (this.J) {
            motionEvent.offsetLocation(0.0f, ((getScrollY() + this.G) - getTopForViewRelativeOnlyChild(this.F)) * (-1.0f));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void notifyStickyAttributeChanged() {
        notifyHierarchyChanged();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.H);
        super.onDetachedFromWindow();
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.L) {
            this.K = true;
        }
        notifyHierarchyChanged();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        doTheStickyThing();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.J) {
            motionEvent.offsetLocation(0.0f, (getScrollY() + this.G) - getTopForViewRelativeOnlyChild(this.F));
        }
        if (motionEvent.getAction() == 0) {
            this.O = false;
        }
        if (this.O) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(0);
            super.onTouchEvent(motionEventObtain);
            this.O = false;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.O = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeOnViewStickyListener(OnViewStickyListener onViewStickyListener) {
        List list = this.P;
        if (list != null) {
            list.remove(onViewStickyListener);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
        this.K = z;
        this.L = true;
    }

    public void setShadowDrawable(Drawable drawable) {
        this.N = drawable;
    }

    public void setShadowHeight(int i) {
        this.M = i;
    }

    public void setup() {
        this.E = new ArrayList();
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.scrollViewStyle);
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.H = new Runnable() { // from class: com.qcwireless.smart.ui.newy.swipe_rcy.widget.StickyNestedScrollView.1
            @Override // java.lang.Runnable
            public void run() {
                if (StickyNestedScrollView.this.F != null) {
                    StickyNestedScrollView stickyNestedScrollView = StickyNestedScrollView.this;
                    int leftForViewRelativeOnlyChild = stickyNestedScrollView.getLeftForViewRelativeOnlyChild(stickyNestedScrollView.F);
                    StickyNestedScrollView stickyNestedScrollView2 = StickyNestedScrollView.this;
                    int bottomForViewRelativeOnlyChild = stickyNestedScrollView2.getBottomForViewRelativeOnlyChild(stickyNestedScrollView2.F);
                    StickyNestedScrollView stickyNestedScrollView3 = StickyNestedScrollView.this;
                    StickyNestedScrollView.this.invalidate(leftForViewRelativeOnlyChild, bottomForViewRelativeOnlyChild, stickyNestedScrollView3.getRightForViewRelativeOnlyChild(stickyNestedScrollView3.F), (int) (StickyNestedScrollView.this.getScrollY() + StickyNestedScrollView.this.F.getHeight() + StickyNestedScrollView.this.G));
                }
                StickyNestedScrollView.this.postDelayed(this, 16L);
            }
        };
        this.M = 10;
        this.O = true;
        setup();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        super.addView(view, i);
        findStickyViews(view);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        findStickyViews(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        super.addView(view, i, i2);
        findStickyViews(view);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        findStickyViews(view);
    }
}
