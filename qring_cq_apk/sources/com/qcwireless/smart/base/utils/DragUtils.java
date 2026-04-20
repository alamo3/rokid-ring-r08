package com.qcwireless.smart.base.utils;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public class DragUtils {
    public int a;
    public int b;

    public void dragView(final View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.qcwireless.smart.base.utils.DragUtils.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int action = motionEvent.getAction() & 255;
                if (action == 0) {
                    DragUtils.this.a = ((int) motionEvent.getRawX()) - marginLayoutParams.leftMargin;
                    DragUtils.this.b = ((int) motionEvent.getRawY()) - marginLayoutParams.topMargin;
                } else if (action == 2) {
                    int[] margin = DragUtils.this.parseMargin(motionEvent, (ViewGroup) view.getParent(), view);
                    marginLayoutParams.leftMargin = margin[0];
                    marginLayoutParams.topMargin = margin[1];
                    view.setLayoutParams(marginLayoutParams);
                }
                view.bringToFront();
                return true;
            }
        });
    }

    public int[] parseMargin(MotionEvent motionEvent, ViewGroup viewGroup, View view) {
        int rawX = ((int) motionEvent.getRawX()) - this.a;
        int width = ((viewGroup.getWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight()) - view.getWidth();
        if (rawX <= 0) {
            rawX = 0;
        } else if (rawX >= width) {
            rawX = width;
        }
        int rawY = ((int) motionEvent.getRawY()) - this.b;
        int height = ((viewGroup.getHeight() - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom()) - view.getHeight();
        return new int[]{rawX, rawY > 0 ? rawY >= height ? height : rawY : 0};
    }
}
