package com.google.common.base;

import com.bumptech.glide.load.Key;
import com.google.common.annotations.GwtCompatible;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
public final class Charsets {
    public static final Charset a = Charset.forName("US-ASCII");
    public static final Charset b = Charset.forName("ISO-8859-1");
    public static final Charset c = Charset.forName(Key.STRING_CHARSET_NAME);
    public static final Charset d = Charset.forName("UTF-16BE");
    public static final Charset e = Charset.forName("UTF-16LE");
    public static final Charset f = Charset.forName("UTF-16");

    private Charsets() {
    }
}
