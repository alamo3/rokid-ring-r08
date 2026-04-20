package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes4.dex */
public interface Visitor extends NodeTestVisitor, BooleanExprVisitor {
    @Override // com.hp.hpl.sparta.xpath.NodeTestVisitor
    /* synthetic */ void visit(AllElementTest allElementTest);

    /* synthetic */ void visit(AttrEqualsExpr attrEqualsExpr) throws XPathException;

    /* synthetic */ void visit(AttrExistsExpr attrExistsExpr) throws XPathException;

    /* synthetic */ void visit(AttrGreaterExpr attrGreaterExpr) throws XPathException;

    /* synthetic */ void visit(AttrLessExpr attrLessExpr) throws XPathException;

    /* synthetic */ void visit(AttrNotEqualsExpr attrNotEqualsExpr) throws XPathException;

    @Override // com.hp.hpl.sparta.xpath.NodeTestVisitor
    /* synthetic */ void visit(AttrTest attrTest);

    @Override // com.hp.hpl.sparta.xpath.NodeTestVisitor
    /* synthetic */ void visit(ElementTest elementTest);

    @Override // com.hp.hpl.sparta.xpath.NodeTestVisitor
    /* synthetic */ void visit(ParentNodeTest parentNodeTest) throws XPathException;

    /* synthetic */ void visit(PositionEqualsExpr positionEqualsExpr) throws XPathException;

    /* synthetic */ void visit(TextEqualsExpr textEqualsExpr) throws XPathException;

    /* synthetic */ void visit(TextExistsExpr textExistsExpr) throws XPathException;

    /* synthetic */ void visit(TextNotEqualsExpr textNotEqualsExpr) throws XPathException;

    @Override // com.hp.hpl.sparta.xpath.NodeTestVisitor
    /* synthetic */ void visit(TextTest textTest);

    @Override // com.hp.hpl.sparta.xpath.NodeTestVisitor
    /* synthetic */ void visit(ThisNodeTest thisNodeTest);

    /* synthetic */ void visit(TrueExpr trueExpr);
}
