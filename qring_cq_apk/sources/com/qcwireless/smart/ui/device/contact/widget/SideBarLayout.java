package com.qcwireless.smart.ui.device.contact.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.device.contact.widget.SideBarSortView;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class SideBarLayout extends RelativeLayout implements SideBarSortView.OnIndexChangedListener, SkinCompatSupportable {
    public View a;
    public Context b;
    public TextView c;
    public SideBarSortView d;
    public int e;
    public int f;
    public float g;
    public float h;
    public int i;
    public float j;
    public Drawable k;
    public int l;
    public int m;
    public OnSideBarLayoutListener n;

    public interface OnSideBarLayoutListener {
        void onSideBarScrollUpdateItem(String str);
    }

    public SideBarLayout(Context context) {
        super(context);
        this.l = 0;
        this.m = 0;
    }

    private void applyTextColor() {
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.b = context;
        if (attributeSet != null) {
            context.obtainStyledAttributes(attributeSet, R.styleable.SideBarView);
            TypedArray typedArrayObtainStyledAttributes = this.b.obtainStyledAttributes(attributeSet, R.styleable.SideBarView);
            this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.SideBarView_sidebarUnSelectTextColor, Color.parseColor("#1ABDE6"));
            this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.SideBarView_sidebarSelectTextColor, Color.parseColor("#2E56D7"));
            this.g = typedArrayObtainStyledAttributes.getDimension(R.styleable.SideBarView_sidebarSelectTextSize, dip2px(this.b, 12.0f));
            this.h = typedArrayObtainStyledAttributes.getDimension(R.styleable.SideBarView_sidebarUnSelectTextSize, dip2px(this.b, 10.0f));
            this.j = typedArrayObtainStyledAttributes.getDimension(R.styleable.SideBarView_sidebarWordTextSize, px2sp(this.b, 45.0f));
            this.i = typedArrayObtainStyledAttributes.getColor(R.styleable.SideBarView_sidebarWordTextColor, Color.parseColor("#FFFFFF"));
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.SideBarView_sidebarWordBackground);
            this.k = drawable;
            if (drawable == null) {
                this.k = context.getResources().getDrawable(R.drawable.sort_text_view_hint_bg);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void initView() {
        View viewInflate = LayoutInflater.from(this.b).inflate(R.layout.view_sidebar_layout, (ViewGroup) null, true);
        this.a = viewInflate;
        this.c = (TextView) viewInflate.findViewById(R.id.tvTips);
        SideBarSortView sideBarSortView = (SideBarSortView) this.a.findViewById(R.id.sortView);
        this.d = sideBarSortView;
        sideBarSortView.setIndexChangedListener(this);
        this.d.setmTextColor(this.f);
        this.d.setmTextColorChoose(this.e);
        this.d.setmTextSize(this.h);
        this.d.setmTextSizeChoose(this.g);
        this.d.invalidate();
        this.c.setTextColor(SkinCompatResources.getColor(this.b, R.color.color_FF6A00));
        this.c.setTextSize(px2sp(this.b, this.j));
        this.c.setBackground(this.k);
        applyTextColor();
        addView(this.a);
    }

    public static int px2sp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public void OnItemScrollUpdateText(String str) {
        if (this.n != null) {
            this.d.onitemScrollUpdateText(str);
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyTextColor();
    }

    @Override // com.qcwireless.smart.ui.device.contact.widget.SideBarSortView.OnIndexChangedListener
    public void onSideBarScrollEndHideText() {
        this.c.setVisibility(8);
    }

    @Override // com.qcwireless.smart.ui.device.contact.widget.SideBarSortView.OnIndexChangedListener
    public void onSideBarScrollUpdateItem(String str) {
        this.c.setVisibility(0);
        this.c.setText(str);
        OnSideBarLayoutListener onSideBarLayoutListener = this.n;
        if (onSideBarLayoutListener != null) {
            onSideBarLayoutListener.onSideBarScrollUpdateItem(str);
        }
    }

    public void setSideBarLayout(OnSideBarLayoutListener onSideBarLayoutListener) {
        this.n = onSideBarLayoutListener;
    }

    public SideBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = 0;
        this.m = 0;
        init(context, attributeSet);
        initView();
    }

    public SideBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = 0;
        this.m = 0;
        init(context, attributeSet);
        initView();
    }
}
