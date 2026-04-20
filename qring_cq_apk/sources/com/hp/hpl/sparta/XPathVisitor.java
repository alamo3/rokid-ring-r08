package com.hp.hpl.sparta;

import com.hp.hpl.sparta.xpath.AllElementTest;
import com.hp.hpl.sparta.xpath.AttrEqualsExpr;
import com.hp.hpl.sparta.xpath.AttrExistsExpr;
import com.hp.hpl.sparta.xpath.AttrGreaterExpr;
import com.hp.hpl.sparta.xpath.AttrLessExpr;
import com.hp.hpl.sparta.xpath.AttrNotEqualsExpr;
import com.hp.hpl.sparta.xpath.AttrTest;
import com.hp.hpl.sparta.xpath.BooleanExpr;
import com.hp.hpl.sparta.xpath.ElementTest;
import com.hp.hpl.sparta.xpath.ParentNodeTest;
import com.hp.hpl.sparta.xpath.PositionEqualsExpr;
import com.hp.hpl.sparta.xpath.Step;
import com.hp.hpl.sparta.xpath.TextEqualsExpr;
import com.hp.hpl.sparta.xpath.TextExistsExpr;
import com.hp.hpl.sparta.xpath.TextNotEqualsExpr;
import com.hp.hpl.sparta.xpath.TextTest;
import com.hp.hpl.sparta.xpath.ThisNodeTest;
import com.hp.hpl.sparta.xpath.TrueExpr;
import com.hp.hpl.sparta.xpath.Visitor;
import com.hp.hpl.sparta.xpath.XPath;
import com.hp.hpl.sparta.xpath.XPathException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
class XPathVisitor implements Visitor {
    public static final Boolean i = new Boolean(true);
    public static final Boolean j = new Boolean(false);
    public final NodeListWithPosition a;
    public Vector b;
    public Enumeration c;
    public Object d;
    public final BooleanStack e;
    public Node f;
    public boolean g;
    public XPath h;

    public static class BooleanStack {
        public Item a;

        public static class Item {
            public final Boolean a;
            public final Item b;

            public Item(Boolean bool, Item item) {
                this.a = bool;
                this.b = item;
            }
        }

        private BooleanStack() {
            this.a = null;
        }

        public Boolean pop() {
            Item item = this.a;
            Boolean bool = item.a;
            this.a = item.b;
            return bool;
        }

        public void push(Boolean bool) {
            this.a = new Item(bool, this.a);
        }
    }

    private XPathVisitor(XPath xPath, Node node) throws XPathException {
        this.a = new NodeListWithPosition();
        this.b = new Vector();
        this.c = null;
        this.d = null;
        this.e = new BooleanStack();
        this.h = xPath;
        this.f = node;
        Vector vector = new Vector(1);
        this.b = vector;
        vector.addElement(this.f);
        Enumeration steps = xPath.getSteps();
        while (steps.hasMoreElements()) {
            Step step = (Step) steps.nextElement();
            this.g = step.isMultiLevel();
            this.c = null;
            step.getNodeTest().accept(this);
            this.c = this.a.iterator();
            this.b.removeAllElements();
            BooleanExpr predicate = step.getPredicate();
            while (this.c.hasMoreElements()) {
                this.d = this.c.nextElement();
                predicate.accept(this);
                if (this.e.pop().booleanValue()) {
                    this.b.addElement(this.d);
                }
            }
        }
    }

    private void accumulateElements(Document document) {
        Element documentElement = document.getDocumentElement();
        this.a.add(documentElement, 1);
        if (this.g) {
            accumulateElements(documentElement);
        }
    }

    private void accumulateMatchingElements(Document document, String str) {
        Element documentElement = document.getDocumentElement();
        if (documentElement == null) {
            return;
        }
        if (documentElement.getTagName() == str) {
            this.a.add(documentElement, 1);
        }
        if (this.g) {
            accumulateMatchingElements(documentElement, str);
        }
    }

    public Element getFirstResultElement() {
        if (this.b.size() == 0) {
            return null;
        }
        return (Element) this.b.elementAt(0);
    }

    public String getFirstResultString() {
        if (this.b.size() == 0) {
            return null;
        }
        return this.b.elementAt(0).toString();
    }

    public Enumeration getResultEnumeration() {
        return this.b.elements();
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.NodeTestVisitor
    public void visit(ThisNodeTest thisNodeTest) {
        this.a.removeAllElements();
        this.a.add(this.f, 1);
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.NodeTestVisitor
    public void visit(ParentNodeTest parentNodeTest) throws XPathException {
        this.a.removeAllElements();
        Element parentNode = this.f.getParentNode();
        if (parentNode != null) {
            this.a.add(parentNode, 1);
            return;
        }
        throw new XPathException(this.h, "Illegal attempt to apply \"..\" to node with no parent.");
    }

    private void accumulateElements(Element element) {
        int i2 = 0;
        for (Node firstChild = element.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild instanceof Element) {
                i2++;
                this.a.add(firstChild, i2);
                if (this.g) {
                    accumulateElements((Element) firstChild);
                }
            }
        }
    }

    private void accumulateMatchingElements(Element element, String str) {
        int i2 = 0;
        for (Node firstChild = element.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild instanceof Element) {
                Element element2 = (Element) firstChild;
                if (element2.getTagName() == str) {
                    i2++;
                    this.a.add(element2, i2);
                }
                if (this.g) {
                    accumulateMatchingElements(element2, str);
                }
            }
        }
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.NodeTestVisitor
    public void visit(AllElementTest allElementTest) {
        Vector vector = this.b;
        this.a.removeAllElements();
        Enumeration enumerationElements = vector.elements();
        while (enumerationElements.hasMoreElements()) {
            Object objNextElement = enumerationElements.nextElement();
            if (objNextElement instanceof Element) {
                accumulateElements((Element) objNextElement);
            } else if (objNextElement instanceof Document) {
                accumulateElements((Document) objNextElement);
            }
        }
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.NodeTestVisitor
    public void visit(TextTest textTest) {
        Vector vector = this.b;
        this.a.removeAllElements();
        Enumeration enumerationElements = vector.elements();
        while (enumerationElements.hasMoreElements()) {
            Object objNextElement = enumerationElements.nextElement();
            if (objNextElement instanceof Element) {
                for (Node firstChild = ((Element) objNextElement).getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                    if (firstChild instanceof Text) {
                        this.a.add(((Text) firstChild).getData());
                    }
                }
            }
        }
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.NodeTestVisitor
    public void visit(ElementTest elementTest) {
        String tagName = elementTest.getTagName();
        Vector vector = this.b;
        int size = vector.size();
        this.a.removeAllElements();
        for (int i2 = 0; i2 < size; i2++) {
            Object objElementAt = vector.elementAt(i2);
            if (objElementAt instanceof Element) {
                accumulateMatchingElements((Element) objElementAt, tagName);
            } else if (objElementAt instanceof Document) {
                accumulateMatchingElements((Document) objElementAt, tagName);
            }
        }
    }

    public XPathVisitor(Element element, XPath xPath) throws XPathException {
        this(xPath, element);
        if (xPath.isAbsolute()) {
            throw new XPathException(xPath, "Cannot use element as context node for absolute xpath");
        }
    }

    public XPathVisitor(Document document, XPath xPath) throws XPathException {
        this(xPath, document);
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.NodeTestVisitor
    public void visit(AttrTest attrTest) {
        String attribute;
        Vector vector = this.b;
        this.a.removeAllElements();
        Enumeration enumerationElements = vector.elements();
        while (enumerationElements.hasMoreElements()) {
            Node node = (Node) enumerationElements.nextElement();
            if ((node instanceof Element) && (attribute = ((Element) node).getAttribute(attrTest.getAttrName())) != null) {
                this.a.add(attribute);
            }
        }
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(TrueExpr trueExpr) {
        this.e.push(i);
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(AttrExistsExpr attrExistsExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            String attribute = ((Element) obj).getAttribute(attrExistsExpr.getAttrName());
            this.e.push(attribute != null && attribute.length() > 0 ? i : j);
            return;
        }
        throw new XPathException(this.h, "Cannot test attribute of document");
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(AttrEqualsExpr attrEqualsExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            this.e.push(attrEqualsExpr.getAttrValue().equals(((Element) obj).getAttribute(attrEqualsExpr.getAttrName())) ? i : j);
            return;
        }
        throw new XPathException(this.h, "Cannot test attribute of document");
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(AttrNotEqualsExpr attrNotEqualsExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            this.e.push(!attrNotEqualsExpr.getAttrValue().equals(((Element) obj).getAttribute(attrNotEqualsExpr.getAttrName())) ? i : j);
            return;
        }
        throw new XPathException(this.h, "Cannot test attribute of document");
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(AttrLessExpr attrLessExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            this.e.push((((double) Long.parseLong(((Element) obj).getAttribute(attrLessExpr.getAttrName()))) > attrLessExpr.getAttrValue() ? 1 : (((double) Long.parseLong(((Element) obj).getAttribute(attrLessExpr.getAttrName()))) == attrLessExpr.getAttrValue() ? 0 : -1)) < 0 ? i : j);
            return;
        }
        throw new XPathException(this.h, "Cannot test attribute of document");
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(AttrGreaterExpr attrGreaterExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            this.e.push((((double) Long.parseLong(((Element) obj).getAttribute(attrGreaterExpr.getAttrName()))) > attrGreaterExpr.getAttrValue() ? 1 : (((double) Long.parseLong(((Element) obj).getAttribute(attrGreaterExpr.getAttrName()))) == attrGreaterExpr.getAttrValue() ? 0 : -1)) > 0 ? i : j);
            return;
        }
        throw new XPathException(this.h, "Cannot test attribute of document");
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(TextExistsExpr textExistsExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            for (Node firstChild = ((Element) obj).getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                if (firstChild instanceof Text) {
                    this.e.push(i);
                    return;
                }
            }
            this.e.push(j);
            return;
        }
        throw new XPathException(this.h, "Cannot test attribute of document");
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(TextEqualsExpr textEqualsExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            for (Node firstChild = ((Element) obj).getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                if ((firstChild instanceof Text) && ((Text) firstChild).getData().equals(textEqualsExpr.getValue())) {
                    this.e.push(i);
                    return;
                }
            }
            this.e.push(j);
            return;
        }
        throw new XPathException(this.h, "Cannot test attribute of document");
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(TextNotEqualsExpr textNotEqualsExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            for (Node firstChild = ((Element) obj).getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                if ((firstChild instanceof Text) && !((Text) firstChild).getData().equals(textNotEqualsExpr.getValue())) {
                    this.e.push(i);
                    return;
                }
            }
            this.e.push(j);
            return;
        }
        throw new XPathException(this.h, "Cannot test attribute of document");
    }

    @Override // com.hp.hpl.sparta.xpath.Visitor, com.hp.hpl.sparta.xpath.BooleanExprVisitor
    public void visit(PositionEqualsExpr positionEqualsExpr) throws XPathException {
        Object obj = this.d;
        if (obj instanceof Element) {
            this.e.push(this.a.position((Element) obj) == positionEqualsExpr.getPosition() ? i : j);
            return;
        }
        throw new XPathException(this.h, "Cannot test position of document");
    }
}
