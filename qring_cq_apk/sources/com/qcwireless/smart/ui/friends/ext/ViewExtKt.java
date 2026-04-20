package com.qcwireless.smart.ui.friends.ext;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0006¨\u0006\n"}, d2 = {"setSingleClickListener", "", "Landroid/view/View;", "interval", "", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "view", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ViewExtKt {
    public static final void setSingleClickListener(@NotNull View view, final long j, @NotNull final Function1<? super View, Unit> action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        view.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.friends.ext.ViewExtKt.setSingleClickListener.1
            private long lastClickTime;

            @Override // android.view.View.OnClickListener
            public void onClick(@NotNull View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastClickTime >= j) {
                    this.lastClickTime = jCurrentTimeMillis;
                    action.invoke(v);
                }
            }
        });
    }

    public static /* synthetic */ void setSingleClickListener$default(View view, long j, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 500;
        }
        setSingleClickListener(view, j, function1);
    }
}
