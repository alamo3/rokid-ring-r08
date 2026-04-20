package com.qcwireless.smart.ui.newy.multiimage.bean;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Folder {
    public String a;
    public String b;
    public Image c;
    public List d;

    public boolean equals(Object obj) {
        try {
            return TextUtils.equals(((Folder) obj).b, this.b);
        } catch (ClassCastException e) {
            e.printStackTrace();
            return super.equals(obj);
        }
    }
}
