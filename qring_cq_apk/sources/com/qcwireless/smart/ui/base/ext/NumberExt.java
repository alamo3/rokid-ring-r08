package com.qcwireless.smart.ui.base.ext;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0007\u001a\u00020\b*\u00020\u0004R\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/ext/NumberExt;", "", "()V", "dp", "", "getDp", "(I)I", "toTwoDigits", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NumberExt {
    public static final NumberExt a = new NumberExt();

    private NumberExt() {
    }

    public final int getDp(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    @NotNull
    public final String toTwoDigits(int i) {
        return StringsKt.padStart(String.valueOf(i), 2, '0');
    }
}
