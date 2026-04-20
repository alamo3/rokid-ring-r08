package com.hp.hpl.sparta;

import com.hp.hpl.sparta.Sparta;
import com.hp.hpl.sparta.xpath.Step;
import com.hp.hpl.sparta.xpath.XPath;
import com.hp.hpl.sparta.xpath.XPathException;
import java.io.IOException;
import java.io.Writer;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public class Document extends Node {
    public static final Integer l = new Integer(1);
    public static final Enumeration m = new EmptyEnumeration();
    public Element g;
    public String h;
    public Sparta.Cache i;
    public Vector j;
    public final Hashtable k;

    public class Index implements Observer {
        public transient Sparta.Cache a = null;
        public final XPath b;
        public final String c;

        public Index(XPath xPath) throws XPathException {
            this.c = xPath.getIndexingAttrName();
            this.b = xPath;
            Document.this.addObserver(this);
        }

        private void regenerate() throws ParseException {
            try {
                this.a = Sparta.newCache();
                Enumeration resultEnumeration = Document.this.visitor(this.b, false).getResultEnumeration();
                while (resultEnumeration.hasMoreElements()) {
                    Element element = (Element) resultEnumeration.nextElement();
                    String attribute = element.getAttribute(this.c);
                    Vector vector = (Vector) this.a.get(attribute);
                    if (vector == null) {
                        vector = new Vector(1);
                        this.a.put(attribute, vector);
                    }
                    vector.addElement(element);
                }
            } catch (XPathException e) {
                throw new ParseException("XPath problem", e);
            }
        }

        public synchronized Enumeration get(String str) throws ParseException {
            Vector vector;
            try {
                if (this.a == null) {
                    regenerate();
                }
                vector = (Vector) this.a.get(str);
            } catch (Throwable th) {
                throw th;
            }
            return vector == null ? Document.m : vector.elements();
        }

        public synchronized int size() throws ParseException {
            try {
                if (this.a == null) {
                    regenerate();
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.a.size();
        }

        @Override // com.hp.hpl.sparta.Document.Observer
        public synchronized void update(Document document) {
            this.a = null;
        }
    }

    public interface Observer {
        void update(Document document);
    }

    public Document(String str) {
        this.g = null;
        this.i = Sparta.newCache();
        this.j = new Vector();
        this.k = null;
        this.h = str;
    }

    private XPathVisitor visitor(String str, boolean z) throws XPathException {
        if (str.charAt(0) != '/') {
            str = "/" + str;
        }
        return visitor(XPath.get(str), z);
    }

    public void addObserver(Observer observer) {
        this.j.addElement(observer);
    }

    @Override // com.hp.hpl.sparta.Node
    public Object clone() {
        Document document = new Document(this.h);
        document.g = (Element) this.g.clone();
        return document;
    }

    @Override // com.hp.hpl.sparta.Node
    public int computeHashCode() {
        return this.g.hashCode();
    }

    public void deleteObserver(Observer observer) {
        this.j.removeElement(observer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Document) {
            return this.g.equals(((Document) obj).g);
        }
        return false;
    }

    public Element getDocumentElement() {
        return this.g;
    }

    public String getSystemId() {
        return this.h;
    }

    public void monitor(XPath xPath) throws XPathException {
    }

    @Override // com.hp.hpl.sparta.Node
    public void notifyObservers() {
        Enumeration enumerationElements = this.j.elements();
        while (enumerationElements.hasMoreElements()) {
            ((Observer) enumerationElements.nextElement()).update(this);
        }
    }

    public void setDocumentElement(Element element) {
        this.g = element;
        element.setOwnerDocument(this);
        notifyObservers();
    }

    public void setSystemId(String str) {
        this.h = str;
        notifyObservers();
    }

    @Override // com.hp.hpl.sparta.Node
    public String toString() {
        return this.h;
    }

    @Override // com.hp.hpl.sparta.Node
    public void toXml(Writer writer) throws IOException {
        writer.write("<?xml version=\"1.0\" ?>\n");
        this.g.toXml(writer);
    }

    public boolean xpathEnsure(String str) throws ParseException {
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
            Enumeration steps2 = xPath.getSteps();
            Step step = (Step) steps2.nextElement();
            int i2 = i - 1;
            Step[] stepArr = new Step[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                stepArr[i3] = (Step) steps2.nextElement();
            }
            if (this.g == null) {
                setDocumentElement(makeMatching(null, step, str));
            } else {
                if (xpathSelectElement("/" + step) == null) {
                    throw new ParseException("Existing root element <" + this.g.getTagName() + "...> does not match first step \"" + step + "\" of \"" + str);
                }
            }
            if (i2 == 0) {
                return true;
            }
            return this.g.xpathEnsure(XPath.get(false, stepArr).toString());
        } catch (XPathException e) {
            throw new ParseException(str, e);
        }
    }

    public Index xpathGetIndex(String str) throws ParseException {
        try {
            Index index = (Index) this.i.get(str);
            if (index != null) {
                return index;
            }
            Index index2 = new Index(XPath.get(str));
            this.i.put(str, index2);
            return index2;
        } catch (XPathException e) {
            throw new ParseException("XPath problem", e);
        }
    }

    public boolean xpathHasIndex(String str) {
        return this.i.get(str) != null;
    }

    @Override // com.hp.hpl.sparta.Node
    public Element xpathSelectElement(String str) throws ParseException {
        try {
            if (str.charAt(0) != '/') {
                str = "/" + str;
            }
            XPath xPath = XPath.get(str);
            monitor(xPath);
            return visitor(xPath, false).getFirstResultElement();
        } catch (XPathException e) {
            throw new ParseException("XPath problem", e);
        }
    }

    @Override // com.hp.hpl.sparta.Node
    public Enumeration xpathSelectElements(String str) throws ParseException {
        try {
            if (str.charAt(0) != '/') {
                str = "/" + str;
            }
            XPath xPath = XPath.get(str);
            monitor(xPath);
            return visitor(xPath, false).getResultEnumeration();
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

    @Override // com.hp.hpl.sparta.Node
    public void toString(Writer writer) throws IOException {
        this.g.toString(writer);
    }

    public XPathVisitor visitor(XPath xPath, boolean z) throws XPathException {
        if (xPath.isStringValue() != z) {
            throw new XPathException(xPath, "\"" + xPath + "\" evaluates to " + (z ? "evaluates to element not string" : "evaluates to string not element"));
        }
        return new XPathVisitor(this, xPath);
    }

    public Document() {
        this.g = null;
        this.i = Sparta.newCache();
        this.j = new Vector();
        this.k = null;
        this.h = "MEMORY";
    }
}
