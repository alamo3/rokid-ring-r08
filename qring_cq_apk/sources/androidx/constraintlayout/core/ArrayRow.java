package androidx.constraintlayout.core;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ArrayRow implements LinearSystem.Row {
    public ArrayRowVariables e;
    public SolverVariable a = null;
    public float b = 0.0f;
    public boolean c = false;
    public ArrayList d = new ArrayList();
    public boolean f = false;

    public interface ArrayRowVariables {
        void add(SolverVariable solverVariable, float f, boolean z);

        void clear();

        boolean contains(SolverVariable solverVariable);

        void display();

        void divideByAmount(float f);

        float get(SolverVariable solverVariable);

        int getCurrentSize();

        SolverVariable getVariable(int i);

        float getVariableValue(int i);

        int indexOf(SolverVariable solverVariable);

        void invert();

        void put(SolverVariable solverVariable, float f);

        float remove(SolverVariable solverVariable, boolean z);

        int sizeInBytes();

        float use(ArrayRow arrayRow, boolean z);
    }

    public ArrayRow() {
    }

    private boolean isNew(SolverVariable solverVariable, LinearSystem linearSystem) {
        return solverVariable.m <= 1;
    }

    private SolverVariable pickPivotInVariables(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int currentSize = this.e.getCurrentSize();
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i = 0; i < currentSize; i++) {
            float variableValue = this.e.getVariableValue(i);
            if (variableValue < 0.0f) {
                SolverVariable variable = this.e.getVariable(i);
                if ((zArr == null || !zArr[variable.c]) && variable != solverVariable && (((type = variable.j) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && variableValue < f)) {
                    f = variableValue;
                    solverVariable2 = variable;
                }
            }
        }
        return solverVariable2;
    }

    public ArrayRow addError(LinearSystem linearSystem, int i) {
        this.e.put(linearSystem.createErrorVariable(i, "ep"), 1.0f);
        this.e.put(linearSystem.createErrorVariable(i, "em"), -1.0f);
        return this;
    }

    public ArrayRow addSingleError(SolverVariable solverVariable, int i) {
        this.e.put(solverVariable, i);
        return this;
    }

    public boolean chooseSubject(LinearSystem linearSystem) {
        boolean z;
        SolverVariable solverVariableChooseSubjectInVariables = chooseSubjectInVariables(linearSystem);
        if (solverVariableChooseSubjectInVariables == null) {
            z = true;
        } else {
            pivot(solverVariableChooseSubjectInVariables);
            z = false;
        }
        if (this.e.getCurrentSize() == 0) {
            this.f = true;
        }
        return z;
    }

    public SolverVariable chooseSubjectInVariables(LinearSystem linearSystem) {
        int currentSize = this.e.getCurrentSize();
        SolverVariable solverVariable = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z = false;
        boolean z2 = false;
        SolverVariable solverVariable2 = null;
        for (int i = 0; i < currentSize; i++) {
            float variableValue = this.e.getVariableValue(i);
            SolverVariable variable = this.e.getVariable(i);
            if (variable.j == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null || f > variableValue) {
                    boolean zIsNew = isNew(variable, linearSystem);
                    z = zIsNew;
                    f = variableValue;
                    solverVariable = variable;
                } else if (!z && isNew(variable, linearSystem)) {
                    f = variableValue;
                    solverVariable = variable;
                    z = true;
                }
            } else if (solverVariable == null && variableValue < 0.0f) {
                if (solverVariable2 == null || f2 > variableValue) {
                    boolean zIsNew2 = isNew(variable, linearSystem);
                    z2 = zIsNew2;
                    f2 = variableValue;
                    solverVariable2 = variable;
                } else if (!z2 && isNew(variable, linearSystem)) {
                    f2 = variableValue;
                    solverVariable2 = variable;
                    z2 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.e.clear();
        this.a = null;
        this.b = 0.0f;
    }

    public ArrayRow createRowCentering(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2) {
        if (solverVariable2 == solverVariable3) {
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable4, 1.0f);
            this.e.put(solverVariable2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
            this.e.put(solverVariable3, -1.0f);
            this.e.put(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.e.put(solverVariable, -1.0f);
            this.e.put(solverVariable2, 1.0f);
            this.b = i;
        } else if (f >= 1.0f) {
            this.e.put(solverVariable4, -1.0f);
            this.e.put(solverVariable3, 1.0f);
            this.b = -i2;
        } else {
            float f2 = 1.0f - f;
            this.e.put(solverVariable, f2 * 1.0f);
            this.e.put(solverVariable2, f2 * (-1.0f));
            this.e.put(solverVariable3, (-1.0f) * f);
            this.e.put(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    public ArrayRow createRowDefinition(SolverVariable solverVariable, int i) {
        this.a = solverVariable;
        float f = i;
        solverVariable.f = f;
        this.b = f;
        this.f = true;
        return this;
    }

    public ArrayRow createRowDimensionPercent(SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        this.e.put(solverVariable, -1.0f);
        this.e.put(solverVariable2, f);
        return this;
    }

    public ArrayRow createRowDimensionRatio(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.e.put(solverVariable, -1.0f);
        this.e.put(solverVariable2, 1.0f);
        this.e.put(solverVariable3, f);
        this.e.put(solverVariable4, -f);
        return this;
    }

    public ArrayRow createRowEqualDimension(float f, float f2, float f3, SolverVariable solverVariable, int i, SolverVariable solverVariable2, int i2, SolverVariable solverVariable3, int i3, SolverVariable solverVariable4, int i4) {
        if (f2 == 0.0f || f == f3) {
            this.b = ((-i) - i2) + i3 + i4;
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
            this.e.put(solverVariable4, 1.0f);
            this.e.put(solverVariable3, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.b = ((-i) - i2) + (i3 * f4) + (i4 * f4);
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
            this.e.put(solverVariable4, f4);
            this.e.put(solverVariable3, -f4);
        }
        return this;
    }

    public ArrayRow createRowEqualMatchDimensions(float f, float f2, float f3, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
            this.e.put(solverVariable4, 1.0f);
            this.e.put(solverVariable3, -1.0f);
        } else if (f == 0.0f) {
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
        } else if (f3 == 0.0f) {
            this.e.put(solverVariable3, 1.0f);
            this.e.put(solverVariable4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
            this.e.put(solverVariable4, f4);
            this.e.put(solverVariable3, -f4);
        }
        return this;
    }

    public ArrayRow createRowEquals(SolverVariable solverVariable, int i) {
        if (i < 0) {
            this.b = i * (-1);
            this.e.put(solverVariable, 1.0f);
        } else {
            this.b = i;
            this.e.put(solverVariable, -1.0f);
        }
        return this;
    }

    public ArrayRow createRowGreaterThan(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
            this.e.put(solverVariable3, -1.0f);
        } else {
            this.e.put(solverVariable, -1.0f);
            this.e.put(solverVariable2, 1.0f);
            this.e.put(solverVariable3, 1.0f);
        }
        return this;
    }

    public ArrayRow createRowLowerThan(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
            this.e.put(solverVariable3, 1.0f);
        } else {
            this.e.put(solverVariable, -1.0f);
            this.e.put(solverVariable2, 1.0f);
            this.e.put(solverVariable3, -1.0f);
        }
        return this;
    }

    public ArrayRow createRowWithAngle(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.e.put(solverVariable3, 0.5f);
        this.e.put(solverVariable4, 0.5f);
        this.e.put(solverVariable, -0.5f);
        this.e.put(solverVariable2, -0.5f);
        this.b = -f;
        return this;
    }

    public void ensurePositiveConstant() {
        float f = this.b;
        if (f < 0.0f) {
            this.b = f * (-1.0f);
            this.e.invert();
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public SolverVariable getKey() {
        return this.a;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public SolverVariable getPivotCandidate(LinearSystem linearSystem, boolean[] zArr) {
        return pickPivotInVariables(zArr, null);
    }

    public boolean hasKeyVariable() {
        SolverVariable solverVariable = this.a;
        return solverVariable != null && (solverVariable.j == SolverVariable.Type.UNRESTRICTED || this.b >= 0.0f);
    }

    public boolean hasVariable(SolverVariable solverVariable) {
        return this.e.contains(solverVariable);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void initFromRow(LinearSystem.Row row) {
        if (row instanceof ArrayRow) {
            ArrayRow arrayRow = (ArrayRow) row;
            this.a = null;
            this.e.clear();
            for (int i = 0; i < arrayRow.e.getCurrentSize(); i++) {
                this.e.add(arrayRow.e.getVariable(i), arrayRow.e.getVariableValue(i), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        return this.a == null && this.b == 0.0f && this.e.getCurrentSize() == 0;
    }

    public SolverVariable pickPivot(SolverVariable solverVariable) {
        return pickPivotInVariables(null, solverVariable);
    }

    public void pivot(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.a;
        if (solverVariable2 != null) {
            this.e.put(solverVariable2, -1.0f);
            this.a.d = -1;
            this.a = null;
        }
        float fRemove = this.e.remove(solverVariable, true) * (-1.0f);
        this.a = solverVariable;
        if (fRemove == 1.0f) {
            return;
        }
        this.b /= fRemove;
        this.e.divideByAmount(fRemove);
    }

    public void reset() {
        this.a = null;
        this.e.clear();
        this.b = 0.0f;
        this.f = false;
    }

    public int sizeInBytes() {
        return (this.a != null ? 4 : 0) + 8 + this.e.sizeInBytes();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toReadableString() {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.ArrayRow.toReadableString():java.lang.String");
    }

    public String toString() {
        return toReadableString();
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromFinalVariable(LinearSystem linearSystem, SolverVariable solverVariable, boolean z) {
        if (solverVariable == null || !solverVariable.g) {
            return;
        }
        this.b += solverVariable.f * this.e.get(solverVariable);
        this.e.remove(solverVariable, z);
        if (z) {
            solverVariable.removeFromRow(this);
        }
        if (LinearSystem.t && this.e.getCurrentSize() == 0) {
            this.f = true;
            linearSystem.a = true;
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromRow(LinearSystem linearSystem, ArrayRow arrayRow, boolean z) {
        this.b += arrayRow.b * this.e.use(arrayRow, z);
        if (z) {
            arrayRow.a.removeFromRow(this);
        }
        if (LinearSystem.t && this.a != null && this.e.getCurrentSize() == 0) {
            this.f = true;
            linearSystem.a = true;
        }
    }

    public void updateFromSynonymVariable(LinearSystem linearSystem, SolverVariable solverVariable, boolean z) {
        if (solverVariable == null || !solverVariable.n) {
            return;
        }
        float f = this.e.get(solverVariable);
        this.b += solverVariable.p * f;
        this.e.remove(solverVariable, z);
        if (z) {
            solverVariable.removeFromRow(this);
        }
        this.e.add(linearSystem.n.d[solverVariable.o], f, z);
        if (LinearSystem.t && this.e.getCurrentSize() == 0) {
            this.f = true;
            linearSystem.a = true;
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromSystem(LinearSystem linearSystem) {
        if (linearSystem.g.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int currentSize = this.e.getCurrentSize();
            for (int i = 0; i < currentSize; i++) {
                SolverVariable variable = this.e.getVariable(i);
                if (variable.d != -1 || variable.g || variable.n) {
                    this.d.add(variable);
                }
            }
            int size = this.d.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    SolverVariable solverVariable = (SolverVariable) this.d.get(i2);
                    if (solverVariable.g) {
                        updateFromFinalVariable(linearSystem, solverVariable, true);
                    } else if (solverVariable.n) {
                        updateFromSynonymVariable(linearSystem, solverVariable, true);
                    } else {
                        updateFromRow(linearSystem, linearSystem.g[solverVariable.d], true);
                    }
                }
                this.d.clear();
            } else {
                z = true;
            }
        }
        if (LinearSystem.t && this.a != null && this.e.getCurrentSize() == 0) {
            this.f = true;
            linearSystem.a = true;
        }
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void addError(SolverVariable solverVariable) {
        int i = solverVariable.e;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.e.put(solverVariable, f);
    }

    public ArrayRow createRowEquals(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (!z) {
            this.e.put(solverVariable, -1.0f);
            this.e.put(solverVariable2, 1.0f);
        } else {
            this.e.put(solverVariable, 1.0f);
            this.e.put(solverVariable2, -1.0f);
        }
        return this;
    }

    public ArrayRow(Cache cache) {
        this.e = new ArrayLinkedVariables(this, cache);
    }

    public ArrayRow createRowGreaterThan(SolverVariable solverVariable, int i, SolverVariable solverVariable2) {
        this.b = i;
        this.e.put(solverVariable, -1.0f);
        return this;
    }
}
