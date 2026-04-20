package androidx.constraintlayout.core.parser;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CLKey extends CLContainer {
    public static ArrayList i;

    static {
        ArrayList arrayList = new ArrayList();
        i = arrayList;
        arrayList.add("ConstraintSets");
        i.add("Variables");
        i.add("Generate");
        i.add("Transitions");
        i.add("KeyFrames");
        i.add("KeyAttributes");
        i.add("KeyPositions");
        i.add("KeyCycles");
    }

    public CLKey(char[] cArr) {
        super(cArr);
    }

    public static CLElement allocate(char[] cArr) {
        return new CLKey(cArr);
    }

    public String getName() {
        return content();
    }

    public CLElement getValue() {
        if (this.h.size() > 0) {
            return (CLElement) this.h.get(0);
        }
        return null;
    }

    public void set(CLElement cLElement) {
        if (this.h.size() > 0) {
            this.h.set(0, cLElement);
        } else {
            this.h.add(cLElement);
        }
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int i2, int i3) {
        StringBuilder sb = new StringBuilder(getDebugName());
        addIndent(sb, i2);
        String strContent = content();
        if (this.h.size() <= 0) {
            return strContent + ": <> ";
        }
        sb.append(strContent);
        sb.append(": ");
        if (i.contains(strContent)) {
            i3 = 3;
        }
        if (i3 > 0) {
            sb.append(((CLElement) this.h.get(0)).toFormattedJSON(i2, i3 - 1));
        } else {
            String json = ((CLElement) this.h.get(0)).toJSON();
            if (json.length() + i2 < CLElement.f) {
                sb.append(json);
            } else {
                sb.append(((CLElement) this.h.get(0)).toFormattedJSON(i2, i3 - 1));
            }
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        if (this.h.size() <= 0) {
            return getDebugName() + content() + ": <> ";
        }
        return getDebugName() + content() + ": " + ((CLElement) this.h.get(0)).toJSON();
    }

    public static CLElement allocate(String str, CLElement cLElement) {
        CLKey cLKey = new CLKey(str.toCharArray());
        cLKey.setStart(0L);
        cLKey.setEnd(str.length() - 1);
        cLKey.set(cLElement);
        return cLKey;
    }
}
