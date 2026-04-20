package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public class TrueExpr extends BooleanExpr {
    public static final TrueExpr a = new TrueExpr();

    private TrueExpr() {
    }

    @Override // com.hp.hpl.sparta.xpath.BooleanExpr
    public void accept(BooleanExprVisitor booleanExprVisitor) {
        booleanExprVisitor.visit(this);
    }

    public String toString() {
        return "";
    }
}
