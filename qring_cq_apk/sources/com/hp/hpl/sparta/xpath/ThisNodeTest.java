package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public class ThisNodeTest extends NodeTest {
    public static final ThisNodeTest a = new ThisNodeTest();

    private ThisNodeTest() {
    }

    @Override // com.hp.hpl.sparta.xpath.NodeTest
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override // com.hp.hpl.sparta.xpath.NodeTest
    public boolean isStringValue() {
        return false;
    }

    public String toString() {
        return ".";
    }
}
