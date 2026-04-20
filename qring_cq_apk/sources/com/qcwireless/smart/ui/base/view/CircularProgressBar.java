package com.qcwireless.smart.ui.base.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.CircularProgressBar;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b!\u0010\u001fJ\r\u0010\"\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u001c¢\u0006\u0004\b$\u0010#J)\u0010)\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0007¢\u0006\u0004\b.\u0010-J\u0015\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u001c¢\u0006\u0004\b0\u0010\u001fJ\u0015\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010\rR\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010AR\u0016\u0010G\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010K\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010JR\u0016\u0010M\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010FR\u0016\u0010O\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010AR\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010AR\u0014\u0010T\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/CircularProgressBar;", "Landroid/view/View;", "Lskin/support/widget/SkinCompatSupportable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "applyTextColor", "()V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "value", "setProgress", "(F)V", "max", "setMaxProgress", "getMaxProgress", "()F", "getProgress", "", "duration", "Landroid/view/animation/Interpolator;", "interpolator", "setProgressWithAnimation", "(FJLandroid/view/animation/Interpolator;)V", "color", "setBgColor", "(I)V", "setProgressColor", "width", "setStrokeWidth", "", "rounded", "setRoundedCorners", "(Z)V", "applySkin", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "backgroundPaint", "b", "progressPaint", "Landroid/graphics/RectF;", "c", "Landroid/graphics/RectF;", "rectF", "d", "I", "backgroundColor", "e", "progressColor", "f", "F", "progress", "g", "strokeWidth", "Z", "roundedCorners", "i", "maxProgress", "j", "backgroundColorId", "k", "progressColorId", "getSuggestedMinimumSize", "()I", "suggestedMinimumSize", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CircularProgressBar extends View implements SkinCompatSupportable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Paint backgroundPaint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Paint progressPaint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RectF rectF;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int backgroundColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int progressColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float progress;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float strokeWidth;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean roundedCorners;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float maxProgress;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int backgroundColorId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int progressColorId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircularProgressBar(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void applyTextColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.backgroundColorId);
        if (iCheckResourceId != 0) {
            this.backgroundPaint.setColor(SkinCompatResources.getColor(getContext(), iCheckResourceId));
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.progressColorId);
        if (iCheckResourceId2 != 0) {
            this.progressPaint.setColor(SkinCompatResources.getColor(getContext(), iCheckResourceId2));
        }
        postInvalidate();
    }

    private final int getSuggestedMinimumSize() {
        return RangesKt.coerceAtLeast(getSuggestedMinimumWidth(), getSuggestedMinimumHeight());
    }

    public static /* synthetic */ void setProgressWithAnimation$default(CircularProgressBar circularProgressBar, float f, long j, Interpolator interpolator, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        if ((i & 4) != 0) {
            interpolator = new AccelerateDecelerateInterpolator();
        }
        circularProgressBar.setProgressWithAnimation(f, j, interpolator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setProgressWithAnimation$lambda$0(CircularProgressBar this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.progress = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyTextColor();
    }

    public final float getMaxProgress() {
        return this.maxProgress;
    }

    public final float getProgress() {
        return this.progress;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawArc(this.rectF, 0.0f, 360.0f, false, this.backgroundPaint);
        canvas.drawArc(this.rectF, 270.0f, 360 * (this.progress / this.maxProgress), false, this.progressPaint);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int suggestedMinimumSize = getSuggestedMinimumSize() + (((int) this.strokeWidth) * 2);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(suggestedMinimumSize, size);
        } else if (mode != 1073741824) {
            size = suggestedMinimumSize;
        }
        if (mode2 == Integer.MIN_VALUE) {
            suggestedMinimumSize = Math.min(suggestedMinimumSize, size2);
        } else if (mode2 == 1073741824) {
            suggestedMinimumSize = size2;
        }
        int iMin = Math.min(size, suggestedMinimumSize);
        setMeasuredDimension(iMin, iMin);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float f = (this.roundedCorners ? this.strokeWidth : this.strokeWidth) / 2;
        this.rectF.set(f, f, getWidth() - f, getHeight() - f);
    }

    public final void setBgColor(int color) {
        this.backgroundColor = color;
        this.backgroundPaint.setColor(color);
        invalidate();
    }

    public final void setMaxProgress(float max) {
        this.maxProgress = RangesKt.coerceAtLeast(max, 1.0f);
        invalidate();
    }

    public final void setProgress(float value) {
        this.progress = RangesKt.coerceIn(value, 0.0f, this.maxProgress);
        invalidate();
    }

    public final void setProgressColor(int color) {
        this.progressColor = color;
        this.progressPaint.setColor(color);
        invalidate();
    }

    public final void setProgressWithAnimation(float value, long duration, @NotNull Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.progress, RangesKt.coerceIn(value, 0.0f, this.maxProgress));
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.realsil.sdk.bbpro.z4.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircularProgressBar.setProgressWithAnimation$lambda$0(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void setRoundedCorners(boolean rounded) {
        this.roundedCorners = rounded;
        if (rounded) {
            Paint paint = this.backgroundPaint;
            Paint.Cap cap = Paint.Cap.ROUND;
            paint.setStrokeCap(cap);
            this.progressPaint.setStrokeCap(cap);
        } else {
            Paint paint2 = this.backgroundPaint;
            Paint.Cap cap2 = Paint.Cap.BUTT;
            paint2.setStrokeCap(cap2);
            this.progressPaint.setStrokeCap(cap2);
        }
        invalidate();
    }

    public final void setStrokeWidth(float width) {
        this.strokeWidth = width;
        this.backgroundPaint.setStrokeWidth(width);
        this.progressPaint.setStrokeWidth(width);
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircularProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CircularProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircularProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(1);
        this.progressPaint = paint2;
        this.rectF = new RectF();
        this.backgroundColor = -3355444;
        this.progressColor = -16776961;
        this.strokeWidth = 20.0f;
        this.roundedCorners = true;
        this.maxProgress = 100.0f;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircularProgressView_QC, i, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.progress = typedArrayObtainStyledAttributes.getFloat(R.styleable.CircularProgressView_QC_cp_progress, 0.0f);
                this.maxProgress = RangesKt.coerceAtLeast(typedArrayObtainStyledAttributes.getFloat(R.styleable.CircularProgressView_QC_cp_maxProgress, 100.0f), 1.0f);
                this.strokeWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.CircularProgressView_QC_cp_strokeWidth, 20.0f);
                this.backgroundColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CircularProgressView_QC_cp_backgroundColor, ContextCompat.getColor(context, R.color.sleep_item_progress_6));
                this.backgroundColorId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CircularProgressView_QC_cp_backgroundColor, 0);
                this.progressColorId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CircularProgressView_QC_cp_progressColor, 0);
                this.progressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CircularProgressView_QC_cp_progressColor, ContextCompat.getColor(context, R.color.sleep_item_progress_2));
                this.roundedCorners = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CircularProgressView_QC_cp_roundedCorners, true);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        paint.setStrokeWidth(this.strokeWidth);
        paint2.setStrokeWidth(this.strokeWidth);
        paint.setColor(ContextCompat.getColor(context, R.color.sleep_item_progress_6));
        if (isInEditMode()) {
            paint2.setColor(ContextCompat.getColor(context, R.color.sleep_item_progress_2));
        } else {
            paint2.setColor(SkinCompatResources.getColor(context, R.color.sleep_item_progress_2));
        }
        if (this.roundedCorners) {
            Paint.Cap cap = Paint.Cap.ROUND;
            paint.setStrokeCap(cap);
            paint2.setStrokeCap(cap);
        } else {
            Paint.Cap cap2 = Paint.Cap.BUTT;
            paint.setStrokeCap(cap2);
            paint2.setStrokeCap(cap2);
        }
        applyTextColor();
    }
}
