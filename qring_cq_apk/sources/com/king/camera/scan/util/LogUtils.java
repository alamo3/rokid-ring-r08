package com.king.camera.scan.util;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class LogUtils {
    public static boolean a = true;
    public static int b = 1;

    private LogUtils() {
        throw new AssertionError();
    }

    public static void d(String str) {
        if (!a || b > 3) {
            return;
        }
        log(3, str);
    }

    public static void e(String str) {
        if (!a || b > 6) {
            return;
        }
        log(6, str);
    }

    public static int getPriority() {
        return b;
    }

    private static StackTraceElement getStackTraceElement(int i) {
        return Thread.currentThread().getStackTrace()[i];
    }

    private static String getStackTraceMessage(Object obj, int i) {
        StackTraceElement stackTraceElement = getStackTraceElement(i);
        String className = stackTraceElement.getClassName();
        return "┌──────────────────────────────────────────────────────────────────────────────\n Thread: " + Thread.currentThread().getName() + " ➔ " + String.format(Locale.getDefault(), "%s.%s(%s:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber())) + "\n├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄\n " + obj + "\n└──────────────────────────────────────────────────────────────────────────────";
    }

    private static String getStackTraceString(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter(256);
        PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    public static void i(String str) {
        if (!a || b > 4) {
            return;
        }
        log(4, str);
    }

    public static boolean isShowLog() {
        return a;
    }

    private static void log(int i, String str) {
        Log.println(i, "CameraScan", getStackTraceMessage(str, 6));
    }

    public static void println(String str) {
        if (!a || b > 1) {
            return;
        }
        System.out.println(getStackTraceMessage(str, 5));
    }

    public static void setPriority(int i) {
        b = i;
    }

    public static void setShowLog(boolean z) {
        a = z;
    }

    public static void v(String str) {
        if (!a || b > 2) {
            return;
        }
        log(2, str);
    }

    public static void w(String str) {
        if (!a || b > 5) {
            return;
        }
        log(5, str);
    }

    public static void wtf(String str) {
        if (!a || b > 7) {
            return;
        }
        log(7, str);
    }

    private static void log(int i, Throwable th) {
        Log.println(i, "CameraScan", getStackTraceMessage(getStackTraceString(th), 6));
    }

    public static void d(Throwable th) {
        if (!a || b > 3) {
            return;
        }
        log(3, th);
    }

    public static void e(Throwable th) {
        if (!a || b > 6) {
            return;
        }
        log(6, th);
    }

    public static void i(Throwable th) {
        if (!a || b > 4) {
            return;
        }
        log(4, th);
    }

    private static void log(int i, String str, Throwable th) {
        Log.println(i, "CameraScan", getStackTraceMessage(str + '\n' + getStackTraceString(th), 6));
    }

    public static void println(Object obj) {
        if (!a || b > 1) {
            return;
        }
        System.out.println(getStackTraceMessage(obj, 5));
    }

    public static void v(Throwable th) {
        if (!a || b > 2) {
            return;
        }
        log(2, th);
    }

    public static void w(Throwable th) {
        if (!a || b > 5) {
            return;
        }
        log(5, th);
    }

    public static void wtf(Throwable th) {
        if (!a || b > 7) {
            return;
        }
        log(7, th);
    }

    public static void d(String str, Throwable th) {
        if (!a || b > 3) {
            return;
        }
        log(3, str, th);
    }

    public static void e(String str, Throwable th) {
        if (!a || b > 6) {
            return;
        }
        log(6, str, th);
    }

    public static void i(String str, Throwable th) {
        if (!a || b > 4) {
            return;
        }
        log(4, str, th);
    }

    public static void v(String str, Throwable th) {
        if (!a || b > 2) {
            return;
        }
        log(2, str, th);
    }

    public static void w(String str, Throwable th) {
        if (!a || b > 5) {
            return;
        }
        log(5, str, th);
    }

    public static void wtf(String str, Throwable th) {
        if (!a || b > 7) {
            return;
        }
        log(7, str, th);
    }
}
