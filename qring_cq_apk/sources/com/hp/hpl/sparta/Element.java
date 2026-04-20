package com.hp.hpl.sparta;

import com.hp.hpl.sparta.xpath.Step;
import com.hp.hpl.sparta.xpath.XPath;
import com.hp.hpl.sparta.xpath.XPathException;
import java.io.IOException;
import java.io.Writer;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public class Element extends Node {
    public Node g;
    public Node h;
    public Hashtable i;
    public Vector j;
    public String k;

    public Element(String str) {
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.k = Sparta.intern(str);
    }

    private void checkInvariant() {
    }

    private boolean removeChildNoChecking(Node node) {
        for (Node nextSibling = this.g; nextSibling != null; nextSibling = nextSibling.getNextSibling()) {
            if (nextSibling.equals(node)) {
                if (this.g == nextSibling) {
                    this.g = nextSibling.getNextSibling();
                }
                if (this.h == nextSibling) {
                    this.h = nextSibling.getPreviousSibling();
                }
                nextSibling.removeFromLinkedList();
                nextSibling.setParentNode(null);
                nextSibling.setOwnerDocument(null);
                return true;
            }
        }
        return false;
    }

    private void replaceChild_(Node node, Node node2) throws DOMException {
        for (Node nextSibling = this.g; nextSibling != null; nextSibling = nextSibling.getNextSibling()) {
            if (nextSibling == node2) {
                if (this.g == node2) {
                    this.g = node;
                }
                if (this.h == node2) {
                    this.h = node;
                }
                node2.replaceInLinkedList(node);
                node.setParentNode(this);
                node2.setParentNode(null);
                return;
            }
        }
        throw new DOMException((short) 8, "Cannot find " + node2 + " in " + this);
    }

    private XPathVisitor visitor(String str, boolean z) throws XPathException {
        XPath xPath = XPath.get(str);
        if (xPath.isStringValue() == z) {
            return new XPathVisitor(this, xPath);
        }
        throw new XPathException(xPath, "\"" + xPath + "\" evaluates to " + (z ? "evaluates to element not string" : "evaluates to string not element"));
    }

    public void appendChild(Node node) {
        if (!canHaveAsDescendent(node)) {
            node = (Element) node.clone();
        }
        appendChildNoChecking(node);
        notifyObservers();
    }

    public void appendChildNoChecking(Node node) {
        Element parentNode = node.getParentNode();
        if (parentNode != null) {
            parentNode.removeChildNoChecking(node);
        }
        node.insertAtEndOfLinkedList(this.h);
        if (this.g == null) {
            this.g = node;
        }
        node.setParentNode(this);
        this.h = node;
        node.setOwnerDocument(getOwnerDocument());
    }

    public boolean canHaveAsDescendent(Node node) {
        if (node == this) {
            return false;
        }
        Element parentNode = getParentNode();
        if (parentNode == null) {
            return true;
        }
        return parentNode.canHaveAsDescendent(node);
    }

    @Override // com.hp.hpl.sparta.Node
    public Object clone() {
        return cloneElement(true);
    }

    public Element cloneElement(boolean z) {
        Element element = new Element(this.k);
        Vector vector = this.j;
        if (vector != null) {
            Enumeration enumerationElements = vector.elements();
            while (enumerationElements.hasMoreElements()) {
                String str = (String) enumerationElements.nextElement();
                element.setAttribute(str, (String) this.i.get(str));
            }
        }
        if (z) {
            for (Node nextSibling = this.g; nextSibling != null; nextSibling = nextSibling.getNextSibling()) {
                element.appendChild((Node) nextSibling.clone());
            }
        }
        return element;
    }

    public Element cloneShallow() {
        return cloneElement(false);
    }

    @Override // com.hp.hpl.sparta.Node
    public int computeHashCode() {
        int iHashCode = this.k.hashCode();
        Hashtable hashtable = this.i;
        if (hashtable != null) {
            Enumeration enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                String str = (String) enumerationKeys.nextElement();
                iHashCode = (((iHashCode * 31) + str.hashCode()) * 31) + ((String) this.i.get(str)).hashCode();
            }
        }
        for (Node nextSibling = this.g; nextSibling != null; nextSibling = nextSibling.getNextSibling()) {
            iHashCode = (iHashCode * 31) + nextSibling.hashCode();
        }
        return iHashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Element)) {
            return false;
        }
        Element element = (Element) obj;
        if (!this.k.equals(element.k)) {
            return false;
        }
        Hashtable hashtable = this.i;
        int size = hashtable == null ? 0 : hashtable.size();
        Hashtable hashtable2 = element.i;
        if (size != (hashtable2 == null ? 0 : hashtable2.size())) {
            return false;
        }
        Hashtable hashtable3 = this.i;
        if (hashtable3 != null) {
            Enumeration enumerationKeys = hashtable3.keys();
            while (enumerationKeys.hasMoreElements()) {
                String str = (String) enumerationKeys.nextElement();
                if (!((String) this.i.get(str)).equals((String) element.i.get(str))) {
                    return false;
                }
            }
        }
        Node nextSibling = this.g;
        Node nextSibling2 = element.g;
        while (nextSibling != null) {
            if (!nextSibling.equals(nextSibling2)) {
                return false;
            }
            nextSibling = nextSibling.getNextSibling();
            nextSibling2 = nextSibling2.getNextSibling();
        }
        return true;
    }

    public String getAttribute(String str) {
        Hashtable hashtable = this.i;
        if (hashtable == null) {
            return null;
        }
        return (String) hashtable.get(str);
    }

    public Enumeration getAttributeNames() {
        Vector vector = this.j;
        return vector == null ? Document.m : vector.elements();
    }

    public Node getFirstChild() {
        return this.g;
    }

    public Node getLastChild() {
        return this.h;
    }

    public String getTagName() {
        return this.k;
    }

    public void removeAttribute(String str) {
        Hashtable hashtable = this.i;
        if (hashtable == null) {
            return;
        }
        hashtable.remove(str);
        this.j.removeElement(str);
        notifyObservers();
    }

    public void removeChild(Node node) throws DOMException {
        if (removeChildNoChecking(node)) {
            notifyObservers();
            return;
        }
        throw new DOMException((short) 8, "Cannot find " + node + " in " + this);
    }

    public void replaceChild(Element element, Node node) throws DOMException {
        replaceChild_(element, node);
        notifyObservers();
    }

    public void setAttribute(String str, String str2) {
        if (this.i == null) {
            this.i = new Hashtable();
            this.j = new Vector();
        }
        if (this.i.get(str) == null) {
            this.j.addElement(str);
        }
        this.i.put(str, str2);
        notifyObservers();
    }

    public void setTagName(String str) {
        this.k = Sparta.intern(str);
        notifyObservers();
    }

    @Override // com.hp.hpl.sparta.Node
    public void toString(Writer writer) throws IOException {
        for (Node nextSibling = this.g; nextSibling != null; nextSibling = nextSibling.getNextSibling()) {
            nextSibling.toString(writer);
        }
    }

    @Override // com.hp.hpl.sparta.Node
    public void toXml(Writer writer) throws IOException {
        writer.write("<" + this.k);
        Vector vector = this.j;
        if (vector != null) {
            Enumeration enumerationElements = vector.elements();
            while (enumerationElements.hasMoreElements()) {
                String str = (String) enumerationElements.nextElement();
                String str2 = (String) this.i.get(str);
                writer.write(" " + str + "=\"");
                Node.htmlEncode(writer, str2);
                writer.write("\"");
            }
        }
        if (this.g == null) {
            writer.write("/>");
            return;
        }
        writer.write(">");
        for (Node nextSibling = this.g; nextSibling != null; nextSibling = nextSibling.getNextSibling()) {
            nextSibling.toXml(writer);
        }
        writer.write("</" + this.k + ">");
    }

    public boolean xpathEnsure(String str) throws ParseException {
        Element elementXpathSelectElement;
        try {
            if (xpathSelectElement(str) != null) {
                return false;
            }
            XPath xPath = XPath.get(str);
            Enumeration steps = xPath.getSteps();
            int i = 0;
            while (steps.hasMoreElements()) {
                steps.nextElement();
                i++;
            }
            int i2 = i - 1;
            Step[] stepArr = new Step[i2];
            Enumeration steps2 = xPath.getSteps();
            for (int i3 = 0; i3 < i2; i3++) {
                stepArr[i3] = (Step) steps2.nextElement();
            }
            Step step = (Step) steps2.nextElement();
            if (i2 == 0) {
                elementXpathSelectElement = this;
            } else {
                String string = XPath.get(xPath.isAbsolute(), stepArr).toString();
                xpathEnsure(string.toString());
                elementXpathSelectElement = xpathSelectElement(string);
            }
            elementXpathSelectElement.appendChildNoChecking(makeMatching(elementXpathSelectElement, step, str));
            return true;
        } catch (XPathException e) {
            throw new ParseException(str, e);
        }
    }

    @Override // com.hp.hpl.sparta.Node
    public Element xpathSelectElement(String str) throws ParseException {
        try {
            return visitor(str, false).getFirstResultElement();
        } catch (XPathException e) {
            throw new ParseException("XPath problem", e);
        }
    }

    @Override // com.hp.hpl.sparta.Node
    public Enumeration xpathSelectElements(String str) throws ParseException {
        try {
            return visitor(str, false).getResultEnumeration();
        } catch (XPathException e) {
            throw new ParseException("XPath problem", e);
        }
    }

    @Override // com.hp.hpl.sparta.Node
    public String xpathSelectString(String str) throws ParseException {
        try {
            return visitor(str, true).getFirstResultString();
        } catch (XPathException e) {
            throw new ParseException("XPath problem", e);
        }
    }

    @Override // com.hp.hpl.sparta.Node
    public Enumeration xpathSelectStrings(String str) throws ParseException {
        try {
            return visitor(str, true).getResultEnumeration();
        } catch (XPathException e) {
            throw new ParseException("XPath problem", e);
        }
    }

    public void replaceChild(Text text, Node node) throws DOMException {
        replaceChild_(text, node);
        notifyObservers();
    }

    public Element() {
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
    }
}
