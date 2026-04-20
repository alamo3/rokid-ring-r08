package org.slf4j.helpers;

/* JADX INFO: loaded from: classes5.dex */
public class FormattingTuple {
    public static FormattingTuple d = new FormattingTuple(null);
    public String a;
    public Throwable b;
    public Object[] c;

    public FormattingTuple(String str) {
        this(str, null, null);
    }

    public Object[] getArgArray() {
        return this.c;
    }

    public String getMessage() {
        return this.a;
    }

    public Throwable getThrowable() {
        return this.b;
    }

    public FormattingTuple(String str, Object[] objArr, Throwable th) {
        this.a = str;
        this.b = th;
        this.c = objArr;
    }
}
