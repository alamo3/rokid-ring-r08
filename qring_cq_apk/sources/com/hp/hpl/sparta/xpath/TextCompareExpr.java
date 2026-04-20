package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TextCompareExpr extends BooleanExpr {
    public final String a;

    public TextCompareExpr(String str) {
        this.a = str;
    }

    public String getValue() {
        return this.a;
    }

    public String toString(String str) {
        return "[text()" + str + "'" + this.a + "']";
    }
}
