package com.qcwireless.smart.ui.config.birthday.surprise;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class Star {
    public static HashMap i = new HashMap();
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public int f;
    public int g;
    public Bitmap h;

    public static Star createStar(float f, int i2, Context context) {
        Star star = new Star();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i2);
        star.f = bitmapDecodeResource.getWidth();
        star.g = bitmapDecodeResource.getHeight();
        star.a = ((float) Math.random()) * (f - star.f);
        star.b = 0.0f - (star.g + (((float) Math.random()) * Util.getScreenHeight(context)));
        star.d = Util.dipToPX(context, 50.0f) + (((float) Math.random()) * Util.dipToPX(context, 50.0f));
        star.c = (((float) Math.random()) * 180.0f) - 90.0f;
        star.e = (((float) Math.random()) * 90.0f) - 45.0f;
        Bitmap bitmap = (Bitmap) i.get(Integer.valueOf(i2));
        star.h = bitmap;
        if (bitmap == null) {
            star.h = Bitmap.createScaledBitmap(bitmapDecodeResource, star.f, star.g, true);
            i.put(Integer.valueOf(i2), star.h);
        }
        return star;
    }
}
