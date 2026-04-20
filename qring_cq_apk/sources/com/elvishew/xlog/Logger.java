package com.elvishew.xlog;

import com.elvishew.xlog.LogConfiguration;
import com.elvishew.xlog.formatter.border.BorderFormatter;
import com.elvishew.xlog.formatter.message.json.JsonFormatter;
import com.elvishew.xlog.formatter.message.object.ObjectFormatter;
import com.elvishew.xlog.formatter.message.throwable.ThrowableFormatter;
import com.elvishew.xlog.formatter.message.xml.XmlFormatter;
import com.elvishew.xlog.formatter.stacktrace.StackTraceFormatter;
import com.elvishew.xlog.formatter.thread.ThreadFormatter;
import com.elvishew.xlog.interceptor.Interceptor;
import com.elvishew.xlog.internal.DefaultsFactory;
import com.elvishew.xlog.internal.Platform;
import com.elvishew.xlog.internal.SystemCompat;
import com.elvishew.xlog.internal.util.StackTraceUtil;
import com.elvishew.xlog.printer.Printer;
import com.elvishew.xlog.printer.PrinterSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class Logger {
    public LogConfiguration a;
    public Printer b;

    public static class Builder {
        public int a;
        public String b;
        public boolean c;
        public boolean d;
        public boolean e;
        public String f;
        public int g;
        public boolean h;
        public boolean i;
        public boolean j;
        public JsonFormatter k;
        public XmlFormatter l;
        public ThrowableFormatter m;
        public ThreadFormatter n;
        public StackTraceFormatter o;
        public BorderFormatter p;
        public Map q;
        public List r;
        public Printer s;

        public Builder() {
            XLog.assertInitialization();
        }

        public Builder addInterceptor(Interceptor interceptor) {
            if (this.r == null) {
                this.r = new ArrayList();
            }
            this.r.add(interceptor);
            return this;
        }

        public <T> Builder addObjectFormatter(Class<T> cls, ObjectFormatter<? super T> objectFormatter) {
            if (this.q == null) {
                this.q = new HashMap(DefaultsFactory.builtinObjectFormatters());
            }
            this.q.put(cls, objectFormatter);
            return this;
        }

        @Deprecated
        public Builder b() {
            return enableBorder();
        }

        public Builder borderFormatter(BorderFormatter borderFormatter) {
            this.p = borderFormatter;
            return this;
        }

        public Logger build() {
            return new Logger(this);
        }

        public void d(Object obj) {
            build().d(obj);
        }

        public Builder disableBorder() {
            this.i = false;
            this.j = true;
            return this;
        }

        public Builder disableStackTrace() {
            this.e = false;
            this.f = null;
            this.g = 0;
            this.h = true;
            return this;
        }

        public Builder disableThreadInfo() {
            this.c = false;
            this.d = true;
            return this;
        }

        public void e(Object obj) {
            build().e(obj);
        }

        public Builder enableBorder() {
            this.i = true;
            this.j = true;
            return this;
        }

        public Builder enableStackTrace(int i) {
            this.e = true;
            this.g = i;
            this.h = true;
            return this;
        }

        public Builder enableThreadInfo() {
            this.c = true;
            this.d = true;
            return this;
        }

        public void i(Object obj) {
            build().i(obj);
        }

        public void json(String str) {
            build().json(str);
        }

        public Builder jsonFormatter(JsonFormatter jsonFormatter) {
            this.k = jsonFormatter;
            return this;
        }

        public void log(int i, Object obj) {
            build().log(i, obj);
        }

        public Builder logLevel(int i) {
            this.a = i;
            return this;
        }

        @Deprecated
        public Builder nb() {
            return disableBorder();
        }

        @Deprecated
        public Builder nst() {
            return disableStackTrace();
        }

        @Deprecated
        public Builder nt() {
            return disableThreadInfo();
        }

        public Builder printers(Printer... printerArr) {
            if (printerArr.length == 0) {
                this.s = null;
            } else if (printerArr.length == 1) {
                this.s = printerArr[0];
            } else {
                this.s = new PrinterSet(printerArr);
            }
            return this;
        }

        @Deprecated
        public Builder st(int i) {
            return enableStackTrace(i);
        }

        public Builder stackTraceFormatter(StackTraceFormatter stackTraceFormatter) {
            this.o = stackTraceFormatter;
            return this;
        }

        @Deprecated
        public Builder t() {
            return enableThreadInfo();
        }

        public Builder tag(String str) {
            this.b = str;
            return this;
        }

        public Builder threadFormatter(ThreadFormatter threadFormatter) {
            this.n = threadFormatter;
            return this;
        }

        public Builder throwableFormatter(ThrowableFormatter throwableFormatter) {
            this.m = throwableFormatter;
            return this;
        }

        public void v(Object obj) {
            build().v(obj);
        }

        public void w(Object obj) {
            build().w(obj);
        }

        public void xml(String str) {
            build().xml(str);
        }

        public Builder xmlFormatter(XmlFormatter xmlFormatter) {
            this.l = xmlFormatter;
            return this;
        }

        public void d(Object[] objArr) {
            build().d(objArr);
        }

        public void e(Object[] objArr) {
            build().e(objArr);
        }

        public void i(Object[] objArr) {
            build().i(objArr);
        }

        public void log(int i, Object[] objArr) {
            build().log(i, objArr);
        }

        @Deprecated
        public Builder st(String str, int i) {
            return enableStackTrace(str, i);
        }

        public void v(Object[] objArr) {
            build().v(objArr);
        }

        public void w(Object[] objArr) {
            build().w(objArr);
        }

        public void d(String str, Object... objArr) {
            build().d(str, objArr);
        }

        public void e(String str, Object... objArr) {
            build().e(str, objArr);
        }

        public void i(String str, Object... objArr) {
            build().i(str, objArr);
        }

        public void log(int i, String str, Object... objArr) {
            build().log(i, str, objArr);
        }

        public void v(String str, Object... objArr) {
            build().v(str, objArr);
        }

        public void w(String str, Object... objArr) {
            build().w(str, objArr);
        }

        public void d(String str) {
            build().d(str);
        }

        public void e(String str) {
            build().e(str);
        }

        public Builder enableStackTrace(String str, int i) {
            this.e = true;
            this.f = str;
            this.g = i;
            this.h = true;
            return this;
        }

        public void i(String str) {
            build().i(str);
        }

        public void log(int i, String str) {
            build().log(i, str);
        }

        public void v(String str) {
            build().v(str);
        }

        public void w(String str) {
            build().w(str);
        }

        public void d(String str, Throwable th) {
            build().d(str, th);
        }

        public void e(String str, Throwable th) {
            build().e(str, th);
        }

        public void i(String str, Throwable th) {
            build().i(str, th);
        }

        public void log(int i, String str, Throwable th) {
            build().log(i, str, th);
        }

        public void v(String str, Throwable th) {
            build().v(str, th);
        }

        public void w(String str, Throwable th) {
            build().w(str, th);
        }
    }

    public Logger(LogConfiguration logConfiguration, Printer printer) {
        this.a = logConfiguration;
        this.b = printer;
    }

    private String formatArgs(String str, Object... objArr) {
        if (str != null) {
            return String.format(str, objArr);
        }
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(objArr[i]);
        }
        return sb.toString();
    }

    private <T> void println(int i, T t) {
        String string;
        LogConfiguration logConfiguration = this.a;
        if (i < logConfiguration.a) {
            return;
        }
        if (t != null) {
            ObjectFormatter<? super T> objectFormatter = logConfiguration.getObjectFormatter(t);
            string = objectFormatter != null ? objectFormatter.format(t) : t.toString();
        } else {
            string = "null";
        }
        printlnInternal(i, string);
    }

    private void printlnInternal(int i, String str) {
        String str2;
        String string;
        LogConfiguration logConfiguration = this.a;
        String str3 = logConfiguration.b;
        String str4 = logConfiguration.c ? logConfiguration.k.format(Thread.currentThread()) : null;
        LogConfiguration logConfiguration2 = this.a;
        if (logConfiguration2.d) {
            StackTraceFormatter stackTraceFormatter = logConfiguration2.l;
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            LogConfiguration logConfiguration3 = this.a;
            str2 = stackTraceFormatter.format(StackTraceUtil.getCroppedRealStackTrack(stackTrace, logConfiguration3.e, logConfiguration3.f));
        } else {
            str2 = null;
        }
        if (this.a.o != null) {
            LogItem logItem = new LogItem(i, str3, str4, str2, str);
            for (Interceptor interceptor : this.a.o) {
                logItem = interceptor.intercept(logItem);
                if (logItem == null) {
                    return;
                }
                if (logItem.b == null || logItem.c == null) {
                    Platform.get().error("Interceptor " + interceptor + " should not remove the tag or message of a log, if you don't want to print this log, just return a null when intercept.");
                    return;
                }
            }
            i = logItem.a;
            str3 = logItem.b;
            str4 = logItem.d;
            str2 = logItem.e;
            str = logItem.c;
        }
        Printer printer = this.b;
        LogConfiguration logConfiguration4 = this.a;
        if (logConfiguration4.g) {
            string = logConfiguration4.m.format(new String[]{str4, str2, str});
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(str4 != null ? str4 + SystemCompat.a : "");
            sb.append(str2 != null ? str2 + SystemCompat.a : "");
            sb.append(str);
            string = sb.toString();
        }
        printer.println(i, str3, string);
    }

    public void d(Object obj) {
        println(3, obj);
    }

    public void e(Object obj) {
        println(6, obj);
    }

    public void i(Object obj) {
        println(4, obj);
    }

    public void json(String str) {
        LogConfiguration logConfiguration = this.a;
        if (3 < logConfiguration.a) {
            return;
        }
        printlnInternal(3, logConfiguration.h.format(str));
    }

    public void log(int i, Object obj) {
        println(i, obj);
    }

    public void v(Object obj) {
        println(2, obj);
    }

    public void w(Object obj) {
        println(5, obj);
    }

    public void xml(String str) {
        LogConfiguration logConfiguration = this.a;
        if (3 < logConfiguration.a) {
            return;
        }
        printlnInternal(3, logConfiguration.i.format(str));
    }

    public void d(Object[] objArr) {
        println(3, objArr);
    }

    public void e(Object[] objArr) {
        println(6, objArr);
    }

    public void i(Object[] objArr) {
        println(4, objArr);
    }

    public void log(int i, Object[] objArr) {
        println(i, objArr);
    }

    public void v(Object[] objArr) {
        println(2, objArr);
    }

    public void w(Object[] objArr) {
        println(5, objArr);
    }

    public void d(String str, Object... objArr) {
        println(3, str, objArr);
    }

    public void e(String str, Object... objArr) {
        println(6, str, objArr);
    }

    public void i(String str, Object... objArr) {
        println(4, str, objArr);
    }

    public void log(int i, String str, Object... objArr) {
        println(i, str, objArr);
    }

    public void v(String str, Object... objArr) {
        println(2, str, objArr);
    }

    public void w(String str, Object... objArr) {
        println(5, str, objArr);
    }

    public Logger(Builder builder) {
        LogConfiguration.Builder builder2 = new LogConfiguration.Builder(XLog.b);
        if (builder.a != 0) {
            builder2.logLevel(builder.a);
        }
        if (builder.b != null) {
            builder2.tag(builder.b);
        }
        if (builder.d) {
            if (builder.c) {
                builder2.enableThreadInfo();
            } else {
                builder2.disableThreadInfo();
            }
        }
        if (builder.h) {
            if (builder.e) {
                builder2.enableStackTrace(builder.f, builder.g);
            } else {
                builder2.disableStackTrace();
            }
        }
        if (builder.j) {
            if (builder.i) {
                builder2.enableBorder();
            } else {
                builder2.disableBorder();
            }
        }
        if (builder.k != null) {
            builder2.jsonFormatter(builder.k);
        }
        if (builder.l != null) {
            builder2.xmlFormatter(builder.l);
        }
        if (builder.m != null) {
            builder2.throwableFormatter(builder.m);
        }
        if (builder.n != null) {
            builder2.threadFormatter(builder.n);
        }
        if (builder.o != null) {
            builder2.stackTraceFormatter(builder.o);
        }
        if (builder.p != null) {
            builder2.borderFormatter(builder.p);
        }
        if (builder.q != null) {
            builder2.objectFormatters(builder.q);
        }
        if (builder.r != null) {
            builder2.interceptors(builder.r);
        }
        this.a = builder2.build();
        if (builder.s != null) {
            this.b = builder.s;
        } else {
            this.b = XLog.c;
        }
    }

    public void d(String str) {
        println(3, str);
    }

    public void e(String str) {
        println(6, str);
    }

    public void i(String str) {
        println(4, str);
    }

    public void log(int i, String str) {
        println(i, str);
    }

    public void v(String str) {
        println(2, str);
    }

    public void w(String str) {
        println(5, str);
    }

    public void d(String str, Throwable th) {
        println(3, str, th);
    }

    public void e(String str, Throwable th) {
        println(6, str, th);
    }

    public void i(String str, Throwable th) {
        println(4, str, th);
    }

    public void log(int i, String str, Throwable th) {
        println(i, str, th);
    }

    public void v(String str, Throwable th) {
        println(2, str, th);
    }

    public void w(String str, Throwable th) {
        println(5, str, th);
    }

    private void println(int i, Object[] objArr) {
        if (i < this.a.a) {
            return;
        }
        printlnInternal(i, Arrays.deepToString(objArr));
    }

    private void println(int i, String str, Object... objArr) {
        if (i < this.a.a) {
            return;
        }
        printlnInternal(i, formatArgs(str, objArr));
    }

    public void println(int i, String str) {
        if (i < this.a.a) {
            return;
        }
        if (str == null) {
            str = "";
        }
        printlnInternal(i, str);
    }

    private void println(int i, String str, Throwable th) {
        String str2;
        if (i < this.a.a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (str == null || str.length() == 0) {
            str2 = "";
        } else {
            str2 = str + SystemCompat.a;
        }
        sb.append(str2);
        sb.append(this.a.j.format(th));
        printlnInternal(i, sb.toString());
    }
}
