package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.target.Target;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintProperties {
    public ConstraintLayout.LayoutParams a;
    public View b;

    public ConstraintProperties(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.LayoutParams)) {
            throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
        }
        this.a = (ConstraintLayout.LayoutParams) layoutParams;
        this.b = view;
    }

    private String sideToString(int i) {
        switch (i) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public ConstraintProperties addToHorizontalChain(int i, int i2) {
        connect(1, i, i == 0 ? 1 : 2, 0);
        connect(2, i2, i2 == 0 ? 2 : 1, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i)).connect(2, this.b.getId(), 1, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i2)).connect(1, this.b.getId(), 2, 0);
        }
        return this;
    }

    public ConstraintProperties addToHorizontalChainRTL(int i, int i2) {
        connect(6, i, i == 0 ? 6 : 7, 0);
        connect(7, i2, i2 == 0 ? 7 : 6, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i)).connect(7, this.b.getId(), 6, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i2)).connect(6, this.b.getId(), 7, 0);
        }
        return this;
    }

    public ConstraintProperties addToVerticalChain(int i, int i2) {
        connect(3, i, i == 0 ? 3 : 4, 0);
        connect(4, i2, i2 == 0 ? 4 : 3, 0);
        if (i != 0) {
            new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i)).connect(4, this.b.getId(), 3, 0);
        }
        if (i2 != 0) {
            new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i2)).connect(3, this.b.getId(), 4, 0);
        }
        return this;
    }

    public ConstraintProperties alpha(float f) {
        this.b.setAlpha(f);
        return this;
    }

    public void apply() {
    }

    public ConstraintProperties center(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        if (i3 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        if (i2 == 1 || i2 == 2) {
            connect(1, i, i2, i3);
            connect(2, i4, i5, i6);
            this.a.G = f;
        } else if (i2 == 6 || i2 == 7) {
            connect(6, i, i2, i3);
            connect(7, i4, i5, i6);
            this.a.G = f;
        } else {
            connect(3, i, i2, i3);
            connect(4, i4, i5, i6);
            this.a.H = f;
        }
        return this;
    }

    public ConstraintProperties centerHorizontally(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        connect(1, i, i2, i3);
        connect(2, i4, i5, i6);
        this.a.G = f;
        return this;
    }

    public ConstraintProperties centerHorizontallyRtl(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        connect(6, i, i2, i3);
        connect(7, i4, i5, i6);
        this.a.G = f;
        return this;
    }

    public ConstraintProperties centerVertically(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        connect(3, i, i2, i3);
        connect(4, i4, i5, i6);
        this.a.H = f;
        return this;
    }

    public ConstraintProperties connect(int i, int i2, int i3, int i4) {
        switch (i) {
            case 1:
                if (i3 == 1) {
                    ConstraintLayout.LayoutParams layoutParams = this.a;
                    layoutParams.e = i2;
                    layoutParams.f = -1;
                } else {
                    if (i3 != 2) {
                        throw new IllegalArgumentException("Left to " + sideToString(i3) + " undefined");
                    }
                    ConstraintLayout.LayoutParams layoutParams2 = this.a;
                    layoutParams2.f = i2;
                    layoutParams2.e = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.a).leftMargin = i4;
                return this;
            case 2:
                if (i3 == 1) {
                    ConstraintLayout.LayoutParams layoutParams3 = this.a;
                    layoutParams3.g = i2;
                    layoutParams3.h = -1;
                } else {
                    if (i3 != 2) {
                        throw new IllegalArgumentException("right to " + sideToString(i3) + " undefined");
                    }
                    ConstraintLayout.LayoutParams layoutParams4 = this.a;
                    layoutParams4.h = i2;
                    layoutParams4.g = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.a).rightMargin = i4;
                return this;
            case 3:
                if (i3 == 3) {
                    ConstraintLayout.LayoutParams layoutParams5 = this.a;
                    layoutParams5.i = i2;
                    layoutParams5.j = -1;
                    layoutParams5.m = -1;
                    layoutParams5.n = -1;
                    layoutParams5.o = -1;
                } else {
                    if (i3 != 4) {
                        throw new IllegalArgumentException("right to " + sideToString(i3) + " undefined");
                    }
                    ConstraintLayout.LayoutParams layoutParams6 = this.a;
                    layoutParams6.j = i2;
                    layoutParams6.i = -1;
                    layoutParams6.m = -1;
                    layoutParams6.n = -1;
                    layoutParams6.o = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.a).topMargin = i4;
                return this;
            case 4:
                if (i3 == 4) {
                    ConstraintLayout.LayoutParams layoutParams7 = this.a;
                    layoutParams7.l = i2;
                    layoutParams7.k = -1;
                    layoutParams7.m = -1;
                    layoutParams7.n = -1;
                    layoutParams7.o = -1;
                } else {
                    if (i3 != 3) {
                        throw new IllegalArgumentException("right to " + sideToString(i3) + " undefined");
                    }
                    ConstraintLayout.LayoutParams layoutParams8 = this.a;
                    layoutParams8.k = i2;
                    layoutParams8.l = -1;
                    layoutParams8.m = -1;
                    layoutParams8.n = -1;
                    layoutParams8.o = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.a).bottomMargin = i4;
                return this;
            case 5:
                if (i3 == 5) {
                    ConstraintLayout.LayoutParams layoutParams9 = this.a;
                    layoutParams9.m = i2;
                    layoutParams9.l = -1;
                    layoutParams9.k = -1;
                    layoutParams9.i = -1;
                    layoutParams9.j = -1;
                }
                if (i3 == 3) {
                    ConstraintLayout.LayoutParams layoutParams10 = this.a;
                    layoutParams10.n = i2;
                    layoutParams10.l = -1;
                    layoutParams10.k = -1;
                    layoutParams10.i = -1;
                    layoutParams10.j = -1;
                } else {
                    if (i3 != 4) {
                        throw new IllegalArgumentException("right to " + sideToString(i3) + " undefined");
                    }
                    ConstraintLayout.LayoutParams layoutParams11 = this.a;
                    layoutParams11.o = i2;
                    layoutParams11.l = -1;
                    layoutParams11.k = -1;
                    layoutParams11.i = -1;
                    layoutParams11.j = -1;
                }
                this.a.D = i4;
                return this;
            case 6:
                if (i3 == 6) {
                    ConstraintLayout.LayoutParams layoutParams12 = this.a;
                    layoutParams12.t = i2;
                    layoutParams12.s = -1;
                } else {
                    if (i3 != 7) {
                        throw new IllegalArgumentException("right to " + sideToString(i3) + " undefined");
                    }
                    ConstraintLayout.LayoutParams layoutParams13 = this.a;
                    layoutParams13.s = i2;
                    layoutParams13.t = -1;
                }
                this.a.setMarginStart(i4);
                return this;
            case 7:
                if (i3 == 7) {
                    ConstraintLayout.LayoutParams layoutParams14 = this.a;
                    layoutParams14.v = i2;
                    layoutParams14.u = -1;
                } else {
                    if (i3 != 6) {
                        throw new IllegalArgumentException("right to " + sideToString(i3) + " undefined");
                    }
                    ConstraintLayout.LayoutParams layoutParams15 = this.a;
                    layoutParams15.u = i2;
                    layoutParams15.v = -1;
                }
                this.a.setMarginEnd(i4);
                return this;
            default:
                throw new IllegalArgumentException(sideToString(i) + " to " + sideToString(i3) + " unknown");
        }
    }

    public ConstraintProperties constrainDefaultHeight(int i) {
        this.a.Q = i;
        return this;
    }

    public ConstraintProperties constrainDefaultWidth(int i) {
        this.a.P = i;
        return this;
    }

    public ConstraintProperties constrainHeight(int i) {
        ((ViewGroup.MarginLayoutParams) this.a).height = i;
        return this;
    }

    public ConstraintProperties constrainMaxHeight(int i) {
        this.a.U = i;
        return this;
    }

    public ConstraintProperties constrainMaxWidth(int i) {
        this.a.T = i;
        return this;
    }

    public ConstraintProperties constrainMinHeight(int i) {
        this.a.S = i;
        return this;
    }

    public ConstraintProperties constrainMinWidth(int i) {
        this.a.R = i;
        return this;
    }

    public ConstraintProperties constrainWidth(int i) {
        ((ViewGroup.MarginLayoutParams) this.a).width = i;
        return this;
    }

    public ConstraintProperties dimensionRatio(String str) {
        this.a.I = str;
        return this;
    }

    public ConstraintProperties elevation(float f) {
        this.b.setElevation(f);
        return this;
    }

    public ConstraintProperties goneMargin(int i, int i2) {
        switch (i) {
            case 1:
                this.a.w = i2;
                return this;
            case 2:
                this.a.y = i2;
                return this;
            case 3:
                this.a.x = i2;
                return this;
            case 4:
                this.a.z = i2;
                return this;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.a.A = i2;
                return this;
            case 7:
                this.a.B = i2;
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public ConstraintProperties horizontalBias(float f) {
        this.a.G = f;
        return this;
    }

    public ConstraintProperties horizontalChainStyle(int i) {
        this.a.N = i;
        return this;
    }

    public ConstraintProperties horizontalWeight(float f) {
        this.a.L = f;
        return this;
    }

    public ConstraintProperties margin(int i, int i2) {
        switch (i) {
            case 1:
                ((ViewGroup.MarginLayoutParams) this.a).leftMargin = i2;
                return this;
            case 2:
                ((ViewGroup.MarginLayoutParams) this.a).rightMargin = i2;
                return this;
            case 3:
                ((ViewGroup.MarginLayoutParams) this.a).topMargin = i2;
                return this;
            case 4:
                ((ViewGroup.MarginLayoutParams) this.a).bottomMargin = i2;
                return this;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.a.setMarginStart(i2);
                return this;
            case 7:
                this.a.setMarginEnd(i2);
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public ConstraintProperties removeConstraints(int i) {
        switch (i) {
            case 1:
                ConstraintLayout.LayoutParams layoutParams = this.a;
                layoutParams.f = -1;
                layoutParams.e = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = -1;
                layoutParams.w = Target.SIZE_ORIGINAL;
                return this;
            case 2:
                ConstraintLayout.LayoutParams layoutParams2 = this.a;
                layoutParams2.h = -1;
                layoutParams2.g = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = -1;
                layoutParams2.y = Target.SIZE_ORIGINAL;
                return this;
            case 3:
                ConstraintLayout.LayoutParams layoutParams3 = this.a;
                layoutParams3.j = -1;
                layoutParams3.i = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = -1;
                layoutParams3.x = Target.SIZE_ORIGINAL;
                return this;
            case 4:
                ConstraintLayout.LayoutParams layoutParams4 = this.a;
                layoutParams4.k = -1;
                layoutParams4.l = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = -1;
                layoutParams4.z = Target.SIZE_ORIGINAL;
                return this;
            case 5:
                this.a.m = -1;
                return this;
            case 6:
                ConstraintLayout.LayoutParams layoutParams5 = this.a;
                layoutParams5.s = -1;
                layoutParams5.t = -1;
                layoutParams5.setMarginStart(-1);
                this.a.A = Target.SIZE_ORIGINAL;
                return this;
            case 7:
                ConstraintLayout.LayoutParams layoutParams6 = this.a;
                layoutParams6.u = -1;
                layoutParams6.v = -1;
                layoutParams6.setMarginEnd(-1);
                this.a.B = Target.SIZE_ORIGINAL;
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public ConstraintProperties removeFromHorizontalChain() {
        ConstraintLayout.LayoutParams layoutParams = this.a;
        int i = layoutParams.f;
        int i2 = layoutParams.g;
        if (i == -1 && i2 == -1) {
            int i3 = layoutParams.s;
            int i4 = layoutParams.u;
            if (i3 != -1 || i4 != -1) {
                ConstraintProperties constraintProperties = new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i3));
                ConstraintProperties constraintProperties2 = new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i4));
                ConstraintLayout.LayoutParams layoutParams2 = this.a;
                if (i3 != -1 && i4 != -1) {
                    constraintProperties.connect(7, i4, 6, 0);
                    constraintProperties2.connect(6, i, 7, 0);
                } else if (i != -1 || i4 != -1) {
                    int i5 = layoutParams2.h;
                    if (i5 != -1) {
                        constraintProperties.connect(7, i5, 7, 0);
                    } else {
                        int i6 = layoutParams2.e;
                        if (i6 != -1) {
                            constraintProperties2.connect(6, i6, 6, 0);
                        }
                    }
                }
            }
            removeConstraints(6);
            removeConstraints(7);
        } else {
            ConstraintProperties constraintProperties3 = new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i));
            ConstraintProperties constraintProperties4 = new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i2));
            ConstraintLayout.LayoutParams layoutParams3 = this.a;
            if (i != -1 && i2 != -1) {
                constraintProperties3.connect(2, i2, 1, 0);
                constraintProperties4.connect(1, i, 2, 0);
            } else if (i != -1 || i2 != -1) {
                int i7 = layoutParams3.h;
                if (i7 != -1) {
                    constraintProperties3.connect(2, i7, 2, 0);
                } else {
                    int i8 = layoutParams3.e;
                    if (i8 != -1) {
                        constraintProperties4.connect(1, i8, 1, 0);
                    }
                }
            }
            removeConstraints(1);
            removeConstraints(2);
        }
        return this;
    }

    public ConstraintProperties removeFromVerticalChain() {
        ConstraintLayout.LayoutParams layoutParams = this.a;
        int i = layoutParams.j;
        int i2 = layoutParams.k;
        if (i != -1 || i2 != -1) {
            ConstraintProperties constraintProperties = new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i));
            ConstraintProperties constraintProperties2 = new ConstraintProperties(((ViewGroup) this.b.getParent()).findViewById(i2));
            ConstraintLayout.LayoutParams layoutParams2 = this.a;
            if (i != -1 && i2 != -1) {
                constraintProperties.connect(4, i2, 3, 0);
                constraintProperties2.connect(3, i, 4, 0);
            } else if (i != -1 || i2 != -1) {
                int i3 = layoutParams2.l;
                if (i3 != -1) {
                    constraintProperties.connect(4, i3, 4, 0);
                } else {
                    int i4 = layoutParams2.i;
                    if (i4 != -1) {
                        constraintProperties2.connect(3, i4, 3, 0);
                    }
                }
            }
        }
        removeConstraints(3);
        removeConstraints(4);
        return this;
    }

    public ConstraintProperties rotation(float f) {
        this.b.setRotation(f);
        return this;
    }

    public ConstraintProperties rotationX(float f) {
        this.b.setRotationX(f);
        return this;
    }

    public ConstraintProperties rotationY(float f) {
        this.b.setRotationY(f);
        return this;
    }

    public ConstraintProperties scaleX(float f) {
        this.b.setScaleY(f);
        return this;
    }

    public ConstraintProperties scaleY(float f) {
        return this;
    }

    public ConstraintProperties transformPivot(float f, float f2) {
        this.b.setPivotX(f);
        this.b.setPivotY(f2);
        return this;
    }

    public ConstraintProperties transformPivotX(float f) {
        this.b.setPivotX(f);
        return this;
    }

    public ConstraintProperties transformPivotY(float f) {
        this.b.setPivotY(f);
        return this;
    }

    public ConstraintProperties translation(float f, float f2) {
        this.b.setTranslationX(f);
        this.b.setTranslationY(f2);
        return this;
    }

    public ConstraintProperties translationX(float f) {
        this.b.setTranslationX(f);
        return this;
    }

    public ConstraintProperties translationY(float f) {
        this.b.setTranslationY(f);
        return this;
    }

    public ConstraintProperties translationZ(float f) {
        this.b.setTranslationZ(f);
        return this;
    }

    public ConstraintProperties verticalBias(float f) {
        this.a.H = f;
        return this;
    }

    public ConstraintProperties verticalChainStyle(int i) {
        this.a.O = i;
        return this;
    }

    public ConstraintProperties verticalWeight(float f) {
        this.a.M = f;
        return this;
    }

    public ConstraintProperties visibility(int i) {
        this.b.setVisibility(i);
        return this;
    }

    public ConstraintProperties centerHorizontally(int i) {
        if (i == 0) {
            center(0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            center(i, 2, 0, i, 1, 0, 0.5f);
        }
        return this;
    }

    public ConstraintProperties centerHorizontallyRtl(int i) {
        if (i == 0) {
            center(0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            center(i, 7, 0, i, 6, 0, 0.5f);
        }
        return this;
    }

    public ConstraintProperties centerVertically(int i) {
        if (i == 0) {
            center(0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            center(i, 4, 0, i, 3, 0, 0.5f);
        }
        return this;
    }
}
