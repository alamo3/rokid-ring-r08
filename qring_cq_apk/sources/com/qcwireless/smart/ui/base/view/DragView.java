package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public class DragView extends View {
    public int a;
    public int b;

    public DragView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.a = ((int) motionEvent.getRawX()) - marginLayoutParams.leftMargin;
            this.b = ((int) motionEvent.getRawY()) - marginLayoutParams.topMargin;
        } else if (action == 2) {
            int[] margin = parseMargin(motionEvent, (ViewGroup) getParent());
            marginLayoutParams.leftMargin = margin[0];
            marginLayoutParams.topMargin = margin[1];
            setLayoutParams(marginLayoutParams);
        }
        bringToFront();
        return true;
    }

    public int[] parseMargin(MotionEvent motionEvent, ViewGroup viewGroup) {
        int rawX = ((int) motionEvent.getRawX()) - this.a;
        int width = ((viewGroup.getWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - getWidth();
        if (rawX <= 0) {
            rawX = 0;
        } else if (rawX >= width) {
            rawX = width;
        }
        int rawY = ((int) motionEvent.getRawY()) - this.b;
        int height = ((viewGroup.getHeight() - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom()) - getHeight();
        return new int[]{rawX, rawY > 0 ? rawY >= height ? height : rawY : 0};
    }

    public DragView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DragView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
