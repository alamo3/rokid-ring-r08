package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AttrRelationalExpr extends AttrExpr {
    public final int b;

    public AttrRelationalExpr(String str, int i) {
        super(str);
        this.b = i;
    }

    public double getAttrValue() {
        return this.b;
    }

    public String toString(String str) {
        return "[" + super.toString() + str + "'" + this.b + "']";
    }
}
