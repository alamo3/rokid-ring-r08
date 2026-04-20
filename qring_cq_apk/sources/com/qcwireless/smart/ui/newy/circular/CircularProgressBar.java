package com.qcwireless.smart.ui.newy.circular;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.newy.circular.CircularProgressDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class CircularProgressBar extends ProgressBar {
    public CircularProgressBar(Context context) {
        this(context, null);
    }

    private CircularProgressDrawable checkIndeterminateDrawable() {
        Drawable indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable == null || !(indeterminateDrawable instanceof CircularProgressDrawable)) {
            throw new RuntimeException("The drawable is not a CircularProgressDrawable");
        }
        return (CircularProgressDrawable) indeterminateDrawable;
    }

    public void progressiveStop() {
        checkIndeterminateDrawable().progressiveStop();
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.cpbStyle);
    }

    public void progressiveStop(CircularProgressDrawable.OnEndListener onEndListener) {
        checkIndeterminateDrawable().progressiveStop(onEndListener);
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (isInEditMode()) {
            setIndeterminateDrawable(new CircularProgressDrawable.Builder(context, true).build());
            return;
        }
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircularProgressBar, i, 0);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.CircularProgressBar_cpb_color, resources.getColor(R.color.dark_gray));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.CircularProgressBar_cpb_stroke_width, resources.getDimension(R.dimen.qc_dp_8));
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.CircularProgressBar_cpb_sweep_speed, Float.parseFloat(resources.getString(R.string.qc_ai_text_3)));
        float f2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.CircularProgressBar_cpb_rotation_speed, Float.parseFloat(resources.getString(R.string.qc_ai_text_3)));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CircularProgressBar_cpb_colors, 0);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.CircularProgressBar_cpb_min_sweep_angle, 12);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CircularProgressBar_cpb_max_sweep_angle, 12);
        typedArrayObtainStyledAttributes.recycle();
        int[] intArray = resourceId != 0 ? resources.getIntArray(resourceId) : null;
        CircularProgressDrawable.Builder builderMaxSweepAngle = new CircularProgressDrawable.Builder(context).sweepSpeed(f).rotationSpeed(f2).strokeWidth(dimension).minSweepAngle(integer).maxSweepAngle(integer2);
        if (intArray != null && intArray.length > 0) {
            builderMaxSweepAngle.colors(intArray);
        } else {
            builderMaxSweepAngle.color(color);
        }
        setIndeterminateDrawable(builderMaxSweepAngle.build());
    }
}
