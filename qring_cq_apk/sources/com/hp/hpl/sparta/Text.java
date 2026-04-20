package com.hp.hpl.sparta;

import java.io.IOException;
import java.io.Writer;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes4.dex */
public class Text extends Node {
    public StringBuffer g;

    public Text(String str) {
        this.g = new StringBuffer(str);
    }

    public void appendData(String str) {
        this.g.append(str);
        notifyObservers();
    }

    @Override // com.hp.hpl.sparta.Node
    public Object clone() {
        return new Text(this.g.toString());
    }

    @Override // com.hp.hpl.sparta.Node
    public int computeHashCode() {
        return this.g.toString().hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Text) {
            return this.g.toString().equals(((Text) obj).g.toString());
        }
        return false;
    }

    public String getData() {
        return this.g.toString();
    }

    public void setData(String str) {
        this.g = new StringBuffer(str);
        notifyObservers();
    }

    @Override // com.hp.hpl.sparta.Node
    public void toString(Writer writer) throws IOException {
        writer.write(this.g.toString());
    }

    @Override // com.hp.hpl.sparta.Node
    public void toXml(Writer writer) throws IOException {
        String string = this.g.toString();
        if (string.length() < 50) {
            Node.htmlEncode(writer, string);
            return;
        }
        writer.write("<![CDATA[");
        writer.write(string);
        writer.write("]]>");
    }

    @Override // com.hp.hpl.sparta.Node
    public Element xpathSelectElement(String str) {
        throw new Error("Sorry, not implemented");
    }

    @Override // com.hp.hpl.sparta.Node
    public Enumeration xpathSelectElements(String str) {
        throw new Error("Sorry, not implemented");
    }

    @Override // com.hp.hpl.sparta.Node
    public String xpathSelectString(String str) {
        throw new Error("Sorry, not implemented");
    }

    @Override // com.hp.hpl.sparta.Node
    public Enumeration xpathSelectStrings(String str) {
        throw new Error("Sorry, not implemented");
    }

    public Text(char c) {
        StringBuffer stringBuffer = new StringBuffer();
        this.g = stringBuffer;
        stringBuffer.append(c);
    }

    public void appendData(char c) {
        this.g.append(c);
        notifyObservers();
    }

    public void appendData(char[] cArr, int i, int i2) {
        this.g.append(cArr, i, i2);
        notifyObservers();
    }
}
