package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLKey;
import androidx.constraintlayout.core.parser.CLNumber;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.Transition;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class WidgetFrame {
    public static float u = Float.NaN;
    public ConstraintWidget a;
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public int r;
    public final HashMap s;
    public String t;

    public WidgetFrame() {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = Float.NaN;
        this.g = Float.NaN;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = 0;
        this.s = new HashMap();
        this.t = null;
    }

    private static void add(StringBuilder sb, String str, int i) {
        sb.append(str);
        sb.append(": ");
        sb.append(i);
        sb.append(",\n");
    }

    public static void interpolate(int i, int i2, WidgetFrame widgetFrame, WidgetFrame widgetFrame2, WidgetFrame widgetFrame3, Transition transition, float f) {
        int i3;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        int i6;
        float f5;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f6 = 100.0f * f;
        int i13 = (int) f6;
        int i14 = widgetFrame2.b;
        int i15 = widgetFrame2.c;
        int i16 = widgetFrame3.b;
        int i17 = widgetFrame3.c;
        int i18 = widgetFrame2.d - i14;
        int i19 = widgetFrame2.e - i15;
        int i20 = widgetFrame3.d - i16;
        int i21 = widgetFrame3.e - i17;
        float f7 = widgetFrame2.p;
        float f8 = widgetFrame3.p;
        if (widgetFrame2.r == 8) {
            i15 = (int) (i15 - (i21 / 2.0f));
            i5 = (int) (i14 - (i20 / 2.0f));
            if (Float.isNaN(f7)) {
                i4 = i21;
                i3 = i20;
                f2 = 0.0f;
            } else {
                f2 = f7;
                i3 = i20;
                i4 = i21;
            }
        } else {
            i3 = i18;
            f2 = f7;
            i4 = i19;
            i5 = i14;
        }
        if (widgetFrame3.r == 8) {
            i16 = (int) (i16 - (i3 / 2.0f));
            i17 = (int) (i17 - (i4 / 2.0f));
            i20 = i3;
            i21 = i4;
            if (Float.isNaN(f8)) {
                f8 = 0.0f;
            }
        }
        if (Float.isNaN(f2) && !Float.isNaN(f8)) {
            f2 = 1.0f;
        }
        if (!Float.isNaN(f2) && Float.isNaN(f8)) {
            f8 = 1.0f;
        }
        if (widgetFrame2.r == 4) {
            f4 = f8;
            f3 = 0.0f;
        } else {
            f3 = f2;
            f4 = f8;
        }
        float f9 = widgetFrame3.r == 4 ? 0.0f : f4;
        if (widgetFrame.a == null || !transition.hasPositionKeyframes()) {
            i6 = i15;
            f5 = f;
            i7 = i5;
            i8 = i16;
        } else {
            Transition.KeyPosition keyPositionFindPreviousPosition = transition.findPreviousPosition(widgetFrame.a.o, i13);
            i6 = i15;
            Transition.KeyPosition keyPositionFindNextPosition = transition.findNextPosition(widgetFrame.a.o, i13);
            if (keyPositionFindPreviousPosition == keyPositionFindNextPosition) {
                keyPositionFindNextPosition = null;
            }
            if (keyPositionFindPreviousPosition != null) {
                i5 = (int) (keyPositionFindPreviousPosition.d * i);
                i10 = i16;
                i9 = i2;
                i6 = (int) (keyPositionFindPreviousPosition.e * i9);
                i11 = keyPositionFindPreviousPosition.a;
            } else {
                i9 = i2;
                i10 = i16;
                i11 = 0;
            }
            i7 = i5;
            if (keyPositionFindNextPosition != null) {
                i8 = (int) (keyPositionFindNextPosition.d * i);
                i17 = (int) (keyPositionFindNextPosition.e * i9);
                i12 = keyPositionFindNextPosition.a;
            } else {
                i12 = 100;
                i8 = i10;
            }
            f5 = (f6 - i11) / (i12 - i11);
        }
        int i22 = i6;
        widgetFrame.a = widgetFrame2.a;
        int i23 = (int) (i7 + ((i8 - i7) * f5));
        widgetFrame.b = i23;
        int i24 = (int) (i22 + (f5 * (i17 - i22)));
        widgetFrame.c = i24;
        float f10 = 1.0f - f;
        widgetFrame.d = i23 + ((int) ((i3 * f10) + (i20 * f)));
        widgetFrame.e = i24 + ((int) ((f10 * i4) + (i21 * f)));
        widgetFrame.f = interpolate(widgetFrame2.f, widgetFrame3.f, 0.5f, f);
        widgetFrame.g = interpolate(widgetFrame2.g, widgetFrame3.g, 0.5f, f);
        widgetFrame.h = interpolate(widgetFrame2.h, widgetFrame3.h, 0.0f, f);
        widgetFrame.i = interpolate(widgetFrame2.i, widgetFrame3.i, 0.0f, f);
        widgetFrame.j = interpolate(widgetFrame2.j, widgetFrame3.j, 0.0f, f);
        widgetFrame.n = interpolate(widgetFrame2.n, widgetFrame3.n, 1.0f, f);
        widgetFrame.o = interpolate(widgetFrame2.o, widgetFrame3.o, 1.0f, f);
        widgetFrame.k = interpolate(widgetFrame2.k, widgetFrame3.k, 0.0f, f);
        widgetFrame.l = interpolate(widgetFrame2.l, widgetFrame3.l, 0.0f, f);
        widgetFrame.m = interpolate(widgetFrame2.m, widgetFrame3.m, 0.0f, f);
        widgetFrame.p = interpolate(f3, f9, 1.0f, f);
        Set<String> setKeySet = widgetFrame3.s.keySet();
        widgetFrame.s.clear();
        for (String str : setKeySet) {
            if (widgetFrame2.s.containsKey(str)) {
                CustomVariable customVariable = (CustomVariable) widgetFrame2.s.get(str);
                CustomVariable customVariable2 = (CustomVariable) widgetFrame3.s.get(str);
                CustomVariable customVariable3 = new CustomVariable(customVariable);
                widgetFrame.s.put(str, customVariable3);
                if (customVariable.numberOfInterpolatedValues() == 1) {
                    customVariable3.setValue(Float.valueOf(interpolate(customVariable.getValueToInterpolate(), customVariable2.getValueToInterpolate(), 0.0f, f)));
                } else {
                    int iNumberOfInterpolatedValues = customVariable.numberOfInterpolatedValues();
                    float[] fArr = new float[iNumberOfInterpolatedValues];
                    float[] fArr2 = new float[iNumberOfInterpolatedValues];
                    customVariable.getValuesToInterpolate(fArr);
                    customVariable2.getValuesToInterpolate(fArr2);
                    for (int i25 = 0; i25 < iNumberOfInterpolatedValues; i25++) {
                        fArr[i25] = interpolate(fArr[i25], fArr2[i25], 0.0f, f);
                        customVariable3.setValue(fArr);
                    }
                }
            }
        }
    }

    private void serializeAnchor(StringBuilder sb, ConstraintAnchor.Type type) {
        ConstraintAnchor anchor = this.a.getAnchor(type);
        if (anchor == null || anchor.f == null) {
            return;
        }
        sb.append("Anchor");
        sb.append(type.name());
        sb.append(": ['");
        String str = anchor.f.getOwner().o;
        if (str == null) {
            str = "#PARENT";
        }
        sb.append(str);
        sb.append("', '");
        sb.append(anchor.f.getType().name());
        sb.append("', '");
        sb.append(anchor.g);
        sb.append("'],\n");
    }

    public void addCustomColor(String str, int i) {
        setCustomAttribute(str, 902, i);
    }

    public void addCustomFloat(String str, float f) {
        setCustomAttribute(str, 901, f);
    }

    public float centerX() {
        return this.b + ((this.d - r0) / 2.0f);
    }

    public float centerY() {
        return this.c + ((this.e - r0) / 2.0f);
    }

    public CustomVariable getCustomAttribute(String str) {
        return (CustomVariable) this.s.get(str);
    }

    public Set<String> getCustomAttributeNames() {
        return this.s.keySet();
    }

    public int getCustomColor(String str) {
        if (this.s.containsKey(str)) {
            return ((CustomVariable) this.s.get(str)).getColorValue();
        }
        return -21880;
    }

    public float getCustomFloat(String str) {
        if (this.s.containsKey(str)) {
            return ((CustomVariable) this.s.get(str)).getFloatValue();
        }
        return Float.NaN;
    }

    public String getId() {
        ConstraintWidget constraintWidget = this.a;
        return constraintWidget == null ? "unknown" : constraintWidget.o;
    }

    public int height() {
        return Math.max(0, this.e - this.c);
    }

    public boolean isDefaultTransform() {
        return Float.isNaN(this.h) && Float.isNaN(this.i) && Float.isNaN(this.j) && Float.isNaN(this.k) && Float.isNaN(this.l) && Float.isNaN(this.m) && Float.isNaN(this.n) && Float.isNaN(this.o) && Float.isNaN(this.p);
    }

    public void logv(String str) {
        String str2;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str3 = (".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName()) + " " + (hashCode() % 1000);
        if (this.a != null) {
            str2 = str3 + "/" + (this.a.hashCode() % 1000);
        } else {
            str2 = str3 + "/NULL";
        }
        System.out.println(str2 + " " + str);
    }

    public void parseCustom(CLElement cLElement) throws CLParsingException {
        CLObject cLObject = (CLObject) cLElement;
        int size = cLObject.size();
        for (int i = 0; i < size; i++) {
            CLKey cLKey = (CLKey) cLObject.get(i);
            cLKey.content();
            CLElement value = cLKey.getValue();
            String strContent = value.content();
            if (strContent.matches("#[0-9a-fA-F]+")) {
                setCustomAttribute(cLKey.content(), 902, Integer.parseInt(strContent.substring(1), 16));
            } else if (value instanceof CLNumber) {
                setCustomAttribute(cLKey.content(), 901, value.getFloat());
            } else {
                setCustomAttribute(cLKey.content(), 903, strContent);
            }
        }
    }

    public void printCustomAttributes() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str = (".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName()) + " " + (hashCode() % 1000);
        String str2 = this.a != null ? str + "/" + (this.a.hashCode() % 1000) + " " : str + "/NULL ";
        HashMap map = this.s;
        if (map != null) {
            for (String str3 : map.keySet()) {
                System.out.println(str2 + ((CustomVariable) this.s.get(str3)).toString());
            }
        }
    }

    public StringBuilder serialize(StringBuilder sb) {
        return serialize(sb, false);
    }

    public void setCustomAttribute(String str, int i, float f) {
        if (this.s.containsKey(str)) {
            ((CustomVariable) this.s.get(str)).setFloatValue(f);
        } else {
            this.s.put(str, new CustomVariable(str, i, f));
        }
    }

    public void setCustomValue(CustomAttribute customAttribute, float[] fArr) {
    }

    public boolean setValue(String str, CLElement cLElement) throws CLParsingException {
        str.hashCode();
        switch (str) {
            case "phone_orientation":
                u = cLElement.getFloat();
                return true;
            case "bottom":
                this.e = cLElement.getInt();
                return true;
            case "custom":
                parseCustom(cLElement);
                return true;
            case "rotationX":
                this.h = cLElement.getFloat();
                return true;
            case "rotationY":
                this.i = cLElement.getFloat();
                return true;
            case "rotationZ":
                this.j = cLElement.getFloat();
                return true;
            case "translationX":
                this.k = cLElement.getFloat();
                return true;
            case "translationY":
                this.l = cLElement.getFloat();
                return true;
            case "translationZ":
                this.m = cLElement.getFloat();
                return true;
            case "pivotX":
                this.f = cLElement.getFloat();
                return true;
            case "pivotY":
                this.g = cLElement.getFloat();
                return true;
            case "scaleX":
                this.n = cLElement.getFloat();
                return true;
            case "scaleY":
                this.o = cLElement.getFloat();
                return true;
            case "top":
                this.c = cLElement.getInt();
                return true;
            case "left":
                this.b = cLElement.getInt();
                return true;
            case "alpha":
                this.p = cLElement.getFloat();
                return true;
            case "right":
                this.d = cLElement.getInt();
                return true;
            case "interpolatedPos":
                this.q = cLElement.getFloat();
                return true;
            default:
                return false;
        }
    }

    public WidgetFrame update() {
        ConstraintWidget constraintWidget = this.a;
        if (constraintWidget != null) {
            this.b = constraintWidget.getLeft();
            this.c = this.a.getTop();
            this.d = this.a.getRight();
            this.e = this.a.getBottom();
            updateAttributes(this.a.n);
        }
        return this;
    }

    public void updateAttributes(WidgetFrame widgetFrame) {
        this.f = widgetFrame.f;
        this.g = widgetFrame.g;
        this.h = widgetFrame.h;
        this.i = widgetFrame.i;
        this.j = widgetFrame.j;
        this.k = widgetFrame.k;
        this.l = widgetFrame.l;
        this.m = widgetFrame.m;
        this.n = widgetFrame.n;
        this.o = widgetFrame.o;
        this.p = widgetFrame.p;
        this.r = widgetFrame.r;
        this.s.clear();
        for (CustomVariable customVariable : widgetFrame.s.values()) {
            this.s.put(customVariable.getName(), customVariable.copy());
        }
    }

    public int width() {
        return Math.max(0, this.d - this.b);
    }

    public StringBuilder serialize(StringBuilder sb, boolean z) {
        sb.append("{\n");
        add(sb, "left", this.b);
        add(sb, "top", this.c);
        add(sb, "right", this.d);
        add(sb, "bottom", this.e);
        add(sb, "pivotX", this.f);
        add(sb, "pivotY", this.g);
        add(sb, "rotationX", this.h);
        add(sb, "rotationY", this.i);
        add(sb, "rotationZ", this.j);
        add(sb, "translationX", this.k);
        add(sb, "translationY", this.l);
        add(sb, "translationZ", this.m);
        add(sb, "scaleX", this.n);
        add(sb, "scaleY", this.o);
        add(sb, "alpha", this.p);
        add(sb, "visibility", this.r);
        add(sb, "interpolatedPos", this.q);
        if (this.a != null) {
            for (ConstraintAnchor.Type type : ConstraintAnchor.Type.values()) {
                serializeAnchor(sb, type);
            }
        }
        if (z) {
            add(sb, "phone_orientation", u);
        }
        if (z) {
            add(sb, "phone_orientation", u);
        }
        if (this.s.size() != 0) {
            sb.append("custom : {\n");
            for (String str : this.s.keySet()) {
                CustomVariable customVariable = (CustomVariable) this.s.get(str);
                sb.append(str);
                sb.append(": ");
                switch (customVariable.getType()) {
                    case 900:
                        sb.append(customVariable.getIntegerValue());
                        sb.append(",\n");
                        break;
                    case 901:
                    case 905:
                        sb.append(customVariable.getFloatValue());
                        sb.append(",\n");
                        break;
                    case 902:
                        sb.append("'");
                        sb.append(CustomVariable.colorString(customVariable.getIntegerValue()));
                        sb.append("',\n");
                        break;
                    case 903:
                        sb.append("'");
                        sb.append(customVariable.getStringValue());
                        sb.append("',\n");
                        break;
                    case 904:
                        sb.append("'");
                        sb.append(customVariable.getBooleanValue());
                        sb.append("',\n");
                        break;
                }
            }
            sb.append("}\n");
        }
        sb.append("}\n");
        return sb;
    }

    public void setCustomAttribute(String str, int i, int i2) {
        if (this.s.containsKey(str)) {
            ((CustomVariable) this.s.get(str)).setIntValue(i2);
        } else {
            this.s.put(str, new CustomVariable(str, i, i2));
        }
    }

    private static void add(StringBuilder sb, String str, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        sb.append(str);
        sb.append(": ");
        sb.append(f);
        sb.append(",\n");
    }

    public void setCustomAttribute(String str, int i, boolean z) {
        if (this.s.containsKey(str)) {
            ((CustomVariable) this.s.get(str)).setBooleanValue(z);
        } else {
            this.s.put(str, new CustomVariable(str, i, z));
        }
    }

    public WidgetFrame update(ConstraintWidget constraintWidget) {
        if (constraintWidget == null) {
            return this;
        }
        this.a = constraintWidget;
        update();
        return this;
    }

    public void setCustomAttribute(String str, int i, String str2) {
        if (this.s.containsKey(str)) {
            ((CustomVariable) this.s.get(str)).setStringValue(str2);
        } else {
            this.s.put(str, new CustomVariable(str, i, str2));
        }
    }

    public WidgetFrame(ConstraintWidget constraintWidget) {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = Float.NaN;
        this.g = Float.NaN;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = 0;
        this.s = new HashMap();
        this.t = null;
        this.a = constraintWidget;
    }

    public WidgetFrame(WidgetFrame widgetFrame) {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = Float.NaN;
        this.g = Float.NaN;
        this.h = Float.NaN;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = Float.NaN;
        this.o = Float.NaN;
        this.p = Float.NaN;
        this.q = Float.NaN;
        this.r = 0;
        this.s = new HashMap();
        this.t = null;
        this.a = widgetFrame.a;
        this.b = widgetFrame.b;
        this.c = widgetFrame.c;
        this.d = widgetFrame.d;
        this.e = widgetFrame.e;
        updateAttributes(widgetFrame);
    }

    private static float interpolate(float f, float f2, float f3, float f4) {
        boolean zIsNaN = Float.isNaN(f);
        boolean zIsNaN2 = Float.isNaN(f2);
        if (zIsNaN && zIsNaN2) {
            return Float.NaN;
        }
        if (zIsNaN) {
            f = f3;
        }
        if (zIsNaN2) {
            f2 = f3;
        }
        return f + (f4 * (f2 - f));
    }
}
