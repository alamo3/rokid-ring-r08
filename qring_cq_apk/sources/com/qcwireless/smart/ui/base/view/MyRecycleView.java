package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class MyRecycleView extends RecyclerView {
    public int Q0;
    public Context R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;

    public MyRecycleView(Context context) {
        this(context, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            this.T0 = MotionEventCompat.getPointerId(motionEvent, 0);
            this.U0 = Math.round(motionEvent.getX() + 0.5f);
            this.V0 = Math.round(motionEvent.getY() + 0.5f);
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked != 2) {
            if (actionMasked != 5) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            this.T0 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            this.U0 = Math.round(MotionEventCompat.getX(motionEvent, actionIndex) + 0.5f);
            this.V0 = Math.round(MotionEventCompat.getY(motionEvent, actionIndex) + 0.5f);
            return super.onInterceptTouchEvent(motionEvent);
        }
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.T0);
        if (iFindPointerIndex < 0) {
            return false;
        }
        int iRound = Math.round(MotionEventCompat.getX(motionEvent, iFindPointerIndex) + 0.5f);
        int iRound2 = Math.round(MotionEventCompat.getY(motionEvent, iFindPointerIndex) + 0.5f);
        if (getScrollState() == 1) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int i = iRound - this.U0;
        int i2 = iRound2 - this.V0;
        boolean z = getLayoutManager().canScrollHorizontally() && Math.abs(i) > this.Q0 && Math.abs(i) > Math.abs(i2);
        if (getLayoutManager().canScrollVertically() && Math.abs(i2) > this.Q0 && Math.abs(i2) - Math.abs(i) > 100) {
            z = true;
        }
        return z && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int i) {
        super.setScrollingTouchSlop(i);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(this.R0);
        if (i == 0) {
            this.Q0 = viewConfiguration.getScaledTouchSlop();
        } else {
            if (i != 1) {
                return;
            }
            this.Q0 = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
        }
    }

    public MyRecycleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyRecycleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.S0 = -1;
        this.T0 = -1;
        this.Q0 = ViewConfiguration.get(context).getScaledEdgeSlop();
        this.R0 = context;
    }
}
