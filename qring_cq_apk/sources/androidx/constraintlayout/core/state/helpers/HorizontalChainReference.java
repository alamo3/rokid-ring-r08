package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class HorizontalChainReference extends ChainReference {

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.helpers.HorizontalChainReference$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.Chain.values().length];
            a = iArr;
            try {
                iArr[State.Chain.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[State.Chain.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[State.Chain.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HorizontalChainReference(State state) {
        super(state, State.Helper.HORIZONTAL_CHAIN);
    }

    @Override // androidx.constraintlayout.core.state.HelperReference, androidx.constraintlayout.core.state.ConstraintReference, androidx.constraintlayout.core.state.Reference
    public void apply() {
        Iterator it = this.l0.iterator();
        while (it.hasNext()) {
            this.j0.constraints(it.next()).clearHorizontal();
        }
        Iterator it2 = this.l0.iterator();
        ConstraintReference constraintReference = null;
        ConstraintReference constraintReference2 = null;
        while (it2.hasNext()) {
            ConstraintReference constraintReferenceConstraints = this.j0.constraints(it2.next());
            if (constraintReference2 == null) {
                Object obj = this.O;
                if (obj != null) {
                    constraintReferenceConstraints.startToStart(obj).margin(this.m).marginGone(this.s);
                } else {
                    Object obj2 = this.P;
                    if (obj2 != null) {
                        constraintReferenceConstraints.startToEnd(obj2).margin(this.m).marginGone(this.s);
                    } else {
                        Object obj3 = this.K;
                        if (obj3 != null) {
                            constraintReferenceConstraints.startToStart(obj3).margin(this.k).marginGone(this.q);
                        } else {
                            Object obj4 = this.L;
                            if (obj4 != null) {
                                constraintReferenceConstraints.startToEnd(obj4).margin(this.k).marginGone(this.q);
                            } else {
                                constraintReferenceConstraints.startToStart(State.f);
                            }
                        }
                    }
                }
                constraintReference2 = constraintReferenceConstraints;
            }
            if (constraintReference != null) {
                constraintReference.endToStart(constraintReferenceConstraints.getKey());
                constraintReferenceConstraints.startToEnd(constraintReference.getKey());
            }
            constraintReference = constraintReferenceConstraints;
        }
        if (constraintReference != null) {
            Object obj5 = this.Q;
            if (obj5 != null) {
                constraintReference.endToStart(obj5).margin(this.n).marginGone(this.t);
            } else {
                Object obj6 = this.R;
                if (obj6 != null) {
                    constraintReference.endToEnd(obj6).margin(this.n).marginGone(this.t);
                } else {
                    Object obj7 = this.M;
                    if (obj7 != null) {
                        constraintReference.endToStart(obj7).margin(this.l).marginGone(this.r);
                    } else {
                        Object obj8 = this.N;
                        if (obj8 != null) {
                            constraintReference.endToEnd(obj8).margin(this.l).marginGone(this.r);
                        } else {
                            constraintReference.endToEnd(State.f);
                        }
                    }
                }
            }
        }
        if (constraintReference2 == null) {
            return;
        }
        float f = this.n0;
        if (f != 0.5f) {
            constraintReference2.horizontalBias(f);
        }
        int i = AnonymousClass1.a[this.o0.ordinal()];
        if (i == 1) {
            constraintReference2.setHorizontalChainStyle(0);
        } else if (i == 2) {
            constraintReference2.setHorizontalChainStyle(1);
        } else {
            if (i != 3) {
                return;
            }
            constraintReference2.setHorizontalChainStyle(2);
        }
    }
}
