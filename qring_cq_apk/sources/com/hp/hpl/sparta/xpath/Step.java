package com.hp.hpl.sparta.xpath;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class Step {
    public static Step d = new Step(ThisNodeTest.a, TrueExpr.a);
    public final NodeTest a;
    public final BooleanExpr b;
    public final boolean c;

    public Step(NodeTest nodeTest, BooleanExpr booleanExpr) {
        this.a = nodeTest;
        this.b = booleanExpr;
        this.c = false;
    }

    public NodeTest getNodeTest() {
        return this.a;
    }

    public BooleanExpr getPredicate() {
        return this.b;
    }

    public boolean isMultiLevel() {
        return this.c;
    }

    public boolean isStringValue() {
        return this.a.isStringValue();
    }

    public String toString() {
        return this.a.toString() + this.b.toString();
    }

    public Step(XPath xPath, boolean z, SimpleStreamTokenizer simpleStreamTokenizer) throws XPathException, IOException {
        this.c = z;
        int i = simpleStreamTokenizer.a;
        if (i != -3) {
            if (i == 42) {
                this.a = AllElementTest.a;
            } else if (i != 46) {
                if (i == 64) {
                    if (simpleStreamTokenizer.nextToken() == -3) {
                        this.a = new AttrTest(simpleStreamTokenizer.c);
                    } else {
                        throw new XPathException(xPath, "after @ in node test", simpleStreamTokenizer, "name");
                    }
                } else {
                    throw new XPathException(xPath, "at begininning of step", simpleStreamTokenizer, "'.' or '*' or name");
                }
            } else if (simpleStreamTokenizer.nextToken() == 46) {
                this.a = ParentNodeTest.a;
            } else {
                simpleStreamTokenizer.pushBack();
                this.a = ThisNodeTest.a;
            }
        } else if (simpleStreamTokenizer.c.equals("text")) {
            if (simpleStreamTokenizer.nextToken() == 40 && simpleStreamTokenizer.nextToken() == 41) {
                this.a = TextTest.a;
            } else {
                throw new XPathException(xPath, "after text", simpleStreamTokenizer, "()");
            }
        } else {
            this.a = new ElementTest(simpleStreamTokenizer.c);
        }
        if (simpleStreamTokenizer.nextToken() == 91) {
            simpleStreamTokenizer.nextToken();
            this.b = ExprFactory.createExpr(xPath, simpleStreamTokenizer);
            if (simpleStreamTokenizer.a == 93) {
                simpleStreamTokenizer.nextToken();
                return;
            }
            throw new XPathException(xPath, "after predicate expression", simpleStreamTokenizer, "]");
        }
        this.b = TrueExpr.a;
    }
}
