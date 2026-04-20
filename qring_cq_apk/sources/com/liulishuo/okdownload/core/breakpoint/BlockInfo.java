package com.liulishuo.okdownload.core.breakpoint;

import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class BlockInfo {
    public final long a;
    public final long b;
    public final AtomicLong c;

    public BlockInfo(long j, long j2) {
        this(j, j2, 0L);
    }

    public BlockInfo copy() {
        return new BlockInfo(this.a, this.b, this.c.get());
    }

    public long getContentLength() {
        return this.b;
    }

    public long getCurrentOffset() {
        return this.c.get();
    }

    public long getRangeLeft() {
        return this.a + this.c.get();
    }

    public long getRangeRight() {
        return (this.a + this.b) - 1;
    }

    public long getStartOffset() {
        return this.a;
    }

    public void increaseCurrentOffset(@IntRange(from = 1) long j) {
        this.c.addAndGet(j);
    }

    public void resetBlock() {
        this.c.set(0L);
    }

    public String toString() {
        return "[" + this.a + ", " + getRangeRight() + ")-current:" + this.c;
    }

    public BlockInfo(long j, long j2, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j3) {
        if (j < 0 || ((j2 < 0 && j2 != -1) || j3 < 0)) {
            throw new IllegalArgumentException();
        }
        this.a = j;
        this.b = j2;
        this.c = new AtomicLong(j3);
    }
}
