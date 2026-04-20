package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AttrExpr extends BooleanExpr {
    public final String a;

    public AttrExpr(String str) {
        this.a = str;
    }

    public String getAttrName() {
        return this.a;
    }

    public String toString() {
        return "@" + this.a;
    }
}
