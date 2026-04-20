package com.elvishew.xlog;

import com.bumptech.glide.request.target.Target;
import com.elvishew.xlog.formatter.border.BorderFormatter;
import com.elvishew.xlog.formatter.message.json.JsonFormatter;
import com.elvishew.xlog.formatter.message.object.ObjectFormatter;
import com.elvishew.xlog.formatter.message.throwable.ThrowableFormatter;
import com.elvishew.xlog.formatter.message.xml.XmlFormatter;
import com.elvishew.xlog.formatter.stacktrace.StackTraceFormatter;
import com.elvishew.xlog.formatter.thread.ThreadFormatter;
import com.elvishew.xlog.interceptor.Interceptor;
import com.elvishew.xlog.internal.DefaultsFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class LogConfiguration {
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final int f;
    public final boolean g;
    public final JsonFormatter h;
    public final XmlFormatter i;
    public final ThrowableFormatter j;
    public final ThreadFormatter k;
    public final StackTraceFormatter l;
    public final BorderFormatter m;
    public final Map n;
    public final List o;

    public static class Builder {
        public int a;
        public String b;
        public boolean c;
        public boolean d;
        public String e;
        public int f;
        public boolean g;
        public JsonFormatter h;
        public XmlFormatter i;
        public ThrowableFormatter j;
        public ThreadFormatter k;
        public StackTraceFormatter l;
        public BorderFormatter m;
        public Map n;
        public List o;

        public Builder() {
            this.a = Target.SIZE_ORIGINAL;
            this.b = "X-LOG";
        }

        private void initEmptyFieldsWithDefaultValues() {
            if (this.h == null) {
                this.h = DefaultsFactory.createJsonFormatter();
            }
            if (this.i == null) {
                this.i = DefaultsFactory.createXmlFormatter();
            }
            if (this.j == null) {
                this.j = DefaultsFactory.createThrowableFormatter();
            }
            if (this.k == null) {
                this.k = DefaultsFactory.createThreadFormatter();
            }
            if (this.l == null) {
                this.l = DefaultsFactory.createStackTraceFormatter();
            }
            if (this.m == null) {
                this.m = DefaultsFactory.createBorderFormatter();
            }
            if (this.n == null) {
                this.n = new HashMap(DefaultsFactory.builtinObjectFormatters());
            }
        }

        public Builder addInterceptor(Interceptor interceptor) {
            if (this.o == null) {
                this.o = new ArrayList();
            }
            this.o.add(interceptor);
            return this;
        }

        public <T> Builder addObjectFormatter(Class<T> cls, ObjectFormatter<? super T> objectFormatter) {
            if (this.n == null) {
                this.n = new HashMap(DefaultsFactory.builtinObjectFormatters());
            }
            this.n.put(cls, objectFormatter);
            return this;
        }

        public Builder b() {
            return enableBorder();
        }

        public Builder borderFormatter(BorderFormatter borderFormatter) {
            this.m = borderFormatter;
            return this;
        }

        public LogConfiguration build() {
            initEmptyFieldsWithDefaultValues();
            return new LogConfiguration(this);
        }

        public Builder disableBorder() {
            this.g = false;
            return this;
        }

        public Builder disableStackTrace() {
            this.d = false;
            this.e = null;
            this.f = 0;
            return this;
        }

        public Builder disableThreadInfo() {
            this.c = false;
            return this;
        }

        public Builder enableBorder() {
            this.g = true;
            return this;
        }

        public Builder enableStackTrace(int i) {
            enableStackTrace(null, i);
            return this;
        }

        public Builder enableThreadInfo() {
            this.c = true;
            return this;
        }

        public Builder interceptors(List<Interceptor> list) {
            this.o = list;
            return this;
        }

        public Builder jsonFormatter(JsonFormatter jsonFormatter) {
            this.h = jsonFormatter;
            return this;
        }

        public Builder logLevel(int i) {
            this.a = i;
            return this;
        }

        public Builder nb() {
            return disableBorder();
        }

        public Builder nst() {
            return disableStackTrace();
        }

        public Builder nt() {
            return disableThreadInfo();
        }

        public Builder objectFormatters(Map<Class<?>, ObjectFormatter<?>> map) {
            this.n = map;
            return this;
        }

        public Builder st(int i) {
            enableStackTrace(i);
            return this;
        }

        public Builder stackTraceFormatter(StackTraceFormatter stackTraceFormatter) {
            this.l = stackTraceFormatter;
            return this;
        }

        public Builder t() {
            return enableThreadInfo();
        }

        public Builder tag(String str) {
            this.b = str;
            return this;
        }

        public Builder threadFormatter(ThreadFormatter threadFormatter) {
            this.k = threadFormatter;
            return this;
        }

        public Builder throwableFormatter(ThrowableFormatter throwableFormatter) {
            this.j = throwableFormatter;
            return this;
        }

        public Builder xmlFormatter(XmlFormatter xmlFormatter) {
            this.i = xmlFormatter;
            return this;
        }

        public Builder enableStackTrace(String str, int i) {
            this.d = true;
            this.e = str;
            this.f = i;
            return this;
        }

        public Builder st(String str, int i) {
            return enableStackTrace(str, i);
        }

        public Builder(LogConfiguration logConfiguration) {
            this.a = Target.SIZE_ORIGINAL;
            this.b = "X-LOG";
            this.a = logConfiguration.a;
            this.b = logConfiguration.b;
            this.c = logConfiguration.c;
            this.d = logConfiguration.d;
            this.e = logConfiguration.e;
            this.f = logConfiguration.f;
            this.g = logConfiguration.g;
            this.h = logConfiguration.h;
            this.i = logConfiguration.i;
            this.j = logConfiguration.j;
            this.k = logConfiguration.k;
            this.l = logConfiguration.l;
            this.m = logConfiguration.m;
            if (logConfiguration.n != null) {
                this.n = new HashMap(logConfiguration.n);
            }
            if (logConfiguration.o != null) {
                this.o = new ArrayList(logConfiguration.o);
            }
        }
    }

    public LogConfiguration(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
        this.c = builder.c;
        this.d = builder.d;
        this.e = builder.e;
        this.f = builder.f;
        this.g = builder.g;
        this.h = builder.h;
        this.i = builder.i;
        this.j = builder.j;
        this.k = builder.k;
        this.l = builder.l;
        this.m = builder.m;
        this.n = builder.n;
        this.o = builder.o;
    }

    public <T> ObjectFormatter<? super T> getObjectFormatter(T t) {
        ObjectFormatter<? super T> objectFormatter;
        if (this.n == null) {
            return null;
        }
        Class<?> superclass = t.getClass();
        do {
            objectFormatter = (ObjectFormatter) this.n.get(superclass);
            superclass = superclass.getSuperclass();
            if (objectFormatter != null) {
                break;
            }
        } while (superclass != null);
        return objectFormatter;
    }

    public boolean isLoggable(int i) {
        return i >= this.a;
    }
}
