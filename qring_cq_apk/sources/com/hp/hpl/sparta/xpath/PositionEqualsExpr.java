package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public class PositionEqualsExpr extends BooleanExpr {
    public final int a;

    public PositionEqualsExpr(int i) {
        this.a = i;
    }

    @Override // com.hp.hpl.sparta.xpath.BooleanExpr
    public void accept(BooleanExprVisitor booleanExprVisitor) throws XPathException {
        booleanExprVisitor.visit(this);
    }

    public int getPosition() {
        return this.a;
    }

    public String toString() {
        return "[" + this.a + "]";
    }
}
