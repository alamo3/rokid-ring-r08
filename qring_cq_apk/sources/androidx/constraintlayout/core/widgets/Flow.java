package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {
    public ConstraintWidget[] H1;
    public int k1 = -1;
    public int l1 = -1;
    public int m1 = -1;
    public int n1 = -1;
    public int o1 = -1;
    public int p1 = -1;
    public float q1 = 0.5f;
    public float r1 = 0.5f;
    public float s1 = 0.5f;
    public float t1 = 0.5f;
    public float u1 = 0.5f;
    public float v1 = 0.5f;
    public int w1 = 0;
    public int x1 = 0;
    public int y1 = 2;
    public int z1 = 2;
    public int A1 = 0;
    public int B1 = -1;
    public int C1 = 0;
    public ArrayList D1 = new ArrayList();
    public ConstraintWidget[] E1 = null;
    public ConstraintWidget[] F1 = null;
    public int[] G1 = null;
    public int I1 = 0;

    public class WidgetsList {
        public int a;
        public ConstraintAnchor d;
        public ConstraintAnchor e;
        public ConstraintAnchor f;
        public ConstraintAnchor g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int q;
        public ConstraintWidget b = null;
        public int c = 0;
        public int l = 0;
        public int m = 0;
        public int n = 0;
        public int o = 0;
        public int p = 0;

        public WidgetsList(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.q = 0;
            this.a = i;
            this.d = constraintAnchor;
            this.e = constraintAnchor2;
            this.f = constraintAnchor3;
            this.g = constraintAnchor4;
            this.h = Flow.this.getPaddingLeft();
            this.i = Flow.this.getPaddingTop();
            this.j = Flow.this.getPaddingRight();
            this.k = Flow.this.getPaddingBottom();
            this.q = i2;
        }

        private void recomputeDimensions() {
            this.l = 0;
            this.m = 0;
            this.b = null;
            this.c = 0;
            int i = this.o;
            for (int i2 = 0; i2 < i && this.n + i2 < Flow.this.I1; i2++) {
                ConstraintWidget constraintWidget = Flow.this.H1[this.n + i2];
                if (this.a == 0) {
                    int width = constraintWidget.getWidth();
                    int i3 = Flow.this.w1;
                    if (constraintWidget.getVisibility() == 8) {
                        i3 = 0;
                    }
                    this.l += width + i3;
                    int widgetHeight = Flow.this.getWidgetHeight(constraintWidget, this.q);
                    if (this.b == null || this.c < widgetHeight) {
                        this.b = constraintWidget;
                        this.c = widgetHeight;
                        this.m = widgetHeight;
                    }
                } else {
                    int widgetWidth = Flow.this.getWidgetWidth(constraintWidget, this.q);
                    int widgetHeight2 = Flow.this.getWidgetHeight(constraintWidget, this.q);
                    int i4 = Flow.this.x1;
                    if (constraintWidget.getVisibility() == 8) {
                        i4 = 0;
                    }
                    this.m += widgetHeight2 + i4;
                    if (this.b == null || this.c < widgetWidth) {
                        this.b = constraintWidget;
                        this.c = widgetWidth;
                        this.l = widgetWidth;
                    }
                }
            }
        }

        public void add(ConstraintWidget constraintWidget) {
            if (this.a == 0) {
                int widgetWidth = Flow.this.getWidgetWidth(constraintWidget, this.q);
                if (constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.p++;
                    widgetWidth = 0;
                }
                this.l += widgetWidth + (constraintWidget.getVisibility() != 8 ? Flow.this.w1 : 0);
                int widgetHeight = Flow.this.getWidgetHeight(constraintWidget, this.q);
                if (this.b == null || this.c < widgetHeight) {
                    this.b = constraintWidget;
                    this.c = widgetHeight;
                    this.m = widgetHeight;
                }
            } else {
                int widgetWidth2 = Flow.this.getWidgetWidth(constraintWidget, this.q);
                int widgetHeight2 = Flow.this.getWidgetHeight(constraintWidget, this.q);
                if (constraintWidget.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.p++;
                    widgetHeight2 = 0;
                }
                this.m += widgetHeight2 + (constraintWidget.getVisibility() != 8 ? Flow.this.x1 : 0);
                if (this.b == null || this.c < widgetWidth2) {
                    this.b = constraintWidget;
                    this.c = widgetWidth2;
                    this.l = widgetWidth2;
                }
            }
            this.o++;
        }

        public void clear() {
            this.c = 0;
            this.b = null;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            this.p = 0;
        }

        public void createConstraints(boolean z, int i, boolean z2) {
            ConstraintWidget constraintWidget;
            char c;
            float f;
            float f2;
            int i2 = this.o;
            for (int i3 = 0; i3 < i2 && this.n + i3 < Flow.this.I1; i3++) {
                ConstraintWidget constraintWidget2 = Flow.this.H1[this.n + i3];
                if (constraintWidget2 != null) {
                    constraintWidget2.resetAnchors();
                }
            }
            if (i2 == 0 || this.b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i4 = -1;
            int i5 = -1;
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = z ? (i2 - 1) - i6 : i6;
                if (this.n + i7 >= Flow.this.I1) {
                    break;
                }
                ConstraintWidget constraintWidget3 = Flow.this.H1[this.n + i7];
                if (constraintWidget3 != null && constraintWidget3.getVisibility() == 0) {
                    if (i4 == -1) {
                        i4 = i6;
                    }
                    i5 = i6;
                }
            }
            ConstraintWidget constraintWidget4 = null;
            if (this.a != 0) {
                ConstraintWidget constraintWidget5 = this.b;
                constraintWidget5.setHorizontalChainStyle(Flow.this.k1);
                int i8 = this.h;
                if (i > 0) {
                    i8 += Flow.this.w1;
                }
                if (z) {
                    constraintWidget5.S.connect(this.f, i8);
                    if (z2) {
                        constraintWidget5.Q.connect(this.d, this.j);
                    }
                    if (i > 0) {
                        this.f.d.Q.connect(constraintWidget5.S, 0);
                    }
                } else {
                    constraintWidget5.Q.connect(this.d, i8);
                    if (z2) {
                        constraintWidget5.S.connect(this.f, this.j);
                    }
                    if (i > 0) {
                        this.d.d.S.connect(constraintWidget5.Q, 0);
                    }
                }
                for (int i9 = 0; i9 < i2 && this.n + i9 < Flow.this.I1; i9++) {
                    ConstraintWidget constraintWidget6 = Flow.this.H1[this.n + i9];
                    if (constraintWidget6 != null) {
                        if (i9 == 0) {
                            constraintWidget6.connect(constraintWidget6.R, this.e, this.i);
                            int i10 = Flow.this.l1;
                            float f3 = Flow.this.r1;
                            if (this.n == 0 && Flow.this.n1 != -1) {
                                i10 = Flow.this.n1;
                                f3 = Flow.this.t1;
                            } else if (z2 && Flow.this.p1 != -1) {
                                i10 = Flow.this.p1;
                                f3 = Flow.this.v1;
                            }
                            constraintWidget6.setVerticalChainStyle(i10);
                            constraintWidget6.setVerticalBiasPercent(f3);
                        }
                        if (i9 == i2 - 1) {
                            constraintWidget6.connect(constraintWidget6.T, this.g, this.k);
                        }
                        if (constraintWidget4 != null) {
                            constraintWidget6.R.connect(constraintWidget4.T, Flow.this.x1);
                            if (i9 == i4) {
                                constraintWidget6.R.setGoneMargin(this.i);
                            }
                            constraintWidget4.T.connect(constraintWidget6.R, 0);
                            if (i9 == i5 + 1) {
                                constraintWidget4.T.setGoneMargin(this.k);
                            }
                        }
                        if (constraintWidget6 == constraintWidget5) {
                            constraintWidget4 = constraintWidget6;
                        } else if (z) {
                            int i11 = Flow.this.y1;
                            if (i11 == 0) {
                                constraintWidget6.S.connect(constraintWidget5.S, 0);
                            } else if (i11 == 1) {
                                constraintWidget6.Q.connect(constraintWidget5.Q, 0);
                            } else if (i11 == 2) {
                                constraintWidget6.Q.connect(constraintWidget5.Q, 0);
                                constraintWidget6.S.connect(constraintWidget5.S, 0);
                            }
                            constraintWidget4 = constraintWidget6;
                        } else {
                            int i12 = Flow.this.y1;
                            if (i12 == 0) {
                                constraintWidget6.Q.connect(constraintWidget5.Q, 0);
                            } else if (i12 == 1) {
                                constraintWidget6.S.connect(constraintWidget5.S, 0);
                            } else if (i12 == 2) {
                                if (z3) {
                                    constraintWidget6.Q.connect(this.d, this.h);
                                    constraintWidget6.S.connect(this.f, this.j);
                                } else {
                                    constraintWidget6.Q.connect(constraintWidget5.Q, 0);
                                    constraintWidget6.S.connect(constraintWidget5.S, 0);
                                }
                            }
                            constraintWidget4 = constraintWidget6;
                        }
                    }
                }
                return;
            }
            ConstraintWidget constraintWidget7 = this.b;
            constraintWidget7.setVerticalChainStyle(Flow.this.l1);
            int i13 = this.i;
            if (i > 0) {
                i13 += Flow.this.x1;
            }
            constraintWidget7.R.connect(this.e, i13);
            if (z2) {
                constraintWidget7.T.connect(this.g, this.k);
            }
            if (i > 0) {
                this.e.d.T.connect(constraintWidget7.R, 0);
            }
            char c2 = 3;
            if (Flow.this.z1 != 3 || constraintWidget7.hasBaseline()) {
                constraintWidget = constraintWidget7;
            } else {
                for (int i14 = 0; i14 < i2; i14++) {
                    int i15 = z ? (i2 - 1) - i14 : i14;
                    if (this.n + i15 >= Flow.this.I1) {
                        break;
                    }
                    constraintWidget = Flow.this.H1[this.n + i15];
                    if (constraintWidget.hasBaseline()) {
                        break;
                    }
                }
                constraintWidget = constraintWidget7;
            }
            int i16 = 0;
            while (i16 < i2) {
                int i17 = z ? (i2 - 1) - i16 : i16;
                if (this.n + i17 >= Flow.this.I1) {
                    return;
                }
                ConstraintWidget constraintWidget8 = Flow.this.H1[this.n + i17];
                if (constraintWidget8 == null) {
                    constraintWidget8 = constraintWidget4;
                    c = c2;
                } else {
                    if (i16 == 0) {
                        constraintWidget8.connect(constraintWidget8.Q, this.d, this.h);
                    }
                    if (i17 == 0) {
                        int i18 = Flow.this.k1;
                        float f4 = Flow.this.q1;
                        if (z) {
                            f4 = 1.0f - f4;
                        }
                        if (this.n != 0 || Flow.this.m1 == -1) {
                            if (z2 && Flow.this.o1 != -1) {
                                i18 = Flow.this.o1;
                                if (z) {
                                    f2 = Flow.this.u1;
                                    f = 1.0f - f2;
                                    f4 = f;
                                } else {
                                    f = Flow.this.u1;
                                    f4 = f;
                                }
                            }
                            constraintWidget8.setHorizontalChainStyle(i18);
                            constraintWidget8.setHorizontalBiasPercent(f4);
                        } else {
                            i18 = Flow.this.m1;
                            if (z) {
                                f2 = Flow.this.s1;
                                f = 1.0f - f2;
                                f4 = f;
                                constraintWidget8.setHorizontalChainStyle(i18);
                                constraintWidget8.setHorizontalBiasPercent(f4);
                            } else {
                                f = Flow.this.s1;
                                f4 = f;
                                constraintWidget8.setHorizontalChainStyle(i18);
                                constraintWidget8.setHorizontalBiasPercent(f4);
                            }
                        }
                    }
                    if (i16 == i2 - 1) {
                        constraintWidget8.connect(constraintWidget8.S, this.f, this.j);
                    }
                    if (constraintWidget4 != null) {
                        constraintWidget8.Q.connect(constraintWidget4.S, Flow.this.w1);
                        if (i16 == i4) {
                            constraintWidget8.Q.setGoneMargin(this.h);
                        }
                        constraintWidget4.S.connect(constraintWidget8.Q, 0);
                        if (i16 == i5 + 1) {
                            constraintWidget4.S.setGoneMargin(this.j);
                        }
                    }
                    if (constraintWidget8 != constraintWidget7) {
                        c = 3;
                        if (Flow.this.z1 == 3 && constraintWidget.hasBaseline() && constraintWidget8 != constraintWidget && constraintWidget8.hasBaseline()) {
                            constraintWidget8.U.connect(constraintWidget.U, 0);
                        } else {
                            int i19 = Flow.this.z1;
                            if (i19 == 0) {
                                constraintWidget8.R.connect(constraintWidget7.R, 0);
                            } else if (i19 == 1) {
                                constraintWidget8.T.connect(constraintWidget7.T, 0);
                            } else if (z3) {
                                constraintWidget8.R.connect(this.e, this.i);
                                constraintWidget8.T.connect(this.g, this.k);
                            } else {
                                constraintWidget8.R.connect(constraintWidget7.R, 0);
                                constraintWidget8.T.connect(constraintWidget7.T, 0);
                            }
                        }
                    } else {
                        c = 3;
                    }
                }
                i16++;
                c2 = c;
                constraintWidget4 = constraintWidget8;
            }
        }

        public int getHeight() {
            return this.a == 1 ? this.m - Flow.this.x1 : this.m;
        }

        public int getWidth() {
            return this.a == 0 ? this.l - Flow.this.w1 : this.l;
        }

        public void measureMatchConstraints(int i) {
            int i2 = this.p;
            if (i2 == 0) {
                return;
            }
            int i3 = this.o;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3 && this.n + i5 < Flow.this.I1; i5++) {
                ConstraintWidget constraintWidget = Flow.this.H1[this.n + i5];
                if (this.a == 0) {
                    if (constraintWidget != null && constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.w == 0) {
                        Flow.this.measure(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i4, constraintWidget.getVerticalDimensionBehaviour(), constraintWidget.getHeight());
                    }
                } else if (constraintWidget != null && constraintWidget.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.x == 0) {
                    Flow.this.measure(constraintWidget, constraintWidget.getHorizontalDimensionBehaviour(), constraintWidget.getWidth(), ConstraintWidget.DimensionBehaviour.FIXED, i4);
                }
            }
            recomputeDimensions();
        }

        public void setStartIndex(int i) {
            this.n = i;
        }

        public void setup(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.d = constraintAnchor;
            this.e = constraintAnchor2;
            this.f = constraintAnchor3;
            this.g = constraintAnchor4;
            this.h = i2;
            this.i = i3;
            this.j = i4;
            this.k = i5;
            this.q = i6;
        }
    }

    private void createAlignedConstraints(boolean z) {
        ConstraintWidget constraintWidget;
        float f;
        int i;
        if (this.G1 == null || this.F1 == null || this.E1 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.I1; i2++) {
            this.H1[i2].resetAnchors();
        }
        int[] iArr = this.G1;
        int i3 = iArr[0];
        int i4 = iArr[1];
        float f2 = this.q1;
        ConstraintWidget constraintWidget2 = null;
        int i5 = 0;
        while (i5 < i3) {
            if (z) {
                i = (i3 - i5) - 1;
                f = 1.0f - this.q1;
            } else {
                f = f2;
                i = i5;
            }
            ConstraintWidget constraintWidget3 = this.F1[i];
            if (constraintWidget3 != null && constraintWidget3.getVisibility() != 8) {
                if (i5 == 0) {
                    constraintWidget3.connect(constraintWidget3.Q, this.Q, getPaddingLeft());
                    constraintWidget3.setHorizontalChainStyle(this.k1);
                    constraintWidget3.setHorizontalBiasPercent(f);
                }
                if (i5 == i3 - 1) {
                    constraintWidget3.connect(constraintWidget3.S, this.S, getPaddingRight());
                }
                if (i5 > 0 && constraintWidget2 != null) {
                    constraintWidget3.connect(constraintWidget3.Q, constraintWidget2.S, this.w1);
                    constraintWidget2.connect(constraintWidget2.S, constraintWidget3.Q, 0);
                }
                constraintWidget2 = constraintWidget3;
            }
            i5++;
            f2 = f;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            ConstraintWidget constraintWidget4 = this.E1[i6];
            if (constraintWidget4 != null && constraintWidget4.getVisibility() != 8) {
                if (i6 == 0) {
                    constraintWidget4.connect(constraintWidget4.R, this.R, getPaddingTop());
                    constraintWidget4.setVerticalChainStyle(this.l1);
                    constraintWidget4.setVerticalBiasPercent(this.r1);
                }
                if (i6 == i4 - 1) {
                    constraintWidget4.connect(constraintWidget4.T, this.T, getPaddingBottom());
                }
                if (i6 > 0 && constraintWidget2 != null) {
                    constraintWidget4.connect(constraintWidget4.R, constraintWidget2.T, this.x1);
                    constraintWidget2.connect(constraintWidget2.T, constraintWidget4.R, 0);
                }
                constraintWidget2 = constraintWidget4;
            }
        }
        for (int i7 = 0; i7 < i3; i7++) {
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = (i8 * i3) + i7;
                if (this.C1 == 1) {
                    i9 = (i7 * i4) + i8;
                }
                ConstraintWidget[] constraintWidgetArr = this.H1;
                if (i9 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i9]) != null && constraintWidget.getVisibility() != 8) {
                    ConstraintWidget constraintWidget5 = this.F1[i7];
                    ConstraintWidget constraintWidget6 = this.E1[i8];
                    if (constraintWidget != constraintWidget5) {
                        constraintWidget.connect(constraintWidget.Q, constraintWidget5.Q, 0);
                        constraintWidget.connect(constraintWidget.S, constraintWidget5.S, 0);
                    }
                    if (constraintWidget != constraintWidget6) {
                        constraintWidget.connect(constraintWidget.R, constraintWidget6.R, 0);
                        constraintWidget.connect(constraintWidget.T, constraintWidget6.T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getWidgetHeight(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.x;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.E * i);
                if (i3 != constraintWidget.getHeight()) {
                    constraintWidget.setMeasureRequested(true);
                    measure(constraintWidget, constraintWidget.getHorizontalDimensionBehaviour(), constraintWidget.getWidth(), ConstraintWidget.DimensionBehaviour.FIXED, i3);
                }
                return i3;
            }
            if (i2 == 1) {
                return constraintWidget.getHeight();
            }
            if (i2 == 3) {
                return (int) ((constraintWidget.getWidth() * constraintWidget.f0) + 0.5f);
            }
        }
        return constraintWidget.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getWidgetWidth(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.w;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.B * i);
                if (i3 != constraintWidget.getWidth()) {
                    constraintWidget.setMeasureRequested(true);
                    measure(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i3, constraintWidget.getVerticalDimensionBehaviour(), constraintWidget.getHeight());
                }
                return i3;
            }
            if (i2 == 1) {
                return constraintWidget.getWidth();
            }
            if (i2 == 3) {
                return (int) ((constraintWidget.getHeight() * constraintWidget.f0) + 0.5f);
            }
        }
        return constraintWidget.getWidth();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void measureAligned(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.Flow.measureAligned(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    private void measureChainWrap(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        ConstraintAnchor constraintAnchor;
        int paddingRight;
        ConstraintAnchor constraintAnchor2;
        int paddingBottom;
        int i7;
        if (i == 0) {
            return;
        }
        this.D1.clear();
        WidgetsList widgetsList = new WidgetsList(i2, this.Q, this.R, this.S, this.T, i3);
        this.D1.add(widgetsList);
        if (i2 == 0) {
            i4 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < i) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i9];
                int widgetWidth = getWidgetWidth(constraintWidget, i3);
                if (constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i10 = i4;
                boolean z = (i8 == i3 || (this.w1 + i8) + widgetWidth > i3) && widgetsList.b != null;
                if (!z && i9 > 0 && (i7 = this.B1) > 0 && i9 % i7 == 0) {
                    z = true;
                }
                if (z) {
                    widgetsList = new WidgetsList(i2, this.Q, this.R, this.S, this.T, i3);
                    widgetsList.setStartIndex(i9);
                    this.D1.add(widgetsList);
                } else {
                    if (i9 > 0) {
                        i8 += this.w1 + widgetWidth;
                    }
                    widgetsList.add(constraintWidget);
                    i9++;
                    i4 = i10;
                }
                i8 = widgetWidth;
                widgetsList.add(constraintWidget);
                i9++;
                i4 = i10;
            }
        } else {
            i4 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i12];
                int widgetHeight = getWidgetHeight(constraintWidget2, i3);
                if (constraintWidget2.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i13 = i4;
                boolean z2 = (i11 == i3 || (this.x1 + i11) + widgetHeight > i3) && widgetsList.b != null;
                if (!z2 && i12 > 0 && (i5 = this.B1) > 0 && i12 % i5 == 0) {
                    z2 = true;
                }
                if (z2) {
                    widgetsList = new WidgetsList(i2, this.Q, this.R, this.S, this.T, i3);
                    widgetsList.setStartIndex(i12);
                    this.D1.add(widgetsList);
                } else {
                    if (i12 > 0) {
                        i11 += this.x1 + widgetHeight;
                    }
                    widgetsList.add(constraintWidget2);
                    i12++;
                    i4 = i13;
                }
                i11 = widgetHeight;
                widgetsList.add(constraintWidget2);
                i12++;
                i4 = i13;
            }
        }
        int size = this.D1.size();
        ConstraintAnchor constraintAnchor3 = this.Q;
        ConstraintAnchor constraintAnchor4 = this.R;
        ConstraintAnchor constraintAnchor5 = this.S;
        ConstraintAnchor constraintAnchor6 = this.T;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight2 = getPaddingRight();
        int paddingBottom2 = getPaddingBottom();
        ConstraintWidget.DimensionBehaviour horizontalDimensionBehaviour = getHorizontalDimensionBehaviour();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z3 = horizontalDimensionBehaviour == dimensionBehaviour || getVerticalDimensionBehaviour() == dimensionBehaviour;
        if (i4 > 0 && z3) {
            for (int i14 = 0; i14 < size; i14++) {
                WidgetsList widgetsList2 = (WidgetsList) this.D1.get(i14);
                if (i2 == 0) {
                    widgetsList2.measureMatchConstraints(i3 - widgetsList2.getWidth());
                } else {
                    widgetsList2.measureMatchConstraints(i3 - widgetsList2.getHeight());
                }
            }
        }
        int i15 = paddingTop;
        int i16 = paddingRight2;
        int height = 0;
        int width = 0;
        int i17 = 0;
        int i18 = paddingLeft;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i19 = paddingBottom2;
        while (i17 < size) {
            WidgetsList widgetsList3 = (WidgetsList) this.D1.get(i17);
            if (i2 == 0) {
                if (i17 < size - 1) {
                    constraintAnchor2 = ((WidgetsList) this.D1.get(i17 + 1)).b.R;
                    paddingBottom = 0;
                } else {
                    constraintAnchor2 = this.T;
                    paddingBottom = getPaddingBottom();
                }
                ConstraintAnchor constraintAnchor9 = widgetsList3.b.T;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i20 = height;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i21 = width;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i6 = i17;
                widgetsList3.setup(i2, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i18, i15, i16, paddingBottom, i3);
                int iMax = Math.max(i21, widgetsList3.getWidth());
                height = i20 + widgetsList3.getHeight();
                if (i6 > 0) {
                    height += this.x1;
                }
                constraintAnchor8 = constraintAnchor11;
                width = iMax;
                i15 = 0;
                constraintAnchor7 = constraintAnchor9;
                constraintAnchor = constraintAnchor14;
                int i22 = paddingBottom;
                constraintAnchor6 = constraintAnchor2;
                i19 = i22;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i23 = height;
                int i24 = width;
                i6 = i17;
                if (i6 < size - 1) {
                    constraintAnchor = ((WidgetsList) this.D1.get(i6 + 1)).b.Q;
                    paddingRight = 0;
                } else {
                    constraintAnchor = this.S;
                    paddingRight = getPaddingRight();
                }
                ConstraintAnchor constraintAnchor16 = widgetsList3.b.S;
                widgetsList3.setup(i2, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i18, i15, paddingRight, i19, i3);
                width = i24 + widgetsList3.getWidth();
                int iMax2 = Math.max(i23, widgetsList3.getHeight());
                if (i6 > 0) {
                    width += this.w1;
                }
                height = iMax2;
                i18 = 0;
                i16 = paddingRight;
                constraintAnchor8 = constraintAnchor16;
            }
            i17 = i6 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = width;
        iArr[1] = height;
    }

    private void measureChainWrap_new(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        ConstraintAnchor constraintAnchor;
        int paddingRight;
        ConstraintAnchor constraintAnchor2;
        int paddingBottom;
        int i7;
        if (i == 0) {
            return;
        }
        this.D1.clear();
        WidgetsList widgetsList = new WidgetsList(i2, this.Q, this.R, this.S, this.T, i3);
        this.D1.add(widgetsList);
        if (i2 == 0) {
            int i8 = 0;
            i4 = 0;
            int i9 = 0;
            int i10 = 0;
            while (i10 < i) {
                int i11 = i8 + 1;
                ConstraintWidget constraintWidget = constraintWidgetArr[i10];
                int widgetWidth = getWidgetWidth(constraintWidget, i3);
                if (constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i12 = i4;
                boolean z = (i9 == i3 || (this.w1 + i9) + widgetWidth > i3) && widgetsList.b != null;
                if (!z && i10 > 0 && (i7 = this.B1) > 0 && i11 > i7) {
                    z = true;
                }
                if (z) {
                    widgetsList = new WidgetsList(i2, this.Q, this.R, this.S, this.T, i3);
                    widgetsList.setStartIndex(i10);
                    this.D1.add(widgetsList);
                    i8 = i11;
                    i9 = widgetWidth;
                } else {
                    i9 = i10 > 0 ? i9 + this.w1 + widgetWidth : widgetWidth;
                    i8 = 0;
                }
                widgetsList.add(constraintWidget);
                i10++;
                i4 = i12;
            }
        } else {
            int i13 = 0;
            i4 = 0;
            int i14 = 0;
            while (i14 < i) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i14];
                int widgetHeight = getWidgetHeight(constraintWidget2, i3);
                if (constraintWidget2.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i15 = i4;
                boolean z2 = (i13 == i3 || (this.x1 + i13) + widgetHeight > i3) && widgetsList.b != null;
                if (!z2 && i14 > 0 && (i5 = this.B1) > 0 && i5 < 0) {
                    z2 = true;
                }
                if (z2) {
                    widgetsList = new WidgetsList(i2, this.Q, this.R, this.S, this.T, i3);
                    widgetsList.setStartIndex(i14);
                    this.D1.add(widgetsList);
                } else {
                    if (i14 > 0) {
                        i13 += this.x1 + widgetHeight;
                    }
                    widgetsList.add(constraintWidget2);
                    i14++;
                    i4 = i15;
                }
                i13 = widgetHeight;
                widgetsList.add(constraintWidget2);
                i14++;
                i4 = i15;
            }
        }
        int size = this.D1.size();
        ConstraintAnchor constraintAnchor3 = this.Q;
        ConstraintAnchor constraintAnchor4 = this.R;
        ConstraintAnchor constraintAnchor5 = this.S;
        ConstraintAnchor constraintAnchor6 = this.T;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight2 = getPaddingRight();
        int paddingBottom2 = getPaddingBottom();
        ConstraintWidget.DimensionBehaviour horizontalDimensionBehaviour = getHorizontalDimensionBehaviour();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z3 = horizontalDimensionBehaviour == dimensionBehaviour || getVerticalDimensionBehaviour() == dimensionBehaviour;
        if (i4 > 0 && z3) {
            for (int i16 = 0; i16 < size; i16++) {
                WidgetsList widgetsList2 = (WidgetsList) this.D1.get(i16);
                if (i2 == 0) {
                    widgetsList2.measureMatchConstraints(i3 - widgetsList2.getWidth());
                } else {
                    widgetsList2.measureMatchConstraints(i3 - widgetsList2.getHeight());
                }
            }
        }
        int i17 = paddingTop;
        int i18 = paddingRight2;
        int height = 0;
        int width = 0;
        int i19 = 0;
        int i20 = paddingLeft;
        ConstraintAnchor constraintAnchor7 = constraintAnchor4;
        ConstraintAnchor constraintAnchor8 = constraintAnchor3;
        int i21 = paddingBottom2;
        while (i19 < size) {
            WidgetsList widgetsList3 = (WidgetsList) this.D1.get(i19);
            if (i2 == 0) {
                if (i19 < size - 1) {
                    constraintAnchor2 = ((WidgetsList) this.D1.get(i19 + 1)).b.R;
                    paddingBottom = 0;
                } else {
                    constraintAnchor2 = this.T;
                    paddingBottom = getPaddingBottom();
                }
                ConstraintAnchor constraintAnchor9 = widgetsList3.b.T;
                ConstraintAnchor constraintAnchor10 = constraintAnchor8;
                ConstraintAnchor constraintAnchor11 = constraintAnchor8;
                int i22 = height;
                ConstraintAnchor constraintAnchor12 = constraintAnchor7;
                int i23 = width;
                ConstraintAnchor constraintAnchor13 = constraintAnchor5;
                ConstraintAnchor constraintAnchor14 = constraintAnchor5;
                i6 = i19;
                widgetsList3.setup(i2, constraintAnchor10, constraintAnchor12, constraintAnchor13, constraintAnchor2, i20, i17, i18, paddingBottom, i3);
                int iMax = Math.max(i23, widgetsList3.getWidth());
                height = i22 + widgetsList3.getHeight();
                if (i6 > 0) {
                    height += this.x1;
                }
                constraintAnchor8 = constraintAnchor11;
                width = iMax;
                i17 = 0;
                constraintAnchor7 = constraintAnchor9;
                constraintAnchor = constraintAnchor14;
                int i24 = paddingBottom;
                constraintAnchor6 = constraintAnchor2;
                i21 = i24;
            } else {
                ConstraintAnchor constraintAnchor15 = constraintAnchor8;
                int i25 = height;
                int i26 = width;
                i6 = i19;
                if (i6 < size - 1) {
                    constraintAnchor = ((WidgetsList) this.D1.get(i6 + 1)).b.Q;
                    paddingRight = 0;
                } else {
                    constraintAnchor = this.S;
                    paddingRight = getPaddingRight();
                }
                ConstraintAnchor constraintAnchor16 = widgetsList3.b.S;
                widgetsList3.setup(i2, constraintAnchor15, constraintAnchor7, constraintAnchor, constraintAnchor6, i20, i17, paddingRight, i21, i3);
                width = i26 + widgetsList3.getWidth();
                int iMax2 = Math.max(i25, widgetsList3.getHeight());
                if (i6 > 0) {
                    width += this.w1;
                }
                height = iMax2;
                i20 = 0;
                i18 = paddingRight;
                constraintAnchor8 = constraintAnchor16;
            }
            i19 = i6 + 1;
            constraintAnchor5 = constraintAnchor;
        }
        iArr[0] = width;
        iArr[1] = height;
    }

    private void measureNoWrap(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        WidgetsList widgetsList;
        if (i == 0) {
            return;
        }
        if (this.D1.size() == 0) {
            widgetsList = new WidgetsList(i2, this.Q, this.R, this.S, this.T, i3);
            this.D1.add(widgetsList);
        } else {
            WidgetsList widgetsList2 = (WidgetsList) this.D1.get(0);
            widgetsList2.clear();
            widgetsList = widgetsList2;
            widgetsList.setup(i2, this.Q, this.R, this.S, this.T, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom(), i3);
        }
        for (int i4 = 0; i4 < i; i4++) {
            widgetsList.add(constraintWidgetArr[i4]);
        }
        iArr[0] = widgetsList.getWidth();
        iArr[1] = widgetsList.getHeight();
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void addToSolver(LinearSystem linearSystem, boolean z) {
        super.addToSolver(linearSystem, z);
        boolean z2 = getParent() != null && ((ConstraintWidgetContainer) getParent()).isRtl();
        int i = this.A1;
        if (i != 0) {
            if (i == 1) {
                int size = this.D1.size();
                int i2 = 0;
                while (i2 < size) {
                    ((WidgetsList) this.D1.get(i2)).createConstraints(z2, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                createAlignedConstraints(z2);
            } else if (i == 3) {
                int size2 = this.D1.size();
                int i3 = 0;
                while (i3 < size2) {
                    ((WidgetsList) this.D1.get(i3)).createConstraints(z2, i3, i3 == size2 + (-1));
                    i3++;
                }
            }
        } else if (this.D1.size() > 0) {
            ((WidgetsList) this.D1.get(0)).createConstraints(z2, 0, true);
        }
        needsCallbackFromSolver(false);
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.copy(constraintWidget, map);
        Flow flow = (Flow) constraintWidget;
        this.k1 = flow.k1;
        this.l1 = flow.l1;
        this.m1 = flow.m1;
        this.n1 = flow.n1;
        this.o1 = flow.o1;
        this.p1 = flow.p1;
        this.q1 = flow.q1;
        this.r1 = flow.r1;
        this.s1 = flow.s1;
        this.t1 = flow.t1;
        this.u1 = flow.u1;
        this.v1 = flow.v1;
        this.w1 = flow.w1;
        this.x1 = flow.x1;
        this.y1 = flow.y1;
        this.z1 = flow.z1;
        this.A1 = flow.A1;
        this.B1 = flow.B1;
        this.C1 = flow.C1;
    }

    public float getMaxElementsWrap() {
        return this.B1;
    }

    @Override // androidx.constraintlayout.core.widgets.VirtualLayout
    public void measure(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int[] iArr;
        boolean z;
        if (this.W0 > 0 && !measureChildren()) {
            setMeasure(0, 0);
            needsCallbackFromSolver(false);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int[] iArr2 = new int[2];
        int i7 = (i2 - paddingLeft) - paddingRight;
        int i8 = this.C1;
        if (i8 == 1) {
            i7 = (i4 - paddingTop) - paddingBottom;
        }
        int i9 = i7;
        if (i8 == 0) {
            if (this.k1 == -1) {
                this.k1 = 0;
            }
            if (this.l1 == -1) {
                this.l1 = 0;
            }
        } else {
            if (this.k1 == -1) {
                this.k1 = 0;
            }
            if (this.l1 == -1) {
                this.l1 = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr = this.V0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i5 = this.W0;
            if (i10 >= i5) {
                break;
            }
            if (this.V0[i10].getVisibility() == 8) {
                i11++;
            }
            i10++;
        }
        if (i11 > 0) {
            constraintWidgetArr = new ConstraintWidget[i5 - i11];
            int i12 = 0;
            for (int i13 = 0; i13 < this.W0; i13++) {
                ConstraintWidget constraintWidget = this.V0[i13];
                if (constraintWidget.getVisibility() != 8) {
                    constraintWidgetArr[i12] = constraintWidget;
                    i12++;
                }
            }
            i6 = i12;
        } else {
            i6 = i5;
        }
        this.H1 = constraintWidgetArr;
        this.I1 = i6;
        int i14 = this.A1;
        if (i14 == 0) {
            iArr = iArr2;
            z = true;
            measureNoWrap(constraintWidgetArr, i6, this.C1, i9, iArr2);
        } else if (i14 == 1) {
            z = true;
            iArr = iArr2;
            measureChainWrap(constraintWidgetArr, i6, this.C1, i9, iArr2);
        } else if (i14 == 2) {
            z = true;
            iArr = iArr2;
            measureAligned(constraintWidgetArr, i6, this.C1, i9, iArr2);
        } else if (i14 != 3) {
            z = true;
            iArr = iArr2;
        } else {
            z = true;
            iArr = iArr2;
            measureChainWrap_new(constraintWidgetArr, i6, this.C1, i9, iArr2);
        }
        int iMin = iArr[0] + paddingLeft + paddingRight;
        int iMin2 = iArr[z ? 1 : 0] + paddingTop + paddingBottom;
        if (i == 1073741824) {
            iMin = i2;
        } else if (i == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i2);
        } else if (i != 0) {
            iMin = 0;
        }
        if (i3 == 1073741824) {
            iMin2 = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i4);
        } else if (i3 != 0) {
            iMin2 = 0;
        }
        setMeasure(iMin, iMin2);
        setWidth(iMin);
        setHeight(iMin2);
        if (this.W0 <= 0) {
            z = false;
        }
        needsCallbackFromSolver(z);
    }

    public void setFirstHorizontalBias(float f) {
        this.s1 = f;
    }

    public void setFirstHorizontalStyle(int i) {
        this.m1 = i;
    }

    public void setFirstVerticalBias(float f) {
        this.t1 = f;
    }

    public void setFirstVerticalStyle(int i) {
        this.n1 = i;
    }

    public void setHorizontalAlign(int i) {
        this.y1 = i;
    }

    public void setHorizontalBias(float f) {
        this.q1 = f;
    }

    public void setHorizontalGap(int i) {
        this.w1 = i;
    }

    public void setHorizontalStyle(int i) {
        this.k1 = i;
    }

    public void setLastHorizontalBias(float f) {
        this.u1 = f;
    }

    public void setLastHorizontalStyle(int i) {
        this.o1 = i;
    }

    public void setLastVerticalBias(float f) {
        this.v1 = f;
    }

    public void setLastVerticalStyle(int i) {
        this.p1 = i;
    }

    public void setMaxElementsWrap(int i) {
        this.B1 = i;
    }

    public void setOrientation(int i) {
        this.C1 = i;
    }

    public void setVerticalAlign(int i) {
        this.z1 = i;
    }

    public void setVerticalBias(float f) {
        this.r1 = f;
    }

    public void setVerticalGap(int i) {
        this.x1 = i;
    }

    public void setVerticalStyle(int i) {
        this.l1 = i;
    }

    public void setWrapMode(int i) {
        this.A1 = i;
    }
}
