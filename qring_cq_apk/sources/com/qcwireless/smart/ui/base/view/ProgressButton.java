package com.qcwireless.smart.ui.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatBackgroundHelper;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
public class ProgressButton extends AppCompatButton implements SkinCompatSupportable {
    public float d;
    public float e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public GradientDrawable j;
    public GradientDrawable k;
    public GradientDrawable l;
    public int m;
    public int n;
    public Context o;
    public SkinCompatBackgroundHelper p;

    public ProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0.0f;
        this.e = 0.0f;
        this.h = 100;
        this.i = 0;
        this.m = 0;
        this.n = 0;
        this.o = context;
        initialize(context, attributeSet);
    }

    private void applyTextColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.m);
        if (iCheckResourceId != 0) {
            this.j.setColor(SkinCompatResources.getColor(this.o, iCheckResourceId));
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.n);
        if (iCheckResourceId2 != 0) {
            this.l.setColor(SkinCompatResources.getColor(this.o, iCheckResourceId2));
        }
    }

    private void initialize(Context context, AttributeSet attributeSet) {
        this.k = new GradientDrawable();
        this.l = new GradientDrawable();
        this.j = new GradientDrawable();
        int color = ContextCompat.getColor(context, R.color.color_FF6A00);
        int color2 = ContextCompat.getColor(context, R.color.color_FF6A00);
        int color3 = ContextCompat.getColor(context, R.color.color_e3e3e3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ProgressButton);
        try {
            this.e = typedArrayObtainStyledAttributes.getDimension(R.styleable.ProgressButton_progressMargin, this.e);
            this.d = typedArrayObtainStyledAttributes.getDimension(R.styleable.ProgressButton_cornerRadius, this.d);
            int color4 = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressButton_buttonColor, color);
            this.m = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ProgressButton_buttonColor, 0);
            this.j.setColor(color4);
            this.k.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressButton_progressBackColor, color3));
            int color5 = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressButton_progressColor, color2);
            this.n = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ProgressButton_progressColor, 0);
            this.l.setColor(color5);
            this.g = typedArrayObtainStyledAttributes.getInteger(R.styleable.ProgressButton_progress, this.g);
            this.i = typedArrayObtainStyledAttributes.getInteger(R.styleable.ProgressButton_minProgress, this.i);
            this.h = typedArrayObtainStyledAttributes.getInteger(R.styleable.ProgressButton_maxProgress, this.h);
            SkinCompatBackgroundHelper skinCompatBackgroundHelper = new SkinCompatBackgroundHelper(this);
            this.p = skinCompatBackgroundHelper;
            skinCompatBackgroundHelper.onSetBackgroundResource(R.drawable.sel_btn_user_center);
            typedArrayObtainStyledAttributes.recycle();
            this.j.setCornerRadius(this.d);
            this.k.setCornerRadius(this.d);
            this.l.setCornerRadius(this.d - this.e);
            setBackgroundDrawable(this.j);
            this.f = false;
            applyTextColor();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyTextColor();
        this.p.applySkin();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i = this.g;
        if (i > this.i && i <= this.h && !this.f) {
            float measuredWidth = getMeasuredWidth();
            int i2 = this.g;
            float f = measuredWidth * (((i2 - r2) / this.h) - this.i);
            float f2 = this.d;
            if (f < f2 * 2.0f) {
                f = f2 * 2.0f;
            }
            GradientDrawable gradientDrawable = this.l;
            float f3 = this.e;
            gradientDrawable.setBounds((int) f3, (int) f3, (int) (f - f3), getMeasuredHeight() - ((int) this.e));
            this.l.draw(canvas);
            if (this.g == this.h) {
                setBackgroundDrawable(this.j);
                this.f = true;
            }
        }
        super.onDraw(canvas);
    }

    public void reset() {
        this.f = false;
        this.g = this.i;
    }

    @SuppressLint({"ResourceAsColor"})
    public void setButtonColor(boolean z) {
        if (z) {
            this.j.setColor(SkinCompatResources.getColor(this.o, R.color.color_FF6A00));
        } else {
            this.j.setColor(SkinCompatResources.getColor(this.o, R.color.profile_btn_bg));
        }
    }

    public void setMaxProgress(int i) {
        this.h = i;
    }

    public void setMinProgress(int i) {
        this.i = i;
    }

    public void setProgress(int i) {
        if (this.f) {
            return;
        }
        this.g = i;
        setBackgroundDrawable(this.k);
        invalidate();
    }

    public ProgressButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = 0.0f;
        this.e = 0.0f;
        this.h = 100;
        this.i = 0;
        this.m = 0;
        this.n = 0;
        this.o = context;
        initialize(context, attributeSet);
    }
}
