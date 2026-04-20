package com.qcwireless.smart.ui.base.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.QSwitchButtonView;
import com.qcwireless.smart.ui.mine.login.LoginActivity;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;
import skin.support.widget.SkinCompatHelper;
import skin.support.widget.SkinCompatSupportable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0087\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\u00020\r2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\u00020\r2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020#¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\rH\u0016¢\u0006\u0004\b3\u0010\u0011R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010BR\u0018\u0010I\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010BR\u0016\u0010K\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00105R\u0016\u0010N\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010Q\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010MR\u0016\u0010S\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u00105R\u0016\u0010U\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u00105R\u0016\u0010W\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u00105R\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00105R\u0016\u0010[\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010MR\u001e\u0010`\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u00105R\u0016\u0010d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u00105R\u0016\u0010f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u00105R\u0016\u0010h\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u00105R\u0016\u0010j\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u00105R\u0016\u0010l\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u00105R\u0016\u0010n\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010MR\u0016\u0010p\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010MR\u0016\u0010r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u00105R\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010x\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010MR\u0018\u0010{\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010|\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00105R\u0016\u0010~\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u00105R+\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSwitchButtonView;", "Landroid/view/View;", "Lskin/support/widget/SkinCompatSupportable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initTypedArray", "init", "applyTextColor", "()V", "Landroid/graphics/Paint;", "p", "", "getTextHeight", "(Landroid/graphics/Paint;)F", "startAnim", "stopAnim", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "", "title", "setTitle", "([Ljava/lang/String;)V", "index", "withAnim", "select", "(IZ)V", "Lcom/qcwireless/smart/ui/base/view/QSwitchButtonView$OnTabSelectedListener;", "l", "setOnTabSelectedListener", "(Lcom/qcwireless/smart/ui/base/view/QSwitchButtonView$OnTabSelectedListener;)V", "applySkin", "a", "I", "mWidth", "b", "mHeight", "Landroid/graphics/Rect;", "c", "Landroid/graphics/Rect;", "mRect", "Landroid/graphics/RectF;", "d", "Landroid/graphics/RectF;", "mRectF", "e", "Landroid/graphics/Paint;", "mPaintA", "f", "mPaintB", "g", "mPaintTitle", "h", "mPaintTitleCur", "i", "mCount", "j", "F", "mWidthB", "k", "mTouchX", "mTouchY", "m", "mLastIndex", "n", "mCurIndex", "o", "mDownIndex", "mTouchSlop", "q", "Z", "mIsDragging", "r", "mRectRadius", "s", "[Ljava/lang/String;", "mTitles", "t", "mTextSize", "u", "mColorStroke", "v", "mColorStrokeBlank", "w", "mColorText", "x", "mColorTextUnSelect", "y", "mColorTextCur", "z", "mPadding", "A", "mReservedPadding", "B", "mDuration", "Landroid/animation/ValueAnimator;", "C", "Landroid/animation/ValueAnimator;", "mAnimation", "D", "mFactor", "E", "Lcom/qcwireless/smart/ui/base/view/QSwitchButtonView$OnTabSelectedListener;", "mOnTabSelectedListener", "textColorId", "G", "textColorCurrId", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "H", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "getActivity", "()Lcom/qcwireless/smart/ui/base/BaseActivity;", "setActivity", "(Lcom/qcwireless/smart/ui/base/BaseActivity;)V", "activity", "OnTabSelectedListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQSwitchButtonView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QSwitchButtonView.kt\ncom/qcwireless/smart/ui/base/view/QSwitchButtonView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n*L\n1#1,328:1\n1#2:329\n1#2:339\n16#3,9:330\n25#3,2:340\n86#3,38:342\n27#3:380\n*S KotlinDebug\n*F\n+ 1 QSwitchButtonView.kt\ncom/qcwireless/smart/ui/base/view/QSwitchButtonView\n*L\n235#1:339\n235#1:330,9\n235#1:340,2\n235#1:342,38\n235#1:380\n*E\n"})
public final class QSwitchButtonView extends View implements SkinCompatSupportable {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public float mReservedPadding;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public int mDuration;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public ValueAnimator mAnimation;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public float mFactor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public OnTabSelectedListener mOnTabSelectedListener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public int textColorId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public int textColorCurrId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public BaseActivity activity;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int mWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int mHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Rect mRect;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public RectF mRectF;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Paint mPaintA;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Paint mPaintB;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Paint mPaintTitle;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Paint mPaintTitleCur;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int mCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float mWidthB;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float mTouchX;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float mTouchY;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int mLastIndex;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int mCurIndex;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int mDownIndex;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int mTouchSlop;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean mIsDragging;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public float mRectRadius;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public String[] mTitles;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int mTextSize;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int mColorStroke;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int mColorStrokeBlank;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public int mColorText;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int mColorTextUnSelect;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public int mColorTextCur;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public float mPadding;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/QSwitchButtonView$OnTabSelectedListener;", "", "onTabSelected", "", "index", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnTabSelectedListener {
        void onTabSelected(int index);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSwitchButtonView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initTypedArray(context, null);
        init(context);
    }

    private final void applyTextColor() {
        int iCheckResourceId = SkinCompatHelper.checkResourceId(this.textColorId);
        if (iCheckResourceId != 0) {
            int color = SkinCompatResources.getColor(getContext(), iCheckResourceId);
            Paint paint = this.mPaintTitle;
            Intrinsics.checkNotNull(paint);
            paint.setColor(color);
            Paint paint2 = this.mPaintA;
            Intrinsics.checkNotNull(paint2);
            paint2.setColor(color);
        }
        int iCheckResourceId2 = SkinCompatHelper.checkResourceId(this.textColorCurrId);
        if (iCheckResourceId2 != 0) {
            int color2 = SkinCompatResources.getColor(getContext(), iCheckResourceId2);
            Paint paint3 = this.mPaintTitleCur;
            Intrinsics.checkNotNull(paint3);
            paint3.setColor(SkinCompatResources.getColor(getContext(), R.color.ring_main));
            Paint paint4 = this.mPaintB;
            Intrinsics.checkNotNull(paint4);
            paint4.setColor(color2);
        }
        postInvalidate();
    }

    private final float getTextHeight(Paint p) {
        Intrinsics.checkNotNull(p);
        Paint.FontMetrics fontMetrics = p.getFontMetrics();
        double d = 2;
        return (float) ((Math.ceil(fontMetrics.descent - fontMetrics.top) + d) / d);
    }

    private final void init(Context context) {
        int length;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        String[] strArr = this.mTitles;
        if (strArr != null) {
            Intrinsics.checkNotNull(strArr);
            length = strArr.length;
        } else {
            length = 0;
        }
        this.mCount = length;
        this.mRect = new Rect();
        this.mRectF = new RectF();
        Paint paint = new Paint(1);
        this.mPaintA = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.mColorStroke);
        Paint paint2 = new Paint(1);
        this.mPaintB = paint2;
        Intrinsics.checkNotNull(paint2);
        paint2.setColor(this.mColorStrokeBlank);
        Paint paint3 = new Paint(1);
        this.mPaintTitle = paint3;
        Intrinsics.checkNotNull(paint3);
        paint3.setTextSize(this.mTextSize);
        Paint paint4 = this.mPaintTitle;
        Intrinsics.checkNotNull(paint4);
        Paint.Align align = Paint.Align.CENTER;
        paint4.setTextAlign(align);
        Paint paint5 = new Paint(1);
        this.mPaintTitleCur = paint5;
        Intrinsics.checkNotNull(paint5);
        paint5.setTextSize(this.mTextSize);
        Paint paint6 = this.mPaintTitleCur;
        Intrinsics.checkNotNull(paint6);
        paint6.setTextAlign(align);
        Paint paint7 = this.mPaintTitle;
        Intrinsics.checkNotNull(paint7);
        paint7.setColor(this.mColorText);
        Paint paint8 = this.mPaintTitleCur;
        Intrinsics.checkNotNull(paint8);
        paint8.setColor(this.mColorTextCur);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mAnimation = valueAnimatorOfFloat;
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        valueAnimatorOfFloat.setDuration(this.mDuration);
        ValueAnimator valueAnimator = this.mAnimation;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimator2 = this.mAnimation;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.realsil.sdk.bbpro.z4.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                QSwitchButtonView.init$lambda$0(this.a, valueAnimator3);
            }
        });
        ValueAnimator valueAnimator3 = this.mAnimation;
        Intrinsics.checkNotNull(valueAnimator3);
        valueAnimator3.addListener(new Animator.AnimatorListener() { // from class: com.qcwireless.smart.ui.base.view.QSwitchButtonView.init.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (QSwitchButtonView.this.mFactor != 1.0f || QSwitchButtonView.this.mOnTabSelectedListener == null) {
                    return;
                }
                OnTabSelectedListener onTabSelectedListener = QSwitchButtonView.this.mOnTabSelectedListener;
                Intrinsics.checkNotNull(onTabSelectedListener);
                onTabSelectedListener.onTabSelected(QSwitchButtonView.this.mCurIndex);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }
        });
        applyTextColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(QSwitchButtonView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.mFactor = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    private final void initTypedArray(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.QWitchButton);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mTextSize = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.QWitchButton_qwv_textSize, TypedValue.applyDimension(1, 14.0f, getResources().getDisplayMetrics()));
        this.mColorText = typedArrayObtainStyledAttributes.getColor(R.styleable.QWitchButton_qwv_colorMain, -16777216);
        this.textColorId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.QWitchButton_qwv_colorMain, 0);
        this.mColorTextUnSelect = typedArrayObtainStyledAttributes.getColor(R.styleable.QWitchButton_qwv_textColor, -16777216);
        this.mColorStroke = this.mColorText;
        this.mColorTextCur = typedArrayObtainStyledAttributes.getColor(R.styleable.QWitchButton_qwv_colorSub, -1);
        this.textColorCurrId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.QWitchButton_qwv_colorSub, 0);
        this.mColorStrokeBlank = this.mColorTextCur;
        this.mPadding = typedArrayObtainStyledAttributes.getDimension(R.styleable.QWitchButton_qwv_padding, 0.0f);
        this.mReservedPadding = typedArrayObtainStyledAttributes.getDimension(R.styleable.QWitchButton_qwv_paddingSide, -1.0f);
        this.mDuration = typedArrayObtainStyledAttributes.getInteger(R.styleable.QWitchButton_qwv_duration, 250);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void startAnim() {
        stopAnim();
        ValueAnimator valueAnimator = this.mAnimation;
        if (valueAnimator != null) {
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.start();
        }
    }

    private final void stopAnim() {
        ValueAnimator valueAnimator = this.mAnimation;
        if (valueAnimator != null) {
            Intrinsics.checkNotNull(valueAnimator);
            valueAnimator.cancel();
        }
    }

    @Override // skin.support.widget.SkinCompatSupportable
    public void applySkin() {
        applyTextColor();
    }

    @Nullable
    public final BaseActivity getActivity() {
        return this.activity;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.mCount <= 0) {
            return;
        }
        Rect rect = this.mRect;
        Intrinsics.checkNotNull(rect);
        rect.set(0, 0, this.mWidth, this.mHeight);
        RectF rectF = this.mRectF;
        Intrinsics.checkNotNull(rectF);
        Rect rect2 = this.mRect;
        Intrinsics.checkNotNull(rect2);
        rectF.set(rect2);
        Rect rect3 = this.mRect;
        Intrinsics.checkNotNull(rect3);
        float f = this.mPadding;
        rect3.set((int) f, (int) f, (int) (this.mWidth - f), (int) (this.mHeight - f));
        RectF rectF2 = this.mRectF;
        Intrinsics.checkNotNull(rectF2);
        Rect rect4 = this.mRect;
        Intrinsics.checkNotNull(rect4);
        rectF2.set(rect4);
        RectF rectF3 = this.mRectF;
        Intrinsics.checkNotNull(rectF3);
        float f2 = this.mRectRadius;
        Paint paint = this.mPaintB;
        Intrinsics.checkNotNull(paint);
        canvas.drawRoundRect(rectF3, f2, f2, paint);
        float f3 = this.mReservedPadding;
        float f4 = this.mWidthB;
        float f5 = (this.mLastIndex * f4) + f3;
        float f6 = f5 + (((f3 + (f4 * this.mCurIndex)) - f5) * this.mFactor);
        Rect rect5 = this.mRect;
        Intrinsics.checkNotNull(rect5);
        float f7 = this.mReservedPadding;
        rect5.set((int) (f6 - f7), 0, (int) (this.mWidthB + f6 + f7), this.mHeight);
        RectF rectF4 = this.mRectF;
        Intrinsics.checkNotNull(rectF4);
        Rect rect6 = this.mRect;
        Intrinsics.checkNotNull(rect6);
        rectF4.set(rect6);
        RectF rectF5 = this.mRectF;
        Intrinsics.checkNotNull(rectF5);
        float f8 = this.mRectRadius;
        Paint paint2 = this.mPaintA;
        Intrinsics.checkNotNull(paint2);
        canvas.drawRoundRect(rectF5, f8, f8, paint2);
        int textHeight = (this.mHeight + ((int) getTextHeight(this.mPaintTitle))) / 2;
        int i = this.mCount;
        for (int i2 = 0; i2 < i; i2++) {
            float f9 = this.mReservedPadding;
            float f10 = this.mWidthB;
            float f11 = 2;
            float f12 = (i2 * f10) + f9 + (f10 / f11);
            float f13 = ((f10 / f11) + f6) - f9;
            if (f13 < 0.0f) {
                f13 = 0.0f;
            }
            int i3 = (int) (f13 / f10);
            if (i3 == i2 && (i3 == this.mCurIndex || i3 == this.mLastIndex)) {
                String[] strArr = this.mTitles;
                Intrinsics.checkNotNull(strArr);
                Paint paint3 = this.mPaintTitleCur;
                Intrinsics.checkNotNull(paint3);
                canvas.drawText(strArr[i2], f12, textHeight, paint3);
            } else {
                Paint paint4 = this.mPaintTitle;
                if (paint4 != null) {
                    paint4.setColor(this.mColorTextUnSelect);
                }
                String[] strArr2 = this.mTitles;
                Intrinsics.checkNotNull(strArr2);
                Paint paint5 = this.mPaintTitle;
                Intrinsics.checkNotNull(paint5);
                canvas.drawText(strArr2[i2], f12, textHeight, paint5);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.mWidth = View.MeasureSpec.getSize(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        this.mHeight = size;
        float f = 2;
        float f2 = (size + 0.5f) / f;
        this.mRectRadius = f2;
        float f3 = this.mReservedPadding;
        if (f3 == -1.0f) {
            f3 = 0.85f * f2;
        }
        this.mReservedPadding = f3;
        int i = this.mWidth;
        float f4 = i - (f3 * f);
        int i2 = this.mCount;
        if (i2 <= 0) {
            i2 = 1;
        }
        this.mWidthB = f4 / i2;
        setMeasuredDimension(i, size);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent ev) {
        String string;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.mCount <= 0) {
            return false;
        }
        float f = this.mFactor;
        if (f != 0.0f && f != 1.0f) {
            return false;
        }
        float x = ev.getX();
        float y = ev.getY();
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!this.mIsDragging && (Math.abs(x - this.mTouchX) > this.mTouchSlop || Math.abs(y - this.mTouchY) > this.mTouchSlop)) {
                        this.mIsDragging = true;
                    }
                    return !this.mIsDragging;
                }
                if (action != 3) {
                    return super.onTouchEvent(ev);
                }
            }
            if (!this.mIsDragging && x >= 0.0f && x <= this.mWidth && y >= 0.0f && y <= this.mHeight) {
                int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((int) ((x - this.mReservedPadding) / this.mWidthB), 0), this.mCount - 1);
                int i = this.mDownIndex;
                if (iCoerceAtMost == i) {
                    this.mLastIndex = this.mCurIndex;
                    this.mCurIndex = i;
                    startAnim();
                    return true;
                }
            }
            return false;
        }
        this.mTouchX = x;
        this.mTouchY = y;
        int i2 = (int) ((x - this.mReservedPadding) / this.mWidthB);
        this.mDownIndex = i2;
        if (i2 > 0) {
            try {
                if (!UserConfig.INSTANCE.getInstance().getLoginStatus()) {
                    this.mDownIndex = 0;
                    BaseActivity baseActivity = this.activity;
                    if (baseActivity != null && (string = baseActivity.getString(R.string.qc_text_245)) != null) {
                        GlobalKt.showToast$default(string, 0, 1, null);
                    }
                    BaseActivity baseActivity2 = this.activity;
                    if (baseActivity2 != null) {
                        ArrayList<Pair> arrayList = new ArrayList();
                        Intent intent = new Intent(baseActivity2, (Class<?>) LoginActivity.class);
                        for (Pair pair : arrayList) {
                            if (pair != null) {
                                String str = (String) pair.getFirst();
                                Object second = pair.getSecond();
                                if (second instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                                } else if (second instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                                } else if (second instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                                } else if (second instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                                } else if (second instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                                } else if (second instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                                } else if (second instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                                } else if (second instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                                } else if (second instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                                } else if (second instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                                } else if (second instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                                } else if (second instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                                } else if (second instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                                } else if (second instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                                } else if (second instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                                } else if (second instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                                } else if (second instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                                } else if (second instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                                } else if (second instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                                } else if (second instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                                } else if (second instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                                } else {
                                    Unit unit = Unit.a;
                                }
                            }
                        }
                        baseActivity2.startActivity(intent);
                    }
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.mDownIndex, 0);
        this.mDownIndex = iCoerceAtLeast;
        int iCoerceAtMost2 = RangesKt.coerceAtMost(iCoerceAtLeast, this.mCount - 1);
        this.mDownIndex = iCoerceAtMost2;
        this.mIsDragging = false;
        return iCoerceAtMost2 != this.mCurIndex;
    }

    public final void select(int index, boolean withAnim) {
        this.mLastIndex = this.mCurIndex;
        this.mCurIndex = index;
        if (withAnim) {
            startAnim();
        } else {
            this.mFactor = 1.0f;
            invalidate();
        }
    }

    public final void setActivity(@Nullable BaseActivity baseActivity) {
        this.activity = baseActivity;
    }

    public final void setOnTabSelectedListener(@Nullable OnTabSelectedListener l) {
        this.mOnTabSelectedListener = l;
    }

    public final void setTitle(@Nullable String[] title) {
        if (title == null || title.length == 0) {
            return;
        }
        this.mTitles = title;
        Intrinsics.checkNotNull(title);
        int length = title.length;
        this.mCount = length;
        float f = this.mWidth - (this.mReservedPadding * 2);
        if (length <= 0) {
            length = 1;
        }
        this.mWidthB = f / length;
        postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSwitchButtonView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        initTypedArray(context, attrs);
        init(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSwitchButtonView(@NotNull Context context, @NotNull AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        initTypedArray(context, attrs);
        init(context);
    }
}
