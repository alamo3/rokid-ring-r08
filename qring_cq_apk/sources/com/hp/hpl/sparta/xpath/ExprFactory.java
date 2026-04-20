package com.hp.hpl.sparta.xpath;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ExprFactory {
    public static BooleanExpr createExpr(XPath xPath, SimpleStreamTokenizer simpleStreamTokenizer) throws XPathException, IOException {
        int i;
        int i2;
        int i3 = simpleStreamTokenizer.a;
        if (i3 == -3) {
            if (!simpleStreamTokenizer.c.equals("text")) {
                throw new XPathException(xPath, "at beginning of expression", simpleStreamTokenizer, "text()");
            }
            if (simpleStreamTokenizer.nextToken() != 40) {
                throw new XPathException(xPath, "after text", simpleStreamTokenizer, "(");
            }
            if (simpleStreamTokenizer.nextToken() != 41) {
                throw new XPathException(xPath, "after text(", simpleStreamTokenizer, ")");
            }
            int iNextToken = simpleStreamTokenizer.nextToken();
            if (iNextToken != 33) {
                if (iNextToken != 61) {
                    return TextExistsExpr.a;
                }
                simpleStreamTokenizer.nextToken();
                int i4 = simpleStreamTokenizer.a;
                if (i4 != 34 && i4 != 39) {
                    throw new XPathException(xPath, "right hand side of equals", simpleStreamTokenizer, "quoted string");
                }
                String str = simpleStreamTokenizer.c;
                simpleStreamTokenizer.nextToken();
                return new TextEqualsExpr(str);
            }
            simpleStreamTokenizer.nextToken();
            if (simpleStreamTokenizer.a != 61) {
                throw new XPathException(xPath, "after !", simpleStreamTokenizer, "=");
            }
            simpleStreamTokenizer.nextToken();
            int i5 = simpleStreamTokenizer.a;
            if (i5 != 34 && i5 != 39) {
                throw new XPathException(xPath, "right hand side of !=", simpleStreamTokenizer, "quoted string");
            }
            String str2 = simpleStreamTokenizer.c;
            simpleStreamTokenizer.nextToken();
            return new TextNotEqualsExpr(str2);
        }
        if (i3 == -2) {
            int i6 = simpleStreamTokenizer.b;
            simpleStreamTokenizer.nextToken();
            return new PositionEqualsExpr(i6);
        }
        if (i3 != 64) {
            throw new XPathException(xPath, "at beginning of expression", simpleStreamTokenizer, "@, number, or text()");
        }
        if (simpleStreamTokenizer.nextToken() != -3) {
            throw new XPathException(xPath, "after @", simpleStreamTokenizer, "name");
        }
        String str3 = simpleStreamTokenizer.c;
        int iNextToken2 = simpleStreamTokenizer.nextToken();
        if (iNextToken2 == 33) {
            simpleStreamTokenizer.nextToken();
            if (simpleStreamTokenizer.a != 61) {
                throw new XPathException(xPath, "after !", simpleStreamTokenizer, "=");
            }
            simpleStreamTokenizer.nextToken();
            int i7 = simpleStreamTokenizer.a;
            if (i7 != 34 && i7 != 39) {
                throw new XPathException(xPath, "right hand side of !=", simpleStreamTokenizer, "quoted string");
            }
            String str4 = simpleStreamTokenizer.c;
            simpleStreamTokenizer.nextToken();
            return new AttrNotEqualsExpr(str3, str4);
        }
        switch (iNextToken2) {
            case 60:
                simpleStreamTokenizer.nextToken();
                int i8 = simpleStreamTokenizer.a;
                if (i8 == 34 || i8 == 39) {
                    i = Integer.parseInt(simpleStreamTokenizer.c);
                } else {
                    if (i8 != -2) {
                        throw new XPathException(xPath, "right hand side of less-than", simpleStreamTokenizer, "quoted string or number");
                    }
                    i = simpleStreamTokenizer.b;
                }
                simpleStreamTokenizer.nextToken();
                return new AttrLessExpr(str3, i);
            case 61:
                simpleStreamTokenizer.nextToken();
                int i9 = simpleStreamTokenizer.a;
                if (i9 != 34 && i9 != 39) {
                    throw new XPathException(xPath, "right hand side of equals", simpleStreamTokenizer, "quoted string");
                }
                String str5 = simpleStreamTokenizer.c;
                simpleStreamTokenizer.nextToken();
                return new AttrEqualsExpr(str3, str5);
            case 62:
                simpleStreamTokenizer.nextToken();
                int i10 = simpleStreamTokenizer.a;
                if (i10 == 34 || i10 == 39) {
                    i2 = Integer.parseInt(simpleStreamTokenizer.c);
                } else {
                    if (i10 != -2) {
                        throw new XPathException(xPath, "right hand side of greater-than", simpleStreamTokenizer, "quoted string or number");
                    }
                    i2 = simpleStreamTokenizer.b;
                }
                simpleStreamTokenizer.nextToken();
                return new AttrGreaterExpr(str3, i2);
            default:
                return new AttrExistsExpr(str3);
        }
    }
}
