package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends HelperWidget {
    public int X0 = 0;
    public boolean Y0 = true;
    public int Z0 = 0;
    public boolean a1 = false;

    public Barrier() {
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void addToSolver(LinearSystem linearSystem, boolean z) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z2;
        int i;
        int i2;
        int i3;
        ConstraintAnchor[] constraintAnchorArr2 = this.Y;
        constraintAnchorArr2[0] = this.Q;
        constraintAnchorArr2[2] = this.R;
        constraintAnchorArr2[1] = this.S;
        constraintAnchorArr2[3] = this.T;
        int i4 = 0;
        while (true) {
            constraintAnchorArr = this.Y;
            if (i4 >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i4];
            constraintAnchor.i = linearSystem.createObjectVariable(constraintAnchor);
            i4++;
        }
        int i5 = this.X0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i5];
        if (!this.a1) {
            allSolved();
        }
        if (this.a1) {
            this.a1 = false;
            int i6 = this.X0;
            if (i6 == 0 || i6 == 1) {
                linearSystem.addEquality(this.Q.i, this.h0);
                linearSystem.addEquality(this.S.i, this.h0);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    linearSystem.addEquality(this.R.i, this.i0);
                    linearSystem.addEquality(this.T.i, this.i0);
                    return;
                }
                return;
            }
        }
        for (int i7 = 0; i7 < this.W0; i7++) {
            ConstraintWidget constraintWidget = this.V0[i7];
            if ((this.Y0 || constraintWidget.allowedInBarrier()) && ((((i2 = this.X0) == 0 || i2 == 1) && constraintWidget.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.Q.f != null && constraintWidget.S.f != null) || (((i3 = this.X0) == 2 || i3 == 3) && constraintWidget.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.R.f != null && constraintWidget.T.f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = this.Q.hasCenteredDependents() || this.S.hasCenteredDependents();
        boolean z4 = this.R.hasCenteredDependents() || this.T.hasCenteredDependents();
        int i8 = !(!z2 && (((i = this.X0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        for (int i9 = 0; i9 < this.W0; i9++) {
            ConstraintWidget constraintWidget2 = this.V0[i9];
            if (this.Y0 || constraintWidget2.allowedInBarrier()) {
                SolverVariable solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget2.Y[this.X0]);
                ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.Y;
                int i10 = this.X0;
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr3[i10];
                constraintAnchor3.i = solverVariableCreateObjectVariable;
                ConstraintAnchor constraintAnchor4 = constraintAnchor3.f;
                int i11 = (constraintAnchor4 == null || constraintAnchor4.d != this) ? 0 : constraintAnchor3.g;
                if (i10 == 0 || i10 == 2) {
                    linearSystem.addLowerBarrier(constraintAnchor2.i, solverVariableCreateObjectVariable, this.Z0 - i11, z2);
                } else {
                    linearSystem.addGreaterBarrier(constraintAnchor2.i, solverVariableCreateObjectVariable, this.Z0 + i11, z2);
                }
                linearSystem.addEquality(constraintAnchor2.i, solverVariableCreateObjectVariable, this.Z0 + i11, i8);
            }
        }
        int i12 = this.X0;
        if (i12 == 0) {
            linearSystem.addEquality(this.S.i, this.Q.i, 0, 8);
            linearSystem.addEquality(this.Q.i, this.c0.S.i, 0, 4);
            linearSystem.addEquality(this.Q.i, this.c0.Q.i, 0, 0);
            return;
        }
        if (i12 == 1) {
            linearSystem.addEquality(this.Q.i, this.S.i, 0, 8);
            linearSystem.addEquality(this.Q.i, this.c0.Q.i, 0, 4);
            linearSystem.addEquality(this.Q.i, this.c0.S.i, 0, 0);
        } else if (i12 == 2) {
            linearSystem.addEquality(this.T.i, this.R.i, 0, 8);
            linearSystem.addEquality(this.R.i, this.c0.T.i, 0, 4);
            linearSystem.addEquality(this.R.i, this.c0.R.i, 0, 0);
        } else if (i12 == 3) {
            linearSystem.addEquality(this.R.i, this.T.i, 0, 8);
            linearSystem.addEquality(this.R.i, this.c0.R.i, 0, 4);
            linearSystem.addEquality(this.R.i, this.c0.T.i, 0, 0);
        }
    }

    public boolean allSolved() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.W0;
            if (i4 >= i) {
                break;
            }
            ConstraintWidget constraintWidget = this.V0[i4];
            if ((this.Y0 || constraintWidget.allowedInBarrier()) && ((((i2 = this.X0) == 0 || i2 == 1) && !constraintWidget.isResolvedHorizontally()) || (((i3 = this.X0) == 2 || i3 == 3) && !constraintWidget.isResolvedVertically()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.W0; i5++) {
            ConstraintWidget constraintWidget2 = this.V0[i5];
            if (this.Y0 || constraintWidget2.allowedInBarrier()) {
                if (!z2) {
                    int i6 = this.X0;
                    if (i6 == 0) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue();
                    } else if (i6 == 1) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue();
                    } else if (i6 == 2) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue();
                    } else if (i6 == 3) {
                        iMax = constraintWidget2.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue();
                    }
                    z2 = true;
                }
                int i7 = this.X0;
                if (i7 == 0) {
                    iMax = Math.min(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, constraintWidget2.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue());
                }
            }
        }
        int i8 = iMax + this.Z0;
        int i9 = this.X0;
        if (i9 == 0 || i9 == 1) {
            setFinalHorizontal(i8, i8);
        } else {
            setFinalVertical(i8, i8);
        }
        this.a1 = true;
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean allowedInBarrier() {
        return true;
    }

    @Deprecated
    public boolean allowsGoneWidget() {
        return this.Y0;
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.ConstraintWidget
    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.copy(constraintWidget, map);
        Barrier barrier = (Barrier) constraintWidget;
        this.X0 = barrier.X0;
        this.Y0 = barrier.Y0;
        this.Z0 = barrier.Z0;
    }

    public boolean getAllowsGoneWidget() {
        return this.Y0;
    }

    public int getBarrierType() {
        return this.X0;
    }

    public int getMargin() {
        return this.Z0;
    }

    public int getOrientation() {
        int i = this.X0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean isResolvedHorizontally() {
        return this.a1;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean isResolvedVertically() {
        return this.a1;
    }

    public void markWidgets() {
        for (int i = 0; i < this.W0; i++) {
            ConstraintWidget constraintWidget = this.V0[i];
            if (this.Y0 || constraintWidget.allowedInBarrier()) {
                int i2 = this.X0;
                if (i2 == 0 || i2 == 1) {
                    constraintWidget.setInBarrier(0, true);
                } else if (i2 == 2 || i2 == 3) {
                    constraintWidget.setInBarrier(1, true);
                }
            }
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.Y0 = z;
    }

    public void setBarrierType(int i) {
        this.X0 = i;
    }

    public void setMargin(int i) {
        this.Z0 = i;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public String toString() {
        String str = "[Barrier] " + getDebugName() + " {";
        for (int i = 0; i < this.W0; i++) {
            ConstraintWidget constraintWidget = this.V0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + constraintWidget.getDebugName();
        }
        return str + "}";
    }

    public Barrier(String str) {
        setDebugName(str);
    }
}
