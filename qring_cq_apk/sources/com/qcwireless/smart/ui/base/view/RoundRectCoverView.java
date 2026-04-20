package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ/\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\"\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/RoundRectCoverView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "", "fun1", "(Landroid/graphics/Canvas;)V", "fun2", "", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "onDraw", "Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "paint", "", "b", "F", "mPadding", "c", "mRoundCorner", "d", "I", "mCoverColor", "Landroid/graphics/RectF;", "e", "Landroid/graphics/RectF;", "bounds", "Landroid/graphics/PorterDuffXfermode;", "f", "Landroid/graphics/PorterDuffXfermode;", "porterDuffXfermode", "Landroid/graphics/Path;", "g", "Landroid/graphics/Path;", "clipPath", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundRectCoverView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundRectCoverView.kt\ncom/qcwireless/smart/ui/base/view/RoundRectCoverView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,81:1\n470#2:82\n30#3,7:83\n*S KotlinDebug\n*F\n+ 1 RoundRectCoverView.kt\ncom/qcwireless/smart/ui/base/view/RoundRectCoverView\n*L\n22#1:82\n70#1:83,7\n*E\n"})
public final class RoundRectCoverView extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Paint paint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public float mPadding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float mRoundCorner;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mCoverColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RectF bounds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PorterDuffXfermode porterDuffXfermode;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Path clipPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundRectCoverView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.paint = new Paint(1);
        this.mRoundCorner = 320.0f;
        this.mCoverColor = Color.parseColor("#aaff0000");
        this.bounds = new RectF();
        this.porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);
        this.clipPath = new Path();
        setLayerType(1, null);
    }

    private final void fun1(Canvas canvas) {
        float f = this.mPadding;
        float width = getWidth() - this.mPadding;
        float height = getHeight() - this.mPadding;
        float f2 = this.mRoundCorner;
        canvas.drawRoundRect(f, f, width, height, f2, f2, this.paint);
        this.paint.setColor(this.mCoverColor);
        this.paint.setXfermode(this.porterDuffXfermode);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.paint);
        this.paint.setXfermode(null);
    }

    private final void fun2(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(this.bounds, this.paint);
        int iSave = canvas.save();
        try {
            canvas.drawColor(this.mCoverColor);
            canvas.clipPath(this.clipPath);
            canvas.drawColor(0, PorterDuff.Mode.SRC);
            canvas.restoreToCount(iSave);
            canvas.restoreToCount(iSaveLayer);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        fun2(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        this.bounds.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.clipPath;
        float f = this.mPadding;
        float width = getWidth() - this.mPadding;
        float height = getHeight() - this.mPadding;
        float f2 = this.mRoundCorner;
        path.addRoundRect(f, f, width, height, f2, f2, Path.Direction.CW);
    }
}
