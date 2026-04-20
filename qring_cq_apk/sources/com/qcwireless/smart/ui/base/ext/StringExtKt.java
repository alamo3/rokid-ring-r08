package com.qcwireless.smart.ui.base.ext;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¨\u0006\u0002"}, d2 = {"emailPreName", "", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class StringExtKt {
    @NotNull
    public static final String emailPreName(@Nullable String str) {
        return (str == null || str.length() == 0) ? "" : StringsKt.substringBefore$default(str, "@", (String) null, 2, (Object) null);
    }
}
