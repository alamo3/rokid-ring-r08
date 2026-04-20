package com.qcwireless.smart.ui.home.sport.bean;

import android.graphics.Bitmap;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class HomeListItem {
    public String a;
    public String b;
    public Bitmap c;
    public URL d;

    public Bitmap getBitmap() {
        return this.c;
    }

    public String getContent() {
        return this.b;
    }

    public String getTitle() {
        return this.a;
    }

    public URL getURL() {
        return this.d;
    }

    public void setBitmap(Bitmap bitmap) {
        this.c = bitmap;
    }

    public void setContent(String str) {
        this.b = str;
    }

    public void setTitle(String str) {
        this.a = str;
    }

    public void setURL(URL url) {
        this.d = url;
    }
}
