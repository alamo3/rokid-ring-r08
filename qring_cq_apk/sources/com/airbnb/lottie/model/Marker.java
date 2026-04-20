package com.airbnb.lottie.model;

/* JADX INFO: loaded from: classes2.dex */
public class Marker {
    public static String d = "\r";
    public final String a;
    public final float b;
    public final float c;

    public Marker(String str, float f, float f2) {
        this.a = str;
        this.c = f2;
        this.b = f;
    }

    public boolean matchesName(String str) {
        if (this.a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.a.endsWith(d)) {
            String str2 = this.a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
