package com.qcwireless.smart.ui.newy.link_builder;

import android.os.Handler;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import com.qcwireless.smart.ui.newy.link_builder.TouchableMovementMethod;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/TouchableMovementMethod;", "Landroid/text/method/LinkMovementMethod;", "<init>", "()V", "Landroid/widget/TextView;", "widget", "Landroid/text/Spannable;", "spannable", "Landroid/view/MotionEvent;", "event", "Lcom/qcwireless/smart/ui/newy/link_builder/TouchableBaseSpan;", "getPressedSpan", "(Landroid/widget/TextView;Landroid/text/Spannable;Landroid/view/MotionEvent;)Lcom/qcwireless/smart/ui/newy/link_builder/TouchableBaseSpan;", "textView", "", "onTouchEvent", "(Landroid/widget/TextView;Landroid/text/Spannable;Landroid/view/MotionEvent;)Z", "<set-?>", "a", "Lcom/qcwireless/smart/ui/newy/link_builder/TouchableBaseSpan;", "()Lcom/qcwireless/smart/ui/newy/link_builder/TouchableBaseSpan;", "pressedSpan", "b", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TouchableMovementMethod extends LinkMovementMethod {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static TouchableMovementMethod c;
    public static boolean d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public TouchableBaseSpan pressedSpan;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/TouchableMovementMethod$Companion;", "", "()V", "instance", "Landroid/text/method/MovementMethod;", "getInstance", "()Landroid/text/method/MovementMethod;", "sInstance", "Lcom/qcwireless/smart/ui/newy/link_builder/TouchableMovementMethod;", "touched", "", "getTouched", "()Z", "setTouched", "(Z)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MovementMethod getInstance() {
            if (TouchableMovementMethod.c == null) {
                TouchableMovementMethod.c = new TouchableMovementMethod();
            }
            TouchableMovementMethod touchableMovementMethod = TouchableMovementMethod.c;
            Intrinsics.checkNotNull(touchableMovementMethod);
            return touchableMovementMethod;
        }

        public final boolean getTouched() {
            return TouchableMovementMethod.d;
        }

        public final void setTouched(boolean z) {
            TouchableMovementMethod.d = z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTouchEvent$lambda$0(TouchableMovementMethod this$0, TextView textView, Spannable spannable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(textView, "$textView");
        Intrinsics.checkNotNullParameter(spannable, "$spannable");
        if (!d || this$0.pressedSpan == null) {
            return;
        }
        if (textView.isHapticFeedbackEnabled()) {
            textView.setHapticFeedbackEnabled(true);
        }
        textView.performHapticFeedback(0);
        TouchableBaseSpan touchableBaseSpan = this$0.pressedSpan;
        Intrinsics.checkNotNull(touchableBaseSpan);
        touchableBaseSpan.onLongClick(textView);
        TouchableBaseSpan touchableBaseSpan2 = this$0.pressedSpan;
        Intrinsics.checkNotNull(touchableBaseSpan2);
        touchableBaseSpan2.setTouched(false);
        this$0.pressedSpan = null;
        Selection.removeSelection(spannable);
    }

    @Nullable
    public final TouchableBaseSpan getPressedSpan() {
        return this.pressedSpan;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(@NotNull final TextView textView, @NotNull final Spannable spannable, @NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            TouchableBaseSpan pressedSpan = getPressedSpan(textView, spannable, event);
            this.pressedSpan = pressedSpan;
            if (pressedSpan != null) {
                Intrinsics.checkNotNull(pressedSpan);
                pressedSpan.setTouched(true);
                d = true;
                new Handler().postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.g8.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        TouchableMovementMethod.onTouchEvent$lambda$0(this.a, textView, spannable);
                    }
                }, 500L);
                Selection.setSelection(spannable, spannable.getSpanStart(this.pressedSpan), spannable.getSpanEnd(this.pressedSpan));
            }
        } else if (event.getAction() == 2) {
            TouchableBaseSpan pressedSpan2 = getPressedSpan(textView, spannable, event);
            TouchableBaseSpan touchableBaseSpan = this.pressedSpan;
            if (touchableBaseSpan != null && !Intrinsics.areEqual(touchableBaseSpan, pressedSpan2)) {
                TouchableBaseSpan touchableBaseSpan2 = this.pressedSpan;
                Intrinsics.checkNotNull(touchableBaseSpan2);
                touchableBaseSpan2.setTouched(false);
                this.pressedSpan = null;
                d = false;
                Selection.removeSelection(spannable);
            }
        } else if (event.getAction() == 1) {
            TouchableBaseSpan touchableBaseSpan3 = this.pressedSpan;
            if (touchableBaseSpan3 != null) {
                Intrinsics.checkNotNull(touchableBaseSpan3);
                touchableBaseSpan3.onClick(textView);
                TouchableBaseSpan touchableBaseSpan4 = this.pressedSpan;
                Intrinsics.checkNotNull(touchableBaseSpan4);
                touchableBaseSpan4.setTouched(false);
                this.pressedSpan = null;
                Selection.removeSelection(spannable);
            }
        } else {
            TouchableBaseSpan touchableBaseSpan5 = this.pressedSpan;
            if (touchableBaseSpan5 != null) {
                Intrinsics.checkNotNull(touchableBaseSpan5);
                touchableBaseSpan5.setTouched(false);
                d = false;
                super.onTouchEvent(textView, spannable, event);
            }
            this.pressedSpan = null;
            Selection.removeSelection(spannable);
        }
        return true;
    }

    private final TouchableBaseSpan getPressedSpan(TextView widget, Spannable spannable, MotionEvent event) {
        int x = (int) event.getX();
        int y = (int) event.getY();
        int totalPaddingLeft = x - widget.getTotalPaddingLeft();
        int totalPaddingTop = y - widget.getTotalPaddingTop();
        int scrollX = totalPaddingLeft + widget.getScrollX();
        int scrollY = totalPaddingTop + widget.getScrollY();
        Layout layout = widget.getLayout();
        int lineForVertical = layout.getLineForVertical(scrollY);
        try {
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
            int lineEnd = layout.getLineEnd(lineForVertical);
            if (offsetForHorizontal != lineEnd) {
                if (offsetForHorizontal != lineEnd - 1) {
                    TouchableBaseSpan[] touchableBaseSpanArr = (TouchableBaseSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, TouchableBaseSpan.class);
                    Intrinsics.checkNotNull(touchableBaseSpanArr);
                    if (!(touchableBaseSpanArr.length == 0)) {
                        return touchableBaseSpanArr[0];
                    }
                }
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        return null;
    }
}
