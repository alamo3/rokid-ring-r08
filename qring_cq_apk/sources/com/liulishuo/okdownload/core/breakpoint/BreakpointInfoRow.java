package com.liulishuo.okdownload.core.breakpoint;

import android.database.Cursor;
import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class BreakpointInfoRow {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public BreakpointInfoRow(Cursor cursor) {
        this.a = cursor.getInt(cursor.getColumnIndex("id"));
        this.b = cursor.getString(cursor.getColumnIndex(ImagesContract.URL));
        this.c = cursor.getString(cursor.getColumnIndex("etag"));
        this.d = cursor.getString(cursor.getColumnIndex("parent_path"));
        this.e = cursor.getString(cursor.getColumnIndex("filename"));
        this.f = cursor.getInt(cursor.getColumnIndex("task_only_parent_path")) == 1;
        this.g = cursor.getInt(cursor.getColumnIndex("chunked")) == 1;
    }

    public String getEtag() {
        return this.c;
    }

    public String getFilename() {
        return this.e;
    }

    public int getId() {
        return this.a;
    }

    public String getParentPath() {
        return this.d;
    }

    public String getUrl() {
        return this.b;
    }

    public boolean isChunked() {
        return this.g;
    }

    public boolean isTaskOnlyProvidedParentPath() {
        return this.f;
    }

    public BreakpointInfo toInfo() {
        BreakpointInfo breakpointInfo = new BreakpointInfo(this.a, this.b, new File(this.d), this.e, this.f);
        breakpointInfo.setEtag(this.c);
        breakpointInfo.setChunked(this.g);
        return breakpointInfo;
    }
}
