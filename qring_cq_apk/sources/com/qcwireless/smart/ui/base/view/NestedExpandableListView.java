package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ExpandableListView;
import com.bumptech.glide.request.target.Target;

/* JADX INFO: loaded from: classes4.dex */
public class NestedExpandableListView extends ExpandableListView {
    public NestedExpandableListView(Context context) {
        super(context);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(536870911, Target.SIZE_ORIGINAL));
    }

    public NestedExpandableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NestedExpandableListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
