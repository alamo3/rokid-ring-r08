package com.yalantis.ucrop.model;

import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public class CropParameters {
    public int a;
    public int b;
    public Bitmap.CompressFormat c;
    public int d;
    public String e;
    public String f;
    public ExifInfo g;
    public Uri h;
    public Uri i;

    public CropParameters(int i, int i2, Bitmap.CompressFormat compressFormat, int i3, String str, String str2, ExifInfo exifInfo) {
        this.a = i;
        this.b = i2;
        this.c = compressFormat;
        this.d = i3;
        this.e = str;
        this.f = str2;
        this.g = exifInfo;
    }

    public Bitmap.CompressFormat getCompressFormat() {
        return this.c;
    }

    public int getCompressQuality() {
        return this.d;
    }

    public Uri getContentImageInputUri() {
        return this.h;
    }

    public Uri getContentImageOutputUri() {
        return this.i;
    }

    public ExifInfo getExifInfo() {
        return this.g;
    }

    public String getImageInputPath() {
        return this.e;
    }

    public String getImageOutputPath() {
        return this.f;
    }

    public int getMaxResultImageSizeX() {
        return this.a;
    }

    public int getMaxResultImageSizeY() {
        return this.b;
    }

    public void setContentImageInputUri(Uri uri) {
        this.h = uri;
    }

    public void setContentImageOutputUri(Uri uri) {
        this.i = uri;
    }
}
