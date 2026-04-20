package com.qcwireless.smart.ui.base.view.ucenter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes4.dex */
public class MyScrollView extends NestedScrollView {
    public GestureDetector E;
    public boolean F;

    public MyScrollView(Context context) {
        super(context);
        this.F = false;
        init(context);
    }

    private void init(Context context) {
        this.E = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.qcwireless.smart.ui.base.view.ucenter.MyScrollView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (Math.abs(f) > 50.0f && Math.abs(f) > Math.abs(f2)) {
                    MyScrollView.this.F = true;
                } else if (Math.abs(f2) > 200.0f) {
                    MyScrollView.this.F = false;
                }
                return false;
            }
        });
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.E.onTouchEvent(motionEvent);
        if (this.F) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.E.onTouchEvent(motionEvent);
        if (this.F) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public MyScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = false;
        init(context);
    }

    public MyScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.F = false;
        init(context);
    }
}
