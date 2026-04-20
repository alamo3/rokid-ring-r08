package io.fotoapparat.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.fotoapparat.hardware.metering.FocalRequest;
import io.fotoapparat.hardware.metering.PointF;
import io.fotoapparat.parameter.Resolution;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001d\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lio/fotoapparat/view/FocusView;", "Landroid/widget/FrameLayout;", "Lio/fotoapparat/view/FocalPointSelector;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function1;", "Lio/fotoapparat/hardware/metering/FocalRequest;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setFocalPointListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lio/fotoapparat/view/FeedbackCircleView;", "a", "Lio/fotoapparat/view/FeedbackCircleView;", "visualFeedbackCircle", "b", "Lkotlin/jvm/functions/Function1;", "focusMeteringListener", "io/fotoapparat/view/FocusView$gestureDetectorListener$1", "c", "Lio/fotoapparat/view/FocusView$gestureDetectorListener$1;", "gestureDetectorListener", "Landroid/view/GestureDetector;", "d", "Landroid/view/GestureDetector;", "tapDetector", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class FocusView extends FrameLayout implements FocalPointSelector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FeedbackCircleView visualFeedbackCircle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function1 focusMeteringListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FocusView$gestureDetectorListener$1 gestureDetectorListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final GestureDetector tapDetector;

    @JvmOverloads
    public FocusView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        this.tapDetector.onTouchEvent(event);
        return true;
    }

    @Override // io.fotoapparat.view.FocalPointSelector
    public void setFocalPointListener(@NotNull Function1<? super FocalRequest, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.focusMeteringListener = listener;
    }

    @JvmOverloads
    public FocusView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @JvmOverloads
    public /* synthetic */ FocusView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.GestureDetector$OnGestureListener, io.fotoapparat.view.FocusView$gestureDetectorListener$1] */
    @JvmOverloads
    public FocusView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        FeedbackCircleView feedbackCircleView = new FeedbackCircleView(context, attributeSet, i);
        this.visualFeedbackCircle = feedbackCircleView;
        setClipToPadding(false);
        setClipChildren(false);
        addView(feedbackCircleView);
        ?? r3 = new GestureDetector.SimpleOnGestureListener() { // from class: io.fotoapparat.view.FocusView$gestureDetectorListener$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(@NotNull MotionEvent e) {
                Intrinsics.checkParameterIsNotNull(e, "e");
                Function1 function1 = this.a.focusMeteringListener;
                if (function1 == null) {
                    return super.onSingleTapUp(e);
                }
                function1.invoke(new FocalRequest(new PointF(e.getX(), e.getY()), new Resolution(this.a.getWidth(), this.a.getHeight())));
                this.a.visualFeedbackCircle.showAt$fotoapparat_release(e.getX() - (this.a.visualFeedbackCircle.getWidth() / 2), e.getY() - (this.a.visualFeedbackCircle.getHeight() / 2));
                this.a.performClick();
                return true;
            }
        };
        this.gestureDetectorListener = r3;
        this.tapDetector = new GestureDetector(context, (GestureDetector.OnGestureListener) r3);
    }
}
