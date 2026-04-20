package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes5.dex */
abstract class NamedLoggerBase implements Logger, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    protected String name;

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(String str, Object... objArr);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(Marker marker, String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void debug(Marker marker, String str, Object... objArr);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(String str, Object... objArr);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(Marker marker, String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void error(Marker marker, String str, Object... objArr);

    @Override // org.slf4j.Logger
    public String getName() {
        return this.name;
    }

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(String str, Object... objArr);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(Marker marker, String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void info(Marker marker, String str, Object... objArr);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isDebugEnabled();

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isDebugEnabled(Marker marker);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isErrorEnabled(Marker marker);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isInfoEnabled(Marker marker);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isTraceEnabled(Marker marker);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isWarnEnabled();

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ boolean isWarnEnabled(Marker marker);

    public Object readResolve() throws ObjectStreamException {
        return LoggerFactory.getLogger(getName());
    }

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(String str, Object... objArr);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(Marker marker, String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void trace(Marker marker, String str, Object... objArr);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(String str, Object... objArr);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(Marker marker, String str);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    public abstract /* synthetic */ void warn(Marker marker, String str, Object... objArr);
}
