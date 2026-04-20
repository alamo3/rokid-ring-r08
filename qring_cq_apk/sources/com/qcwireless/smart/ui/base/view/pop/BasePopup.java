package com.qcwireless.smart.ui.base.view.pop;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.qcwireless.smart.ui.base.view.pop.BasePopup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u000fJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u001dJ\u0015\u0010'\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\nJ\u0015\u0010)\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010+\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010\u000fJ\u0017\u0010.\u001a\u00020\r2\u0006\u0010+\u001a\u00020(H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\r2\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b0\u0010/J\u0015\u00102\u001a\u00020\r2\u0006\u00101\u001a\u00020(¢\u0006\u0004\b2\u0010/J\u001f\u00105\u001a\u00028\u0000\"\b\b\u0000\u00103*\u00020\u00062\u0006\u00104\u001a\u00020(¢\u0006\u0004\b5\u00106J#\u0010:\u001a\u00020\u00172\b\u00107\u001a\u0004\u0018\u00010\u00062\b\u00109\u001a\u0004\u0018\u000108H\u0017¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010SR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010g\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010/¨\u0006h"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/BasePopup;", "Landroid/view/View$OnTouchListener;", "Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;", "popParams", "<init>", "(Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;)V", "Landroid/view/View;", "view", "", "getViewLocation", "(Landroid/view/View;)[I", "getPopupContentViewSize", "()[I", "", "setBgDim", "()V", "resetDim", "setContentView", "(Landroid/view/View;)Lcom/qcwireless/smart/ui/base/view/pop/BasePopup;", "", "dimValue", "setDimValue", "(F)Lcom/qcwireless/smart/ui/base/view/pop/BasePopup;", "", "boolean", "setIsBgDim", "(Z)Lcom/qcwireless/smart/ui/base/view/pop/BasePopup;", "dismiss", "showAsDropDown", "(Landroid/view/View;)V", "getContentView", "()Landroid/view/View;", "Landroid/view/Window;", "getWindow", "()Landroid/view/Window;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "showAtView", "getPopupShowLocation", "", "getShowDirection", "(Landroid/view/View;)I", "direction", "showAtDirectionByView", "(Landroid/view/View;I)V", "showAtFingerLocation", "(I)V", "showAtDirection", "anim", "setAnim", "T", "resId", "findViewById", "(I)Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "event", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "a", "Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;", "getPopParams", "()Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;", "Landroid/widget/PopupWindow;", "b", "Landroid/widget/PopupWindow;", "mPopup", "c", "F", "dim", "d", "Z", "isBgDim", "e", "Landroid/view/Window;", "window", "Landroid/view/WindowManager$LayoutParams;", "f", "Landroid/view/WindowManager$LayoutParams;", "windowAttr", "Landroid/animation/ValueAnimator;", "g", "Landroid/animation/ValueAnimator;", "bgDimAnimator", "h", "clearBgDimAnimator", "", "i", "J", "animDuration", "", "j", "[F", "clickLocation", "k", "[I", "popupContentViewSize", "l", "I", "getDefaultMargin", "()I", "setDefaultMargin", "defaultMargin", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SuppressLint({"ClickableViewAccessibility"})
public class BasePopup implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WPopParams popParams;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PopupWindow mPopup;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public float dim;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isBgDim;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Window window;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public WindowManager.LayoutParams windowAttr;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ValueAnimator bgDimAnimator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public ValueAnimator clearBgDimAnimator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long animDuration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final float[] clickLocation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int[] popupContentViewSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int defaultMargin;

    public BasePopup(@NotNull WPopParams popParams) {
        Intrinsics.checkNotNullParameter(popParams, "popParams");
        this.popParams = popParams;
        this.dim = 0.4f;
        Window window = popParams.getActivity().getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        this.window = window;
        WindowManager.LayoutParams attributes = window.getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
        this.windowAttr = attributes;
        this.animDuration = 200L;
        this.clickLocation = new float[2];
        PopupWindow popupWindow = new PopupWindow(popParams.getWidth(), popParams.getHeight());
        this.mPopup = popupWindow;
        popupWindow.setFocusable(true);
        popupWindow.setContentView(popParams.getActivity().getLayoutInflater().inflate(popParams.getLayoutRes(), (ViewGroup) null));
        this.dim = popParams.getDimValue();
        this.isBgDim = popParams.isDim();
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.realsil.sdk.bbpro.a5.a
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                BasePopup._init_$lambda$0(this.a);
            }
        });
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, this.dim);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
        this.bgDimAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.animDuration);
        this.bgDimAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.realsil.sdk.bbpro.a5.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BasePopup._init_$lambda$1(this.a, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.dim, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
        this.clearBgDimAnimator = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(this.animDuration);
        this.clearBgDimAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.realsil.sdk.bbpro.a5.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BasePopup._init_$lambda$2(this.a, valueAnimator);
            }
        });
        if (popParams.getLongClickView() != null) {
            View longClickView = popParams.getLongClickView();
            Intrinsics.checkNotNull(longClickView);
            if (longClickView instanceof AbsListView) {
                View longClickView2 = popParams.getLongClickView();
                Intrinsics.checkNotNull(longClickView2);
                ((AbsListView) longClickView2).setOnTouchListener(new View.OnTouchListener() { // from class: com.realsil.sdk.bbpro.a5.d
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return BasePopup._init_$lambda$3(this.a, view, motionEvent);
                    }
                });
            } else {
                View longClickView3 = popParams.getLongClickView();
                Intrinsics.checkNotNull(longClickView3);
                if (longClickView3 instanceof RecyclerView) {
                    View longClickView4 = popParams.getLongClickView();
                    Intrinsics.checkNotNull(longClickView4);
                    ((RecyclerView) longClickView4).addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: com.qcwireless.smart.ui.base.view.pop.BasePopup.5
                        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                        public boolean onInterceptTouchEvent(@NotNull RecyclerView p0, @NotNull MotionEvent event) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (event.getAction() == 0) {
                                BasePopup.this.clickLocation[0] = event.getRawX();
                                BasePopup.this.clickLocation[1] = event.getRawY();
                            }
                            return false;
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                        public void onRequestDisallowInterceptTouchEvent(boolean p0) {
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                        public void onTouchEvent(@NotNull RecyclerView p0, @NotNull MotionEvent p1) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            Intrinsics.checkNotNullParameter(p1, "p1");
                        }
                    });
                } else {
                    View longClickView5 = popParams.getLongClickView();
                    Intrinsics.checkNotNull(longClickView5);
                    longClickView5.setOnTouchListener(this);
                }
            }
        }
        popupWindow.setAnimationStyle(popParams.getAnimRes());
        if (popParams.getCancelable()) {
            popupWindow.setFocusable(true);
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            popupWindow.setFocusable(true);
            popupWindow.setOutsideTouchable(false);
            popupWindow.setBackgroundDrawable(null);
            getContentView().setFocusable(true);
            getContentView().setFocusableInTouchMode(true);
            getContentView().setOnKeyListener(new View.OnKeyListener() { // from class: com.realsil.sdk.bbpro.a5.e
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return BasePopup._init_$lambda$4(this.a, view, i, keyEvent);
                }
            });
            popupWindow.setTouchInterceptor(new View.OnTouchListener() { // from class: com.realsil.sdk.bbpro.a5.f
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return BasePopup._init_$lambda$5(this.a, view, motionEvent);
                }
            });
        }
        this.defaultMargin = Utils.a.dp2px(getContext(), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(BasePopup this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(BasePopup this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        WindowManager.LayoutParams layoutParams = this$0.windowAttr;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.alpha = ((Float) animatedValue).floatValue();
        this$0.window.setAttributes(this$0.windowAttr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(BasePopup this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        WindowManager.LayoutParams layoutParams = this$0.windowAttr;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.alpha = ((Float) animatedValue).floatValue();
        this$0.window.setAttributes(this$0.windowAttr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$3(BasePopup this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() == 0) {
            this$0.clickLocation[0] = motionEvent.getRawX();
            this$0.clickLocation[1] = motionEvent.getRawY();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$4(BasePopup this$0, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i != 4) {
            return false;
        }
        this$0.dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r0 >= r10[1]) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean _init_$lambda$5(com.qcwireless.smart.ui.base.view.pop.BasePopup r9, android.view.View r10, android.view.MotionEvent r11) {
        /*
            java.lang.String r10 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r10)
            float r10 = r11.getX()
            int r10 = (int) r10
            float r0 = r11.getY()
            int r0 = (int) r0
            int r1 = r11.getAction()
            java.lang.String r2 = ",mHeight="
            java.lang.String r3 = "onTouch outside:mWidth="
            java.lang.String r4 = "ContentValues"
            r5 = 0
            r6 = 1
            r7 = 0
            java.lang.String r8 = "popupContentViewSize"
            if (r1 != 0) goto L6a
            if (r10 < 0) goto L3c
            int[] r1 = r9.popupContentViewSize
            if (r1 != 0) goto L2a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r1 = r7
        L2a:
            r1 = r1[r5]
            if (r10 >= r1) goto L3c
            if (r0 < 0) goto L3c
            int[] r10 = r9.popupContentViewSize
            if (r10 != 0) goto L38
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r10 = r7
        L38:
            r10 = r10[r6]
            if (r0 < r10) goto L6a
        L3c:
            int[] r10 = r9.popupContentViewSize
            if (r10 != 0) goto L44
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r10 = r7
        L44:
            r10 = r10[r5]
            int[] r9 = r9.popupContentViewSize
            if (r9 != 0) goto L4e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L4f
        L4e:
            r7 = r9
        L4f:
            r9 = r7[r6]
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r3)
            r11.append(r10)
            r11.append(r2)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            android.util.Log.d(r4, r9)
            return r6
        L6a:
            int r10 = r11.getAction()
            r11 = 4
            if (r10 != r11) goto L9f
            int[] r10 = r9.popupContentViewSize
            if (r10 != 0) goto L79
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r10 = r7
        L79:
            r10 = r10[r5]
            int[] r9 = r9.popupContentViewSize
            if (r9 != 0) goto L83
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L84
        L83:
            r7 = r9
        L84:
            r9 = r7[r6]
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r3)
            r11.append(r10)
            r11.append(r2)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            android.util.Log.d(r4, r9)
            return r6
        L9f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.view.pop.BasePopup._init_$lambda$5(com.qcwireless.smart.ui.base.view.pop.BasePopup, android.view.View, android.view.MotionEvent):boolean");
    }

    private final int[] getPopupContentViewSize() {
        getContentView().measure(0, 0);
        int measuredHeight = getContentView().getMeasuredHeight();
        int measuredWidth = getContentView().getMeasuredWidth() + this.defaultMargin;
        if (this.popParams.getWidth() == -1) {
            measuredWidth = Utils.a.getWindowSize(this.popParams.getActivity())[0];
        }
        return new int[]{measuredWidth, measuredHeight};
    }

    private final int[] getViewLocation(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return iArr;
    }

    private final void resetDim() {
        if (this.isBgDim) {
            this.clearBgDimAnimator.start();
        }
    }

    private final void setBgDim() {
        if (this.isBgDim) {
            this.bgDimAnimator.start();
        }
    }

    public final void dismiss() {
        if (this.mPopup.isShowing()) {
            this.mPopup.dismiss();
        }
        resetDim();
    }

    @NotNull
    public final <T extends View> T findViewById(int resId) {
        T t = (T) getContentView().findViewById(resId);
        Intrinsics.checkNotNullExpressionValue(t, "findViewById(...)");
        return t;
    }

    @NotNull
    public final View getContentView() {
        View contentView = this.mPopup.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        return contentView;
    }

    @NotNull
    public final Context getContext() {
        Context context = this.window.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final int getDefaultMargin() {
        return this.defaultMargin;
    }

    @NotNull
    public final WPopParams getPopParams() {
        return this.popParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cf  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int[] getPopupShowLocation(@org.jetbrains.annotations.NotNull android.view.View r12) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.view.pop.BasePopup.getPopupShowLocation(android.view.View):int[]");
    }

    public final int getShowDirection(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int[] viewLocation = getViewLocation(view);
        int measuredHeight = view.getMeasuredHeight();
        int[] windowSize = Utils.a.getWindowSize(this.popParams.getActivity());
        int i = getPopupContentViewSize()[0];
        int i2 = windowSize[1];
        int i3 = viewLocation[1];
        int i4 = measuredHeight / 2;
        int i5 = i / 2;
        return (i2 - (i3 + i4) <= i5 && i3 + i4 > i5) ? -4 : -3;
    }

    @NotNull
    public final Window getWindow() {
        return this.window;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(@Nullable View v, @Nullable MotionEvent event) {
        Intrinsics.checkNotNull(event);
        if (event.getAction() == 0) {
            this.clickLocation[0] = event.getRawX();
            this.clickLocation[1] = event.getRawY();
            float[] fArr = this.clickLocation;
            Log.d("112233", fArr[0] + " --- " + fArr[1]);
        }
        return false;
    }

    public final void setAnim(int anim) {
        this.popParams.setAnimRes(anim);
        this.mPopup.setAnimationStyle(this.popParams.getAnimRes());
    }

    @NotNull
    public final BasePopup setContentView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mPopup.setContentView(view);
        return this;
    }

    public final void setDefaultMargin(int i) {
        this.defaultMargin = i;
    }

    @NotNull
    public final BasePopup setDimValue(float dimValue) {
        this.dim = dimValue;
        return this;
    }

    @NotNull
    public final BasePopup setIsBgDim(boolean z) {
        this.isBgDim = z;
        return this;
    }

    public final void showAsDropDown(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBgDim();
        this.mPopup.showAsDropDown(view);
    }

    public final void showAtDirection(int direction) {
        setBgDim();
        int[] iArr = new int[2];
        this.popupContentViewSize = getPopupContentViewSize();
        int[] windowSize = Utils.a.getWindowSize(this.popParams.getActivity());
        if (direction == -4) {
            iArr[0] = 0;
            iArr[1] = 0;
        } else if (direction == -3) {
            iArr[0] = 0;
            int i = windowSize[1];
            int[] iArr2 = this.popupContentViewSize;
            if (iArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                iArr2 = null;
            }
            iArr[1] = i - iArr2[1];
        }
        this.mPopup.setAnimationStyle(WPopupAnim.a.getANIM_SCALE_Y());
        this.mPopup.showAtLocation(getContentView().getRootView(), 0, iArr[0], iArr[1]);
    }

    public void showAtDirectionByView(@NotNull View view, int direction) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBgDim();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int[] popupContentViewSize = getPopupContentViewSize();
        this.popupContentViewSize = popupContentViewSize;
        int[] iArr3 = null;
        if (direction == -4) {
            int i = iArr2[0] + (measuredWidth / 2);
            if (popupContentViewSize == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                popupContentViewSize = null;
            }
            iArr[0] = i - (popupContentViewSize[0] / 2);
            int i2 = iArr2[1];
            int[] iArr4 = this.popupContentViewSize;
            if (iArr4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
            } else {
                iArr3 = iArr4;
            }
            iArr[1] = (i2 - iArr3[1]) - Utils.a.dp2px(getContext(), this.popParams.getCommonPopMargin());
        } else if (direction == -3) {
            int i3 = iArr2[0] + (measuredWidth / 2);
            if (popupContentViewSize == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                popupContentViewSize = null;
            }
            iArr[0] = i3 - (popupContentViewSize[0] / 2);
            iArr[1] = iArr2[1] + measuredHeight + Utils.a.dp2px(getContext(), this.popParams.getCommonPopMargin());
        } else if (direction == -2) {
            iArr[0] = iArr2[0] + measuredWidth + Utils.a.dp2px(getContext(), this.popParams.getCommonPopMargin());
            int i4 = iArr2[1] + (measuredHeight / 2);
            int[] iArr5 = this.popupContentViewSize;
            if (iArr5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
            } else {
                iArr3 = iArr5;
            }
            iArr[1] = i4 - (iArr3[1] / 2);
        } else if (direction == -1) {
            int i5 = iArr2[0];
            if (popupContentViewSize == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                popupContentViewSize = null;
            }
            iArr[0] = (i5 - popupContentViewSize[0]) - Utils.a.dp2px(getContext(), this.popParams.getCommonPopMargin());
            int i6 = iArr2[1] + (measuredHeight / 2);
            int[] iArr6 = this.popupContentViewSize;
            if (iArr6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
            } else {
                iArr3 = iArr6;
            }
            iArr[1] = i6 - (iArr3[1] / 2);
        }
        this.mPopup.showAtLocation(view, 0, iArr[0], iArr[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void showAtFingerLocation() {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.view.pop.BasePopup.showAtFingerLocation():void");
    }

    public void showAtView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBgDim();
        int[] popupShowLocation = getPopupShowLocation(view);
        this.mPopup.showAtLocation(view, 0, popupShowLocation[0], popupShowLocation[1]);
    }

    public void showAtFingerLocation(int direction) {
        int[] popupContentViewSize = getPopupContentViewSize();
        this.popupContentViewSize = popupContentViewSize;
        int[] iArr = new int[2];
        int[] iArr2 = null;
        switch (direction) {
            case LocationConst.TrafficStatus.TRAFFIC_ERROR_MODEL_LOAD_FAILED /* -8 */:
                float[] fArr = this.clickLocation;
                int i = (int) fArr[0];
                int i2 = this.defaultMargin;
                iArr[0] = i + i2;
                iArr[1] = ((int) fArr[1]) + i2;
                break;
            case LocationConst.TrafficStatus.TRAFFIC_ERROR_LOC_KNOWN /* -7 */:
                float[] fArr2 = this.clickLocation;
                iArr[0] = ((int) fArr2[0]) + this.defaultMargin;
                float f = fArr2[1];
                if (popupContentViewSize == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                    popupContentViewSize = null;
                }
                iArr[1] = ((int) (f - popupContentViewSize[1])) - this.defaultMargin;
                break;
            case -6:
                float f2 = this.clickLocation[0];
                if (popupContentViewSize == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                    popupContentViewSize = null;
                }
                int i3 = (int) (f2 - popupContentViewSize[0]);
                int i4 = this.defaultMargin;
                iArr[0] = i3 - i4;
                iArr[1] = ((int) this.clickLocation[1]) + i4;
                break;
            case -5:
                float f3 = this.clickLocation[0];
                if (popupContentViewSize == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                    popupContentViewSize = null;
                }
                iArr[0] = ((int) (f3 - popupContentViewSize[0])) - this.defaultMargin;
                float f4 = this.clickLocation[1];
                int[] iArr3 = this.popupContentViewSize;
                if (iArr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                } else {
                    iArr2 = iArr3;
                }
                iArr[1] = ((int) (f4 - iArr2[1])) - this.defaultMargin;
                break;
            case -4:
                float f5 = this.clickLocation[0];
                if (popupContentViewSize == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                    popupContentViewSize = null;
                }
                iArr[0] = (int) (f5 - (popupContentViewSize[0] / 2));
                float f6 = this.clickLocation[1];
                int[] iArr4 = this.popupContentViewSize;
                if (iArr4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                } else {
                    iArr2 = iArr4;
                }
                iArr[1] = ((int) (f6 - iArr2[1])) - this.defaultMargin;
                break;
            case -3:
                float f7 = this.clickLocation[0];
                if (popupContentViewSize == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                    popupContentViewSize = null;
                }
                iArr[0] = (int) (f7 - (popupContentViewSize[0] / 2));
                iArr[1] = ((int) this.clickLocation[1]) + this.defaultMargin;
                break;
            case -2:
                float[] fArr3 = this.clickLocation;
                iArr[0] = ((int) fArr3[0]) + this.defaultMargin;
                float f8 = fArr3[1];
                if (popupContentViewSize == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                    popupContentViewSize = null;
                }
                iArr[1] = (int) (f8 - (popupContentViewSize[1] / 2));
                break;
            case -1:
                float f9 = this.clickLocation[0];
                if (popupContentViewSize == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                    popupContentViewSize = null;
                }
                iArr[0] = ((int) (f9 - popupContentViewSize[0])) - this.defaultMargin;
                float f10 = this.clickLocation[1];
                int[] iArr5 = this.popupContentViewSize;
                if (iArr5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupContentViewSize");
                } else {
                    iArr2 = iArr5;
                }
                iArr[1] = (int) (f10 - (iArr2[1] / 2));
                break;
        }
        this.mPopup.showAtLocation(getContentView(), 0, iArr[0], iArr[1]);
    }
}
