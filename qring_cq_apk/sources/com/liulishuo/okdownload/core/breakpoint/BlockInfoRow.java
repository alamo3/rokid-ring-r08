package com.liulishuo.okdownload.core.breakpoint;

import android.database.Cursor;

/* JADX INFO: loaded from: classes4.dex */
public class BlockInfoRow {
    public final int a;
    public final long b;
    public final long c;
    public final long d;

    public BlockInfoRow(Cursor cursor) {
        this.a = cursor.getInt(cursor.getColumnIndex("breakpoint_id"));
        this.b = cursor.getInt(cursor.getColumnIndex("start_offset"));
        this.c = cursor.getInt(cursor.getColumnIndex("content_length"));
        this.d = cursor.getInt(cursor.getColumnIndex("current_offset"));
    }

    public int getBreakpointId() {
        return this.a;
    }

    public long getContentLength() {
        return this.c;
    }

    public long getCurrentOffset() {
        return this.d;
    }

    public long getStartOffset() {
        return this.b;
    }

    public BlockInfo toInfo() {
        return new BlockInfo(this.b, this.c, this.d);
    }
}
