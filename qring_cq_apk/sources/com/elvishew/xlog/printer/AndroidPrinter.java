package com.elvishew.xlog.printer;

import android.util.Log;
import com.king.logx.logger.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AndroidPrinter implements Printer {
    public boolean a;
    public int b;

    public AndroidPrinter() {
        this(false, Logger.MAX_LOG_BYTES);
    }

    public static int adjustEnd(String str, int i, int i2) {
        if (i2 == str.length() || str.charAt(i2) == '\n') {
            return i2;
        }
        for (int i3 = i2 - 1; i < i3; i3--) {
            if (str.charAt(i3) == '\n') {
                return i3;
            }
        }
        return i2;
    }

    public void printChunk(int i, String str, String str2) {
        Log.println(i, str, str2);
    }

    @Override // com.elvishew.xlog.printer.Printer
    public void println(int i, String str, String str2) {
        int length = str2.length();
        int i2 = 0;
        while (i2 < length) {
            if (str2.charAt(i2) == '\n') {
                i2++;
            } else {
                int iMin = Math.min(this.b + i2, length);
                if (this.a) {
                    int iIndexOf = str2.indexOf(10, i2);
                    if (iIndexOf != -1) {
                        iMin = Math.min(iMin, iIndexOf);
                    }
                } else {
                    iMin = adjustEnd(str2, i2, iMin);
                }
                printChunk(i, str, str2.substring(i2, iMin));
                i2 = iMin;
            }
        }
    }

    public AndroidPrinter(boolean z) {
        this(z, Logger.MAX_LOG_BYTES);
    }

    public AndroidPrinter(int i) {
        this(false, i);
    }

    public AndroidPrinter(boolean z, int i) {
        this.a = z;
        this.b = i;
    }
}
