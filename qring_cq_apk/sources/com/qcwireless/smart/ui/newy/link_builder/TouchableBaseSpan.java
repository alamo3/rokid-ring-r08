package com.qcwireless.smart.ui.newy.link_builder;

import android.os.Handler;
import android.text.style.ClickableSpan;
import android.view.View;
import com.qcwireless.smart.ui.newy.link_builder.TouchableBaseSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bR\"\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/qcwireless/smart/ui/newy/link_builder/TouchableBaseSpan;", "Landroid/text/style/ClickableSpan;", "<init>", "()V", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "onLongClick", "", "a", "Z", "isTouched", "()Z", "setTouched", "(Z)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class TouchableBaseSpan extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isTouched;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClick$lambda$0() {
        TouchableMovementMethod.INSTANCE.setTouched(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLongClick$lambda$1() {
        TouchableMovementMethod.INSTANCE.setTouched(false);
    }

    /* JADX INFO: renamed from: isTouched, reason: from getter */
    public final boolean getIsTouched() {
        return this.isTouched;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        new Handler().postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.g8.b
            @Override // java.lang.Runnable
            public final void run() {
                TouchableBaseSpan.onClick$lambda$0();
            }
        }, 500L);
    }

    public void onLongClick(@NotNull View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        new Handler().postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.g8.a
            @Override // java.lang.Runnable
            public final void run() {
                TouchableBaseSpan.onLongClick$lambda$1();
            }
        }, 500L);
    }

    public final void setTouched(boolean z) {
        this.isTouched = z;
    }
}
