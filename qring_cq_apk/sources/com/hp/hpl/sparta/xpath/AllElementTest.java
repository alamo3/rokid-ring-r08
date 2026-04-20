package com.hp.hpl.sparta.xpath;

import org.slf4j.Marker;

/* JADX INFO: loaded from: classes4.dex */
public class AllElementTest extends NodeTest {
    public static final AllElementTest a = new AllElementTest();

    private AllElementTest() {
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
        return Marker.ANY_MARKER;
    }
}
