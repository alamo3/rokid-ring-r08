package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public class TextExistsExpr extends BooleanExpr {
    public static final TextExistsExpr a = new TextExistsExpr();

    private TextExistsExpr() {
    }

    @Override // com.hp.hpl.sparta.xpath.BooleanExpr
    public void accept(BooleanExprVisitor booleanExprVisitor) throws XPathException {
        booleanExprVisitor.visit(this);
    }

    public String toString() {
        return "[text()]";
    }
}
