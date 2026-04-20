package com.hp.hpl.sparta;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
class NodeListWithPosition {
    public static final Integer c = new Integer(1);
    public static final Integer d = new Integer(2);
    public static final Integer e = new Integer(3);
    public static final Integer f = new Integer(4);
    public static final Integer g = new Integer(5);
    public static final Integer h = new Integer(6);
    public static final Integer i = new Integer(7);
    public static final Integer j = new Integer(8);
    public static final Integer k = new Integer(9);
    public static final Integer l = new Integer(10);
    public final Vector a = new Vector();
    public Hashtable b = new Hashtable();

    private static Integer identity(Node node) {
        return new Integer(System.identityHashCode(node));
    }

    public void add(String str) {
        this.a.addElement(str);
    }

    public Enumeration iterator() {
        return this.a.elements();
    }

    public int position(Node node) {
        return ((Integer) this.b.get(identity(node))).intValue();
    }

    public void removeAllElements() {
        this.a.removeAllElements();
        this.b.clear();
    }

    public String toString() {
        try {
            StringBuffer stringBuffer = new StringBuffer("{ ");
            Enumeration enumerationElements = this.a.elements();
            while (enumerationElements.hasMoreElements()) {
                Object objNextElement = enumerationElements.nextElement();
                if (objNextElement instanceof String) {
                    stringBuffer.append("String(" + objNextElement + ") ");
                } else {
                    Node node = (Node) objNextElement;
                    stringBuffer.append("Node(" + node.toXml() + ")[" + this.b.get(identity(node)) + "] ");
                }
            }
            stringBuffer.append("}");
            return stringBuffer.toString();
        } catch (IOException e2) {
            return e2.toString();
        }
    }

    public void add(Node node, int i2) {
        Integer num;
        this.a.addElement(node);
        switch (i2) {
            case 1:
                num = c;
                break;
            case 2:
                num = d;
                break;
            case 3:
                num = e;
                break;
            case 4:
                num = f;
                break;
            case 5:
                num = g;
                break;
            case 6:
                num = h;
                break;
            case 7:
                num = i;
                break;
            case 8:
                num = j;
                break;
            case 9:
                num = k;
                break;
            case 10:
                num = l;
                break;
            default:
                num = new Integer(i2);
                break;
        }
        this.b.put(identity(node), num);
    }
}
