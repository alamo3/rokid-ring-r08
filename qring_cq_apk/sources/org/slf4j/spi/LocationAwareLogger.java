package org.slf4j.spi;

import org.slf4j.Logger;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes5.dex */
public interface LocationAwareLogger extends Logger {
    @Override // org.slf4j.Logger
    /* synthetic */ void debug(String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(Marker marker, String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void debug(Marker marker, String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(Marker marker, String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void error(Marker marker, String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ String getName();

    @Override // org.slf4j.Logger
    /* synthetic */ void info(String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(Marker marker, String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void info(Marker marker, String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isDebugEnabled();

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isDebugEnabled(Marker marker);

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isErrorEnabled();

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isErrorEnabled(Marker marker);

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isInfoEnabled();

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isInfoEnabled(Marker marker);

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isTraceEnabled();

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isTraceEnabled(Marker marker);

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isWarnEnabled();

    @Override // org.slf4j.Logger
    /* synthetic */ boolean isWarnEnabled(Marker marker);

    void log(Marker marker, String str, int i, String str2, Object[] objArr, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(Marker marker, String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void trace(Marker marker, String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(String str, Object... objArr);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(Marker marker, String str);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(Marker marker, String str, Object obj);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(Marker marker, String str, Object obj, Object obj2);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(Marker marker, String str, Throwable th);

    @Override // org.slf4j.Logger
    /* synthetic */ void warn(Marker marker, String str, Object... objArr);
}
