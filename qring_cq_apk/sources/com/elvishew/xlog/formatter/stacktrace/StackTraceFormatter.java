package com.elvishew.xlog.formatter.stacktrace;

import com.elvishew.xlog.formatter.Formatter;

/* JADX INFO: loaded from: classes3.dex */
public interface StackTraceFormatter extends Formatter<StackTraceElement[]> {
    @Override // com.elvishew.xlog.formatter.Formatter
    /* synthetic */ String format(StackTraceElement[] stackTraceElementArr);
}
