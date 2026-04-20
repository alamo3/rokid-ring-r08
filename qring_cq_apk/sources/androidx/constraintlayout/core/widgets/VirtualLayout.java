package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class VirtualLayout extends HelperWidget {
    public int X0 = 0;
    public int Y0 = 0;
    public int Z0 = 0;
    public int a1 = 0;
    public int b1 = 0;
    public int c1 = 0;
    public int d1 = 0;
    public int e1 = 0;
    public boolean f1 = false;
    public int g1 = 0;
    public int h1 = 0;
    public BasicMeasure.Measure i1 = new BasicMeasure.Measure();
    public BasicMeasure.Measurer j1 = null;

    public void applyRtl(boolean z) {
        int i = this.b1;
        if (i > 0 || this.c1 > 0) {
            if (z) {
                this.d1 = this.c1;
                this.e1 = i;
            } else {
                this.d1 = i;
                this.e1 = this.c1;
            }
        }
    }

    public void captureWidgets() {
        for (int i = 0; i < this.W0; i++) {
            ConstraintWidget constraintWidget = this.V0[i];
            if (constraintWidget != null) {
                constraintWidget.setInVirtualLayout(true);
            }
        }
    }

    public boolean contains(HashSet<ConstraintWidget> hashSet) {
        for (int i = 0; i < this.W0; i++) {
            if (hashSet.contains(this.V0[i])) {
                return true;
            }
        }
        return false;
    }

    public int getMeasuredHeight() {
        return this.h1;
    }

    public int getMeasuredWidth() {
        return this.g1;
    }

    public int getPaddingBottom() {
        return this.Y0;
    }

    public int getPaddingLeft() {
        return this.d1;
    }

    public int getPaddingRight() {
        return this.e1;
    }

    public int getPaddingTop() {
        return this.X0;
    }

    public void measure(int i, int i2, int i3, int i4) {
    }

    public boolean measureChildren() {
        ConstraintWidget constraintWidget = this.c0;
        BasicMeasure.Measurer measurer = constraintWidget != null ? ((ConstraintWidgetContainer) constraintWidget).getMeasurer() : null;
        if (measurer == null) {
            return false;
        }
        for (int i = 0; i < this.W0; i++) {
            ConstraintWidget constraintWidget2 = this.V0[i];
            if (constraintWidget2 != null && !(constraintWidget2 instanceof Guideline)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget2.getDimensionBehaviour(0);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget2.getDimensionBehaviour(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour != dimensionBehaviour3 || constraintWidget2.w == 1 || dimensionBehaviour2 != dimensionBehaviour3 || constraintWidget2.x == 1) {
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    BasicMeasure.Measure measure = this.i1;
                    measure.a = dimensionBehaviour;
                    measure.b = dimensionBehaviour2;
                    measure.c = constraintWidget2.getWidth();
                    this.i1.d = constraintWidget2.getHeight();
                    measurer.measure(constraintWidget2, this.i1);
                    constraintWidget2.setWidth(this.i1.e);
                    constraintWidget2.setHeight(this.i1.f);
                    constraintWidget2.setBaselineDistance(this.i1.g);
                }
            }
        }
        return true;
    }

    public boolean needSolverPass() {
        return this.f1;
    }

    public void needsCallbackFromSolver(boolean z) {
        this.f1 = z;
    }

    public void setMeasure(int i, int i2) {
        this.g1 = i;
        this.h1 = i2;
    }

    public void setPadding(int i) {
        this.Z0 = i;
        this.X0 = i;
        this.a1 = i;
        this.Y0 = i;
        this.b1 = i;
        this.c1 = i;
    }

    public void setPaddingBottom(int i) {
        this.Y0 = i;
    }

    public void setPaddingEnd(int i) {
        this.c1 = i;
    }

    public void setPaddingLeft(int i) {
        this.Z0 = i;
        this.d1 = i;
    }

    public void setPaddingRight(int i) {
        this.a1 = i;
        this.e1 = i;
    }

    public void setPaddingStart(int i) {
        this.b1 = i;
        this.d1 = i;
        this.e1 = i;
    }

    public void setPaddingTop(int i) {
        this.X0 = i;
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.Helper
    public void updateConstraints(ConstraintWidgetContainer constraintWidgetContainer) {
        captureWidgets();
    }

    public void measure(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        while (this.j1 == null && getParent() != null) {
            this.j1 = ((ConstraintWidgetContainer) getParent()).getMeasurer();
        }
        BasicMeasure.Measure measure = this.i1;
        measure.a = dimensionBehaviour;
        measure.b = dimensionBehaviour2;
        measure.c = i;
        measure.d = i2;
        this.j1.measure(constraintWidget, measure);
        constraintWidget.setWidth(this.i1.e);
        constraintWidget.setHeight(this.i1.f);
        constraintWidget.setHasBaseline(this.i1.h);
        constraintWidget.setBaselineDistance(this.i1.g);
    }
}
