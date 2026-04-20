package com.hp.hpl.sparta;

import com.hp.hpl.sparta.xpath.AttrEqualsExpr;
import com.hp.hpl.sparta.xpath.AttrExistsExpr;
import com.hp.hpl.sparta.xpath.AttrGreaterExpr;
import com.hp.hpl.sparta.xpath.AttrLessExpr;
import com.hp.hpl.sparta.xpath.AttrNotEqualsExpr;
import com.hp.hpl.sparta.xpath.BooleanExprVisitor;
import com.hp.hpl.sparta.xpath.ElementTest;
import com.hp.hpl.sparta.xpath.NodeTest;
import com.hp.hpl.sparta.xpath.PositionEqualsExpr;
import com.hp.hpl.sparta.xpath.Step;
import com.hp.hpl.sparta.xpath.TextEqualsExpr;
import com.hp.hpl.sparta.xpath.TextExistsExpr;
import com.hp.hpl.sparta.xpath.TextNotEqualsExpr;
import com.hp.hpl.sparta.xpath.TrueExpr;
import com.hp.hpl.sparta.xpath.XPath;
import com.hp.hpl.sparta.xpath.XPathException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Node {
    public Document a = null;
    public Element b = null;
    public Node c = null;
    public Node d = null;
    public Object e = null;
    public int f = 0;

    public static void htmlEncode(Writer writer, String str) throws IOException {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            String str2 = cCharAt >= 128 ? "&#" + ((int) cCharAt) + ";" : cCharAt != '\"' ? cCharAt != '<' ? cCharAt != '>' ? cCharAt != '&' ? cCharAt != '\'' ? null : "&#39;" : "&amp;" : "&gt;" : "&lt;" : "&quot;";
            if (str2 != null) {
                writer.write(str, i, i2 - i);
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
    }

    public abstract Object clone();

    public abstract int computeHashCode();

    public Object getAnnotation() {
        return this.e;
    }

    public Node getNextSibling() {
        return this.d;
    }

    public Document getOwnerDocument() {
        return this.a;
    }

    public Element getParentNode() {
        return this.b;
    }

    public Node getPreviousSibling() {
        return this.c;
    }

    public int hashCode() {
        if (this.f == 0) {
            this.f = computeHashCode();
        }
        return this.f;
    }

    public void insertAtEndOfLinkedList(Node node) {
        this.c = node;
        if (node != null) {
            node.d = this;
        }
    }

    public Element makeMatching(final Element element, Step step, final String str) throws XPathException, ParseException {
        NodeTest nodeTest = step.getNodeTest();
        if (nodeTest instanceof ElementTest) {
            final String tagName = ((ElementTest) nodeTest).getTagName();
            final Element element2 = new Element(tagName);
            step.getPredicate().accept(new BooleanExprVisitor() { // from class: com.hp.hpl.sparta.Node.1
                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(TrueExpr trueExpr) {
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(AttrExistsExpr attrExistsExpr) throws XPathException {
                    element2.setAttribute(attrExistsExpr.getAttrName(), "something");
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(AttrEqualsExpr attrEqualsExpr) throws XPathException {
                    element2.setAttribute(attrEqualsExpr.getAttrName(), attrEqualsExpr.getAttrValue());
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(AttrNotEqualsExpr attrNotEqualsExpr) throws XPathException {
                    element2.setAttribute(attrNotEqualsExpr.getAttrName(), "not " + attrNotEqualsExpr.getAttrValue());
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(AttrLessExpr attrLessExpr) throws XPathException {
                    element2.setAttribute(attrLessExpr.getAttrName(), Long.toString(Long.MIN_VALUE));
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(AttrGreaterExpr attrGreaterExpr) throws XPathException {
                    element2.setAttribute(attrGreaterExpr.getAttrName(), Long.toString(Long.MAX_VALUE));
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(TextExistsExpr textExistsExpr) throws XPathException {
                    element2.appendChild(new Text("something"));
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(TextEqualsExpr textEqualsExpr) throws XPathException {
                    element2.appendChild(new Text(textEqualsExpr.getValue()));
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(TextNotEqualsExpr textNotEqualsExpr) throws XPathException {
                    element2.appendChild(new Text("not " + textNotEqualsExpr.getValue()));
                }

                @Override // com.hp.hpl.sparta.xpath.BooleanExprVisitor
                public void visit(PositionEqualsExpr positionEqualsExpr) throws XPathException {
                    int position = positionEqualsExpr.getPosition();
                    if (element == null && position != 1) {
                        throw new XPathException(XPath.get(str), "Position of root node must be 1");
                    }
                    for (int i = 1; i < position; i++) {
                        element.appendChild(new Element(tagName));
                    }
                }
            });
            return element2;
        }
        throw new ParseException("\"" + nodeTest + "\" in \"" + str + "\" is not an element test");
    }

    public void notifyObservers() {
        this.f = 0;
        Document document = this.a;
        if (document != null) {
            document.notifyObservers();
        }
    }

    public void removeFromLinkedList() {
        Node node = this.c;
        if (node != null) {
            node.d = this.d;
        }
        Node node2 = this.d;
        if (node2 != null) {
            node2.c = node;
        }
        this.d = null;
        this.c = null;
    }

    public void replaceInLinkedList(Node node) {
        Node node2 = this.c;
        if (node2 != null) {
            node2.d = node;
        }
        Node node3 = this.d;
        if (node3 != null) {
            node3.c = node;
        }
        node.d = node3;
        node.c = this.c;
        this.d = null;
        this.c = null;
    }

    public void setAnnotation(Object obj) {
        this.e = obj;
    }

    public void setOwnerDocument(Document document) {
        this.a = document;
    }

    public void setParentNode(Element element) {
        this.b = element;
    }

    public String toString() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream);
            toString(outputStreamWriter);
            outputStreamWriter.flush();
            return new String(byteArrayOutputStream.toByteArray());
        } catch (IOException unused) {
            return super.toString();
        }
    }

    public abstract void toString(Writer writer) throws IOException;

    public String toXml() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream);
        toXml(outputStreamWriter);
        outputStreamWriter.flush();
        return new String(byteArrayOutputStream.toByteArray());
    }

    public abstract void toXml(Writer writer) throws IOException;

    public abstract Element xpathSelectElement(String str) throws ParseException;

    public abstract Enumeration xpathSelectElements(String str) throws ParseException;

    public abstract String xpathSelectString(String str) throws ParseException;

    public abstract Enumeration xpathSelectStrings(String str) throws ParseException;

    public boolean xpathSetStrings(String str, String str2) throws ParseException {
        try {
            int iLastIndexOf = str.lastIndexOf(47);
            int i = iLastIndexOf + 1;
            if (!str.substring(i).equals("text()") && str.charAt(i) != '@') {
                throw new ParseException("Last step of Xpath expression \"" + str + "\" is not \"text()\" and does not start with a '@'. It starts with a '" + str.charAt(i) + "'");
            }
            boolean z = false;
            String strSubstring = str.substring(0, iLastIndexOf);
            if (str.charAt(i) == '@') {
                String strSubstring2 = str.substring(iLastIndexOf + 2);
                if (strSubstring2.length() == 0) {
                    throw new ParseException("Xpath expression \"" + str + "\" specifies zero-length attribute name\"");
                }
                Enumeration enumerationXpathSelectElements = xpathSelectElements(strSubstring);
                while (enumerationXpathSelectElements.hasMoreElements()) {
                    Element element = (Element) enumerationXpathSelectElements.nextElement();
                    if (!str2.equals(element.getAttribute(strSubstring2))) {
                        element.setAttribute(strSubstring2, str2);
                        z = true;
                    }
                }
                return z;
            }
            Enumeration enumerationXpathSelectElements2 = xpathSelectElements(strSubstring);
            boolean zHasMoreElements = enumerationXpathSelectElements2.hasMoreElements();
            while (enumerationXpathSelectElements2.hasMoreElements()) {
                Element element2 = (Element) enumerationXpathSelectElements2.nextElement();
                Vector vector = new Vector();
                for (Node firstChild = element2.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                    if (firstChild instanceof Text) {
                        vector.addElement((Text) firstChild);
                    }
                }
                if (vector.size() == 0) {
                    Text text = new Text(str2);
                    if (text.getData().length() > 0) {
                        element2.appendChild(text);
                        zHasMoreElements = true;
                    }
                } else {
                    Text text2 = (Text) vector.elementAt(0);
                    if (!text2.getData().equals(str2)) {
                        vector.removeElementAt(0);
                        text2.setData(str2);
                        zHasMoreElements = true;
                    }
                    int i2 = 0;
                    while (i2 < vector.size()) {
                        element2.removeChild((Text) vector.elementAt(i2));
                        i2++;
                        zHasMoreElements = true;
                    }
                }
            }
            return zHasMoreElements;
        } catch (DOMException e) {
            throw new Error("Assertion failed " + e);
        } catch (IndexOutOfBoundsException unused) {
            throw new ParseException("Xpath expression \"" + str + "\" is not in the form \"xpathExpression/@attributeName\"");
        }
    }
}
