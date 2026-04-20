package com.qcwireless.smart.ui.mine.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MixtureTextView extends RelativeLayout {
    public static int[] s = {R.attr.textSize, R.attr.textColor, R.attr.text};
    public Layout a;
    public int b;
    public int c;
    public int d;
    public String e;
    public TextPaint f;
    public List g;
    public List h;
    public HashSet i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public int p;
    public Map q;
    public boolean r;

    public MixtureTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = null;
        this.c = -16777216;
        this.d = sp2px(14);
        this.g = new ArrayList();
        this.h = null;
        this.i = new HashSet();
        this.q = new HashMap();
        this.r = true;
        readAttrs(context, attributeSet);
        if (this.e == null) {
            this.e = getResources().getString(com.qcwireless.smart.R.string.qc_text_76);
        }
        if (!TextUtils.isEmpty(this.e)) {
            this.o = true;
        }
        if (this.o) {
            TextPaint textPaint = new TextPaint();
            this.f = textPaint;
            textPaint.setDither(true);
            this.f.setAntiAlias(true);
            this.f.setColor(this.c);
        }
    }

    private void cacuLineHeight() {
        StaticLayout staticLayout = new StaticLayout("爱我中华", this.f, 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.a = staticLayout;
        this.b = staticLayout.getLineBottom(0) - this.a.getLineTop(0);
    }

    private List<Rect> caculateViewYBetween(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            Point point = (Point) this.q.get(Integer.valueOf(i3));
            int i4 = point.x;
            int i5 = point.y;
            if (i4 <= i && i5 >= i2) {
                arrayList.add(new Rect(childAt.getLeft(), i, childAt.getRight(), i2));
            }
        }
        Collections.sort(arrayList, new Comparator<Rect>() { // from class: com.qcwireless.smart.ui.mine.view.MixtureTextView.1
            @Override // java.util.Comparator
            public int compare(Rect rect, Rect rect2) {
                return rect.left > rect2.left ? 1 : -1;
            }
        });
        if (arrayList.size() < 2) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        Rect rect = (Rect) arrayList.get(0);
        Rect rect2 = (Rect) arrayList.get(1);
        for (int i6 = 1; i6 < arrayList.size(); i6++) {
            if (!Rect.intersects(rect, rect2)) {
                if (arrayList2.size() - i6 < 2) {
                    break;
                }
                Rect rect3 = rect2;
                rect2 = (Rect) arrayList.get(i6 + 1);
                rect = rect3;
            } else {
                int iMin = Math.min(rect.left, rect2.left);
                int iMax = Math.max(rect.right, rect2.right);
                arrayList2.remove(rect);
                arrayList2.remove(rect2);
                arrayList2.add(new Rect(iMin, i, iMax, i2));
                if (arrayList2.size() < 2) {
                    break;
                }
                rect = (Rect) arrayList.get(0);
                rect2 = (Rect) arrayList.get(1);
            }
        }
        return arrayList2;
    }

    private StaticLayout generateLayout(String str, int i) {
        return new StaticLayout(str, this.f, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    private void getAllYCors() {
        int i = this.b;
        HashSet hashSet = this.i;
        hashSet.clear();
        this.q.clear();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                childAt.getTop();
                int top2 = (((childAt.getTop() - getPaddingTop()) / i) * i) + getPaddingTop();
                hashSet.add(Integer.valueOf(top2));
                int bottom = childAt.getBottom() - getPaddingTop();
                if (bottom % i != 0) {
                    bottom = ((bottom / i) + 1) * i;
                }
                int paddingTop = bottom + getPaddingTop();
                hashSet.add(Integer.valueOf(paddingTop));
                this.q.put(Integer.valueOf(i2), new Point(top2, paddingTop));
            }
        }
        hashSet.add(Integer.valueOf(getPaddingTop()));
        if (this.l == 1073741824) {
            hashSet.add(Integer.valueOf(getHeight()));
        } else {
            hashSet.add(Integer.MAX_VALUE);
        }
        ArrayList arrayList = new ArrayList(hashSet);
        Collections.sort(arrayList);
        this.h = arrayList;
    }

    private void initAllNeedRenderRect() {
        int i;
        int i2;
        List list;
        ArrayList arrayList;
        int i3;
        int i4 = this.b;
        List list2 = this.g;
        List list3 = this.h;
        list2.clear();
        int paddingLeft = getPaddingLeft();
        int width = getWidth() - getPaddingRight();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 1;
            if (i6 >= list3.size() - 1) {
                break;
            }
            int iIntValue = ((Integer) list3.get(i6)).intValue();
            int i7 = i6 + 1;
            int iIntValue2 = ((Integer) list3.get(i7)).intValue();
            ArrayList arrayList2 = new ArrayList();
            List<Rect> listCaculateViewYBetween = caculateViewYBetween(iIntValue, iIntValue2);
            int size = listCaculateViewYBetween.size();
            if (size == 0) {
                arrayList = arrayList2;
                arrayList.add(new Rect(paddingLeft, iIntValue, width, iIntValue2));
            } else if (size != 1) {
                Rect rect = listCaculateViewYBetween.get(i5);
                List<Rect> list4 = listCaculateViewYBetween;
                arrayList = arrayList2;
                int i8 = iIntValue2;
                tryAddFirst(rect, arrayList2, iIntValue, iIntValue2, paddingLeft);
                int i9 = 0;
                while (i9 < list4.size() - 1) {
                    List<Rect> list5 = list4;
                    Rect rect2 = list5.get(i9);
                    i9++;
                    Rect rect3 = list5.get(i9);
                    if (rect2.right < rect3.left) {
                        i3 = i8;
                        arrayList.add(new Rect(rect2.right, iIntValue, rect3.left, i3));
                    } else {
                        i3 = i8;
                    }
                    list4 = list5;
                    i8 = i3;
                }
                List<Rect> list6 = list4;
                tryAddLast(list6.get(list6.size() - 1), arrayList, iIntValue, i8, width);
            } else {
                int i10 = i5;
                arrayList = arrayList2;
                Rect rect4 = listCaculateViewYBetween.get(i10);
                tryAddFirst(rect4, arrayList, iIntValue, iIntValue2, paddingLeft);
                tryAddLast(rect4, arrayList, iIntValue, iIntValue2, width);
            }
            list2.add(arrayList);
            i6 = i7;
            i5 = 0;
        }
        ArrayList arrayList3 = new ArrayList(list2);
        int size2 = list2.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size2) {
            List list7 = (List) list2.get(i11);
            if (list7.size() > i) {
                arrayList3.remove(list7);
                int i13 = 0;
                Rect rect5 = (Rect) list7.get(0);
                int iHeight = rect5.height() / i4;
                this.j -= ((list7.size() - i) * iHeight) * i4;
                int i14 = i12 + i11;
                int i15 = i12 - 1;
                int i16 = 0;
                while (i16 < iHeight) {
                    int i17 = i14;
                    int i18 = i15;
                    int i19 = i13;
                    while (i19 < list7.size()) {
                        i18++;
                        int i20 = i4 * i16;
                        arrayList3.add(i17, Arrays.asList(new Rect(((Rect) list7.get(i19)).left, rect5.top + i20, ((Rect) list7.get(i19)).right, rect5.top + i20 + i4)));
                        i19++;
                        i17++;
                        size2 = size2;
                        list2 = list2;
                        list7 = list7;
                    }
                    i16++;
                    i15 = i18;
                    i14 = i17;
                    i13 = 0;
                }
                i2 = size2;
                list = list2;
                i12 = i15;
            } else {
                i2 = size2;
                list = list2;
            }
            i11++;
            size2 = i2;
            list2 = list;
            i = 1;
        }
        this.g = arrayList3;
    }

    private void readAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.d);
        this.c = typedArrayObtainStyledAttributes.getColor(1, this.c);
        this.e = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void tryAddFirst(Rect rect, List<Rect> list, int i, int i2, int i3) {
        if (rect.left > i3) {
            list.add(new Rect(i3, i, rect.left, i2));
        }
    }

    private void tryAddLast(Rect rect, List<Rect> list, int i, int i2, int i3) {
        if (rect.right < i3) {
            list.add(new Rect(rect.right, i, i3, i2));
        }
    }

    private boolean tryDraw(Canvas canvas) {
        boolean z = canvas == null;
        int i = this.b;
        List list = this.g;
        int length = this.e.length();
        int lineEnd = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Rect rect = (Rect) ((List) list.get(i3)).get(0);
            int iWidth = rect.width();
            int iHeight = rect.height();
            StaticLayout staticLayoutGenerateLayout = generateLayout(this.e.substring(lineEnd), iWidth);
            this.a = staticLayoutGenerateLayout;
            int lineCount = iHeight / i;
            if (staticLayoutGenerateLayout.getLineCount() < lineCount) {
                lineCount = this.a.getLineCount();
            }
            if (!z) {
                canvas.save();
                canvas.translate(rect.left, rect.top);
                canvas.clipRect(0, 0, rect.width(), this.a.getLineBottom(lineCount - 1) - this.a.getLineTop(0));
                this.a.draw(canvas);
                canvas.restore();
            }
            lineEnd += this.a.getLineEnd(lineCount - 1);
            i2 += lineCount;
            if (lineEnd >= length) {
                break;
            }
        }
        if (z) {
            int i4 = this.j + (i2 * i);
            this.j = i4;
            if (i4 > this.p) {
                int height = getHeight();
                int i5 = this.j;
                if (height != i5 && this.l != 1073741824) {
                    this.m = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                    this.n = true;
                    requestLayout();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.j = getPaddingBottom() + getPaddingTop();
        initAllNeedRenderRect();
        if (tryDraw(null)) {
            return;
        }
        tryDraw(canvas);
        super.dispatchDraw(canvas);
    }

    public int dp2px(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public String getText() {
        return this.e;
    }

    public int getTextColor() {
        return this.c;
    }

    public int getTextSize() {
        return this.d;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.r) {
            this.l = View.MeasureSpec.getMode(this.k);
            this.r = false;
            this.p = getMeasuredHeight();
        }
        super.onLayout(z, i, i2, i3, i4);
        if (this.o) {
            getAllYCors();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.o) {
            super.onMeasure(i, i2);
            return;
        }
        this.k = i2;
        this.f.setTextSize(this.d);
        cacuLineHeight();
        if (this.n) {
            super.onMeasure(i, this.m);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.o = false;
            requestLayout();
        } else {
            this.o = true;
            this.e = str;
            requestLayout();
            invalidate();
        }
    }

    public void setTextColor(int i) {
        this.f.setColor(i);
        this.c = i;
        invalidate();
    }

    public void setTextSize(int i, int i2) {
        if (i == 0) {
            this.d = i2;
        } else if (i == 1) {
            this.d = dp2px(i2);
        } else if (i == 2) {
            this.d = sp2px(i2);
        }
        this.f.setTextSize(this.d);
        requestLayout();
        invalidate();
    }

    public int sp2px(int i) {
        return (int) TypedValue.applyDimension(2, i, getResources().getDisplayMetrics());
    }

    public void setTextSize(int i) {
        setTextSize(0, i);
    }
}
