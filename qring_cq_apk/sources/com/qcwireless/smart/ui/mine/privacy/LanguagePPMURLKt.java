package com.qcwireless.smart.ui.mine.privacy;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"getLanguagePPMUrl", "", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class LanguagePPMURLKt {
    @NotNull
    public static final String getLanguagePPMUrl() {
        try {
            return StringsKt.equals(Locale.getDefault().getLanguage(), "zh", true) ? "https://api2.qcwxkjvip.com/download/static/ppm/qring_cn.html" : "https://api2.qcwxkjvip.com/download/static/ppm/qc_ring.html";
        } catch (Exception unused) {
            return "https://api2.qcwxkjvip.com/download/static/ppm/qc_ring.html";
        }
    }
}
