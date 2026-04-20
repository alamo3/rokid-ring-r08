package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class Font {
    public final String a;
    public final String b;
    public final String c;
    public final float d;

    public Font(String str, String str2, String str3, float f) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = f;
    }

    public float getAscent() {
        return this.d;
    }

    public String getFamily() {
        return this.a;
    }

    public String getName() {
        return this.b;
    }

    public String getStyle() {
        return this.c;
    }
}
