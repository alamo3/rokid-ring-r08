package com.qcwireless.smart.ui.newy.swipe_rcy.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class BorderItemDecoration extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final Drawer c;

    public BorderItemDecoration(@ColorInt int i) {
        this(i, 4, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int i = this.a;
        int i2 = this.b;
        rect.set(i, i2, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        canvas.save();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = layoutManager.getChildAt(i);
            this.c.drawLeft(childAt, canvas);
            this.c.drawTop(childAt, canvas);
            this.c.drawRight(childAt, canvas);
            this.c.drawBottom(childAt, canvas);
        }
        canvas.restore();
    }

    public BorderItemDecoration(@ColorInt int i, int i2, int i3) {
        int iRound = Math.round(i2 / 2.0f);
        this.a = iRound;
        int iRound2 = Math.round(i3 / 2.0f);
        this.b = iRound2;
        this.c = new ColorDrawer(i, iRound, iRound2);
    }
}
