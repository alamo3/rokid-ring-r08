package com.hp.hpl.sparta;

/* JADX INFO: loaded from: classes4.dex */
public interface ParseSource {
    public static final ParseLog a = new DefaultLog();
    public static final int b = 71;

    int getLineNumber();

    String getSystemId();

    String toString();
}
