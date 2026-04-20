package com.hp.hpl.sparta.xpath;

import com.hp.hpl.sparta.Sparta;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AttrCompareExpr extends AttrExpr {
    public final String b;

    public AttrCompareExpr(String str, String str2) {
        super(str);
        this.b = Sparta.intern(str2);
    }

    public String getAttrValue() {
        return this.b;
    }

    public String toString(String str) {
        return "[" + super.toString() + str + "'" + this.b + "']";
    }
}
