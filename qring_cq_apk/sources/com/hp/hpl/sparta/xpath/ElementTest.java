package com.hp.hpl.sparta.xpath;

import com.hp.hpl.sparta.Sparta;

/* JADX INFO: loaded from: classes4.dex */
public class ElementTest extends NodeTest {
    public final String a;

    public ElementTest(String str) {
        this.a = Sparta.intern(str);
    }

    @Override // com.hp.hpl.sparta.xpath.NodeTest
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public String getTagName() {
        return this.a;
    }

    @Override // com.hp.hpl.sparta.xpath.NodeTest
    public boolean isStringValue() {
        return false;
    }

    public String toString() {
        return this.a;
    }
}
