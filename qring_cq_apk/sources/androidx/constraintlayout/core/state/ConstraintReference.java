package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.helpers.Facade;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintReference implements Reference {
    public Object a;
    public float a0;
    public final State b;
    public float b0;
    public Dimension d0;
    public Dimension e0;
    public Object f0;
    public ConstraintWidget g0;
    public HashMap h0;
    public HashMap i0;
    public String c = null;
    public Facade d = null;
    public int e = 0;
    public int f = 0;
    public float g = -1.0f;
    public float h = -1.0f;
    public float i = 0.5f;
    public float j = 0.5f;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public int u = 0;
    public int v = 0;
    public int w = 0;
    public int x = 0;
    public float y = Float.NaN;
    public float z = Float.NaN;
    public float A = Float.NaN;
    public float B = Float.NaN;
    public float C = Float.NaN;
    public float D = Float.NaN;
    public float E = Float.NaN;
    public float F = Float.NaN;
    public float G = Float.NaN;
    public float H = Float.NaN;
    public float I = Float.NaN;
    public int J = 0;
    public Object K = null;
    public Object L = null;
    public Object M = null;
    public Object N = null;
    public Object O = null;
    public Object P = null;
    public Object Q = null;
    public Object R = null;
    public Object S = null;
    public Object T = null;
    public Object U = null;
    public Object V = null;
    public Object W = null;
    public Object X = null;
    public Object Y = null;
    public Object Z = null;
    public State.Constraint c0 = null;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.ConstraintReference$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.Constraint.values().length];
            a = iArr;
            try {
                iArr[State.Constraint.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[State.Constraint.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[State.Constraint.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[State.Constraint.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[State.Constraint.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[State.Constraint.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[State.Constraint.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[State.Constraint.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[State.Constraint.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[State.Constraint.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[State.Constraint.BOTTOM_TO_TOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[State.Constraint.BOTTOM_TO_BOTTOM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[State.Constraint.BASELINE_TO_BOTTOM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[State.Constraint.BASELINE_TO_TOP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[State.Constraint.BASELINE_TO_BASELINE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[State.Constraint.CIRCULAR_CONSTRAINT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[State.Constraint.CENTER_HORIZONTALLY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[State.Constraint.CENTER_VERTICALLY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    public interface ConstraintReferenceFactory {
        ConstraintReference create(State state);
    }

    public static class IncorrectConstraintException extends Exception {
        private final ArrayList<String> mErrors;

        public IncorrectConstraintException(ArrayList<String> arrayList) {
            this.mErrors = arrayList;
        }

        public ArrayList<String> getErrors() {
            return this.mErrors;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.mErrors.toString();
        }
    }

    public ConstraintReference(State state) {
        Object obj = Dimension.j;
        this.d0 = Dimension.Fixed(obj);
        this.e0 = Dimension.Fixed(obj);
        this.h0 = new HashMap();
        this.i0 = new HashMap();
        this.b = state;
    }

    private void applyConnection(ConstraintWidget constraintWidget, Object obj, State.Constraint constraint) {
        ConstraintWidget target = getTarget(obj);
        if (target == null) {
        }
        int[] iArr = AnonymousClass1.a;
        int i = iArr[constraint.ordinal()];
        switch (iArr[constraint.ordinal()]) {
            case 1:
                ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
                constraintWidget.getAnchor(type).connect(target.getAnchor(type), this.k, this.q, false);
                break;
            case 2:
                constraintWidget.getAnchor(ConstraintAnchor.Type.LEFT).connect(target.getAnchor(ConstraintAnchor.Type.RIGHT), this.k, this.q, false);
                break;
            case 3:
                constraintWidget.getAnchor(ConstraintAnchor.Type.RIGHT).connect(target.getAnchor(ConstraintAnchor.Type.LEFT), this.l, this.r, false);
                break;
            case 4:
                ConstraintAnchor.Type type2 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.getAnchor(type2).connect(target.getAnchor(type2), this.l, this.r, false);
                break;
            case 5:
                ConstraintAnchor.Type type3 = ConstraintAnchor.Type.LEFT;
                constraintWidget.getAnchor(type3).connect(target.getAnchor(type3), this.m, this.s, false);
                break;
            case 6:
                constraintWidget.getAnchor(ConstraintAnchor.Type.LEFT).connect(target.getAnchor(ConstraintAnchor.Type.RIGHT), this.m, this.s, false);
                break;
            case 7:
                constraintWidget.getAnchor(ConstraintAnchor.Type.RIGHT).connect(target.getAnchor(ConstraintAnchor.Type.LEFT), this.n, this.t, false);
                break;
            case 8:
                ConstraintAnchor.Type type4 = ConstraintAnchor.Type.RIGHT;
                constraintWidget.getAnchor(type4).connect(target.getAnchor(type4), this.n, this.t, false);
                break;
            case 9:
                ConstraintAnchor.Type type5 = ConstraintAnchor.Type.TOP;
                constraintWidget.getAnchor(type5).connect(target.getAnchor(type5), this.o, this.u, false);
                break;
            case 10:
                constraintWidget.getAnchor(ConstraintAnchor.Type.TOP).connect(target.getAnchor(ConstraintAnchor.Type.BOTTOM), this.o, this.u, false);
                break;
            case 11:
                constraintWidget.getAnchor(ConstraintAnchor.Type.BOTTOM).connect(target.getAnchor(ConstraintAnchor.Type.TOP), this.p, this.v, false);
                break;
            case 12:
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.BOTTOM;
                constraintWidget.getAnchor(type6).connect(target.getAnchor(type6), this.p, this.v, false);
                break;
            case 13:
                constraintWidget.immediateConnect(ConstraintAnchor.Type.BASELINE, target, ConstraintAnchor.Type.BOTTOM, this.w, this.x);
                break;
            case 14:
                constraintWidget.immediateConnect(ConstraintAnchor.Type.BASELINE, target, ConstraintAnchor.Type.TOP, this.w, this.x);
                break;
            case 15:
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.BASELINE;
                constraintWidget.immediateConnect(type7, target, type7, this.w, this.x);
                break;
            case 16:
                constraintWidget.connectCircularConstraint(target, this.a0, (int) this.b0);
                break;
        }
    }

    private void dereference() {
        this.K = get(this.K);
        this.L = get(this.L);
        this.M = get(this.M);
        this.N = get(this.N);
        this.O = get(this.O);
        this.P = get(this.P);
        this.Q = get(this.Q);
        this.R = get(this.R);
        this.S = get(this.S);
        this.T = get(this.T);
        this.U = get(this.U);
        this.V = get(this.V);
        this.W = get(this.W);
        this.X = get(this.X);
        this.Y = get(this.Y);
    }

    private Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof ConstraintReference) ? this.b.reference(obj) : obj;
    }

    private ConstraintWidget getTarget(Object obj) {
        if (obj instanceof Reference) {
            return ((Reference) obj).getConstraintWidget();
        }
        return null;
    }

    public void addCustomColor(String str, int i) {
        this.h0.put(str, Integer.valueOf(i));
    }

    public void addCustomFloat(String str, float f) {
        if (this.i0 == null) {
            this.i0 = new HashMap();
        }
        this.i0.put(str, Float.valueOf(f));
    }

    public ConstraintReference alpha(float f) {
        this.G = f;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public void apply() {
        if (this.g0 == null) {
            return;
        }
        Facade facade = this.d;
        if (facade != null) {
            facade.apply();
        }
        this.d0.apply(this.b, this.g0, 0);
        this.e0.apply(this.b, this.g0, 1);
        dereference();
        applyConnection(this.g0, this.K, State.Constraint.LEFT_TO_LEFT);
        applyConnection(this.g0, this.L, State.Constraint.LEFT_TO_RIGHT);
        applyConnection(this.g0, this.M, State.Constraint.RIGHT_TO_LEFT);
        applyConnection(this.g0, this.N, State.Constraint.RIGHT_TO_RIGHT);
        applyConnection(this.g0, this.O, State.Constraint.START_TO_START);
        applyConnection(this.g0, this.P, State.Constraint.START_TO_END);
        applyConnection(this.g0, this.Q, State.Constraint.END_TO_START);
        applyConnection(this.g0, this.R, State.Constraint.END_TO_END);
        applyConnection(this.g0, this.S, State.Constraint.TOP_TO_TOP);
        applyConnection(this.g0, this.T, State.Constraint.TOP_TO_BOTTOM);
        applyConnection(this.g0, this.U, State.Constraint.BOTTOM_TO_TOP);
        applyConnection(this.g0, this.V, State.Constraint.BOTTOM_TO_BOTTOM);
        applyConnection(this.g0, this.W, State.Constraint.BASELINE_TO_BASELINE);
        applyConnection(this.g0, this.X, State.Constraint.BASELINE_TO_TOP);
        applyConnection(this.g0, this.Y, State.Constraint.BASELINE_TO_BOTTOM);
        applyConnection(this.g0, this.Z, State.Constraint.CIRCULAR_CONSTRAINT);
        int i = this.e;
        if (i != 0) {
            this.g0.setHorizontalChainStyle(i);
        }
        int i2 = this.f;
        if (i2 != 0) {
            this.g0.setVerticalChainStyle(i2);
        }
        float f = this.g;
        if (f != -1.0f) {
            this.g0.setHorizontalWeight(f);
        }
        float f2 = this.h;
        if (f2 != -1.0f) {
            this.g0.setVerticalWeight(f2);
        }
        this.g0.setHorizontalBiasPercent(this.i);
        this.g0.setVerticalBiasPercent(this.j);
        ConstraintWidget constraintWidget = this.g0;
        WidgetFrame widgetFrame = constraintWidget.n;
        widgetFrame.f = this.y;
        widgetFrame.g = this.z;
        widgetFrame.h = this.A;
        widgetFrame.i = this.B;
        widgetFrame.j = this.C;
        widgetFrame.k = this.D;
        widgetFrame.l = this.E;
        widgetFrame.m = this.F;
        widgetFrame.n = this.H;
        widgetFrame.o = this.I;
        widgetFrame.p = this.G;
        int i3 = this.J;
        widgetFrame.r = i3;
        constraintWidget.setVisibility(i3);
        HashMap map = this.h0;
        if (map != null) {
            for (String str : map.keySet()) {
                this.g0.n.setCustomAttribute(str, 902, ((Integer) this.h0.get(str)).intValue());
            }
        }
        HashMap map2 = this.i0;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                this.g0.n.setCustomAttribute(str2, 901, ((Float) this.i0.get(str2)).floatValue());
            }
        }
    }

    public ConstraintReference baseline() {
        this.c0 = State.Constraint.BASELINE_TO_BASELINE;
        return this;
    }

    public ConstraintReference baselineToBaseline(Object obj) {
        this.c0 = State.Constraint.BASELINE_TO_BASELINE;
        this.W = obj;
        return this;
    }

    public ConstraintReference baselineToBottom(Object obj) {
        this.c0 = State.Constraint.BASELINE_TO_BOTTOM;
        this.Y = obj;
        return this;
    }

    public ConstraintReference baselineToTop(Object obj) {
        this.c0 = State.Constraint.BASELINE_TO_TOP;
        this.X = obj;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.constraintlayout.core.state.ConstraintReference bias(float r3) {
        /*
            r2 = this;
            androidx.constraintlayout.core.state.State$Constraint r0 = r2.c0
            if (r0 != 0) goto L5
            return r2
        L5:
            int[] r1 = androidx.constraintlayout.core.state.ConstraintReference.AnonymousClass1.a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 17
            if (r0 == r1) goto L1c
            r1 = 18
            if (r0 == r1) goto L19
            switch(r0) {
                case 1: goto L1c;
                case 2: goto L1c;
                case 3: goto L1c;
                case 4: goto L1c;
                case 5: goto L1c;
                case 6: goto L1c;
                case 7: goto L1c;
                case 8: goto L1c;
                case 9: goto L19;
                case 10: goto L19;
                case 11: goto L19;
                case 12: goto L19;
                default: goto L18;
            }
        L18:
            goto L1e
        L19:
            r2.j = r3
            goto L1e
        L1c:
            r2.i = r3
        L1e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.ConstraintReference.bias(float):androidx.constraintlayout.core.state.ConstraintReference");
    }

    public ConstraintReference bottom() {
        if (this.U != null) {
            this.c0 = State.Constraint.BOTTOM_TO_TOP;
        } else {
            this.c0 = State.Constraint.BOTTOM_TO_BOTTOM;
        }
        return this;
    }

    public ConstraintReference bottomToBottom(Object obj) {
        this.c0 = State.Constraint.BOTTOM_TO_BOTTOM;
        this.V = obj;
        return this;
    }

    public ConstraintReference bottomToTop(Object obj) {
        this.c0 = State.Constraint.BOTTOM_TO_TOP;
        this.U = obj;
        return this;
    }

    public ConstraintReference centerHorizontally(Object obj) {
        Object obj2 = get(obj);
        this.O = obj2;
        this.R = obj2;
        this.c0 = State.Constraint.CENTER_HORIZONTALLY;
        this.i = 0.5f;
        return this;
    }

    public ConstraintReference centerVertically(Object obj) {
        Object obj2 = get(obj);
        this.S = obj2;
        this.V = obj2;
        this.c0 = State.Constraint.CENTER_VERTICALLY;
        this.j = 0.5f;
        return this;
    }

    public ConstraintReference circularConstraint(Object obj, float f, float f2) {
        this.Z = get(obj);
        this.a0 = f;
        this.b0 = f2;
        this.c0 = State.Constraint.CIRCULAR_CONSTRAINT;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public ConstraintReference clear() {
        State.Constraint constraint = this.c0;
        if (constraint != null) {
            switch (AnonymousClass1.a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.K = null;
                    this.L = null;
                    this.k = 0;
                    this.q = 0;
                    break;
                case 3:
                case 4:
                    this.M = null;
                    this.N = null;
                    this.l = 0;
                    this.r = 0;
                    break;
                case 5:
                case 6:
                    this.O = null;
                    this.P = null;
                    this.m = 0;
                    this.s = 0;
                    break;
                case 7:
                case 8:
                    this.Q = null;
                    this.R = null;
                    this.n = 0;
                    this.t = 0;
                    break;
                case 9:
                case 10:
                    this.S = null;
                    this.T = null;
                    this.o = 0;
                    this.u = 0;
                    break;
                case 11:
                case 12:
                    this.U = null;
                    this.V = null;
                    this.p = 0;
                    this.v = 0;
                    break;
                case 15:
                    this.W = null;
                    break;
                case 16:
                    this.Z = null;
                    break;
            }
        } else {
            this.K = null;
            this.L = null;
            this.k = 0;
            this.M = null;
            this.N = null;
            this.l = 0;
            this.O = null;
            this.P = null;
            this.m = 0;
            this.Q = null;
            this.R = null;
            this.n = 0;
            this.S = null;
            this.T = null;
            this.o = 0;
            this.U = null;
            this.V = null;
            this.p = 0;
            this.W = null;
            this.Z = null;
            this.i = 0.5f;
            this.j = 0.5f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 0;
            this.v = 0;
        }
        return this;
    }

    public ConstraintReference clearHorizontal() {
        start().clear();
        end().clear();
        left().clear();
        right().clear();
        return this;
    }

    public ConstraintReference clearVertical() {
        top().clear();
        baseline().clear();
        bottom().clear();
        return this;
    }

    public ConstraintWidget createConstraintWidget() {
        return new ConstraintWidget(getWidth().getValue(), getHeight().getValue());
    }

    public ConstraintReference end() {
        if (this.Q != null) {
            this.c0 = State.Constraint.END_TO_START;
        } else {
            this.c0 = State.Constraint.END_TO_END;
        }
        return this;
    }

    public ConstraintReference endToEnd(Object obj) {
        this.c0 = State.Constraint.END_TO_END;
        this.R = obj;
        return this;
    }

    public ConstraintReference endToStart(Object obj) {
        this.c0 = State.Constraint.END_TO_START;
        this.Q = obj;
        return this;
    }

    public float getAlpha() {
        return this.G;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public ConstraintWidget getConstraintWidget() {
        if (this.g0 == null) {
            ConstraintWidget constraintWidgetCreateConstraintWidget = createConstraintWidget();
            this.g0 = constraintWidgetCreateConstraintWidget;
            constraintWidgetCreateConstraintWidget.setCompanionWidget(this.f0);
        }
        return this.g0;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public Facade getFacade() {
        return this.d;
    }

    public Dimension getHeight() {
        return this.e0;
    }

    public int getHorizontalChainStyle() {
        return this.e;
    }

    public float getHorizontalChainWeight() {
        return this.g;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public Object getKey() {
        return this.a;
    }

    public float getPivotX() {
        return this.y;
    }

    public float getPivotY() {
        return this.z;
    }

    public float getRotationX() {
        return this.A;
    }

    public float getRotationY() {
        return this.B;
    }

    public float getRotationZ() {
        return this.C;
    }

    public float getScaleX() {
        return this.H;
    }

    public float getScaleY() {
        return this.I;
    }

    public String getTag() {
        return this.c;
    }

    public float getTranslationX() {
        return this.D;
    }

    public float getTranslationY() {
        return this.E;
    }

    public float getTranslationZ() {
        return this.F;
    }

    public int getVerticalChainStyle(int i) {
        return this.f;
    }

    public float getVerticalChainWeight() {
        return this.h;
    }

    public Object getView() {
        return this.f0;
    }

    public Dimension getWidth() {
        return this.d0;
    }

    public ConstraintReference height(Dimension dimension) {
        return setHeight(dimension);
    }

    public ConstraintReference horizontalBias(float f) {
        this.i = f;
        return this;
    }

    public ConstraintReference left() {
        if (this.K != null) {
            this.c0 = State.Constraint.LEFT_TO_LEFT;
        } else {
            this.c0 = State.Constraint.LEFT_TO_RIGHT;
        }
        return this;
    }

    public ConstraintReference leftToLeft(Object obj) {
        this.c0 = State.Constraint.LEFT_TO_LEFT;
        this.K = obj;
        return this;
    }

    public ConstraintReference leftToRight(Object obj) {
        this.c0 = State.Constraint.LEFT_TO_RIGHT;
        this.L = obj;
        return this;
    }

    public ConstraintReference margin(Object obj) {
        return margin(this.b.convertDimension(obj));
    }

    public ConstraintReference marginGone(Object obj) {
        return marginGone(this.b.convertDimension(obj));
    }

    public ConstraintReference pivotX(float f) {
        this.y = f;
        return this;
    }

    public ConstraintReference pivotY(float f) {
        this.z = f;
        return this;
    }

    public ConstraintReference right() {
        if (this.M != null) {
            this.c0 = State.Constraint.RIGHT_TO_LEFT;
        } else {
            this.c0 = State.Constraint.RIGHT_TO_RIGHT;
        }
        return this;
    }

    public ConstraintReference rightToLeft(Object obj) {
        this.c0 = State.Constraint.RIGHT_TO_LEFT;
        this.M = obj;
        return this;
    }

    public ConstraintReference rightToRight(Object obj) {
        this.c0 = State.Constraint.RIGHT_TO_RIGHT;
        this.N = obj;
        return this;
    }

    public ConstraintReference rotationX(float f) {
        this.A = f;
        return this;
    }

    public ConstraintReference rotationY(float f) {
        this.B = f;
        return this;
    }

    public ConstraintReference rotationZ(float f) {
        this.C = f;
        return this;
    }

    public ConstraintReference scaleX(float f) {
        this.H = f;
        return this;
    }

    public ConstraintReference scaleY(float f) {
        this.I = f;
        return this;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public void setConstraintWidget(ConstraintWidget constraintWidget) {
        if (constraintWidget == null) {
            return;
        }
        this.g0 = constraintWidget;
        constraintWidget.setCompanionWidget(this.f0);
    }

    public void setFacade(Facade facade) {
        this.d = facade;
        if (facade != null) {
            setConstraintWidget(facade.getConstraintWidget());
        }
    }

    public ConstraintReference setHeight(Dimension dimension) {
        this.e0 = dimension;
        return this;
    }

    public void setHorizontalChainStyle(int i) {
        this.e = i;
    }

    public void setHorizontalChainWeight(float f) {
        this.g = f;
    }

    @Override // androidx.constraintlayout.core.state.Reference
    public void setKey(Object obj) {
        this.a = obj;
    }

    public void setTag(String str) {
        this.c = str;
    }

    public void setVerticalChainStyle(int i) {
        this.f = i;
    }

    public void setVerticalChainWeight(float f) {
        this.h = f;
    }

    public void setView(Object obj) {
        this.f0 = obj;
        ConstraintWidget constraintWidget = this.g0;
        if (constraintWidget != null) {
            constraintWidget.setCompanionWidget(obj);
        }
    }

    public ConstraintReference setWidth(Dimension dimension) {
        this.d0 = dimension;
        return this;
    }

    public ConstraintReference start() {
        if (this.O != null) {
            this.c0 = State.Constraint.START_TO_START;
        } else {
            this.c0 = State.Constraint.START_TO_END;
        }
        return this;
    }

    public ConstraintReference startToEnd(Object obj) {
        this.c0 = State.Constraint.START_TO_END;
        this.P = obj;
        return this;
    }

    public ConstraintReference startToStart(Object obj) {
        this.c0 = State.Constraint.START_TO_START;
        this.O = obj;
        return this;
    }

    public ConstraintReference top() {
        if (this.S != null) {
            this.c0 = State.Constraint.TOP_TO_TOP;
        } else {
            this.c0 = State.Constraint.TOP_TO_BOTTOM;
        }
        return this;
    }

    public ConstraintReference topToBottom(Object obj) {
        this.c0 = State.Constraint.TOP_TO_BOTTOM;
        this.T = obj;
        return this;
    }

    public ConstraintReference topToTop(Object obj) {
        this.c0 = State.Constraint.TOP_TO_TOP;
        this.S = obj;
        return this;
    }

    public ConstraintReference translationX(float f) {
        this.D = f;
        return this;
    }

    public ConstraintReference translationY(float f) {
        this.E = f;
        return this;
    }

    public ConstraintReference translationZ(float f) {
        this.F = f;
        return this;
    }

    public void validate() throws IncorrectConstraintException {
        ArrayList arrayList = new ArrayList();
        if (this.K != null && this.L != null) {
            arrayList.add("LeftToLeft and LeftToRight both defined");
        }
        if (this.M != null && this.N != null) {
            arrayList.add("RightToLeft and RightToRight both defined");
        }
        if (this.O != null && this.P != null) {
            arrayList.add("StartToStart and StartToEnd both defined");
        }
        if (this.Q != null && this.R != null) {
            arrayList.add("EndToStart and EndToEnd both defined");
        }
        if ((this.K != null || this.L != null || this.M != null || this.N != null) && (this.O != null || this.P != null || this.Q != null || this.R != null)) {
            arrayList.add("Both left/right and start/end constraints defined");
        }
        if (arrayList.size() > 0) {
            throw new IncorrectConstraintException(arrayList);
        }
    }

    public ConstraintReference verticalBias(float f) {
        this.j = f;
        return this;
    }

    public ConstraintReference visibility(int i) {
        this.J = i;
        return this;
    }

    public ConstraintReference width(Dimension dimension) {
        return setWidth(dimension);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public ConstraintReference margin(int i) {
        State.Constraint constraint = this.c0;
        if (constraint != null) {
            switch (AnonymousClass1.a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.k = i;
                    break;
                case 3:
                case 4:
                    this.l = i;
                    break;
                case 5:
                case 6:
                    this.m = i;
                    break;
                case 7:
                case 8:
                    this.n = i;
                    break;
                case 9:
                case 10:
                    this.o = i;
                    break;
                case 11:
                case 12:
                    this.p = i;
                    break;
                case 13:
                case 14:
                case 15:
                    this.w = i;
                    break;
                case 16:
                    this.b0 = i;
                    break;
            }
        } else {
            this.k = i;
            this.l = i;
            this.m = i;
            this.n = i;
            this.o = i;
            this.p = i;
        }
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public ConstraintReference marginGone(int i) {
        State.Constraint constraint = this.c0;
        if (constraint != null) {
            switch (AnonymousClass1.a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.q = i;
                    break;
                case 3:
                case 4:
                    this.r = i;
                    break;
                case 5:
                case 6:
                    this.s = i;
                    break;
                case 7:
                case 8:
                    this.t = i;
                    break;
                case 9:
                case 10:
                    this.u = i;
                    break;
                case 11:
                case 12:
                    this.v = i;
                    break;
                case 13:
                case 14:
                case 15:
                    this.x = i;
                    break;
            }
        } else {
            this.q = i;
            this.r = i;
            this.s = i;
            this.t = i;
            this.u = i;
            this.v = i;
        }
        return this;
    }
}
