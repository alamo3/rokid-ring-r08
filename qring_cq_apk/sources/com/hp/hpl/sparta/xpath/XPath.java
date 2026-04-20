package com.hp.hpl.sparta.xpath;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;

/* JADX INFO: loaded from: classes4.dex */
public class XPath {
    public static Hashtable d = new Hashtable();
    public Stack a;
    public boolean b;
    public String c;

    private XPath(boolean z, Step[] stepArr) {
        this.a = new Stack();
        for (Step step : stepArr) {
            this.a.addElement(step);
        }
        this.b = z;
        this.c = null;
    }

    private String generateString() {
        StringBuffer stringBuffer = new StringBuffer();
        Enumeration enumerationElements = this.a.elements();
        boolean z = true;
        while (enumerationElements.hasMoreElements()) {
            Step step = (Step) enumerationElements.nextElement();
            if (!z || this.b) {
                stringBuffer.append('/');
                if (step.isMultiLevel()) {
                    stringBuffer.append('/');
                }
            }
            stringBuffer.append(step.toString());
            z = false;
        }
        return stringBuffer.toString();
    }

    public static XPath get(String str) throws XPathException {
        XPath xPath;
        synchronized (d) {
            try {
                xPath = (XPath) d.get(str);
                if (xPath == null) {
                    xPath = new XPath(str);
                    d.put(str, xPath);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xPath;
    }

    public Object clone() {
        int size = this.a.size();
        Step[] stepArr = new Step[size];
        Enumeration enumerationElements = this.a.elements();
        for (int i = 0; i < size; i++) {
            stepArr[i] = (Step) enumerationElements.nextElement();
        }
        return new XPath(this.b, stepArr);
    }

    public String getIndexingAttrName() throws XPathException {
        BooleanExpr predicate = ((Step) this.a.peek()).getPredicate();
        if (predicate instanceof AttrExistsExpr) {
            return ((AttrExistsExpr) predicate).getAttrName();
        }
        throw new XPathException(this, "has no indexing attribute name (must end with predicate of the form [@attrName]");
    }

    public String getIndexingAttrNameOfEquals() throws XPathException {
        BooleanExpr predicate = ((Step) this.a.peek()).getPredicate();
        if (predicate instanceof AttrEqualsExpr) {
            return ((AttrEqualsExpr) predicate).getAttrName();
        }
        return null;
    }

    public Enumeration getSteps() {
        return this.a.elements();
    }

    public boolean isAbsolute() {
        return this.b;
    }

    public boolean isStringValue() {
        return ((Step) this.a.peek()).isStringValue();
    }

    public String toString() {
        if (this.c == null) {
            this.c = generateString();
        }
        return this.c;
    }

    public static boolean isStringValue(String str) throws XPathException, IOException {
        return get(str).isStringValue();
    }

    private XPath(String str) throws XPathException {
        this(str, new InputStreamReader(new ByteArrayInputStream(str.getBytes())));
    }

    public static XPath get(boolean z, Step[] stepArr) {
        XPath xPath = new XPath(z, stepArr);
        String string = xPath.toString();
        synchronized (d) {
            try {
                XPath xPath2 = (XPath) d.get(string);
                if (xPath2 != null) {
                    return xPath2;
                }
                d.put(string, xPath);
                return xPath;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f A[Catch: IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:3:0x000a, B:5:0x002d, B:7:0x0035, B:12:0x0041, B:13:0x004b, B:15:0x004f, B:17:0x0055, B:19:0x005b, B:23:0x006a, B:24:0x0073, B:11:0x003e), top: B:27:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[Catch: IOException -> 0x003a, TryCatch #0 {IOException -> 0x003a, blocks: (B:3:0x000a, B:5:0x002d, B:7:0x0035, B:12:0x0041, B:13:0x004b, B:15:0x004f, B:17:0x0055, B:19:0x005b, B:23:0x006a, B:24:0x0073, B:11:0x003e), top: B:27:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066 A[EDGE_INSN: B:29:0x0066->B:20:0x0066 BREAK  A[LOOP:0: B:13:0x004b->B:19:0x005b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private XPath(java.lang.String r6, java.io.Reader r7) throws com.hp.hpl.sparta.xpath.XPathException {
        /*
            r5 = this;
            r5.<init>()
            java.util.Stack r0 = new java.util.Stack
            r0.<init>()
            r5.a = r0
            r5.c = r6     // Catch: java.io.IOException -> L3a
            com.hp.hpl.sparta.xpath.SimpleStreamTokenizer r6 = new com.hp.hpl.sparta.xpath.SimpleStreamTokenizer     // Catch: java.io.IOException -> L3a
            r6.<init>(r7)     // Catch: java.io.IOException -> L3a
            r7 = 47
            r6.ordinaryChar(r7)     // Catch: java.io.IOException -> L3a
            r0 = 46
            r6.ordinaryChar(r0)     // Catch: java.io.IOException -> L3a
            r0 = 58
            r6.wordChars(r0, r0)     // Catch: java.io.IOException -> L3a
            r0 = 95
            r6.wordChars(r0, r0)     // Catch: java.io.IOException -> L3a
            int r0 = r6.nextToken()     // Catch: java.io.IOException -> L3a
            r1 = 1
            r2 = 0
            if (r0 != r7) goto L3e
            r5.b = r1     // Catch: java.io.IOException -> L3a
            int r0 = r6.nextToken()     // Catch: java.io.IOException -> L3a
            if (r0 != r7) goto L3c
            r6.nextToken()     // Catch: java.io.IOException -> L3a
            r0 = r1
            goto L41
        L3a:
            r6 = move-exception
            goto L74
        L3c:
            r0 = r2
            goto L41
        L3e:
            r5.b = r2     // Catch: java.io.IOException -> L3a
            goto L3c
        L41:
            java.util.Stack r3 = r5.a     // Catch: java.io.IOException -> L3a
            com.hp.hpl.sparta.xpath.Step r4 = new com.hp.hpl.sparta.xpath.Step     // Catch: java.io.IOException -> L3a
            r4.<init>(r5, r0, r6)     // Catch: java.io.IOException -> L3a
            r3.push(r4)     // Catch: java.io.IOException -> L3a
        L4b:
            int r0 = r6.a     // Catch: java.io.IOException -> L3a
            if (r0 != r7) goto L66
            int r0 = r6.nextToken()     // Catch: java.io.IOException -> L3a
            if (r0 != r7) goto L5a
            r6.nextToken()     // Catch: java.io.IOException -> L3a
            r0 = r1
            goto L5b
        L5a:
            r0 = r2
        L5b:
            java.util.Stack r3 = r5.a     // Catch: java.io.IOException -> L3a
            com.hp.hpl.sparta.xpath.Step r4 = new com.hp.hpl.sparta.xpath.Step     // Catch: java.io.IOException -> L3a
            r4.<init>(r5, r0, r6)     // Catch: java.io.IOException -> L3a
            r3.push(r4)     // Catch: java.io.IOException -> L3a
            goto L4b
        L66:
            r7 = -1
            if (r0 != r7) goto L6a
            return
        L6a:
            com.hp.hpl.sparta.xpath.XPathException r7 = new com.hp.hpl.sparta.xpath.XPathException     // Catch: java.io.IOException -> L3a
            java.lang.String r0 = "at end of XPATH expression"
            java.lang.String r1 = "end of expression"
            r7.<init>(r5, r0, r6, r1)     // Catch: java.io.IOException -> L3a
            throw r7     // Catch: java.io.IOException -> L3a
        L74:
            com.hp.hpl.sparta.xpath.XPathException r7 = new com.hp.hpl.sparta.xpath.XPathException
            r7.<init>(r5, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hp.hpl.sparta.xpath.XPath.<init>(java.lang.String, java.io.Reader):void");
    }
}
