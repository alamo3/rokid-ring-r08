package com.hp.hpl.sparta.xpath;

import com.bumptech.glide.request.target.Target;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes4.dex */
public class SimpleStreamTokenizer {
    public int e;
    public final Reader f;
    public int a = Target.SIZE_ORIGINAL;
    public int b = Target.SIZE_ORIGINAL;
    public String c = "";
    public final StringBuffer d = new StringBuffer();
    public final int[] g = new int[256];
    public boolean h = false;
    public char i = 0;

    public SimpleStreamTokenizer(Reader reader) throws IOException {
        char c = 0;
        this.f = reader;
        while (true) {
            int[] iArr = this.g;
            if (c >= iArr.length) {
                nextToken();
                return;
            }
            if (('A' <= c && c <= 'Z') || (('a' <= c && c <= 'z') || c == '-')) {
                iArr[c] = -3;
            } else if ('0' <= c && c <= '9') {
                iArr[c] = -2;
            } else if (c < 0 || c > ' ') {
                iArr[c] = c;
            } else {
                iArr[c] = -5;
            }
            c = (char) (c + 1);
        }
    }

    public int nextToken() throws IOException {
        int i;
        int i2;
        char c;
        boolean z;
        boolean z2;
        int i3;
        if (this.h) {
            this.h = false;
            return this.a;
        }
        this.a = this.e;
        do {
            boolean z3 = false;
            do {
                i = this.f.read();
                if (i != -1) {
                    i2 = this.g[i];
                } else {
                    if (this.i != 0) {
                        throw new IOException("Unterminated quote");
                    }
                    i2 = -1;
                }
                c = this.i;
                z = c == 0 && i2 == -5;
                z3 = z3 || z;
            } while (z);
            if (i2 == 39 || i2 == 34) {
                if (c == 0) {
                    this.i = (char) i2;
                } else if (c == i2) {
                    this.i = (char) 0;
                }
            }
            char c2 = this.i;
            if (c2 != 0) {
                i2 = c2;
            }
            z2 = z3 || !(((i3 = this.a) < -1 || i3 == 39 || i3 == 34) && i3 == i2);
            if (z2) {
                int i4 = this.a;
                if (i4 == -3) {
                    this.c = this.d.toString();
                    this.d.setLength(0);
                } else if (i4 == -2) {
                    this.b = Integer.parseInt(this.d.toString());
                    this.d.setLength(0);
                } else if (i4 == 34 || i4 == 39) {
                    this.c = this.d.toString().substring(1, this.d.length() - 1);
                    this.d.setLength(0);
                }
                if (i2 != -5) {
                    this.e = i2 == -6 ? i : i2;
                }
            }
            if (i2 == -3 || i2 == -2 || i2 == 34 || i2 == 39) {
                this.d.append((char) i);
            }
        } while (!z2);
        return this.a;
    }

    public void ordinaryChar(char c) {
        this.g[c] = c;
    }

    public void pushBack() {
        this.h = true;
    }

    public String toString() {
        int i = this.a;
        if (i != -3) {
            if (i == -2) {
                return Integer.toString(this.b);
            }
            if (i == -1) {
                return "(EOF)";
            }
            if (i != 34) {
                if (i != 39) {
                    return "'" + ((char) this.a) + "'";
                }
                return "'" + this.c + "'";
            }
        }
        return "\"" + this.c + "\"";
    }

    public void wordChars(char c, char c2) {
        while (c <= c2) {
            this.g[c] = -3;
            c = (char) (c + 1);
        }
    }
}
