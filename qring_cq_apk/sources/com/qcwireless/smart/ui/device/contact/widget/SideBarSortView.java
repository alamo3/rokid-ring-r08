package com.qcwireless.smart.ui.device.contact.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class SideBarSortView extends View {
    public static String[] k = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};
    public Canvas a;
    public int b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public Context h;
    public Paint i;
    public OnIndexChangedListener j;

    public interface OnIndexChangedListener {
        void onSideBarScrollEndHideText();

        void onSideBarScrollUpdateItem(String str);
    }

    public SideBarSortView(Context context) {
        super(context);
        this.b = -1;
        this.g = 400;
        this.i = new Paint();
        this.h = context;
    }

    private void paintText() {
        int height = (getHeight() - this.g) / k.length;
        for (int i = 0; i < k.length; i++) {
            if (i == this.b) {
                this.i.setColor(SkinCompatResources.getColor(this.h, R.color.color_FF6A00));
                this.i.setTextSize(this.e);
            } else {
                this.i.setColor(SkinCompatResources.getColor(this.h, R.color.device_setting_common_2));
                this.i.setTextSize(this.c);
            }
            this.i.setAntiAlias(true);
            this.i.setTypeface(Typeface.DEFAULT_BOLD);
            this.a.drawText(k[i], (getWidth() / 2.0f) - (this.i.measureText(k[i]) / 2.0f), (height * i) + height, this.i);
            this.i.reset();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a = canvas;
        paintText();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            r1 = 1
            if (r0 == 0) goto L18
            if (r0 == r1) goto L10
            r2 = 2
            if (r0 == r2) goto L18
            r4 = 3
            if (r0 == r4) goto L10
            goto L3e
        L10:
            com.qcwireless.smart.ui.device.contact.widget.SideBarSortView$OnIndexChangedListener r4 = r3.j
            if (r4 == 0) goto L3e
            r4.onSideBarScrollEndHideText()
            goto L3e
        L18:
            float r4 = r4.getY()
            int r0 = r3.getHeight()
            int r2 = r3.g
            int r0 = r0 - r2
            float r0 = (float) r0
            float r4 = r4 / r0
            java.lang.String[] r0 = com.qcwireless.smart.ui.device.contact.widget.SideBarSortView.k
            int r2 = r0.length
            float r2 = (float) r2
            float r4 = r4 * r2
            int r4 = (int) r4
            if (r4 < 0) goto L3e
            int r2 = r0.length
            if (r4 >= r2) goto L3e
            com.qcwireless.smart.ui.device.contact.widget.SideBarSortView$OnIndexChangedListener r2 = r3.j
            if (r2 == 0) goto L39
            r0 = r0[r4]
            r2.onSideBarScrollUpdateItem(r0)
        L39:
            r3.b = r4
            r3.invalidate()
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.contact.widget.SideBarSortView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void onitemScrollUpdateText(String str) {
        int i = 0;
        while (true) {
            String[] strArr = k;
            if (i >= strArr.length) {
                return;
            }
            if (strArr[i].equals(str) && this.b != i) {
                this.b = i;
                invalidate();
            }
            i++;
        }
    }

    public void setData(String[] strArr) {
        k = strArr;
    }

    public void setIndexChangedListener(OnIndexChangedListener onIndexChangedListener) {
        this.j = onIndexChangedListener;
    }

    public void setmTextColor(int i) {
        this.d = i;
    }

    public void setmTextColorChoose(int i) {
        this.f = i;
    }

    public void setmTextSize(float f) {
        this.c = f;
    }

    public void setmTextSizeChoose(float f) {
        this.e = f;
    }

    public SideBarSortView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = -1;
        this.g = 400;
        this.i = new Paint();
        this.h = context;
    }
}
