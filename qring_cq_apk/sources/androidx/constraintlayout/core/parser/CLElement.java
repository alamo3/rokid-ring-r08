package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLElement {
    public static int f = 80;
    public static int g = 2;
    public final char[] a;
    public long b = -1;
    public long c = Long.MAX_VALUE;
    public CLContainer d;
    public int e;

    public CLElement(char[] cArr) {
        this.a = cArr;
    }

    public void addIndent(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
    }

    public String content() {
        String str = new String(this.a);
        long j = this.c;
        if (j != Long.MAX_VALUE) {
            long j2 = this.b;
            if (j >= j2) {
                return str.substring((int) j2, ((int) j) + 1);
            }
        }
        long j3 = this.b;
        return str.substring((int) j3, ((int) j3) + 1);
    }

    public CLElement getContainer() {
        return this.d;
    }

    public String getDebugName() {
        if (!CLParser.d) {
            return "";
        }
        return getStrClass() + " -> ";
    }

    public long getEnd() {
        return this.c;
    }

    public float getFloat() {
        if (this instanceof CLNumber) {
            return ((CLNumber) this).getFloat();
        }
        return Float.NaN;
    }

    public int getInt() {
        if (this instanceof CLNumber) {
            return ((CLNumber) this).getInt();
        }
        return 0;
    }

    public int getLine() {
        return this.e;
    }

    public long getStart() {
        return this.b;
    }

    public String getStrClass() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public boolean isDone() {
        return this.c != Long.MAX_VALUE;
    }

    public boolean isStarted() {
        return this.b > -1;
    }

    public boolean notStarted() {
        return this.b == -1;
    }

    public void setContainer(CLContainer cLContainer) {
        this.d = cLContainer;
    }

    public void setEnd(long j) {
        if (this.c != Long.MAX_VALUE) {
            return;
        }
        this.c = j;
        if (CLParser.d) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        CLContainer cLContainer = this.d;
        if (cLContainer != null) {
            cLContainer.add(this);
        }
    }

    public void setLine(int i) {
        this.e = i;
    }

    public void setStart(long j) {
        this.b = j;
    }

    public String toFormattedJSON(int i, int i2) {
        return "";
    }

    public String toJSON() {
        return "";
    }

    public String toString() {
        long j = this.b;
        long j2 = this.c;
        if (j > j2 || j2 == Long.MAX_VALUE) {
            return getClass() + " (INVALID, " + this.b + "-" + this.c + ")";
        }
        return getStrClass() + " (" + this.b + " : " + this.c + ") <<" + new String(this.a).substring((int) this.b, ((int) this.c) + 1) + ">>";
    }
}
