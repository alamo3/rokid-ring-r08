package com.qcwireless.smart.ui.base.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.view.ConcentricSemiCircleProgressView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010'\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010)\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0014\u0010+\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010-\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\"R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00100R\u0014\u00104\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u0016\u00107\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106¨\u0006<"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/ConcentricSemiCircleProgressView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "start", "end", "Lkotlin/Function1;", "", "updateListener", "startProgressAnimator", "(FFLkotlin/jvm/functions/Function1;)V", "", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "newProgress1", "newProgress2", "newProgress3", "setProgress", "(FFF)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "calorieBackgroundPaint", "b", "distanceBackgroundPaint", "c", "stepBackgroundPaint", "d", "paint1", "e", "paint2", "f", "paint3", "Landroid/graphics/RectF;", "g", "Landroid/graphics/RectF;", "rectF1", "rectF2", "i", "rectF3", "j", "F", "progress1", "k", "progress2", "l", "progress3", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ConcentricSemiCircleProgressView extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Paint calorieBackgroundPaint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Paint distanceBackgroundPaint;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Paint stepBackgroundPaint;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Paint paint1;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Paint paint2;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Paint paint3;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RectF rectF1;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RectF rectF2;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RectF rectF3;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float progress1;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float progress2;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float progress3;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConcentricSemiCircleProgressView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void startProgressAnimator(float start, float end, final Function1<? super Float, Unit> updateListener) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(start, end);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.realsil.sdk.bbpro.z4.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ConcentricSemiCircleProgressView.startProgressAnimator$lambda$7$lambda$6(updateListener, this, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.qcwireless.smart.ui.base.view.ConcentricSemiCircleProgressView$startProgressAnimator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startProgressAnimator$lambda$7$lambda$6(Function1 updateListener, ConcentricSemiCircleProgressView this$0, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(updateListener, "$updateListener");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        updateListener.invoke((Float) animatedValue);
        this$0.invalidate();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = (this.progress1 / 100.0f) * 180.0f;
        float f2 = (this.progress2 / 100.0f) * 180.0f;
        float f3 = (this.progress3 / 100.0f) * 180.0f;
        if (f > 180.0f) {
            f = 180.0f;
        }
        float f4 = f2 > 180.0f ? 180.0f : f2;
        float f5 = f3 > 180.0f ? 180.0f : f3;
        canvas.drawArc(this.rectF1, 180.0f, 180.0f, false, this.calorieBackgroundPaint);
        canvas.drawArc(this.rectF2, 180.0f, 180.0f, false, this.distanceBackgroundPaint);
        canvas.drawArc(this.rectF3, 180.0f, 180.0f, false, this.stepBackgroundPaint);
        canvas.drawArc(this.rectF1, 180.0f, f, false, this.paint1);
        canvas.drawArc(this.rectF2, 180.0f, f4, false, this.paint2);
        canvas.drawArc(this.rectF3, 180.0f, f5, false, this.paint3);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fDp2px = GlobalKt.dp2px(context, 50.0f);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        float fDp2px2 = GlobalKt.dp2px(context2, 20.0f);
        float f = w / 2.0f;
        float f2 = f - fDp2px;
        float f3 = f - f2;
        float f4 = f + f2;
        float f5 = 2;
        float f6 = (f2 * f5) + 50.0f;
        this.rectF1.set(f3, 50.0f, f4, f6);
        this.rectF2.set(f3 + fDp2px2, fDp2px2 + 50.0f, f4 - fDp2px2, f6 - fDp2px2);
        float f7 = fDp2px2 * f5;
        this.rectF3.set(f3 + f7, 50.0f + f7, f4 - f7, f6 - f7);
    }

    public final void setProgress(float newProgress1, float newProgress2, float newProgress3) {
        startProgressAnimator(this.progress1, newProgress1, new Function1<Float, Unit>() { // from class: com.qcwireless.smart.ui.base.view.ConcentricSemiCircleProgressView.setProgress.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.a;
            }

            public final void invoke(float f) {
                ConcentricSemiCircleProgressView.this.progress1 = f;
            }
        });
        startProgressAnimator(this.progress2, newProgress2, new Function1<Float, Unit>() { // from class: com.qcwireless.smart.ui.base.view.ConcentricSemiCircleProgressView.setProgress.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.a;
            }

            public final void invoke(float f) {
                ConcentricSemiCircleProgressView.this.progress2 = f;
            }
        });
        startProgressAnimator(this.progress3, newProgress3, new Function1<Float, Unit>() { // from class: com.qcwireless.smart.ui.base.view.ConcentricSemiCircleProgressView.setProgress.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.a;
            }

            public final void invoke(float f) {
                ConcentricSemiCircleProgressView.this.progress3 = f;
            }
        });
    }

    public /* synthetic */ ConcentricSemiCircleProgressView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConcentricSemiCircleProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        int color;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        if (isInEditMode()) {
            color = ContextCompat.getColor(context, R.color.ring_calorie_1_bg);
        } else {
            color = SkinCompatResources.getColor(context, R.color.ring_calorie_1_bg);
        }
        paint.setColor(color);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(GlobalKt.dp2px(context, 16.0f));
        paint.setAntiAlias(true);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.calorieBackgroundPaint = paint;
        Paint paint2 = new Paint();
        if (isInEditMode()) {
            paint2.setColor(ContextCompat.getColor(context, R.color.ring_distance_1_bg));
        } else {
            paint2.setColor(SkinCompatResources.getColor(context, R.color.ring_distance_1_bg));
        }
        paint2.setStyle(style);
        paint2.setStrokeWidth(GlobalKt.dp2px(context, 16.0f));
        paint2.setAntiAlias(true);
        paint2.setStrokeCap(cap);
        this.distanceBackgroundPaint = paint2;
        Paint paint3 = new Paint();
        if (isInEditMode()) {
            paint3.setColor(ContextCompat.getColor(context, R.color.ring_step_1_bg));
        } else {
            paint3.setColor(SkinCompatResources.getColor(context, R.color.ring_step_1_bg));
        }
        paint3.setStyle(style);
        paint3.setStrokeWidth(GlobalKt.dp2px(context, 16.0f));
        paint3.setAntiAlias(true);
        paint3.setStrokeCap(cap);
        this.stepBackgroundPaint = paint3;
        Paint paint4 = new Paint();
        if (isInEditMode()) {
            paint4.setColor(ContextCompat.getColor(context, R.color.ring_calorie_1));
        } else {
            paint4.setColor(SkinCompatResources.getColor(context, R.color.ring_calorie_1));
        }
        paint4.setStyle(style);
        paint4.setStrokeWidth(GlobalKt.dp2px(context, 16.0f));
        paint4.setAntiAlias(true);
        paint4.setStrokeCap(cap);
        this.paint1 = paint4;
        Paint paint5 = new Paint();
        if (isInEditMode()) {
            paint5.setColor(ContextCompat.getColor(context, R.color.ring_distance_1));
        } else {
            paint5.setColor(SkinCompatResources.getColor(context, R.color.ring_distance_1));
        }
        paint5.setStyle(style);
        paint5.setStrokeWidth(GlobalKt.dp2px(context, 16.0f));
        paint5.setAntiAlias(true);
        paint5.setStrokeCap(cap);
        this.paint2 = paint5;
        Paint paint6 = new Paint();
        if (isInEditMode()) {
            paint6.setColor(ContextCompat.getColor(context, R.color.ring_step_1));
        } else {
            paint6.setColor(SkinCompatResources.getColor(context, R.color.ring_step_1));
        }
        paint6.setStyle(style);
        paint6.setStrokeWidth(GlobalKt.dp2px(context, 16.0f));
        paint6.setAntiAlias(true);
        paint6.setStrokeCap(cap);
        this.paint3 = paint6;
        this.rectF1 = new RectF();
        this.rectF2 = new RectF();
        this.rectF3 = new RectF();
    }
}
