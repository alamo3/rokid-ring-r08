package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public class AttrTest extends NodeTest {
    public final String a;

    public AttrTest(String str) {
        this.a = str;
    }

    @Override // com.hp.hpl.sparta.xpath.NodeTest
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public String getAttrName() {
        return this.a;
    }

    @Override // com.hp.hpl.sparta.xpath.NodeTest
    public boolean isStringValue() {
        return true;
    }

    public String toString() {
        return "@" + this.a;
    }
}
