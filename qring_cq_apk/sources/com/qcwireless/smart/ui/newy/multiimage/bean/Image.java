package com.qcwireless.smart.ui.newy.multiimage.bean;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class Image {
    public String a;
    public String b;
    public long c;

    public Image(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public boolean equals(Object obj) {
        try {
            return TextUtils.equals(this.a, ((Image) obj).a);
        } catch (ClassCastException e) {
            e.printStackTrace();
            return super.equals(obj);
        }
    }
}
