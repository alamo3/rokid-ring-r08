package com.baidu.location.h;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    static f c;
    String a = "firll.dat";
    int b = 3164;
    int d = 0;
    int e = 20;
    int f = 40;
    int g = 60;
    int h = 80;
    int i = 100;

    private long a(int i) throws Throwable {
        RandomAccessFile randomAccessFile;
        int i2;
        long j;
        String strG = s.g();
        if (strG == null) {
            return -1L;
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(strG + File.separator + this.a, "rw");
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                randomAccessFile.seek(i);
                i2 = randomAccessFile.readInt();
                j = randomAccessFile.readLong();
            } catch (Exception unused2) {
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                return -1L;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
        }
        if (i2 == randomAccessFile.readInt()) {
            try {
                randomAccessFile.close();
            } catch (IOException unused5) {
            }
            return j;
        }
        randomAccessFile.close();
        return -1L;
    }

    public long b() {
        return a(this.e);
    }

    public long c() {
        return a(this.g);
    }

    public static f a() {
        if (c == null) {
            c = new f();
        }
        return c;
    }

    public void b(long j) {
        a(this.g, j);
    }

    private void a(int i, long j) {
        String strG = s.g();
        if (strG == null) {
            return;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(strG + File.separator + this.a, "rw");
            randomAccessFile.seek(i);
            randomAccessFile.writeInt(this.b);
            randomAccessFile.writeLong(j);
            randomAccessFile.writeInt(this.b);
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    public void a(long j) {
        a(this.e, j);
    }
}
