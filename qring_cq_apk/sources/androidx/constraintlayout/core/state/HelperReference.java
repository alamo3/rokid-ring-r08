package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.helpers.Facade;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class HelperReference extends ConstraintReference implements Facade {
    public final State j0;
    public final State.Helper k0;
    public ArrayList l0;
    public HelperWidget m0;

    public HelperReference(State state, State.Helper helper) {
        super(state);
        this.l0 = new ArrayList();
        this.j0 = state;
        this.k0 = helper;
    }

    public HelperReference add(Object... objArr) {
        Collections.addAll(this.l0, objArr);
        return this;
    }

    @Override // androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
    }

    @Override // androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public ConstraintWidget getConstraintWidget() {
        return getHelperWidget();
    }

    public HelperWidget getHelperWidget() {
        return this.m0;
    }

    public State.Helper getType() {
        return this.k0;
    }

    public void setHelperWidget(HelperWidget helperWidget) {
        this.m0 = helperWidget;
    }
}
