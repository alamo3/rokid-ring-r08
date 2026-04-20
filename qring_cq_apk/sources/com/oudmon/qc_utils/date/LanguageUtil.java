package com.oudmon.qc_utils.date;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class LanguageUtil {
    public static String a = "fr";

    public static boolean changeDateFormat() {
        return a.contains(Locale.getDefault().getLanguage());
    }

    public static boolean isChina() {
        return Locale.getDefault().getLanguage().contains("zh");
    }

    public static boolean isSimplifiedChinese() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage().equals("zh") && (locale.getCountry().equals("CN") || locale.getCountry().equals("SG"));
    }
}
