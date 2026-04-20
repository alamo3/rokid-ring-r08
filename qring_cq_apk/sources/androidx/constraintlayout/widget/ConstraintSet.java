package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R;
import com.baidu.location.BDLocation;
import com.bumptech.glide.request.target.Target;
import com.king.logx.logger.Logger;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintSet {
    public static final int[] h = {0, 4, 8};
    public static SparseIntArray i = new SparseIntArray();
    public static SparseIntArray j = new SparseIntArray();
    public boolean a;
    public String b;
    public String c = "";
    public int d = 0;
    public HashMap e = new HashMap();
    public boolean f = true;
    public HashMap g = new HashMap();

    public static class Constraint {
        public int a;
        public String b;
        public final PropertySet c = new PropertySet();
        public final Motion d = new Motion();
        public final Layout e = new Layout();
        public final Transform f = new Transform();
        public HashMap g = new HashMap();
        public Delta h;

        /* JADX INFO: Access modifiers changed from: private */
        public void fillFrom(int i, ConstraintLayout.LayoutParams layoutParams) {
            this.a = i;
            Layout layout = this.e;
            layout.j = layoutParams.e;
            layout.k = layoutParams.f;
            layout.l = layoutParams.g;
            layout.m = layoutParams.h;
            layout.n = layoutParams.i;
            layout.o = layoutParams.j;
            layout.p = layoutParams.k;
            layout.q = layoutParams.l;
            layout.r = layoutParams.m;
            layout.s = layoutParams.n;
            layout.t = layoutParams.o;
            layout.u = layoutParams.s;
            layout.v = layoutParams.t;
            layout.w = layoutParams.u;
            layout.x = layoutParams.v;
            layout.y = layoutParams.G;
            layout.z = layoutParams.H;
            layout.A = layoutParams.I;
            layout.B = layoutParams.p;
            layout.C = layoutParams.q;
            layout.D = layoutParams.r;
            layout.E = layoutParams.X;
            layout.F = layoutParams.Y;
            layout.G = layoutParams.Z;
            layout.h = layoutParams.c;
            layout.f = layoutParams.a;
            layout.g = layoutParams.b;
            layout.d = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            layout.e = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            layout.H = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            layout.I = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            layout.J = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            layout.K = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            layout.N = layoutParams.D;
            layout.V = layoutParams.M;
            layout.W = layoutParams.L;
            layout.Y = layoutParams.O;
            layout.X = layoutParams.N;
            layout.n0 = layoutParams.a0;
            layout.o0 = layoutParams.b0;
            layout.Z = layoutParams.P;
            layout.a0 = layoutParams.Q;
            layout.b0 = layoutParams.T;
            layout.c0 = layoutParams.U;
            layout.d0 = layoutParams.R;
            layout.e0 = layoutParams.S;
            layout.f0 = layoutParams.V;
            layout.g0 = layoutParams.W;
            layout.m0 = layoutParams.c0;
            layout.P = layoutParams.x;
            layout.R = layoutParams.z;
            layout.O = layoutParams.w;
            layout.Q = layoutParams.y;
            layout.T = layoutParams.A;
            layout.S = layoutParams.B;
            layout.U = layoutParams.C;
            layout.q0 = layoutParams.d0;
            layout.L = layoutParams.getMarginEnd();
            this.e.M = layoutParams.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fillFromConstraints(ConstraintHelper constraintHelper, int i, Constraints.LayoutParams layoutParams) {
            fillFromConstraints(i, layoutParams);
            if (constraintHelper instanceof Barrier) {
                Layout layout = this.e;
                layout.j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                layout.h0 = barrier.getType();
                this.e.k0 = barrier.getReferencedIds();
                this.e.i0 = barrier.getMargin();
            }
        }

        private ConstraintAttribute get(String str, ConstraintAttribute.AttributeType attributeType) {
            if (!this.g.containsKey(str)) {
                ConstraintAttribute constraintAttribute = new ConstraintAttribute(str, attributeType);
                this.g.put(str, constraintAttribute);
                return constraintAttribute;
            }
            ConstraintAttribute constraintAttribute2 = (ConstraintAttribute) this.g.get(str);
            if (constraintAttribute2.getType() == attributeType) {
                return constraintAttribute2;
            }
            throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute2.getType().name());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setColorValue(String str, int i) {
            get(str, ConstraintAttribute.AttributeType.COLOR_TYPE).setColorValue(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFloatValue(String str, float f) {
            get(str, ConstraintAttribute.AttributeType.FLOAT_TYPE).setFloatValue(f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIntValue(String str, int i) {
            get(str, ConstraintAttribute.AttributeType.INT_TYPE).setIntValue(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringValue(String str, String str2) {
            get(str, ConstraintAttribute.AttributeType.STRING_TYPE).setStringValue(str2);
        }

        public void applyDelta(Constraint constraint) {
            Delta delta = this.h;
            if (delta != null) {
                delta.applyDelta(constraint);
            }
        }

        public void applyTo(ConstraintLayout.LayoutParams layoutParams) {
            Layout layout = this.e;
            layoutParams.e = layout.j;
            layoutParams.f = layout.k;
            layoutParams.g = layout.l;
            layoutParams.h = layout.m;
            layoutParams.i = layout.n;
            layoutParams.j = layout.o;
            layoutParams.k = layout.p;
            layoutParams.l = layout.q;
            layoutParams.m = layout.r;
            layoutParams.n = layout.s;
            layoutParams.o = layout.t;
            layoutParams.s = layout.u;
            layoutParams.t = layout.v;
            layoutParams.u = layout.w;
            layoutParams.v = layout.x;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = layout.H;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = layout.I;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = layout.J;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = layout.K;
            layoutParams.A = layout.T;
            layoutParams.B = layout.S;
            layoutParams.x = layout.P;
            layoutParams.z = layout.R;
            layoutParams.G = layout.y;
            layoutParams.H = layout.z;
            layoutParams.p = layout.B;
            layoutParams.q = layout.C;
            layoutParams.r = layout.D;
            layoutParams.I = layout.A;
            layoutParams.X = layout.E;
            layoutParams.Y = layout.F;
            layoutParams.M = layout.V;
            layoutParams.L = layout.W;
            layoutParams.O = layout.Y;
            layoutParams.N = layout.X;
            layoutParams.a0 = layout.n0;
            layoutParams.b0 = layout.o0;
            layoutParams.P = layout.Z;
            layoutParams.Q = layout.a0;
            layoutParams.T = layout.b0;
            layoutParams.U = layout.c0;
            layoutParams.R = layout.d0;
            layoutParams.S = layout.e0;
            layoutParams.V = layout.f0;
            layoutParams.W = layout.g0;
            layoutParams.Z = layout.G;
            layoutParams.c = layout.h;
            layoutParams.a = layout.f;
            layoutParams.b = layout.g;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = layout.d;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = layout.e;
            String str = layout.m0;
            if (str != null) {
                layoutParams.c0 = str;
            }
            layoutParams.d0 = layout.q0;
            layoutParams.setMarginStart(layout.M);
            layoutParams.setMarginEnd(this.e.L);
            layoutParams.validate();
        }

        public void printDelta(String str) {
            Delta delta = this.h;
            if (delta != null) {
                delta.printDelta(str);
            } else {
                Log.v(str, "DELTA IS NULL");
            }
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Constraint m5clone() {
            Constraint constraint = new Constraint();
            constraint.e.copyFrom(this.e);
            constraint.d.copyFrom(this.d);
            constraint.c.copyFrom(this.c);
            constraint.f.copyFrom(this.f);
            constraint.a = this.a;
            constraint.h = this.h;
            return constraint;
        }

        public static class Delta {
            public int[] a = new int[10];
            public int[] b = new int[10];
            public int c = 0;
            public int[] d = new int[10];
            public float[] e = new float[10];
            public int f = 0;
            public int[] g = new int[5];
            public String[] h = new String[5];
            public int i = 0;
            public int[] j = new int[4];
            public boolean[] k = new boolean[4];
            public int l = 0;

            public void add(int i, int i2) {
                int i3 = this.c;
                int[] iArr = this.a;
                if (i3 >= iArr.length) {
                    this.a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.b;
                    this.b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.a;
                int i4 = this.c;
                iArr3[i4] = i;
                int[] iArr4 = this.b;
                this.c = i4 + 1;
                iArr4[i4] = i2;
            }

            public void applyDelta(Constraint constraint) {
                for (int i = 0; i < this.c; i++) {
                    ConstraintSet.setDeltaValue(constraint, this.a[i], this.b[i]);
                }
                for (int i2 = 0; i2 < this.f; i2++) {
                    ConstraintSet.setDeltaValue(constraint, this.d[i2], this.e[i2]);
                }
                for (int i3 = 0; i3 < this.i; i3++) {
                    ConstraintSet.setDeltaValue(constraint, this.g[i3], this.h[i3]);
                }
                for (int i4 = 0; i4 < this.l; i4++) {
                    ConstraintSet.setDeltaValue(constraint, this.j[i4], this.k[i4]);
                }
            }

            @SuppressLint({"LogConditional"})
            public void printDelta(String str) {
                Log.v(str, "int");
                for (int i = 0; i < this.c; i++) {
                    Log.v(str, this.a[i] + " = " + this.b[i]);
                }
                Log.v(str, "float");
                for (int i2 = 0; i2 < this.f; i2++) {
                    Log.v(str, this.d[i2] + " = " + this.e[i2]);
                }
                Log.v(str, "strings");
                for (int i3 = 0; i3 < this.i; i3++) {
                    Log.v(str, this.g[i3] + " = " + this.h[i3]);
                }
                Log.v(str, "boolean");
                for (int i4 = 0; i4 < this.l; i4++) {
                    Log.v(str, this.j[i4] + " = " + this.k[i4]);
                }
            }

            public void add(int i, float f) {
                int i2 = this.f;
                int[] iArr = this.d;
                if (i2 >= iArr.length) {
                    this.d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.e;
                    this.e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.d;
                int i3 = this.f;
                iArr2[i3] = i;
                float[] fArr2 = this.e;
                this.f = i3 + 1;
                fArr2[i3] = f;
            }

            public void add(int i, String str) {
                int i2 = this.i;
                int[] iArr = this.g;
                if (i2 >= iArr.length) {
                    this.g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.h;
                    this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.g;
                int i3 = this.i;
                iArr2[i3] = i;
                String[] strArr2 = this.h;
                this.i = i3 + 1;
                strArr2[i3] = str;
            }

            public void add(int i, boolean z) {
                int i2 = this.l;
                int[] iArr = this.j;
                if (i2 >= iArr.length) {
                    this.j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.k;
                    this.k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.j;
                int i3 = this.l;
                iArr2[i3] = i;
                boolean[] zArr2 = this.k;
                this.l = i3 + 1;
                zArr2[i3] = z;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fillFromConstraints(int i, Constraints.LayoutParams layoutParams) {
            fillFrom(i, layoutParams);
            this.c.d = layoutParams.x0;
            Transform transform = this.f;
            transform.b = layoutParams.A0;
            transform.c = layoutParams.B0;
            transform.d = layoutParams.C0;
            transform.e = layoutParams.D0;
            transform.f = layoutParams.E0;
            transform.g = layoutParams.F0;
            transform.h = layoutParams.G0;
            transform.j = layoutParams.H0;
            transform.k = layoutParams.I0;
            transform.l = layoutParams.J0;
            transform.n = layoutParams.z0;
            transform.m = layoutParams.y0;
        }
    }

    public static class Layout {
        public static SparseIntArray r0;
        public int d;
        public int e;
        public int[] k0;
        public String l0;
        public String m0;
        public boolean a = false;
        public boolean b = false;
        public boolean c = false;
        public int f = -1;
        public int g = -1;
        public float h = -1.0f;
        public boolean i = true;
        public int j = -1;
        public int k = -1;
        public int l = -1;
        public int m = -1;
        public int n = -1;
        public int o = -1;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = -1;
        public int t = -1;
        public int u = -1;
        public int v = -1;
        public int w = -1;
        public int x = -1;
        public float y = 0.5f;
        public float z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Target.SIZE_ORIGINAL;
        public int P = Target.SIZE_ORIGINAL;
        public int Q = Target.SIZE_ORIGINAL;
        public int R = Target.SIZE_ORIGINAL;
        public int S = Target.SIZE_ORIGINAL;
        public int T = Target.SIZE_ORIGINAL;
        public int U = Target.SIZE_ORIGINAL;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;
        public int a0 = 0;
        public int b0 = 0;
        public int c0 = 0;
        public int d0 = 0;
        public int e0 = 0;
        public float f0 = 1.0f;
        public float g0 = 1.0f;
        public int h0 = -1;
        public int i0 = 0;
        public int j0 = -1;
        public boolean n0 = false;
        public boolean o0 = false;
        public boolean p0 = true;
        public int q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            r0 = sparseIntArray;
            sparseIntArray.append(R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            r0.append(R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
            r0.append(R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
            r0.append(R.styleable.Layout_layout_constraintRight_toRightOf, 29);
            r0.append(R.styleable.Layout_layout_constraintTop_toTopOf, 35);
            r0.append(R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
            r0.append(R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
            r0.append(R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            r0.append(R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            r0.append(R.styleable.Layout_layout_editor_absoluteX, 6);
            r0.append(R.styleable.Layout_layout_editor_absoluteY, 7);
            r0.append(R.styleable.Layout_layout_constraintGuide_begin, 17);
            r0.append(R.styleable.Layout_layout_constraintGuide_end, 18);
            r0.append(R.styleable.Layout_layout_constraintGuide_percent, 19);
            r0.append(R.styleable.Layout_guidelineUseRtl, 90);
            r0.append(R.styleable.Layout_android_orientation, 26);
            r0.append(R.styleable.Layout_layout_constraintStart_toEndOf, 31);
            r0.append(R.styleable.Layout_layout_constraintStart_toStartOf, 32);
            r0.append(R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
            r0.append(R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
            r0.append(R.styleable.Layout_layout_goneMarginLeft, 13);
            r0.append(R.styleable.Layout_layout_goneMarginTop, 16);
            r0.append(R.styleable.Layout_layout_goneMarginRight, 14);
            r0.append(R.styleable.Layout_layout_goneMarginBottom, 11);
            r0.append(R.styleable.Layout_layout_goneMarginStart, 15);
            r0.append(R.styleable.Layout_layout_goneMarginEnd, 12);
            r0.append(R.styleable.Layout_layout_constraintVertical_weight, 38);
            r0.append(R.styleable.Layout_layout_constraintHorizontal_weight, 37);
            r0.append(R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            r0.append(R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
            r0.append(R.styleable.Layout_layout_constraintHorizontal_bias, 20);
            r0.append(R.styleable.Layout_layout_constraintVertical_bias, 36);
            r0.append(R.styleable.Layout_layout_constraintDimensionRatio, 5);
            r0.append(R.styleable.Layout_layout_constraintLeft_creator, 91);
            r0.append(R.styleable.Layout_layout_constraintTop_creator, 91);
            r0.append(R.styleable.Layout_layout_constraintRight_creator, 91);
            r0.append(R.styleable.Layout_layout_constraintBottom_creator, 91);
            r0.append(R.styleable.Layout_layout_constraintBaseline_creator, 91);
            r0.append(R.styleable.Layout_android_layout_marginLeft, 23);
            r0.append(R.styleable.Layout_android_layout_marginRight, 27);
            r0.append(R.styleable.Layout_android_layout_marginStart, 30);
            r0.append(R.styleable.Layout_android_layout_marginEnd, 8);
            r0.append(R.styleable.Layout_android_layout_marginTop, 33);
            r0.append(R.styleable.Layout_android_layout_marginBottom, 2);
            r0.append(R.styleable.Layout_android_layout_width, 22);
            r0.append(R.styleable.Layout_android_layout_height, 21);
            r0.append(R.styleable.Layout_layout_constraintWidth, 41);
            r0.append(R.styleable.Layout_layout_constraintHeight, 42);
            r0.append(R.styleable.Layout_layout_constrainedWidth, 41);
            r0.append(R.styleable.Layout_layout_constrainedHeight, 42);
            r0.append(R.styleable.Layout_layout_wrapBehaviorInParent, 76);
            r0.append(R.styleable.Layout_layout_constraintCircle, 61);
            r0.append(R.styleable.Layout_layout_constraintCircleRadius, 62);
            r0.append(R.styleable.Layout_layout_constraintCircleAngle, 63);
            r0.append(R.styleable.Layout_layout_constraintWidth_percent, 69);
            r0.append(R.styleable.Layout_layout_constraintHeight_percent, 70);
            r0.append(R.styleable.Layout_chainUseRtl, 71);
            r0.append(R.styleable.Layout_barrierDirection, 72);
            r0.append(R.styleable.Layout_barrierMargin, 73);
            r0.append(R.styleable.Layout_constraint_referenced_ids, 74);
            r0.append(R.styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void copyFrom(Layout layout) {
            this.a = layout.a;
            this.d = layout.d;
            this.b = layout.b;
            this.e = layout.e;
            this.f = layout.f;
            this.g = layout.g;
            this.h = layout.h;
            this.i = layout.i;
            this.j = layout.j;
            this.k = layout.k;
            this.l = layout.l;
            this.m = layout.m;
            this.n = layout.n;
            this.o = layout.o;
            this.p = layout.p;
            this.q = layout.q;
            this.r = layout.r;
            this.s = layout.s;
            this.t = layout.t;
            this.u = layout.u;
            this.v = layout.v;
            this.w = layout.w;
            this.x = layout.x;
            this.y = layout.y;
            this.z = layout.z;
            this.A = layout.A;
            this.B = layout.B;
            this.C = layout.C;
            this.D = layout.D;
            this.E = layout.E;
            this.F = layout.F;
            this.G = layout.G;
            this.H = layout.H;
            this.I = layout.I;
            this.J = layout.J;
            this.K = layout.K;
            this.L = layout.L;
            this.M = layout.M;
            this.N = layout.N;
            this.O = layout.O;
            this.P = layout.P;
            this.Q = layout.Q;
            this.R = layout.R;
            this.S = layout.S;
            this.T = layout.T;
            this.U = layout.U;
            this.V = layout.V;
            this.W = layout.W;
            this.X = layout.X;
            this.Y = layout.Y;
            this.Z = layout.Z;
            this.a0 = layout.a0;
            this.b0 = layout.b0;
            this.c0 = layout.c0;
            this.d0 = layout.d0;
            this.e0 = layout.e0;
            this.f0 = layout.f0;
            this.g0 = layout.g0;
            this.h0 = layout.h0;
            this.i0 = layout.i0;
            this.j0 = layout.j0;
            this.m0 = layout.m0;
            int[] iArr = layout.k0;
            if (iArr == null || layout.l0 != null) {
                this.k0 = null;
            } else {
                this.k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.l0 = layout.l0;
            this.n0 = layout.n0;
            this.o0 = layout.o0;
            this.p0 = layout.p0;
            this.q0 = layout.q0;
        }

        public void dump(MotionScene motionScene, StringBuilder sb) {
            Field[] declaredFields = getClass().getDeclaredFields();
            sb.append("\n");
            for (Field field : declaredFields) {
                String name = field.getName();
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(this);
                        Class<?> type = field.getType();
                        if (type == Integer.TYPE) {
                            Integer num = (Integer) obj;
                            if (num.intValue() != -1) {
                                Object objLookUpConstraintName = motionScene.lookUpConstraintName(num.intValue());
                                sb.append(Logger.INDENT);
                                sb.append(name);
                                sb.append(" = \"");
                                sb.append(objLookUpConstraintName == null ? num : objLookUpConstraintName);
                                sb.append("\"\n");
                            }
                        } else if (type == Float.TYPE) {
                            Float f = (Float) obj;
                            if (f.floatValue() != -1.0f) {
                                sb.append(Logger.INDENT);
                                sb.append(name);
                                sb.append(" = \"");
                                sb.append(f);
                                sb.append("\"\n");
                            }
                        }
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public void fillFromAttributeList(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Layout);
            this.b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = r0.get(index);
                switch (i2) {
                    case 1:
                        this.r = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.q = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.q);
                        break;
                    case 4:
                        this.p = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.p);
                        break;
                    case 5:
                        this.A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.x = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.x);
                        break;
                    case 10:
                        this.w = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.w);
                        break;
                    case 11:
                        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                        break;
                    case 18:
                        this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                        break;
                    case 19:
                        this.h = typedArrayObtainStyledAttributes.getFloat(index, this.h);
                        break;
                    case 20:
                        this.y = typedArrayObtainStyledAttributes.getFloat(index, this.y);
                        break;
                    case 21:
                        this.e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.e);
                        break;
                    case 22:
                        this.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.j = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.j);
                        break;
                    case 25:
                        this.k = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.k);
                        break;
                    case VendorConstants.Operation.SET_CONFIGURATION /* 26 */:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.l = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.l);
                        break;
                    case VendorConstants.Operation.SET_MMI /* 29 */:
                        this.m = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.m);
                        break;
                    case VendorConstants.Operation.GET_INFO_REQ /* 30 */:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.u = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.u);
                        break;
                    case 32:
                        this.v = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.v);
                        break;
                    case 33:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.o = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.o);
                        break;
                    case 35:
                        this.n = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.n);
                        break;
                    case 36:
                        this.z = typedArrayObtainStyledAttributes.getFloat(index, this.z);
                        break;
                    case 37:
                        this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        ConstraintSet.parseDimensionConstraints(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case VendorConstants.Operation.SET_LLAPT_BRIGHTNESS /* 42 */:
                        ConstraintSet.parseDimensionConstraints(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i2) {
                            case 61:
                                this.B = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i2) {
                                    case 69:
                                        this.f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case BDLocation.TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL /* 71 */:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.h0 = typedArrayObtainStyledAttributes.getInt(index, this.h0);
                                        break;
                                    case 73:
                                        this.i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.i0);
                                        break;
                                    case 74:
                                        this.l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.p0);
                                        break;
                                    case 76:
                                        this.q0 = typedArrayObtainStyledAttributes.getInt(index, this.q0);
                                        break;
                                    case 77:
                                        this.s = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.s);
                                        break;
                                    case 78:
                                        this.t = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.t);
                                        break;
                                    case 79:
                                        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.a0 = typedArrayObtainStyledAttributes.getInt(index, this.a0);
                                        break;
                                    case 83:
                                        this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                        break;
                                    case 84:
                                        this.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.b0);
                                        break;
                                    case 85:
                                        this.e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.e0);
                                        break;
                                    case 86:
                                        this.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.d0);
                                        break;
                                    case 87:
                                        this.n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.n0);
                                        break;
                                    case 88:
                                        this.o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.o0);
                                        break;
                                    case 89:
                                        this.m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.i = typedArrayObtainStyledAttributes.getBoolean(index, this.i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + r0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + r0.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class Motion {
        public static SparseIntArray o;
        public boolean a = false;
        public int b = -1;
        public int c = 0;
        public String d = null;
        public int e = -1;
        public int f = 0;
        public float g = Float.NaN;
        public int h = -1;
        public float i = Float.NaN;
        public float j = Float.NaN;
        public int k = -1;
        public String l = null;
        public int m = -3;
        public int n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            o = sparseIntArray;
            sparseIntArray.append(R.styleable.Motion_motionPathRotate, 1);
            o.append(R.styleable.Motion_pathMotionArc, 2);
            o.append(R.styleable.Motion_transitionEasing, 3);
            o.append(R.styleable.Motion_drawPath, 4);
            o.append(R.styleable.Motion_animateRelativeTo, 5);
            o.append(R.styleable.Motion_animateCircleAngleTo, 6);
            o.append(R.styleable.Motion_motionStagger, 7);
            o.append(R.styleable.Motion_quantizeMotionSteps, 8);
            o.append(R.styleable.Motion_quantizeMotionPhase, 9);
            o.append(R.styleable.Motion_quantizeMotionInterpolator, 10);
        }

        public void copyFrom(Motion motion) {
            this.a = motion.a;
            this.b = motion.b;
            this.d = motion.d;
            this.e = motion.e;
            this.f = motion.f;
            this.i = motion.i;
            this.g = motion.g;
            this.h = motion.h;
        }

        public void fillFromAttributeList(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Motion);
            this.a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (o.get(index)) {
                    case 1:
                        this.i = typedArrayObtainStyledAttributes.getFloat(index, this.i);
                        break;
                    case 2:
                        this.e = typedArrayObtainStyledAttributes.getInt(index, this.e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.d = Easing.c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.b = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.b);
                        break;
                    case 6:
                        this.c = typedArrayObtainStyledAttributes.getInteger(index, this.c);
                        break;
                    case 7:
                        this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                        break;
                    case 8:
                        this.k = typedArrayObtainStyledAttributes.getInteger(index, this.k);
                        break;
                    case 9:
                        this.j = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                        break;
                    case 10:
                        int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i2 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.n = resourceId;
                            if (resourceId != -1) {
                                this.m = -2;
                            }
                        } else if (i2 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.l = string;
                            if (string.indexOf("/") > 0) {
                                this.n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.m = -2;
                            } else {
                                this.m = -1;
                            }
                        } else {
                            this.m = typedArrayObtainStyledAttributes.getInteger(index, this.n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class PropertySet {
        public boolean a = false;
        public int b = 0;
        public int c = 0;
        public float d = 1.0f;
        public float e = Float.NaN;

        public void copyFrom(PropertySet propertySet) {
            this.a = propertySet.a;
            this.b = propertySet.b;
            this.d = propertySet.d;
            this.e = propertySet.e;
            this.c = propertySet.c;
        }

        public void fillFromAttributeList(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PropertySet);
            this.a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.PropertySet_android_alpha) {
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                } else if (index == R.styleable.PropertySet_android_visibility) {
                    this.b = typedArrayObtainStyledAttributes.getInt(index, this.b);
                    this.b = ConstraintSet.h[this.b];
                } else if (index == R.styleable.PropertySet_visibilityMode) {
                    this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
                } else if (index == R.styleable.PropertySet_motionProgress) {
                    this.e = typedArrayObtainStyledAttributes.getFloat(index, this.e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class Transform {
        public static SparseIntArray o;
        public boolean a = false;
        public float b = 0.0f;
        public float c = 0.0f;
        public float d = 0.0f;
        public float e = 1.0f;
        public float f = 1.0f;
        public float g = Float.NaN;
        public float h = Float.NaN;
        public int i = -1;
        public float j = 0.0f;
        public float k = 0.0f;
        public float l = 0.0f;
        public boolean m = false;
        public float n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            o = sparseIntArray;
            sparseIntArray.append(R.styleable.Transform_android_rotation, 1);
            o.append(R.styleable.Transform_android_rotationX, 2);
            o.append(R.styleable.Transform_android_rotationY, 3);
            o.append(R.styleable.Transform_android_scaleX, 4);
            o.append(R.styleable.Transform_android_scaleY, 5);
            o.append(R.styleable.Transform_android_transformPivotX, 6);
            o.append(R.styleable.Transform_android_transformPivotY, 7);
            o.append(R.styleable.Transform_android_translationX, 8);
            o.append(R.styleable.Transform_android_translationY, 9);
            o.append(R.styleable.Transform_android_translationZ, 10);
            o.append(R.styleable.Transform_android_elevation, 11);
            o.append(R.styleable.Transform_transformPivotTarget, 12);
        }

        public void copyFrom(Transform transform) {
            this.a = transform.a;
            this.b = transform.b;
            this.c = transform.c;
            this.d = transform.d;
            this.e = transform.e;
            this.f = transform.f;
            this.g = transform.g;
            this.h = transform.h;
            this.i = transform.i;
            this.j = transform.j;
            this.k = transform.k;
            this.l = transform.l;
            this.m = transform.m;
            this.n = transform.n;
        }

        public void fillFromAttributeList(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Transform);
            this.a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (o.get(index)) {
                    case 1:
                        this.b = typedArrayObtainStyledAttributes.getFloat(index, this.b);
                        break;
                    case 2:
                        this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                        break;
                    case 3:
                        this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                        break;
                    case 4:
                        this.e = typedArrayObtainStyledAttributes.getFloat(index, this.e);
                        break;
                    case 5:
                        this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                        break;
                    case 6:
                        this.g = typedArrayObtainStyledAttributes.getDimension(index, this.g);
                        break;
                    case 7:
                        this.h = typedArrayObtainStyledAttributes.getDimension(index, this.h);
                        break;
                    case 8:
                        this.j = typedArrayObtainStyledAttributes.getDimension(index, this.j);
                        break;
                    case 9:
                        this.k = typedArrayObtainStyledAttributes.getDimension(index, this.k);
                        break;
                    case 10:
                        this.l = typedArrayObtainStyledAttributes.getDimension(index, this.l);
                        break;
                    case 11:
                        this.m = true;
                        this.n = typedArrayObtainStyledAttributes.getDimension(index, this.n);
                        break;
                    case 12:
                        this.i = ConstraintSet.lookupID(typedArrayObtainStyledAttributes, index, this.i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class WriteXmlEngine {
        public Writer a;
        public ConstraintLayout b;
        public Context c;
        public int d;
        public int e = 0;
        public final String f = "'left'";
        public final String g = "'right'";
        public final String h = "'baseline'";
        public final String i = "'bottom'";
        public final String j = "'top'";
        public final String k = "'start'";
        public final String l = "'end'";
        public HashMap m = new HashMap();

        public WriteXmlEngine(Writer writer, ConstraintLayout constraintLayout, int i) throws IOException {
            this.a = writer;
            this.b = constraintLayout;
            this.c = constraintLayout.getContext();
            this.d = i;
        }

        private void writeBaseDimension(String str, int i, int i2) throws IOException {
            if (i != i2) {
                if (i == -2) {
                    this.a.write("\n       " + str + "=\"wrap_content\"");
                    return;
                }
                if (i == -1) {
                    this.a.write("\n       " + str + "=\"match_parent\"");
                    return;
                }
                this.a.write("\n       " + str + "=\"" + i + "dp\"");
            }
        }

        private void writeBoolen(String str, boolean z, boolean z2) throws IOException {
            if (z != z2) {
                this.a.write("\n       " + str + "=\"" + z + "dp\"");
            }
        }

        private void writeDimension(String str, int i, int i2) throws IOException {
            if (i != i2) {
                this.a.write("\n       " + str + "=\"" + i + "dp\"");
            }
        }

        private void writeEnum(String str, int i, String[] strArr, int i2) throws IOException {
            if (i != i2) {
                this.a.write("\n       " + str + "=\"" + strArr[i] + "\"");
            }
        }

        public String getName(int i) {
            if (this.m.containsKey(Integer.valueOf(i))) {
                return "@+id/" + ((String) this.m.get(Integer.valueOf(i))) + "";
            }
            if (i == 0) {
                return "parent";
            }
            String strLookup = lookup(i);
            this.m.put(Integer.valueOf(i), strLookup);
            return "@+id/" + strLookup + "";
        }

        public String lookup(int i) {
            try {
                if (i != -1) {
                    return this.c.getResources().getResourceEntryName(i);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("unknown");
                int i2 = this.e + 1;
                this.e = i2;
                sb.append(i2);
                return sb.toString();
            } catch (Exception unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("unknown");
                int i3 = this.e + 1;
                this.e = i3;
                sb2.append(i3);
                return sb2.toString();
            }
        }

        public void writeCircle(int i, float f, int i2) throws IOException {
            if (i == -1) {
                return;
            }
            this.a.write("circle");
            this.a.write(":[");
            this.a.write(getName(i));
            this.a.write(", " + f);
            this.a.write(i2 + "]");
        }

        public void writeConstraint(String str, int i, String str2, int i2, int i3) throws IOException {
            if (i == -1) {
                return;
            }
            this.a.write("\n       " + str);
            this.a.write(":[");
            this.a.write(getName(i));
            this.a.write(" , ");
            this.a.write(str2);
            if (i2 != 0) {
                this.a.write(" , " + i2);
            }
            this.a.write("],\n");
        }

        public void writeLayout() throws IOException {
            this.a.write("\n<ConstraintSet>\n");
            for (Integer num : ConstraintSet.this.g.keySet()) {
                Constraint constraint = (Constraint) ConstraintSet.this.g.get(num);
                String name = getName(num.intValue());
                this.a.write("  <Constraint");
                this.a.write("\n       android:id=\"" + name + "\"");
                Layout layout = constraint.e;
                writeBaseDimension("android:layout_width", layout.d, -5);
                writeBaseDimension("android:layout_height", layout.e, -5);
                writeVariable("app:layout_constraintGuide_begin", (float) layout.f, -1.0f);
                writeVariable("app:layout_constraintGuide_end", layout.g, -1.0f);
                writeVariable("app:layout_constraintGuide_percent", layout.h, -1.0f);
                writeVariable("app:layout_constraintHorizontal_bias", layout.y, 0.5f);
                writeVariable("app:layout_constraintVertical_bias", layout.z, 0.5f);
                writeVariable("app:layout_constraintDimensionRatio", layout.A, (String) null);
                writeXmlConstraint("app:layout_constraintCircle", layout.B);
                writeVariable("app:layout_constraintCircleRadius", layout.C, 0.0f);
                writeVariable("app:layout_constraintCircleAngle", layout.D, 0.0f);
                writeVariable("android:orientation", layout.G, -1.0f);
                writeVariable("app:layout_constraintVertical_weight", layout.V, -1.0f);
                writeVariable("app:layout_constraintHorizontal_weight", layout.W, -1.0f);
                writeVariable("app:layout_constraintHorizontal_chainStyle", layout.X, 0.0f);
                writeVariable("app:layout_constraintVertical_chainStyle", layout.Y, 0.0f);
                writeVariable("app:barrierDirection", layout.h0, -1.0f);
                writeVariable("app:barrierMargin", layout.i0, 0.0f);
                writeDimension("app:layout_marginLeft", layout.H, 0);
                writeDimension("app:layout_goneMarginLeft", layout.O, Target.SIZE_ORIGINAL);
                writeDimension("app:layout_marginRight", layout.I, 0);
                writeDimension("app:layout_goneMarginRight", layout.Q, Target.SIZE_ORIGINAL);
                writeDimension("app:layout_marginStart", layout.M, 0);
                writeDimension("app:layout_goneMarginStart", layout.T, Target.SIZE_ORIGINAL);
                writeDimension("app:layout_marginEnd", layout.L, 0);
                writeDimension("app:layout_goneMarginEnd", layout.S, Target.SIZE_ORIGINAL);
                writeDimension("app:layout_marginTop", layout.J, 0);
                writeDimension("app:layout_goneMarginTop", layout.P, Target.SIZE_ORIGINAL);
                writeDimension("app:layout_marginBottom", layout.K, 0);
                writeDimension("app:layout_goneMarginBottom", layout.R, Target.SIZE_ORIGINAL);
                writeDimension("app:goneBaselineMargin", layout.U, Target.SIZE_ORIGINAL);
                writeDimension("app:baselineMargin", layout.N, 0);
                writeBoolen("app:layout_constrainedWidth", layout.n0, false);
                writeBoolen("app:layout_constrainedHeight", layout.o0, false);
                writeBoolen("app:barrierAllowsGoneWidgets", layout.p0, true);
                writeVariable("app:layout_wrapBehaviorInParent", layout.q0, 0.0f);
                writeXmlConstraint("app:baselineToBaseline", layout.r);
                writeXmlConstraint("app:baselineToBottom", layout.t);
                writeXmlConstraint("app:baselineToTop", layout.s);
                writeXmlConstraint("app:layout_constraintBottom_toBottomOf", layout.q);
                writeXmlConstraint("app:layout_constraintBottom_toTopOf", layout.p);
                writeXmlConstraint("app:layout_constraintEnd_toEndOf", layout.x);
                writeXmlConstraint("app:layout_constraintEnd_toStartOf", layout.w);
                writeXmlConstraint("app:layout_constraintLeft_toLeftOf", layout.j);
                writeXmlConstraint("app:layout_constraintLeft_toRightOf", layout.k);
                writeXmlConstraint("app:layout_constraintRight_toLeftOf", layout.l);
                writeXmlConstraint("app:layout_constraintRight_toRightOf", layout.m);
                writeXmlConstraint("app:layout_constraintStart_toEndOf", layout.u);
                writeXmlConstraint("app:layout_constraintStart_toStartOf", layout.v);
                writeXmlConstraint("app:layout_constraintTop_toBottomOf", layout.o);
                writeXmlConstraint("app:layout_constraintTop_toTopOf", layout.n);
                String[] strArr = {"spread", "wrap", "percent"};
                writeEnum("app:layout_constraintHeight_default", layout.a0, strArr, 0);
                writeVariable("app:layout_constraintHeight_percent", layout.g0, 1.0f);
                writeDimension("app:layout_constraintHeight_min", layout.e0, 0);
                writeDimension("app:layout_constraintHeight_max", layout.c0, 0);
                writeBoolen("android:layout_constrainedHeight", layout.o0, false);
                writeEnum("app:layout_constraintWidth_default", layout.Z, strArr, 0);
                writeVariable("app:layout_constraintWidth_percent", layout.f0, 1.0f);
                writeDimension("app:layout_constraintWidth_min", layout.d0, 0);
                writeDimension("app:layout_constraintWidth_max", layout.b0, 0);
                writeBoolen("android:layout_constrainedWidth", layout.n0, false);
                writeVariable("app:layout_constraintVertical_weight", layout.V, -1.0f);
                writeVariable("app:layout_constraintHorizontal_weight", layout.W, -1.0f);
                writeVariable("app:layout_constraintHorizontal_chainStyle", layout.X);
                writeVariable("app:layout_constraintVertical_chainStyle", layout.Y);
                writeEnum("app:barrierDirection", layout.h0, new String[]{"left", "right", "top", "bottom", "start", "end"}, -1);
                writeVariable("app:layout_constraintTag", layout.m0, (String) null);
                int[] iArr = layout.k0;
                if (iArr != null) {
                    writeVariable("'ReferenceIds'", iArr);
                }
                this.a.write(" />\n");
            }
            this.a.write("</ConstraintSet>\n");
        }

        public void writeVariable(String str, int i) throws IOException {
            if (i == 0 || i == -1) {
                return;
            }
            this.a.write("\n       " + str + "=\"" + i + "\"\n");
        }

        public void writeXmlConstraint(String str, int i) throws IOException {
            if (i == -1) {
                return;
            }
            this.a.write("\n       " + str);
            this.a.write("=\"" + getName(i) + "\"");
        }

        public void writeVariable(String str, float f, float f2) throws IOException {
            if (f == f2) {
                return;
            }
            this.a.write("\n       " + str);
            this.a.write("=\"" + f + "\"");
        }

        public void writeVariable(String str, String str2, String str3) throws IOException {
            if (str2 == null || str2.equals(str3)) {
                return;
            }
            this.a.write("\n       " + str);
            this.a.write("=\"" + str2 + "\"");
        }

        public void writeVariable(String str, int[] iArr) throws IOException {
            if (iArr == null) {
                return;
            }
            this.a.write("\n       " + str);
            this.a.write(":");
            int i = 0;
            while (i < iArr.length) {
                Writer writer = this.a;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "[" : ", ");
                sb.append(getName(iArr[i]));
                writer.write(sb.toString());
                i++;
            }
            this.a.write("],\n");
        }

        public void writeVariable(String str, String str2) throws IOException {
            if (str2 == null) {
                return;
            }
            this.a.write(str);
            this.a.write(":");
            this.a.write(", " + str2);
            this.a.write("\n");
        }
    }

    static {
        i.append(R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        i.append(R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        i.append(R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        i.append(R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
        i.append(R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
        i.append(R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        i.append(R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        i.append(R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        i.append(R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        i.append(R.styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        i.append(R.styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        i.append(R.styleable.Constraint_layout_editor_absoluteX, 6);
        i.append(R.styleable.Constraint_layout_editor_absoluteY, 7);
        i.append(R.styleable.Constraint_layout_constraintGuide_begin, 17);
        i.append(R.styleable.Constraint_layout_constraintGuide_end, 18);
        i.append(R.styleable.Constraint_layout_constraintGuide_percent, 19);
        i.append(R.styleable.Constraint_guidelineUseRtl, 99);
        i.append(R.styleable.Constraint_android_orientation, 27);
        i.append(R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
        i.append(R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
        i.append(R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        i.append(R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        i.append(R.styleable.Constraint_layout_goneMarginLeft, 13);
        i.append(R.styleable.Constraint_layout_goneMarginTop, 16);
        i.append(R.styleable.Constraint_layout_goneMarginRight, 14);
        i.append(R.styleable.Constraint_layout_goneMarginBottom, 11);
        i.append(R.styleable.Constraint_layout_goneMarginStart, 15);
        i.append(R.styleable.Constraint_layout_goneMarginEnd, 12);
        i.append(R.styleable.Constraint_layout_constraintVertical_weight, 40);
        i.append(R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
        i.append(R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        i.append(R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        i.append(R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
        i.append(R.styleable.Constraint_layout_constraintVertical_bias, 37);
        i.append(R.styleable.Constraint_layout_constraintDimensionRatio, 5);
        i.append(R.styleable.Constraint_layout_constraintLeft_creator, 87);
        i.append(R.styleable.Constraint_layout_constraintTop_creator, 87);
        i.append(R.styleable.Constraint_layout_constraintRight_creator, 87);
        i.append(R.styleable.Constraint_layout_constraintBottom_creator, 87);
        i.append(R.styleable.Constraint_layout_constraintBaseline_creator, 87);
        i.append(R.styleable.Constraint_android_layout_marginLeft, 24);
        i.append(R.styleable.Constraint_android_layout_marginRight, 28);
        i.append(R.styleable.Constraint_android_layout_marginStart, 31);
        i.append(R.styleable.Constraint_android_layout_marginEnd, 8);
        i.append(R.styleable.Constraint_android_layout_marginTop, 34);
        i.append(R.styleable.Constraint_android_layout_marginBottom, 2);
        i.append(R.styleable.Constraint_android_layout_width, 23);
        i.append(R.styleable.Constraint_android_layout_height, 21);
        i.append(R.styleable.Constraint_layout_constraintWidth, 95);
        i.append(R.styleable.Constraint_layout_constraintHeight, 96);
        i.append(R.styleable.Constraint_android_visibility, 22);
        i.append(R.styleable.Constraint_android_alpha, 43);
        i.append(R.styleable.Constraint_android_elevation, 44);
        i.append(R.styleable.Constraint_android_rotationX, 45);
        i.append(R.styleable.Constraint_android_rotationY, 46);
        i.append(R.styleable.Constraint_android_rotation, 60);
        i.append(R.styleable.Constraint_android_scaleX, 47);
        i.append(R.styleable.Constraint_android_scaleY, 48);
        i.append(R.styleable.Constraint_android_transformPivotX, 49);
        i.append(R.styleable.Constraint_android_transformPivotY, 50);
        i.append(R.styleable.Constraint_android_translationX, 51);
        i.append(R.styleable.Constraint_android_translationY, 52);
        i.append(R.styleable.Constraint_android_translationZ, 53);
        i.append(R.styleable.Constraint_layout_constraintWidth_default, 54);
        i.append(R.styleable.Constraint_layout_constraintHeight_default, 55);
        i.append(R.styleable.Constraint_layout_constraintWidth_max, 56);
        i.append(R.styleable.Constraint_layout_constraintHeight_max, 57);
        i.append(R.styleable.Constraint_layout_constraintWidth_min, 58);
        i.append(R.styleable.Constraint_layout_constraintHeight_min, 59);
        i.append(R.styleable.Constraint_layout_constraintCircle, 61);
        i.append(R.styleable.Constraint_layout_constraintCircleRadius, 62);
        i.append(R.styleable.Constraint_layout_constraintCircleAngle, 63);
        i.append(R.styleable.Constraint_animateRelativeTo, 64);
        i.append(R.styleable.Constraint_transitionEasing, 65);
        i.append(R.styleable.Constraint_drawPath, 66);
        i.append(R.styleable.Constraint_transitionPathRotate, 67);
        i.append(R.styleable.Constraint_motionStagger, 79);
        i.append(R.styleable.Constraint_android_id, 38);
        i.append(R.styleable.Constraint_motionProgress, 68);
        i.append(R.styleable.Constraint_layout_constraintWidth_percent, 69);
        i.append(R.styleable.Constraint_layout_constraintHeight_percent, 70);
        i.append(R.styleable.Constraint_layout_wrapBehaviorInParent, 97);
        i.append(R.styleable.Constraint_chainUseRtl, 71);
        i.append(R.styleable.Constraint_barrierDirection, 72);
        i.append(R.styleable.Constraint_barrierMargin, 73);
        i.append(R.styleable.Constraint_constraint_referenced_ids, 74);
        i.append(R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
        i.append(R.styleable.Constraint_pathMotionArc, 76);
        i.append(R.styleable.Constraint_layout_constraintTag, 77);
        i.append(R.styleable.Constraint_visibilityMode, 78);
        i.append(R.styleable.Constraint_layout_constrainedWidth, 80);
        i.append(R.styleable.Constraint_layout_constrainedHeight, 81);
        i.append(R.styleable.Constraint_polarRelativeTo, 82);
        i.append(R.styleable.Constraint_transformPivotTarget, 83);
        i.append(R.styleable.Constraint_quantizeMotionSteps, 84);
        i.append(R.styleable.Constraint_quantizeMotionPhase, 85);
        i.append(R.styleable.Constraint_quantizeMotionInterpolator, 86);
        j.append(R.styleable.ConstraintOverride_layout_editor_absoluteY, 6);
        j.append(R.styleable.ConstraintOverride_layout_editor_absoluteY, 7);
        j.append(R.styleable.ConstraintOverride_android_orientation, 27);
        j.append(R.styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        j.append(R.styleable.ConstraintOverride_layout_goneMarginTop, 16);
        j.append(R.styleable.ConstraintOverride_layout_goneMarginRight, 14);
        j.append(R.styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        j.append(R.styleable.ConstraintOverride_layout_goneMarginStart, 15);
        j.append(R.styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        j.append(R.styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        j.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        j.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        j.append(R.styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        j.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        j.append(R.styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        j.append(R.styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        j.append(R.styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        j.append(R.styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        j.append(R.styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        j.append(R.styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        j.append(R.styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        j.append(R.styleable.ConstraintOverride_android_layout_marginLeft, 24);
        j.append(R.styleable.ConstraintOverride_android_layout_marginRight, 28);
        j.append(R.styleable.ConstraintOverride_android_layout_marginStart, 31);
        j.append(R.styleable.ConstraintOverride_android_layout_marginEnd, 8);
        j.append(R.styleable.ConstraintOverride_android_layout_marginTop, 34);
        j.append(R.styleable.ConstraintOverride_android_layout_marginBottom, 2);
        j.append(R.styleable.ConstraintOverride_android_layout_width, 23);
        j.append(R.styleable.ConstraintOverride_android_layout_height, 21);
        j.append(R.styleable.ConstraintOverride_layout_constraintWidth, 95);
        j.append(R.styleable.ConstraintOverride_layout_constraintHeight, 96);
        j.append(R.styleable.ConstraintOverride_android_visibility, 22);
        j.append(R.styleable.ConstraintOverride_android_alpha, 43);
        j.append(R.styleable.ConstraintOverride_android_elevation, 44);
        j.append(R.styleable.ConstraintOverride_android_rotationX, 45);
        j.append(R.styleable.ConstraintOverride_android_rotationY, 46);
        j.append(R.styleable.ConstraintOverride_android_rotation, 60);
        j.append(R.styleable.ConstraintOverride_android_scaleX, 47);
        j.append(R.styleable.ConstraintOverride_android_scaleY, 48);
        j.append(R.styleable.ConstraintOverride_android_transformPivotX, 49);
        j.append(R.styleable.ConstraintOverride_android_transformPivotY, 50);
        j.append(R.styleable.ConstraintOverride_android_translationX, 51);
        j.append(R.styleable.ConstraintOverride_android_translationY, 52);
        j.append(R.styleable.ConstraintOverride_android_translationZ, 53);
        j.append(R.styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        j.append(R.styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        j.append(R.styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        j.append(R.styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        j.append(R.styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        j.append(R.styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        j.append(R.styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        j.append(R.styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        j.append(R.styleable.ConstraintOverride_animateRelativeTo, 64);
        j.append(R.styleable.ConstraintOverride_transitionEasing, 65);
        j.append(R.styleable.ConstraintOverride_drawPath, 66);
        j.append(R.styleable.ConstraintOverride_transitionPathRotate, 67);
        j.append(R.styleable.ConstraintOverride_motionStagger, 79);
        j.append(R.styleable.ConstraintOverride_android_id, 38);
        j.append(R.styleable.ConstraintOverride_motionTarget, 98);
        j.append(R.styleable.ConstraintOverride_motionProgress, 68);
        j.append(R.styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        j.append(R.styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        j.append(R.styleable.ConstraintOverride_chainUseRtl, 71);
        j.append(R.styleable.ConstraintOverride_barrierDirection, 72);
        j.append(R.styleable.ConstraintOverride_barrierMargin, 73);
        j.append(R.styleable.ConstraintOverride_constraint_referenced_ids, 74);
        j.append(R.styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        j.append(R.styleable.ConstraintOverride_pathMotionArc, 76);
        j.append(R.styleable.ConstraintOverride_layout_constraintTag, 77);
        j.append(R.styleable.ConstraintOverride_visibilityMode, 78);
        j.append(R.styleable.ConstraintOverride_layout_constrainedWidth, 80);
        j.append(R.styleable.ConstraintOverride_layout_constrainedHeight, 81);
        j.append(R.styleable.ConstraintOverride_polarRelativeTo, 82);
        j.append(R.styleable.ConstraintOverride_transformPivotTarget, 83);
        j.append(R.styleable.ConstraintOverride_quantizeMotionSteps, 84);
        j.append(R.styleable.ConstraintOverride_quantizeMotionPhase, 85);
        j.append(R.styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        j.append(R.styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    private void addAttributes(ConstraintAttribute.AttributeType attributeType, String... strArr) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (this.e.containsKey(strArr[i2])) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.e.get(strArr[i2]);
                if (constraintAttribute != null && constraintAttribute.getType() != attributeType) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute.getType().name());
                }
            } else {
                this.e.put(strArr[i2], new ConstraintAttribute(strArr[i2], attributeType));
            }
        }
    }

    public static Constraint buildDelta(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        Constraint constraint = new Constraint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, R.styleable.ConstraintOverride);
        populateOverride(context, constraint, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return constraint;
    }

    private int[] convertReferenceString(View view, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < strArrSplit.length) {
            String strTrim = strArrSplit[i2].trim();
            try {
                iIntValue = R.id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i3] = iIntValue;
            i2++;
            i3++;
        }
        return i3 != strArrSplit.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    private Constraint fillFromAttributeList(Context context, AttributeSet attributeSet, boolean z) {
        Constraint constraint = new Constraint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? R.styleable.ConstraintOverride : R.styleable.Constraint);
        populateConstraint(context, constraint, typedArrayObtainStyledAttributes, z);
        typedArrayObtainStyledAttributes.recycle();
        return constraint;
    }

    private Constraint get(int i2) {
        if (!this.g.containsKey(Integer.valueOf(i2))) {
            this.g.put(Integer.valueOf(i2), new Constraint());
        }
        return (Constraint) this.g.get(Integer.valueOf(i2));
    }

    public static String getDebugName(int i2) {
        for (Field field : ConstraintSet.class.getDeclaredFields()) {
            if (field.getName().contains("_") && field.getType() == Integer.TYPE && Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                try {
                    if (field.getInt(null) == i2) {
                        return field.getName();
                    }
                    continue;
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        return "UNKNOWN";
    }

    public static String getLine(Context context, int i2, XmlPullParser xmlPullParser) {
        return ".(" + Debug.getName(context, i2) + ".xml:" + xmlPullParser.getLineNumber() + ") \"" + xmlPullParser.getName() + "\"";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lookupID(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        return resourceId == -1 ? typedArray.getInt(i2, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void parseDimensionConstraints(java.lang.Object r4, android.content.res.TypedArray r5, int r6, int r7) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            android.util.TypedValue r0 = r5.peekValue(r6)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L71
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L2a
            int r5 = r5.getInt(r6, r2)
            r6 = -4
            r0 = -2
            if (r5 == r6) goto L26
            r6 = -3
            if (r5 == r6) goto L20
            if (r5 == r0) goto L22
            r6 = -1
            if (r5 == r6) goto L22
        L20:
            r5 = r2
            goto L2f
        L22:
            r3 = r2
            r2 = r5
            r5 = r3
            goto L2f
        L26:
            r2 = 1
            r5 = r2
            r2 = r0
            goto L2f
        L2a:
            int r5 = r5.getDimensionPixelSize(r6, r2)
            goto L22
        L2f:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r6 == 0) goto L41
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r4 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r4
            if (r7 != 0) goto L3c
            r4.width = r2
            r4.a0 = r5
            goto L70
        L3c:
            r4.height = r2
            r4.b0 = r5
            goto L70
        L41:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintSet.Layout
            if (r6 == 0) goto L53
            androidx.constraintlayout.widget.ConstraintSet$Layout r4 = (androidx.constraintlayout.widget.ConstraintSet.Layout) r4
            if (r7 != 0) goto L4e
            r4.d = r2
            r4.n0 = r5
            goto L70
        L4e:
            r4.e = r2
            r4.o0 = r5
            goto L70
        L53:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintSet.Constraint.Delta
            if (r6 == 0) goto L70
            androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta r4 = (androidx.constraintlayout.widget.ConstraintSet.Constraint.Delta) r4
            if (r7 != 0) goto L66
            r6 = 23
            r4.add(r6, r2)
            r6 = 80
            r4.add(r6, r5)
            goto L70
        L66:
            r6 = 21
            r4.add(r6, r2)
            r6 = 81
            r4.add(r6, r5)
        L70:
            return
        L71:
            java.lang.String r5 = r5.getString(r6)
            parseDimensionConstraintsString(r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintSet.parseDimensionConstraints(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void parseDimensionConstraintsString(Object obj, String str, int i2) {
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                    }
                    parseDimensionRatioString(layoutParams, strTrim2);
                    return;
                }
                if (obj instanceof Layout) {
                    ((Layout) obj).A = strTrim2;
                    return;
                } else {
                    if (obj instanceof Constraint.Delta) {
                        ((Constraint.Delta) obj).add(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                            layoutParams2.L = f;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                            layoutParams2.M = f;
                        }
                    } else if (obj instanceof Layout) {
                        Layout layout = (Layout) obj;
                        if (i2 == 0) {
                            layout.d = 0;
                            layout.W = f;
                        } else {
                            layout.e = 0;
                            layout.V = f;
                        }
                    } else if (obj instanceof Constraint.Delta) {
                        Constraint.Delta delta = (Constraint.Delta) obj;
                        if (i2 == 0) {
                            delta.add(23, 0);
                            delta.add(39, f);
                        } else {
                            delta.add(21, 0);
                            delta.add(40, f);
                        }
                    }
                } else {
                    if (!"parent".equalsIgnoreCase(strTrim)) {
                        return;
                    }
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.LayoutParams) {
                        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).width = 0;
                            layoutParams3.V = fMax;
                            layoutParams3.P = 2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) layoutParams3).height = 0;
                            layoutParams3.W = fMax;
                            layoutParams3.Q = 2;
                        }
                    } else if (obj instanceof Layout) {
                        Layout layout2 = (Layout) obj;
                        if (i2 == 0) {
                            layout2.d = 0;
                            layout2.f0 = fMax;
                            layout2.Z = 2;
                        } else {
                            layout2.e = 0;
                            layout2.g0 = fMax;
                            layout2.a0 = 2;
                        }
                    } else if (obj instanceof Constraint.Delta) {
                        Constraint.Delta delta2 = (Constraint.Delta) obj;
                        if (i2 == 0) {
                            delta2.add(23, 0);
                            delta2.add(54, 2);
                        } else {
                            delta2.add(21, 0);
                            delta2.add(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void parseDimensionRatioString(ConstraintLayout.LayoutParams layoutParams, String str) {
        float fAbs = Float.NaN;
        int i2 = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i3 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i2 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i2 = 1;
                }
                i3 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i3);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i3, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f = Float.parseFloat(strSubstring3);
                        float f2 = Float.parseFloat(strSubstring4);
                        if (f > 0.0f && f2 > 0.0f) {
                            fAbs = i2 == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        layoutParams.I = str;
        layoutParams.J = fAbs;
        layoutParams.K = i2;
    }

    private void populateConstraint(Context context, Constraint constraint, TypedArray typedArray, boolean z) {
        if (z) {
            populateOverride(context, constraint, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            if (index != R.styleable.Constraint_android_id && R.styleable.Constraint_android_layout_marginStart != index && R.styleable.Constraint_android_layout_marginEnd != index) {
                constraint.d.a = true;
                constraint.e.b = true;
                constraint.c.a = true;
                constraint.f.a = true;
            }
            switch (i.get(index)) {
                case 1:
                    Layout layout = constraint.e;
                    layout.r = lookupID(typedArray, index, layout.r);
                    break;
                case 2:
                    Layout layout2 = constraint.e;
                    layout2.K = typedArray.getDimensionPixelSize(index, layout2.K);
                    break;
                case 3:
                    Layout layout3 = constraint.e;
                    layout3.q = lookupID(typedArray, index, layout3.q);
                    break;
                case 4:
                    Layout layout4 = constraint.e;
                    layout4.p = lookupID(typedArray, index, layout4.p);
                    break;
                case 5:
                    constraint.e.A = typedArray.getString(index);
                    break;
                case 6:
                    Layout layout5 = constraint.e;
                    layout5.E = typedArray.getDimensionPixelOffset(index, layout5.E);
                    break;
                case 7:
                    Layout layout6 = constraint.e;
                    layout6.F = typedArray.getDimensionPixelOffset(index, layout6.F);
                    break;
                case 8:
                    Layout layout7 = constraint.e;
                    layout7.L = typedArray.getDimensionPixelSize(index, layout7.L);
                    break;
                case 9:
                    Layout layout8 = constraint.e;
                    layout8.x = lookupID(typedArray, index, layout8.x);
                    break;
                case 10:
                    Layout layout9 = constraint.e;
                    layout9.w = lookupID(typedArray, index, layout9.w);
                    break;
                case 11:
                    Layout layout10 = constraint.e;
                    layout10.R = typedArray.getDimensionPixelSize(index, layout10.R);
                    break;
                case 12:
                    Layout layout11 = constraint.e;
                    layout11.S = typedArray.getDimensionPixelSize(index, layout11.S);
                    break;
                case 13:
                    Layout layout12 = constraint.e;
                    layout12.O = typedArray.getDimensionPixelSize(index, layout12.O);
                    break;
                case 14:
                    Layout layout13 = constraint.e;
                    layout13.Q = typedArray.getDimensionPixelSize(index, layout13.Q);
                    break;
                case 15:
                    Layout layout14 = constraint.e;
                    layout14.T = typedArray.getDimensionPixelSize(index, layout14.T);
                    break;
                case 16:
                    Layout layout15 = constraint.e;
                    layout15.P = typedArray.getDimensionPixelSize(index, layout15.P);
                    break;
                case 17:
                    Layout layout16 = constraint.e;
                    layout16.f = typedArray.getDimensionPixelOffset(index, layout16.f);
                    break;
                case 18:
                    Layout layout17 = constraint.e;
                    layout17.g = typedArray.getDimensionPixelOffset(index, layout17.g);
                    break;
                case 19:
                    Layout layout18 = constraint.e;
                    layout18.h = typedArray.getFloat(index, layout18.h);
                    break;
                case 20:
                    Layout layout19 = constraint.e;
                    layout19.y = typedArray.getFloat(index, layout19.y);
                    break;
                case 21:
                    Layout layout20 = constraint.e;
                    layout20.e = typedArray.getLayoutDimension(index, layout20.e);
                    break;
                case 22:
                    PropertySet propertySet = constraint.c;
                    propertySet.b = typedArray.getInt(index, propertySet.b);
                    PropertySet propertySet2 = constraint.c;
                    propertySet2.b = h[propertySet2.b];
                    break;
                case 23:
                    Layout layout21 = constraint.e;
                    layout21.d = typedArray.getLayoutDimension(index, layout21.d);
                    break;
                case 24:
                    Layout layout22 = constraint.e;
                    layout22.H = typedArray.getDimensionPixelSize(index, layout22.H);
                    break;
                case 25:
                    Layout layout23 = constraint.e;
                    layout23.j = lookupID(typedArray, index, layout23.j);
                    break;
                case VendorConstants.Operation.SET_CONFIGURATION /* 26 */:
                    Layout layout24 = constraint.e;
                    layout24.k = lookupID(typedArray, index, layout24.k);
                    break;
                case 27:
                    Layout layout25 = constraint.e;
                    layout25.G = typedArray.getInt(index, layout25.G);
                    break;
                case 28:
                    Layout layout26 = constraint.e;
                    layout26.I = typedArray.getDimensionPixelSize(index, layout26.I);
                    break;
                case VendorConstants.Operation.SET_MMI /* 29 */:
                    Layout layout27 = constraint.e;
                    layout27.l = lookupID(typedArray, index, layout27.l);
                    break;
                case VendorConstants.Operation.GET_INFO_REQ /* 30 */:
                    Layout layout28 = constraint.e;
                    layout28.m = lookupID(typedArray, index, layout28.m);
                    break;
                case 31:
                    Layout layout29 = constraint.e;
                    layout29.M = typedArray.getDimensionPixelSize(index, layout29.M);
                    break;
                case 32:
                    Layout layout30 = constraint.e;
                    layout30.u = lookupID(typedArray, index, layout30.u);
                    break;
                case 33:
                    Layout layout31 = constraint.e;
                    layout31.v = lookupID(typedArray, index, layout31.v);
                    break;
                case 34:
                    Layout layout32 = constraint.e;
                    layout32.J = typedArray.getDimensionPixelSize(index, layout32.J);
                    break;
                case 35:
                    Layout layout33 = constraint.e;
                    layout33.o = lookupID(typedArray, index, layout33.o);
                    break;
                case 36:
                    Layout layout34 = constraint.e;
                    layout34.n = lookupID(typedArray, index, layout34.n);
                    break;
                case 37:
                    Layout layout35 = constraint.e;
                    layout35.z = typedArray.getFloat(index, layout35.z);
                    break;
                case 38:
                    constraint.a = typedArray.getResourceId(index, constraint.a);
                    break;
                case 39:
                    Layout layout36 = constraint.e;
                    layout36.W = typedArray.getFloat(index, layout36.W);
                    break;
                case 40:
                    Layout layout37 = constraint.e;
                    layout37.V = typedArray.getFloat(index, layout37.V);
                    break;
                case 41:
                    Layout layout38 = constraint.e;
                    layout38.X = typedArray.getInt(index, layout38.X);
                    break;
                case VendorConstants.Operation.SET_LLAPT_BRIGHTNESS /* 42 */:
                    Layout layout39 = constraint.e;
                    layout39.Y = typedArray.getInt(index, layout39.Y);
                    break;
                case VendorConstants.Operation.GET_LLAPT_BRIGHTNESS_STATUS /* 43 */:
                    PropertySet propertySet3 = constraint.c;
                    propertySet3.d = typedArray.getFloat(index, propertySet3.d);
                    break;
                case 44:
                    Transform transform = constraint.f;
                    transform.m = true;
                    transform.n = typedArray.getDimension(index, transform.n);
                    break;
                case 45:
                    Transform transform2 = constraint.f;
                    transform2.c = typedArray.getFloat(index, transform2.c);
                    break;
                case VendorConstants.Operation.SET_LOW_LATENCY_LEVEL /* 46 */:
                    Transform transform3 = constraint.f;
                    transform3.d = typedArray.getFloat(index, transform3.d);
                    break;
                case VendorConstants.Operation.SET_APT_NR_ON_OFF /* 47 */:
                    Transform transform4 = constraint.f;
                    transform4.e = typedArray.getFloat(index, transform4.e);
                    break;
                case 48:
                    Transform transform5 = constraint.f;
                    transform5.f = typedArray.getFloat(index, transform5.f);
                    break;
                case 49:
                    Transform transform6 = constraint.f;
                    transform6.g = typedArray.getDimension(index, transform6.g);
                    break;
                case 50:
                    Transform transform7 = constraint.f;
                    transform7.h = typedArray.getDimension(index, transform7.h);
                    break;
                case 51:
                    Transform transform8 = constraint.f;
                    transform8.j = typedArray.getDimension(index, transform8.j);
                    break;
                case 52:
                    Transform transform9 = constraint.f;
                    transform9.k = typedArray.getDimension(index, transform9.k);
                    break;
                case 53:
                    Transform transform10 = constraint.f;
                    transform10.l = typedArray.getDimension(index, transform10.l);
                    break;
                case 54:
                    Layout layout40 = constraint.e;
                    layout40.Z = typedArray.getInt(index, layout40.Z);
                    break;
                case 55:
                    Layout layout41 = constraint.e;
                    layout41.a0 = typedArray.getInt(index, layout41.a0);
                    break;
                case 56:
                    Layout layout42 = constraint.e;
                    layout42.b0 = typedArray.getDimensionPixelSize(index, layout42.b0);
                    break;
                case 57:
                    Layout layout43 = constraint.e;
                    layout43.c0 = typedArray.getDimensionPixelSize(index, layout43.c0);
                    break;
                case 58:
                    Layout layout44 = constraint.e;
                    layout44.d0 = typedArray.getDimensionPixelSize(index, layout44.d0);
                    break;
                case 59:
                    Layout layout45 = constraint.e;
                    layout45.e0 = typedArray.getDimensionPixelSize(index, layout45.e0);
                    break;
                case 60:
                    Transform transform11 = constraint.f;
                    transform11.b = typedArray.getFloat(index, transform11.b);
                    break;
                case 61:
                    Layout layout46 = constraint.e;
                    layout46.B = lookupID(typedArray, index, layout46.B);
                    break;
                case 62:
                    Layout layout47 = constraint.e;
                    layout47.C = typedArray.getDimensionPixelSize(index, layout47.C);
                    break;
                case 63:
                    Layout layout48 = constraint.e;
                    layout48.D = typedArray.getFloat(index, layout48.D);
                    break;
                case 64:
                    Motion motion = constraint.d;
                    motion.b = lookupID(typedArray, index, motion.b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        constraint.d.d = typedArray.getString(index);
                    } else {
                        constraint.d.d = Easing.c[typedArray.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    constraint.d.f = typedArray.getInt(index, 0);
                    break;
                case 67:
                    Motion motion2 = constraint.d;
                    motion2.i = typedArray.getFloat(index, motion2.i);
                    break;
                case 68:
                    PropertySet propertySet4 = constraint.c;
                    propertySet4.e = typedArray.getFloat(index, propertySet4.e);
                    break;
                case 69:
                    constraint.e.f0 = typedArray.getFloat(index, 1.0f);
                    break;
                case 70:
                    constraint.e.g0 = typedArray.getFloat(index, 1.0f);
                    break;
                case BDLocation.TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    Layout layout49 = constraint.e;
                    layout49.h0 = typedArray.getInt(index, layout49.h0);
                    break;
                case 73:
                    Layout layout50 = constraint.e;
                    layout50.i0 = typedArray.getDimensionPixelSize(index, layout50.i0);
                    break;
                case 74:
                    constraint.e.l0 = typedArray.getString(index);
                    break;
                case 75:
                    Layout layout51 = constraint.e;
                    layout51.p0 = typedArray.getBoolean(index, layout51.p0);
                    break;
                case 76:
                    Motion motion3 = constraint.d;
                    motion3.e = typedArray.getInt(index, motion3.e);
                    break;
                case 77:
                    constraint.e.m0 = typedArray.getString(index);
                    break;
                case 78:
                    PropertySet propertySet5 = constraint.c;
                    propertySet5.c = typedArray.getInt(index, propertySet5.c);
                    break;
                case 79:
                    Motion motion4 = constraint.d;
                    motion4.g = typedArray.getFloat(index, motion4.g);
                    break;
                case 80:
                    Layout layout52 = constraint.e;
                    layout52.n0 = typedArray.getBoolean(index, layout52.n0);
                    break;
                case 81:
                    Layout layout53 = constraint.e;
                    layout53.o0 = typedArray.getBoolean(index, layout53.o0);
                    break;
                case 82:
                    Motion motion5 = constraint.d;
                    motion5.c = typedArray.getInteger(index, motion5.c);
                    break;
                case 83:
                    Transform transform12 = constraint.f;
                    transform12.i = lookupID(typedArray, index, transform12.i);
                    break;
                case 84:
                    Motion motion6 = constraint.d;
                    motion6.k = typedArray.getInteger(index, motion6.k);
                    break;
                case 85:
                    Motion motion7 = constraint.d;
                    motion7.j = typedArray.getFloat(index, motion7.j);
                    break;
                case 86:
                    int i3 = typedArray.peekValue(index).type;
                    if (i3 == 1) {
                        constraint.d.n = typedArray.getResourceId(index, -1);
                        Motion motion8 = constraint.d;
                        if (motion8.n != -1) {
                            motion8.m = -2;
                        }
                    } else if (i3 == 3) {
                        constraint.d.l = typedArray.getString(index);
                        if (constraint.d.l.indexOf("/") > 0) {
                            constraint.d.n = typedArray.getResourceId(index, -1);
                            constraint.d.m = -2;
                        } else {
                            constraint.d.m = -1;
                        }
                    } else {
                        Motion motion9 = constraint.d;
                        motion9.m = typedArray.getInteger(index, motion9.n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + i.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + i.get(index));
                    break;
                case 91:
                    Layout layout54 = constraint.e;
                    layout54.s = lookupID(typedArray, index, layout54.s);
                    break;
                case 92:
                    Layout layout55 = constraint.e;
                    layout55.t = lookupID(typedArray, index, layout55.t);
                    break;
                case 93:
                    Layout layout56 = constraint.e;
                    layout56.N = typedArray.getDimensionPixelSize(index, layout56.N);
                    break;
                case 94:
                    Layout layout57 = constraint.e;
                    layout57.U = typedArray.getDimensionPixelSize(index, layout57.U);
                    break;
                case 95:
                    parseDimensionConstraints(constraint.e, typedArray, index, 0);
                    break;
                case 96:
                    parseDimensionConstraints(constraint.e, typedArray, index, 1);
                    break;
                case 97:
                    Layout layout58 = constraint.e;
                    layout58.q0 = typedArray.getInt(index, layout58.q0);
                    break;
            }
        }
        Layout layout59 = constraint.e;
        if (layout59.l0 != null) {
            layout59.k0 = null;
        }
    }

    private static void populateOverride(Context context, Constraint constraint, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        Constraint.Delta delta = new Constraint.Delta();
        constraint.h = delta;
        constraint.d.a = false;
        constraint.e.b = false;
        constraint.c.a = false;
        constraint.f.a = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            switch (j.get(index)) {
                case 2:
                    delta.add(2, typedArray.getDimensionPixelSize(index, constraint.e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case VendorConstants.Operation.SET_CONFIGURATION /* 26 */:
                case VendorConstants.Operation.SET_MMI /* 29 */:
                case VendorConstants.Operation.GET_INFO_REQ /* 30 */:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + i.get(index));
                    break;
                case 5:
                    delta.add(5, typedArray.getString(index));
                    break;
                case 6:
                    delta.add(6, typedArray.getDimensionPixelOffset(index, constraint.e.E));
                    break;
                case 7:
                    delta.add(7, typedArray.getDimensionPixelOffset(index, constraint.e.F));
                    break;
                case 8:
                    delta.add(8, typedArray.getDimensionPixelSize(index, constraint.e.L));
                    break;
                case 11:
                    delta.add(11, typedArray.getDimensionPixelSize(index, constraint.e.R));
                    break;
                case 12:
                    delta.add(12, typedArray.getDimensionPixelSize(index, constraint.e.S));
                    break;
                case 13:
                    delta.add(13, typedArray.getDimensionPixelSize(index, constraint.e.O));
                    break;
                case 14:
                    delta.add(14, typedArray.getDimensionPixelSize(index, constraint.e.Q));
                    break;
                case 15:
                    delta.add(15, typedArray.getDimensionPixelSize(index, constraint.e.T));
                    break;
                case 16:
                    delta.add(16, typedArray.getDimensionPixelSize(index, constraint.e.P));
                    break;
                case 17:
                    delta.add(17, typedArray.getDimensionPixelOffset(index, constraint.e.f));
                    break;
                case 18:
                    delta.add(18, typedArray.getDimensionPixelOffset(index, constraint.e.g));
                    break;
                case 19:
                    delta.add(19, typedArray.getFloat(index, constraint.e.h));
                    break;
                case 20:
                    delta.add(20, typedArray.getFloat(index, constraint.e.y));
                    break;
                case 21:
                    delta.add(21, typedArray.getLayoutDimension(index, constraint.e.e));
                    break;
                case 22:
                    delta.add(22, h[typedArray.getInt(index, constraint.c.b)]);
                    break;
                case 23:
                    delta.add(23, typedArray.getLayoutDimension(index, constraint.e.d));
                    break;
                case 24:
                    delta.add(24, typedArray.getDimensionPixelSize(index, constraint.e.H));
                    break;
                case 27:
                    delta.add(27, typedArray.getInt(index, constraint.e.G));
                    break;
                case 28:
                    delta.add(28, typedArray.getDimensionPixelSize(index, constraint.e.I));
                    break;
                case 31:
                    delta.add(31, typedArray.getDimensionPixelSize(index, constraint.e.M));
                    break;
                case 34:
                    delta.add(34, typedArray.getDimensionPixelSize(index, constraint.e.J));
                    break;
                case 37:
                    delta.add(37, typedArray.getFloat(index, constraint.e.z));
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, constraint.a);
                    constraint.a = resourceId;
                    delta.add(38, resourceId);
                    break;
                case 39:
                    delta.add(39, typedArray.getFloat(index, constraint.e.W));
                    break;
                case 40:
                    delta.add(40, typedArray.getFloat(index, constraint.e.V));
                    break;
                case 41:
                    delta.add(41, typedArray.getInt(index, constraint.e.X));
                    break;
                case VendorConstants.Operation.SET_LLAPT_BRIGHTNESS /* 42 */:
                    delta.add(42, typedArray.getInt(index, constraint.e.Y));
                    break;
                case VendorConstants.Operation.GET_LLAPT_BRIGHTNESS_STATUS /* 43 */:
                    delta.add(43, typedArray.getFloat(index, constraint.c.d));
                    break;
                case 44:
                    delta.add(44, true);
                    delta.add(44, typedArray.getDimension(index, constraint.f.n));
                    break;
                case 45:
                    delta.add(45, typedArray.getFloat(index, constraint.f.c));
                    break;
                case VendorConstants.Operation.SET_LOW_LATENCY_LEVEL /* 46 */:
                    delta.add(46, typedArray.getFloat(index, constraint.f.d));
                    break;
                case VendorConstants.Operation.SET_APT_NR_ON_OFF /* 47 */:
                    delta.add(47, typedArray.getFloat(index, constraint.f.e));
                    break;
                case 48:
                    delta.add(48, typedArray.getFloat(index, constraint.f.f));
                    break;
                case 49:
                    delta.add(49, typedArray.getDimension(index, constraint.f.g));
                    break;
                case 50:
                    delta.add(50, typedArray.getDimension(index, constraint.f.h));
                    break;
                case 51:
                    delta.add(51, typedArray.getDimension(index, constraint.f.j));
                    break;
                case 52:
                    delta.add(52, typedArray.getDimension(index, constraint.f.k));
                    break;
                case 53:
                    delta.add(53, typedArray.getDimension(index, constraint.f.l));
                    break;
                case 54:
                    delta.add(54, typedArray.getInt(index, constraint.e.Z));
                    break;
                case 55:
                    delta.add(55, typedArray.getInt(index, constraint.e.a0));
                    break;
                case 56:
                    delta.add(56, typedArray.getDimensionPixelSize(index, constraint.e.b0));
                    break;
                case 57:
                    delta.add(57, typedArray.getDimensionPixelSize(index, constraint.e.c0));
                    break;
                case 58:
                    delta.add(58, typedArray.getDimensionPixelSize(index, constraint.e.d0));
                    break;
                case 59:
                    delta.add(59, typedArray.getDimensionPixelSize(index, constraint.e.e0));
                    break;
                case 60:
                    delta.add(60, typedArray.getFloat(index, constraint.f.b));
                    break;
                case 62:
                    delta.add(62, typedArray.getDimensionPixelSize(index, constraint.e.C));
                    break;
                case 63:
                    delta.add(63, typedArray.getFloat(index, constraint.e.D));
                    break;
                case 64:
                    delta.add(64, lookupID(typedArray, index, constraint.d.b));
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        delta.add(65, typedArray.getString(index));
                    } else {
                        delta.add(65, Easing.c[typedArray.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    delta.add(66, typedArray.getInt(index, 0));
                    break;
                case 67:
                    delta.add(67, typedArray.getFloat(index, constraint.d.i));
                    break;
                case 68:
                    delta.add(68, typedArray.getFloat(index, constraint.c.e));
                    break;
                case 69:
                    delta.add(69, typedArray.getFloat(index, 1.0f));
                    break;
                case 70:
                    delta.add(70, typedArray.getFloat(index, 1.0f));
                    break;
                case BDLocation.TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL /* 71 */:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    delta.add(72, typedArray.getInt(index, constraint.e.h0));
                    break;
                case 73:
                    delta.add(73, typedArray.getDimensionPixelSize(index, constraint.e.i0));
                    break;
                case 74:
                    delta.add(74, typedArray.getString(index));
                    break;
                case 75:
                    delta.add(75, typedArray.getBoolean(index, constraint.e.p0));
                    break;
                case 76:
                    delta.add(76, typedArray.getInt(index, constraint.d.e));
                    break;
                case 77:
                    delta.add(77, typedArray.getString(index));
                    break;
                case 78:
                    delta.add(78, typedArray.getInt(index, constraint.c.c));
                    break;
                case 79:
                    delta.add(79, typedArray.getFloat(index, constraint.d.g));
                    break;
                case 80:
                    delta.add(80, typedArray.getBoolean(index, constraint.e.n0));
                    break;
                case 81:
                    delta.add(81, typedArray.getBoolean(index, constraint.e.o0));
                    break;
                case 82:
                    delta.add(82, typedArray.getInteger(index, constraint.d.c));
                    break;
                case 83:
                    delta.add(83, lookupID(typedArray, index, constraint.f.i));
                    break;
                case 84:
                    delta.add(84, typedArray.getInteger(index, constraint.d.k));
                    break;
                case 85:
                    delta.add(85, typedArray.getFloat(index, constraint.d.j));
                    break;
                case 86:
                    int i3 = typedArray.peekValue(index).type;
                    if (i3 == 1) {
                        constraint.d.n = typedArray.getResourceId(index, -1);
                        delta.add(89, constraint.d.n);
                        Motion motion = constraint.d;
                        if (motion.n != -1) {
                            motion.m = -2;
                            delta.add(88, -2);
                        }
                    } else if (i3 == 3) {
                        constraint.d.l = typedArray.getString(index);
                        delta.add(90, constraint.d.l);
                        if (constraint.d.l.indexOf("/") > 0) {
                            constraint.d.n = typedArray.getResourceId(index, -1);
                            delta.add(89, constraint.d.n);
                            constraint.d.m = -2;
                            delta.add(88, -2);
                        } else {
                            constraint.d.m = -1;
                            delta.add(88, -1);
                        }
                    } else {
                        Motion motion2 = constraint.d;
                        motion2.m = typedArray.getInteger(index, motion2.n);
                        delta.add(88, constraint.d.m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + i.get(index));
                    break;
                case 93:
                    delta.add(93, typedArray.getDimensionPixelSize(index, constraint.e.N));
                    break;
                case 94:
                    delta.add(94, typedArray.getDimensionPixelSize(index, constraint.e.U));
                    break;
                case 95:
                    parseDimensionConstraints(delta, typedArray, index, 0);
                    break;
                case 96:
                    parseDimensionConstraints(delta, typedArray, index, 1);
                    break;
                case 97:
                    delta.add(97, typedArray.getInt(index, constraint.e.q0));
                    break;
                case 98:
                    if (MotionLayout.j1) {
                        int resourceId2 = typedArray.getResourceId(index, constraint.a);
                        constraint.a = resourceId2;
                        if (resourceId2 == -1) {
                            constraint.b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        constraint.b = typedArray.getString(index);
                    } else {
                        constraint.a = typedArray.getResourceId(index, constraint.a);
                    }
                    break;
                case 99:
                    delta.add(99, typedArray.getBoolean(index, constraint.e.i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDeltaValue(Constraint constraint, int i2, float f) {
        if (i2 == 19) {
            constraint.e.h = f;
        }
        if (i2 == 20) {
            constraint.e.y = f;
            return;
        }
        if (i2 == 37) {
            constraint.e.z = f;
            return;
        }
        if (i2 == 60) {
            constraint.f.b = f;
            return;
        }
        if (i2 == 63) {
            constraint.e.D = f;
            return;
        }
        if (i2 == 79) {
            constraint.d.g = f;
            return;
        }
        if (i2 == 85) {
            constraint.d.j = f;
            return;
        }
        if (i2 != 87) {
            if (i2 == 39) {
                constraint.e.W = f;
                return;
            }
            if (i2 == 40) {
                constraint.e.V = f;
                return;
            }
            switch (i2) {
                case VendorConstants.Operation.GET_LLAPT_BRIGHTNESS_STATUS /* 43 */:
                    constraint.c.d = f;
                    break;
                case 44:
                    Transform transform = constraint.f;
                    transform.n = f;
                    transform.m = true;
                    break;
                case 45:
                    constraint.f.c = f;
                    break;
                case VendorConstants.Operation.SET_LOW_LATENCY_LEVEL /* 46 */:
                    constraint.f.d = f;
                    break;
                case VendorConstants.Operation.SET_APT_NR_ON_OFF /* 47 */:
                    constraint.f.e = f;
                    break;
                case 48:
                    constraint.f.f = f;
                    break;
                case 49:
                    constraint.f.g = f;
                    break;
                case 50:
                    constraint.f.h = f;
                    break;
                case 51:
                    constraint.f.j = f;
                    break;
                case 52:
                    constraint.f.k = f;
                    break;
                case 53:
                    constraint.f.l = f;
                    break;
                default:
                    switch (i2) {
                        case 67:
                            constraint.d.i = f;
                            break;
                        case 68:
                            constraint.c.e = f;
                            break;
                        case 69:
                            constraint.e.f0 = f;
                            break;
                        case 70:
                            constraint.e.g0 = f;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
                    break;
            }
        }
    }

    private String sideToString(int i2) {
        switch (i2) {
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

    private static String[] splitString(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z = false;
        for (int i3 = 0; i3 < charArray.length; i3++) {
            char c = charArray[i3];
            if (c == ',' && !z) {
                arrayList.add(new String(charArray, i2, i3 - i2));
                i2 = i3 + 1;
            } else if (c == '\"') {
                z = !z;
            }
        }
        arrayList.add(new String(charArray, i2, charArray.length - i2));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void addColorAttributes(String... strArr) {
        addAttributes(ConstraintAttribute.AttributeType.COLOR_TYPE, strArr);
    }

    public void addFloatAttributes(String... strArr) {
        addAttributes(ConstraintAttribute.AttributeType.FLOAT_TYPE, strArr);
    }

    public void addIntAttributes(String... strArr) {
        addAttributes(ConstraintAttribute.AttributeType.INT_TYPE, strArr);
    }

    public void addStringAttributes(String... strArr) {
        addAttributes(ConstraintAttribute.AttributeType.STRING_TYPE, strArr);
    }

    public void addToHorizontalChain(int i2, int i3, int i4) {
        connect(i2, 1, i3, i3 == 0 ? 1 : 2, 0);
        connect(i2, 2, i4, i4 == 0 ? 2 : 1, 0);
        if (i3 != 0) {
            connect(i3, 2, i2, 1, 0);
        }
        if (i4 != 0) {
            connect(i4, 1, i2, 2, 0);
        }
    }

    public void addToHorizontalChainRTL(int i2, int i3, int i4) {
        connect(i2, 6, i3, i3 == 0 ? 6 : 7, 0);
        connect(i2, 7, i4, i4 == 0 ? 7 : 6, 0);
        if (i3 != 0) {
            connect(i3, 7, i2, 6, 0);
        }
        if (i4 != 0) {
            connect(i4, 6, i2, 7, 0);
        }
    }

    public void addToVerticalChain(int i2, int i3, int i4) {
        connect(i2, 3, i3, i3 == 0 ? 3 : 4, 0);
        connect(i2, 4, i4, i4 == 0 ? 4 : 3, 0);
        if (i3 != 0) {
            connect(i3, 4, i2, 3, 0);
        }
        if (i4 != 0) {
            connect(i4, 3, i2, 4, 0);
        }
    }

    public void applyCustomAttributes(ConstraintLayout constraintLayout) {
        Constraint constraint;
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!this.g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + Debug.getName(childAt));
            } else {
                if (this.f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.g.containsKey(Integer.valueOf(id)) && (constraint = (Constraint) this.g.get(Integer.valueOf(id))) != null) {
                    ConstraintAttribute.setAttributes(childAt, constraint.g);
                }
            }
        }
    }

    public void applyDeltaFrom(ConstraintSet constraintSet) {
        for (Constraint constraint : constraintSet.g.values()) {
            if (constraint.h != null) {
                if (constraint.b != null) {
                    Iterator it = this.g.keySet().iterator();
                    while (it.hasNext()) {
                        Constraint constraint2 = getConstraint(((Integer) it.next()).intValue());
                        String str = constraint2.e.m0;
                        if (str != null && constraint.b.matches(str)) {
                            constraint.h.applyDelta(constraint2);
                            constraint2.g.putAll((HashMap) constraint.g.clone());
                        }
                    }
                } else {
                    constraint.h.applyDelta(getConstraint(constraint.a));
                }
            }
        }
    }

    public void applyTo(ConstraintLayout constraintLayout) {
        applyToInternal(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void applyToHelper(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        Constraint constraint;
        int id = constraintHelper.getId();
        if (this.g.containsKey(Integer.valueOf(id)) && (constraint = (Constraint) this.g.get(Integer.valueOf(id))) != null && (constraintWidget instanceof HelperWidget)) {
            constraintHelper.loadParameters(constraint, (HelperWidget) constraintWidget, layoutParams, sparseArray);
        }
    }

    public void applyToInternal(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.g.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!this.g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + Debug.getName(childAt));
            } else {
                if (this.f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.g.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        Constraint constraint = (Constraint) this.g.get(Integer.valueOf(id));
                        if (constraint != null) {
                            if (childAt instanceof Barrier) {
                                constraint.e.j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(constraint.e.h0);
                                barrier.setMargin(constraint.e.i0);
                                barrier.setAllowsGoneWidget(constraint.e.p0);
                                Layout layout = constraint.e;
                                int[] iArr = layout.k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = layout.l0;
                                    if (str != null) {
                                        layout.k0 = convertReferenceString(barrier, str);
                                        barrier.setReferencedIds(constraint.e.k0);
                                    }
                                }
                            }
                            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                            layoutParams.validate();
                            constraint.applyTo(layoutParams);
                            if (z) {
                                ConstraintAttribute.setAttributes(childAt, constraint.g);
                            }
                            childAt.setLayoutParams(layoutParams);
                            PropertySet propertySet = constraint.c;
                            if (propertySet.c == 0) {
                                childAt.setVisibility(propertySet.b);
                            }
                            childAt.setAlpha(constraint.c.d);
                            childAt.setRotation(constraint.f.b);
                            childAt.setRotationX(constraint.f.c);
                            childAt.setRotationY(constraint.f.d);
                            childAt.setScaleX(constraint.f.e);
                            childAt.setScaleY(constraint.f.f);
                            Transform transform = constraint.f;
                            if (transform.i != -1) {
                                if (((View) childAt.getParent()).findViewById(constraint.f.i) != null) {
                                    float top2 = (r4.getTop() + r4.getBottom()) / 2.0f;
                                    float left = (r4.getLeft() + r4.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(left - childAt.getLeft());
                                        childAt.setPivotY(top2 - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(transform.g)) {
                                    childAt.setPivotX(constraint.f.g);
                                }
                                if (!Float.isNaN(constraint.f.h)) {
                                    childAt.setPivotY(constraint.f.h);
                                }
                            }
                            childAt.setTranslationX(constraint.f.j);
                            childAt.setTranslationY(constraint.f.k);
                            childAt.setTranslationZ(constraint.f.l);
                            Transform transform2 = constraint.f;
                            if (transform2.m) {
                                childAt.setElevation(transform2.n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            Constraint constraint2 = (Constraint) this.g.get(num);
            if (constraint2 != null) {
                if (constraint2.e.j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    Layout layout2 = constraint2.e;
                    int[] iArr2 = layout2.k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = layout2.l0;
                        if (str2 != null) {
                            layout2.k0 = convertReferenceString(barrier2, str2);
                            barrier2.setReferencedIds(constraint2.e.k0);
                        }
                    }
                    barrier2.setType(constraint2.e.h0);
                    barrier2.setMargin(constraint2.e.i0);
                    ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.validateParams();
                    constraint2.applyTo(layoutParamsGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, layoutParamsGenerateDefaultLayoutParams);
                }
                if (constraint2.e.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    constraint2.applyTo(layoutParamsGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, layoutParamsGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).applyLayoutFeaturesInConstraintSet(constraintLayout);
            }
        }
    }

    public void applyToLayoutParams(int i2, ConstraintLayout.LayoutParams layoutParams) {
        Constraint constraint;
        if (!this.g.containsKey(Integer.valueOf(i2)) || (constraint = (Constraint) this.g.get(Integer.valueOf(i2))) == null) {
            return;
        }
        constraint.applyTo(layoutParams);
    }

    public void applyToWithoutCustom(ConstraintLayout constraintLayout) {
        applyToInternal(constraintLayout, false);
        constraintLayout.setConstraintSet(null);
    }

    public void center(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f) {
        if (i5 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        if (i4 == 1 || i4 == 2) {
            connect(i2, 1, i3, i4, i5);
            connect(i2, 2, i6, i7, i8);
            Constraint constraint = (Constraint) this.g.get(Integer.valueOf(i2));
            if (constraint != null) {
                constraint.e.y = f;
                return;
            }
            return;
        }
        if (i4 == 6 || i4 == 7) {
            connect(i2, 6, i3, i4, i5);
            connect(i2, 7, i6, i7, i8);
            Constraint constraint2 = (Constraint) this.g.get(Integer.valueOf(i2));
            if (constraint2 != null) {
                constraint2.e.y = f;
                return;
            }
            return;
        }
        connect(i2, 3, i3, i4, i5);
        connect(i2, 4, i6, i7, i8);
        Constraint constraint3 = (Constraint) this.g.get(Integer.valueOf(i2));
        if (constraint3 != null) {
            constraint3.e.z = f;
        }
    }

    public void centerHorizontally(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f) {
        connect(i2, 1, i3, i4, i5);
        connect(i2, 2, i6, i7, i8);
        Constraint constraint = (Constraint) this.g.get(Integer.valueOf(i2));
        if (constraint != null) {
            constraint.e.y = f;
        }
    }

    public void centerHorizontallyRtl(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f) {
        connect(i2, 6, i3, i4, i5);
        connect(i2, 7, i6, i7, i8);
        Constraint constraint = (Constraint) this.g.get(Integer.valueOf(i2));
        if (constraint != null) {
            constraint.e.y = f;
        }
    }

    public void centerVertically(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f) {
        connect(i2, 3, i3, i4, i5);
        connect(i2, 4, i6, i7, i8);
        Constraint constraint = (Constraint) this.g.get(Integer.valueOf(i2));
        if (constraint != null) {
            constraint.e.z = f;
        }
    }

    public void clear(int i2) {
        this.g.remove(Integer.valueOf(i2));
    }

    public void clone(Context context, int i2) {
        clone((ConstraintLayout) LayoutInflater.from(context).inflate(i2, (ViewGroup) null));
    }

    public void connect(int i2, int i3, int i4, int i5, int i6) {
        if (!this.g.containsKey(Integer.valueOf(i2))) {
            this.g.put(Integer.valueOf(i2), new Constraint());
        }
        Constraint constraint = (Constraint) this.g.get(Integer.valueOf(i2));
        if (constraint == null) {
            return;
        }
        switch (i3) {
            case 1:
                if (i5 == 1) {
                    Layout layout = constraint.e;
                    layout.j = i4;
                    layout.k = -1;
                } else {
                    if (i5 != 2) {
                        throw new IllegalArgumentException("Left to " + sideToString(i5) + " undefined");
                    }
                    Layout layout2 = constraint.e;
                    layout2.k = i4;
                    layout2.j = -1;
                }
                constraint.e.H = i6;
                return;
            case 2:
                if (i5 == 1) {
                    Layout layout3 = constraint.e;
                    layout3.l = i4;
                    layout3.m = -1;
                } else {
                    if (i5 != 2) {
                        throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                    }
                    Layout layout4 = constraint.e;
                    layout4.m = i4;
                    layout4.l = -1;
                }
                constraint.e.I = i6;
                return;
            case 3:
                if (i5 == 3) {
                    Layout layout5 = constraint.e;
                    layout5.n = i4;
                    layout5.o = -1;
                    layout5.r = -1;
                    layout5.s = -1;
                    layout5.t = -1;
                } else {
                    if (i5 != 4) {
                        throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                    }
                    Layout layout6 = constraint.e;
                    layout6.o = i4;
                    layout6.n = -1;
                    layout6.r = -1;
                    layout6.s = -1;
                    layout6.t = -1;
                }
                constraint.e.J = i6;
                return;
            case 4:
                if (i5 == 4) {
                    Layout layout7 = constraint.e;
                    layout7.q = i4;
                    layout7.p = -1;
                    layout7.r = -1;
                    layout7.s = -1;
                    layout7.t = -1;
                } else {
                    if (i5 != 3) {
                        throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                    }
                    Layout layout8 = constraint.e;
                    layout8.p = i4;
                    layout8.q = -1;
                    layout8.r = -1;
                    layout8.s = -1;
                    layout8.t = -1;
                }
                constraint.e.K = i6;
                return;
            case 5:
                if (i5 == 5) {
                    Layout layout9 = constraint.e;
                    layout9.r = i4;
                    layout9.q = -1;
                    layout9.p = -1;
                    layout9.n = -1;
                    layout9.o = -1;
                    return;
                }
                if (i5 == 3) {
                    Layout layout10 = constraint.e;
                    layout10.s = i4;
                    layout10.q = -1;
                    layout10.p = -1;
                    layout10.n = -1;
                    layout10.o = -1;
                    return;
                }
                if (i5 != 4) {
                    throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                }
                Layout layout11 = constraint.e;
                layout11.t = i4;
                layout11.q = -1;
                layout11.p = -1;
                layout11.n = -1;
                layout11.o = -1;
                return;
            case 6:
                if (i5 == 6) {
                    Layout layout12 = constraint.e;
                    layout12.v = i4;
                    layout12.u = -1;
                } else {
                    if (i5 != 7) {
                        throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                    }
                    Layout layout13 = constraint.e;
                    layout13.u = i4;
                    layout13.v = -1;
                }
                constraint.e.M = i6;
                return;
            case 7:
                if (i5 == 7) {
                    Layout layout14 = constraint.e;
                    layout14.x = i4;
                    layout14.w = -1;
                } else {
                    if (i5 != 6) {
                        throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                    }
                    Layout layout15 = constraint.e;
                    layout15.w = i4;
                    layout15.x = -1;
                }
                constraint.e.L = i6;
                return;
            default:
                throw new IllegalArgumentException(sideToString(i3) + " to " + sideToString(i5) + " unknown");
        }
    }

    public void constrainCircle(int i2, int i3, int i4, float f) {
        Layout layout = get(i2).e;
        layout.B = i3;
        layout.C = i4;
        layout.D = f;
    }

    public void constrainDefaultHeight(int i2, int i3) {
        get(i2).e.a0 = i3;
    }

    public void constrainDefaultWidth(int i2, int i3) {
        get(i2).e.Z = i3;
    }

    public void constrainHeight(int i2, int i3) {
        get(i2).e.e = i3;
    }

    public void constrainMaxHeight(int i2, int i3) {
        get(i2).e.c0 = i3;
    }

    public void constrainMaxWidth(int i2, int i3) {
        get(i2).e.b0 = i3;
    }

    public void constrainMinHeight(int i2, int i3) {
        get(i2).e.e0 = i3;
    }

    public void constrainMinWidth(int i2, int i3) {
        get(i2).e.d0 = i3;
    }

    public void constrainPercentHeight(int i2, float f) {
        get(i2).e.g0 = f;
    }

    public void constrainPercentWidth(int i2, float f) {
        get(i2).e.f0 = f;
    }

    public void constrainWidth(int i2, int i3) {
        get(i2).e.d = i3;
    }

    public void constrainedHeight(int i2, boolean z) {
        get(i2).e.o0 = z;
    }

    public void constrainedWidth(int i2, boolean z) {
        get(i2).e.n0 = z;
    }

    public void create(int i2, int i3) {
        Layout layout = get(i2).e;
        layout.a = true;
        layout.G = i3;
    }

    public void createBarrier(int i2, int i3, int i4, int... iArr) {
        Layout layout = get(i2).e;
        layout.j0 = 1;
        layout.h0 = i3;
        layout.i0 = i4;
        layout.a = false;
        layout.k0 = iArr;
    }

    public void createHorizontalChain(int i2, int i3, int i4, int i5, int[] iArr, float[] fArr, int i6) {
        createHorizontalChain(i2, i3, i4, i5, iArr, fArr, i6, 1, 2);
    }

    public void createHorizontalChainRtl(int i2, int i3, int i4, int i5, int[] iArr, float[] fArr, int i6) {
        createHorizontalChain(i2, i3, i4, i5, iArr, fArr, i6, 6, 7);
    }

    public void createVerticalChain(int i2, int i3, int i4, int i5, int[] iArr, float[] fArr, int i6) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            get(iArr[0]).e.V = fArr[0];
        }
        get(iArr[0]).e.Y = i6;
        connect(iArr[0], 3, i2, i3, 0);
        for (int i7 = 1; i7 < iArr.length; i7++) {
            int i8 = i7 - 1;
            connect(iArr[i7], 3, iArr[i8], 4, 0);
            connect(iArr[i8], 4, iArr[i7], 3, 0);
            if (fArr != null) {
                get(iArr[i7]).e.V = fArr[i7];
            }
        }
        connect(iArr[iArr.length - 1], 4, i4, i5, 0);
    }

    public void dump(MotionScene motionScene, int... iArr) {
        HashSet hashSet;
        Set setKeySet = this.g.keySet();
        if (iArr.length != 0) {
            hashSet = new HashSet();
            for (int i2 : iArr) {
                hashSet.add(Integer.valueOf(i2));
            }
        } else {
            hashSet = new HashSet(setKeySet);
        }
        System.out.println(hashSet.size() + " constraints");
        StringBuilder sb = new StringBuilder();
        for (Integer num : (Integer[]) hashSet.toArray(new Integer[0])) {
            Constraint constraint = (Constraint) this.g.get(num);
            if (constraint != null) {
                sb.append("<Constraint id=");
                sb.append(num);
                sb.append(" \n");
                constraint.e.dump(motionScene, sb);
                sb.append("/>\n");
            }
        }
        System.out.println(sb.toString());
    }

    public boolean getApplyElevation(int i2) {
        return get(i2).f.m;
    }

    public Constraint getConstraint(int i2) {
        if (this.g.containsKey(Integer.valueOf(i2))) {
            return (Constraint) this.g.get(Integer.valueOf(i2));
        }
        return null;
    }

    public HashMap<String, ConstraintAttribute> getCustomAttributeSet() {
        return this.e;
    }

    public int getHeight(int i2) {
        return get(i2).e.e;
    }

    public int[] getKnownIds() {
        Integer[] numArr = (Integer[]) this.g.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = numArr[i2].intValue();
        }
        return iArr;
    }

    public Constraint getParameters(int i2) {
        return get(i2);
    }

    public int[] getReferencedIds(int i2) {
        int[] iArr = get(i2).e.k0;
        return iArr == null ? new int[0] : Arrays.copyOf(iArr, iArr.length);
    }

    public int getVisibility(int i2) {
        return get(i2).c.b;
    }

    public int getVisibilityMode(int i2) {
        return get(i2).c.c;
    }

    public int getWidth(int i2) {
        return get(i2).e.d;
    }

    public boolean isForceId() {
        return this.f;
    }

    public void load(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    Constraint constraintFillFromAttributeList = fillFromAttributeList(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        constraintFillFromAttributeList.e.a = true;
                    }
                    this.g.put(Integer.valueOf(constraintFillFromAttributeList.a), constraintFillFromAttributeList);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public void parseColorAttributes(Constraint constraint, String str) {
        String[] strArrSplit = str.split(",");
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i2]);
            } else {
                constraint.setColorValue(strArrSplit2[0], Color.parseColor(strArrSplit2[1]));
            }
        }
    }

    public void parseFloatAttributes(Constraint constraint, String str) {
        String[] strArrSplit = str.split(",");
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i2]);
            } else {
                constraint.setFloatValue(strArrSplit2[0], Float.parseFloat(strArrSplit2[1]));
            }
        }
    }

    public void parseIntAttributes(Constraint constraint, String str) {
        String[] strArrSplit = str.split(",");
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i2]);
            } else {
                constraint.setFloatValue(strArrSplit2[0], Integer.decode(strArrSplit2[1]).intValue());
            }
        }
    }

    public void parseStringAttributes(Constraint constraint, String str) {
        String[] strArrSplitString = splitString(str);
        for (int i2 = 0; i2 < strArrSplitString.length; i2++) {
            String[] strArrSplit = strArrSplitString[i2].split("=");
            Log.w("ConstraintSet", " Unable to parse " + strArrSplitString[i2]);
            constraint.setStringValue(strArrSplit[0], strArrSplit[1]);
        }
    }

    public void readFallback(ConstraintSet constraintSet) {
        for (Integer num : constraintSet.g.keySet()) {
            num.intValue();
            Constraint constraint = (Constraint) constraintSet.g.get(num);
            if (!this.g.containsKey(num)) {
                this.g.put(num, new Constraint());
            }
            Constraint constraint2 = (Constraint) this.g.get(num);
            if (constraint2 != null) {
                Layout layout = constraint2.e;
                if (!layout.b) {
                    layout.copyFrom(constraint.e);
                }
                PropertySet propertySet = constraint2.c;
                if (!propertySet.a) {
                    propertySet.copyFrom(constraint.c);
                }
                Transform transform = constraint2.f;
                if (!transform.a) {
                    transform.copyFrom(constraint.f);
                }
                Motion motion = constraint2.d;
                if (!motion.a) {
                    motion.copyFrom(constraint.d);
                }
                for (String str : constraint.g.keySet()) {
                    if (!constraint2.g.containsKey(str)) {
                        constraint2.g.put(str, (ConstraintAttribute) constraint.g.get(str));
                    }
                }
            }
        }
    }

    public void removeAttribute(String str) {
        this.e.remove(str);
    }

    public void removeFromHorizontalChain(int i2) {
        Constraint constraint;
        if (!this.g.containsKey(Integer.valueOf(i2)) || (constraint = (Constraint) this.g.get(Integer.valueOf(i2))) == null) {
            return;
        }
        Layout layout = constraint.e;
        int i3 = layout.k;
        int i4 = layout.l;
        if (i3 != -1 || i4 != -1) {
            if (i3 == -1 || i4 == -1) {
                int i5 = layout.m;
                if (i5 != -1) {
                    connect(i3, 2, i5, 2, 0);
                } else {
                    int i6 = layout.j;
                    if (i6 != -1) {
                        connect(i4, 1, i6, 1, 0);
                    }
                }
            } else {
                connect(i3, 2, i4, 1, 0);
                connect(i4, 1, i3, 2, 0);
            }
            clear(i2, 1);
            clear(i2, 2);
            return;
        }
        int i7 = layout.u;
        int i8 = layout.w;
        if (i7 != -1 || i8 != -1) {
            if (i7 != -1 && i8 != -1) {
                connect(i7, 7, i8, 6, 0);
                connect(i8, 6, i3, 7, 0);
            } else if (i8 != -1) {
                int i9 = layout.m;
                if (i9 != -1) {
                    connect(i3, 7, i9, 7, 0);
                } else {
                    int i10 = layout.j;
                    if (i10 != -1) {
                        connect(i8, 6, i10, 6, 0);
                    }
                }
            }
        }
        clear(i2, 6);
        clear(i2, 7);
    }

    public void removeFromVerticalChain(int i2) {
        if (this.g.containsKey(Integer.valueOf(i2))) {
            Constraint constraint = (Constraint) this.g.get(Integer.valueOf(i2));
            if (constraint == null) {
                return;
            }
            Layout layout = constraint.e;
            int i3 = layout.o;
            int i4 = layout.p;
            if (i3 != -1 || i4 != -1) {
                if (i3 == -1 || i4 == -1) {
                    int i5 = layout.q;
                    if (i5 != -1) {
                        connect(i3, 4, i5, 4, 0);
                    } else {
                        int i6 = layout.n;
                        if (i6 != -1) {
                            connect(i4, 3, i6, 3, 0);
                        }
                    }
                } else {
                    connect(i3, 4, i4, 3, 0);
                    connect(i4, 3, i3, 4, 0);
                }
            }
        }
        clear(i2, 3);
        clear(i2, 4);
    }

    public void setAlpha(int i2, float f) {
        get(i2).c.d = f;
    }

    public void setApplyElevation(int i2, boolean z) {
        get(i2).f.m = z;
    }

    public void setBarrierType(int i2, int i3) {
        get(i2).e.j0 = i3;
    }

    public void setColorValue(int i2, String str, int i3) {
        get(i2).setColorValue(str, i3);
    }

    public void setDimensionRatio(int i2, String str) {
        get(i2).e.A = str;
    }

    public void setEditorAbsoluteX(int i2, int i3) {
        get(i2).e.E = i3;
    }

    public void setEditorAbsoluteY(int i2, int i3) {
        get(i2).e.F = i3;
    }

    public void setElevation(int i2, float f) {
        get(i2).f.n = f;
        get(i2).f.m = true;
    }

    public void setFloatValue(int i2, String str, float f) {
        get(i2).setFloatValue(str, f);
    }

    public void setForceId(boolean z) {
        this.f = z;
    }

    public void setGoneMargin(int i2, int i3, int i4) {
        Constraint constraint = get(i2);
        switch (i3) {
            case 1:
                constraint.e.O = i4;
                return;
            case 2:
                constraint.e.Q = i4;
                return;
            case 3:
                constraint.e.P = i4;
                return;
            case 4:
                constraint.e.R = i4;
                return;
            case 5:
                constraint.e.U = i4;
                return;
            case 6:
                constraint.e.T = i4;
                return;
            case 7:
                constraint.e.S = i4;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setGuidelineBegin(int i2, int i3) {
        get(i2).e.f = i3;
        get(i2).e.g = -1;
        get(i2).e.h = -1.0f;
    }

    public void setGuidelineEnd(int i2, int i3) {
        get(i2).e.g = i3;
        get(i2).e.f = -1;
        get(i2).e.h = -1.0f;
    }

    public void setGuidelinePercent(int i2, float f) {
        get(i2).e.h = f;
        get(i2).e.g = -1;
        get(i2).e.f = -1;
    }

    public void setHorizontalBias(int i2, float f) {
        get(i2).e.y = f;
    }

    public void setHorizontalChainStyle(int i2, int i3) {
        get(i2).e.X = i3;
    }

    public void setHorizontalWeight(int i2, float f) {
        get(i2).e.W = f;
    }

    public void setIntValue(int i2, String str, int i3) {
        get(i2).setIntValue(str, i3);
    }

    public void setLayoutWrapBehavior(int i2, int i3) {
        if (i3 < 0 || i3 > 3) {
            return;
        }
        get(i2).e.q0 = i3;
    }

    public void setMargin(int i2, int i3, int i4) {
        Constraint constraint = get(i2);
        switch (i3) {
            case 1:
                constraint.e.H = i4;
                return;
            case 2:
                constraint.e.I = i4;
                return;
            case 3:
                constraint.e.J = i4;
                return;
            case 4:
                constraint.e.K = i4;
                return;
            case 5:
                constraint.e.N = i4;
                return;
            case 6:
                constraint.e.M = i4;
                return;
            case 7:
                constraint.e.L = i4;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setReferencedIds(int i2, int... iArr) {
        get(i2).e.k0 = iArr;
    }

    public void setRotation(int i2, float f) {
        get(i2).f.b = f;
    }

    public void setRotationX(int i2, float f) {
        get(i2).f.c = f;
    }

    public void setRotationY(int i2, float f) {
        get(i2).f.d = f;
    }

    public void setScaleX(int i2, float f) {
        get(i2).f.e = f;
    }

    public void setScaleY(int i2, float f) {
        get(i2).f.f = f;
    }

    public void setStringValue(int i2, String str, String str2) {
        get(i2).setStringValue(str, str2);
    }

    public void setTransformPivot(int i2, float f, float f2) {
        Transform transform = get(i2).f;
        transform.h = f2;
        transform.g = f;
    }

    public void setTransformPivotX(int i2, float f) {
        get(i2).f.g = f;
    }

    public void setTransformPivotY(int i2, float f) {
        get(i2).f.h = f;
    }

    public void setTranslation(int i2, float f, float f2) {
        Transform transform = get(i2).f;
        transform.j = f;
        transform.k = f2;
    }

    public void setTranslationX(int i2, float f) {
        get(i2).f.j = f;
    }

    public void setTranslationY(int i2, float f) {
        get(i2).f.k = f;
    }

    public void setTranslationZ(int i2, float f) {
        get(i2).f.l = f;
    }

    public void setValidateOnParse(boolean z) {
        this.a = z;
    }

    public void setVerticalBias(int i2, float f) {
        get(i2).e.z = f;
    }

    public void setVerticalChainStyle(int i2, int i3) {
        get(i2).e.Y = i3;
    }

    public void setVerticalWeight(int i2, float f) {
        get(i2).e.V = f;
    }

    public void setVisibility(int i2, int i3) {
        get(i2).c.b = i3;
    }

    public void setVisibilityMode(int i2, int i3) {
        get(i2).c.c = i3;
    }

    public void writeState(Writer writer, ConstraintLayout constraintLayout, int i2) throws IOException {
        writer.write("\n---------------------------------------------\n");
        if ((i2 & 1) == 1) {
            new WriteXmlEngine(writer, constraintLayout, i2).writeLayout();
        } else {
            new WriteJsonEngine(writer, constraintLayout, i2).writeLayout();
        }
        writer.write("\n---------------------------------------------\n");
    }

    private void createHorizontalChain(int i2, int i3, int i4, int i5, int[] iArr, float[] fArr, int i6, int i7, int i8) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            get(iArr[0]).e.W = fArr[0];
        }
        get(iArr[0]).e.X = i6;
        connect(iArr[0], i7, i2, i3, -1);
        for (int i9 = 1; i9 < iArr.length; i9++) {
            int i10 = i9 - 1;
            connect(iArr[i9], i7, iArr[i10], i8, -1);
            connect(iArr[i10], i8, iArr[i9], i7, -1);
            if (fArr != null) {
                get(iArr[i9]).e.W = fArr[i9];
            }
        }
        connect(iArr[iArr.length - 1], i8, i4, i5, -1);
    }

    public void clear(int i2, int i3) {
        Constraint constraint;
        if (!this.g.containsKey(Integer.valueOf(i2)) || (constraint = (Constraint) this.g.get(Integer.valueOf(i2))) == null) {
            return;
        }
        switch (i3) {
            case 1:
                Layout layout = constraint.e;
                layout.k = -1;
                layout.j = -1;
                layout.H = -1;
                layout.O = Target.SIZE_ORIGINAL;
                return;
            case 2:
                Layout layout2 = constraint.e;
                layout2.m = -1;
                layout2.l = -1;
                layout2.I = -1;
                layout2.Q = Target.SIZE_ORIGINAL;
                return;
            case 3:
                Layout layout3 = constraint.e;
                layout3.o = -1;
                layout3.n = -1;
                layout3.J = 0;
                layout3.P = Target.SIZE_ORIGINAL;
                return;
            case 4:
                Layout layout4 = constraint.e;
                layout4.p = -1;
                layout4.q = -1;
                layout4.K = 0;
                layout4.R = Target.SIZE_ORIGINAL;
                return;
            case 5:
                Layout layout5 = constraint.e;
                layout5.r = -1;
                layout5.s = -1;
                layout5.t = -1;
                layout5.N = 0;
                layout5.U = Target.SIZE_ORIGINAL;
                return;
            case 6:
                Layout layout6 = constraint.e;
                layout6.u = -1;
                layout6.v = -1;
                layout6.M = 0;
                layout6.T = Target.SIZE_ORIGINAL;
                return;
            case 7:
                Layout layout7 = constraint.e;
                layout7.w = -1;
                layout7.x = -1;
                layout7.L = 0;
                layout7.S = Target.SIZE_ORIGINAL;
                return;
            case 8:
                Layout layout8 = constraint.e;
                layout8.D = -1.0f;
                layout8.C = -1;
                layout8.B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void clone(ConstraintSet constraintSet) {
        this.g.clear();
        for (Integer num : constraintSet.g.keySet()) {
            Constraint constraint = (Constraint) constraintSet.g.get(num);
            if (constraint != null) {
                this.g.put(num, constraint.m5clone());
            }
        }
    }

    public class WriteJsonEngine {
        public Writer a;
        public ConstraintLayout b;
        public Context c;
        public int d;
        public int e = 0;
        public final String f = "'left'";
        public final String g = "'right'";
        public final String h = "'baseline'";
        public final String i = "'bottom'";
        public final String j = "'top'";
        public final String k = "'start'";
        public final String l = "'end'";
        public HashMap m = new HashMap();

        public WriteJsonEngine(Writer writer, ConstraintLayout constraintLayout, int i) throws IOException {
            this.a = writer;
            this.b = constraintLayout;
            this.c = constraintLayout.getContext();
            this.d = i;
        }

        private void writeDimension(String str, int i, int i2, float f, int i3, int i4, boolean z) throws IOException {
            if (i != 0) {
                if (i == -2) {
                    this.a.write("       " + str + ": 'wrap'\n");
                    return;
                }
                if (i == -1) {
                    this.a.write("       " + str + ": 'parent'\n");
                    return;
                }
                this.a.write("       " + str + ": " + i + ",\n");
                return;
            }
            if (i4 == -1 && i3 == -1) {
                if (i2 == 1) {
                    this.a.write("       " + str + ": '???????????',\n");
                    return;
                }
                if (i2 != 2) {
                    return;
                }
                this.a.write("       " + str + ": '" + f + "%',\n");
                return;
            }
            if (i2 == 0) {
                this.a.write("       " + str + ": {'spread' ," + i3 + ", " + i4 + "}\n");
                return;
            }
            if (i2 == 1) {
                this.a.write("       " + str + ": {'wrap' ," + i3 + ", " + i4 + "}\n");
                return;
            }
            if (i2 != 2) {
                return;
            }
            this.a.write("       " + str + ": {'" + f + "'% ," + i3 + ", " + i4 + "}\n");
        }

        private void writeGuideline(int i, int i2, int i3, float f) {
        }

        public String getName(int i) {
            if (this.m.containsKey(Integer.valueOf(i))) {
                return "'" + ((String) this.m.get(Integer.valueOf(i))) + "'";
            }
            if (i == 0) {
                return "'parent'";
            }
            String strLookup = lookup(i);
            this.m.put(Integer.valueOf(i), strLookup);
            return "'" + strLookup + "'";
        }

        public String lookup(int i) {
            try {
                if (i != -1) {
                    return this.c.getResources().getResourceEntryName(i);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("unknown");
                int i2 = this.e + 1;
                this.e = i2;
                sb.append(i2);
                return sb.toString();
            } catch (Exception unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("unknown");
                int i3 = this.e + 1;
                this.e = i3;
                sb2.append(i3);
                return sb2.toString();
            }
        }

        public void writeCircle(int i, float f, int i2) throws IOException {
            if (i == -1) {
                return;
            }
            this.a.write("       circle");
            this.a.write(":[");
            this.a.write(getName(i));
            this.a.write(", " + f);
            this.a.write(i2 + "]");
        }

        public void writeConstraint(String str, int i, String str2, int i2, int i3) throws IOException {
            if (i == -1) {
                return;
            }
            this.a.write("       " + str);
            this.a.write(":[");
            this.a.write(getName(i));
            this.a.write(" , ");
            this.a.write(str2);
            if (i2 != 0) {
                this.a.write(" , " + i2);
            }
            this.a.write("],\n");
        }

        public void writeLayout() throws IOException {
            this.a.write("\n'ConstraintSet':{\n");
            for (Integer num : ConstraintSet.this.g.keySet()) {
                Constraint constraint = (Constraint) ConstraintSet.this.g.get(num);
                String name = getName(num.intValue());
                this.a.write(name + ":{\n");
                Layout layout = constraint.e;
                writeDimension("height", layout.e, layout.a0, layout.g0, layout.e0, layout.c0, layout.o0);
                writeDimension("width", layout.d, layout.Z, layout.f0, layout.d0, layout.b0, layout.n0);
                writeConstraint("'left'", layout.j, "'left'", layout.H, layout.O);
                writeConstraint("'left'", layout.k, "'right'", layout.H, layout.O);
                writeConstraint("'right'", layout.l, "'left'", layout.I, layout.Q);
                writeConstraint("'right'", layout.m, "'right'", layout.I, layout.Q);
                writeConstraint("'baseline'", layout.r, "'baseline'", -1, layout.U);
                writeConstraint("'baseline'", layout.s, "'top'", -1, layout.U);
                writeConstraint("'baseline'", layout.t, "'bottom'", -1, layout.U);
                writeConstraint("'top'", layout.o, "'bottom'", layout.J, layout.P);
                writeConstraint("'top'", layout.n, "'top'", layout.J, layout.P);
                writeConstraint("'bottom'", layout.q, "'bottom'", layout.K, layout.R);
                writeConstraint("'bottom'", layout.p, "'top'", layout.K, layout.R);
                writeConstraint("'start'", layout.v, "'start'", layout.M, layout.T);
                writeConstraint("'start'", layout.u, "'end'", layout.M, layout.T);
                writeConstraint("'end'", layout.w, "'start'", layout.L, layout.S);
                writeConstraint("'end'", layout.x, "'end'", layout.L, layout.S);
                writeVariable("'horizontalBias'", layout.y, 0.5f);
                writeVariable("'verticalBias'", layout.z, 0.5f);
                writeCircle(layout.B, layout.D, layout.C);
                writeGuideline(layout.G, layout.f, layout.g, layout.h);
                writeVariable("'dimensionRatio'", layout.A);
                writeVariable("'barrierMargin'", layout.i0);
                writeVariable("'type'", layout.j0);
                writeVariable("'ReferenceId'", layout.l0);
                writeVariable("'mBarrierAllowsGoneWidgets'", layout.p0, true);
                writeVariable("'WrapBehavior'", layout.q0);
                writeVariable("'verticalWeight'", layout.V);
                writeVariable("'horizontalWeight'", layout.W);
                writeVariable("'horizontalChainStyle'", layout.X);
                writeVariable("'verticalChainStyle'", layout.Y);
                writeVariable("'barrierDirection'", layout.h0);
                int[] iArr = layout.k0;
                if (iArr != null) {
                    writeVariable("'ReferenceIds'", iArr);
                }
                this.a.write("}\n");
            }
            this.a.write("}\n");
        }

        public void writeVariable(String str, int i) throws IOException {
            if (i == 0 || i == -1) {
                return;
            }
            this.a.write("       " + str);
            this.a.write(":");
            this.a.write(", " + i);
            this.a.write("\n");
        }

        public void writeVariable(String str, float f) throws IOException {
            if (f == -1.0f) {
                return;
            }
            this.a.write("       " + str);
            this.a.write(": " + f);
            this.a.write(",\n");
        }

        public void writeVariable(String str, float f, float f2) throws IOException {
            if (f == f2) {
                return;
            }
            this.a.write("       " + str);
            this.a.write(": " + f);
            this.a.write(",\n");
        }

        public void writeVariable(String str, boolean z) throws IOException {
            if (z) {
                this.a.write("       " + str);
                this.a.write(": " + z);
                this.a.write(",\n");
            }
        }

        public void writeVariable(String str, boolean z, boolean z2) throws IOException {
            if (z == z2) {
                return;
            }
            this.a.write("       " + str);
            this.a.write(": " + z);
            this.a.write(",\n");
        }

        public void writeVariable(String str, int[] iArr) throws IOException {
            if (iArr == null) {
                return;
            }
            this.a.write("       " + str);
            this.a.write(": ");
            int i = 0;
            while (i < iArr.length) {
                Writer writer = this.a;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "[" : ", ");
                sb.append(getName(iArr[i]));
                writer.write(sb.toString());
                i++;
            }
            this.a.write("],\n");
        }

        public void writeVariable(String str, String str2) throws IOException {
            if (str2 == null) {
                return;
            }
            this.a.write("       " + str);
            this.a.write(":");
            this.a.write(", " + str2);
            this.a.write("\n");
        }
    }

    public void centerHorizontally(int i2, int i3) {
        if (i3 == 0) {
            center(i2, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            center(i2, i3, 2, 0, i3, 1, 0, 0.5f);
        }
    }

    public void centerHorizontallyRtl(int i2, int i3) {
        if (i3 == 0) {
            center(i2, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            center(i2, i3, 7, 0, i3, 6, 0, 0.5f);
        }
    }

    public void centerVertically(int i2, int i3) {
        if (i3 == 0) {
            center(i2, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            center(i2, i3, 4, 0, i3, 3, 0, 0.5f);
        }
    }

    public void clone(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.g.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.g.get(Integer.valueOf(id));
            if (constraint != null) {
                constraint.g = ConstraintAttribute.extractAttributes(this.e, childAt);
                constraint.fillFrom(id, layoutParams);
                constraint.c.b = childAt.getVisibility();
                constraint.c.d = childAt.getAlpha();
                constraint.f.b = childAt.getRotation();
                constraint.f.c = childAt.getRotationX();
                constraint.f.d = childAt.getRotationY();
                constraint.f.e = childAt.getScaleX();
                constraint.f.f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    Transform transform = constraint.f;
                    transform.g = pivotX;
                    transform.h = pivotY;
                }
                constraint.f.j = childAt.getTranslationX();
                constraint.f.k = childAt.getTranslationY();
                constraint.f.l = childAt.getTranslationZ();
                Transform transform2 = constraint.f;
                if (transform2.m) {
                    transform2.n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    constraint.e.p0 = barrier.getAllowsGoneWidget();
                    constraint.e.k0 = barrier.getReferencedIds();
                    constraint.e.h0 = barrier.getType();
                    constraint.e.i0 = barrier.getMargin();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x01cf, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void load(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instruction units count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintSet.load(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public void readFallback(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.g.get(Integer.valueOf(id));
            if (constraint != null) {
                if (!constraint.e.b) {
                    constraint.fillFrom(id, layoutParams);
                    if (childAt instanceof ConstraintHelper) {
                        constraint.e.k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            constraint.e.p0 = barrier.getAllowsGoneWidget();
                            constraint.e.h0 = barrier.getType();
                            constraint.e.i0 = barrier.getMargin();
                        }
                    }
                    constraint.e.b = true;
                }
                PropertySet propertySet = constraint.c;
                if (!propertySet.a) {
                    propertySet.b = childAt.getVisibility();
                    constraint.c.d = childAt.getAlpha();
                    constraint.c.a = true;
                }
                Transform transform = constraint.f;
                if (!transform.a) {
                    transform.a = true;
                    transform.b = childAt.getRotation();
                    constraint.f.c = childAt.getRotationX();
                    constraint.f.d = childAt.getRotationY();
                    constraint.f.e = childAt.getScaleX();
                    constraint.f.f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        Transform transform2 = constraint.f;
                        transform2.g = pivotX;
                        transform2.h = pivotY;
                    }
                    constraint.f.j = childAt.getTranslationX();
                    constraint.f.k = childAt.getTranslationY();
                    constraint.f.l = childAt.getTranslationZ();
                    Transform transform3 = constraint.f;
                    if (transform3.m) {
                        transform3.n = childAt.getElevation();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDeltaValue(Constraint constraint, int i2, int i3) {
        if (i2 == 6) {
            constraint.e.E = i3;
            return;
        }
        if (i2 == 7) {
            constraint.e.F = i3;
            return;
        }
        if (i2 == 8) {
            constraint.e.L = i3;
            return;
        }
        if (i2 == 27) {
            constraint.e.G = i3;
            return;
        }
        if (i2 == 28) {
            constraint.e.I = i3;
            return;
        }
        if (i2 == 41) {
            constraint.e.X = i3;
            return;
        }
        if (i2 == 42) {
            constraint.e.Y = i3;
            return;
        }
        if (i2 == 61) {
            constraint.e.B = i3;
            return;
        }
        if (i2 == 62) {
            constraint.e.C = i3;
            return;
        }
        if (i2 == 72) {
            constraint.e.h0 = i3;
            return;
        }
        if (i2 != 73) {
            switch (i2) {
                case 2:
                    constraint.e.K = i3;
                    break;
                case 11:
                    constraint.e.R = i3;
                    break;
                case 12:
                    constraint.e.S = i3;
                    break;
                case 13:
                    constraint.e.O = i3;
                    break;
                case 14:
                    constraint.e.Q = i3;
                    break;
                case 15:
                    constraint.e.T = i3;
                    break;
                case 16:
                    constraint.e.P = i3;
                    break;
                case 17:
                    constraint.e.f = i3;
                    break;
                case 18:
                    constraint.e.g = i3;
                    break;
                case 31:
                    constraint.e.M = i3;
                    break;
                case 34:
                    constraint.e.J = i3;
                    break;
                case 38:
                    constraint.a = i3;
                    break;
                case 64:
                    constraint.d.b = i3;
                    break;
                case 66:
                    constraint.d.f = i3;
                    break;
                case 76:
                    constraint.d.e = i3;
                    break;
                case 78:
                    constraint.c.c = i3;
                    break;
                case 93:
                    constraint.e.N = i3;
                    break;
                case 94:
                    constraint.e.U = i3;
                    break;
                case 97:
                    constraint.e.q0 = i3;
                    break;
                default:
                    switch (i2) {
                        case 21:
                            constraint.e.e = i3;
                            break;
                        case 22:
                            constraint.c.b = i3;
                            break;
                        case 23:
                            constraint.e.d = i3;
                            break;
                        case 24:
                            constraint.e.H = i3;
                            break;
                        default:
                            switch (i2) {
                                case 54:
                                    constraint.e.Z = i3;
                                    break;
                                case 55:
                                    constraint.e.a0 = i3;
                                    break;
                                case 56:
                                    constraint.e.b0 = i3;
                                    break;
                                case 57:
                                    constraint.e.c0 = i3;
                                    break;
                                case 58:
                                    constraint.e.d0 = i3;
                                    break;
                                case 59:
                                    constraint.e.e0 = i3;
                                    break;
                                default:
                                    switch (i2) {
                                        case 82:
                                            constraint.d.c = i3;
                                            break;
                                        case 83:
                                            constraint.f.i = i3;
                                            break;
                                        case 84:
                                            constraint.d.k = i3;
                                            break;
                                        default:
                                            switch (i2) {
                                                case 87:
                                                    break;
                                                case 88:
                                                    constraint.d.m = i3;
                                                    break;
                                                case 89:
                                                    constraint.d.n = i3;
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x");
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        constraint.e.i0 = i3;
    }

    public void clone(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.g.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraints.getChildAt(i2);
            Constraints.LayoutParams layoutParams = (Constraints.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new Constraint());
            }
            Constraint constraint = (Constraint) this.g.get(Integer.valueOf(id));
            if (constraint != null) {
                if (childAt instanceof ConstraintHelper) {
                    constraint.fillFromConstraints((ConstraintHelper) childAt, id, layoutParams);
                }
                constraint.fillFromConstraints(id, layoutParams);
            }
        }
    }

    public void connect(int i2, int i3, int i4, int i5) {
        if (!this.g.containsKey(Integer.valueOf(i2))) {
            this.g.put(Integer.valueOf(i2), new Constraint());
        }
        Constraint constraint = (Constraint) this.g.get(Integer.valueOf(i2));
        if (constraint == null) {
            return;
        }
        switch (i3) {
            case 1:
                if (i5 == 1) {
                    Layout layout = constraint.e;
                    layout.j = i4;
                    layout.k = -1;
                    return;
                } else if (i5 == 2) {
                    Layout layout2 = constraint.e;
                    layout2.k = i4;
                    layout2.j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + sideToString(i5) + " undefined");
                }
            case 2:
                if (i5 == 1) {
                    Layout layout3 = constraint.e;
                    layout3.l = i4;
                    layout3.m = -1;
                    return;
                } else {
                    if (i5 != 2) {
                        throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                    }
                    Layout layout4 = constraint.e;
                    layout4.m = i4;
                    layout4.l = -1;
                    return;
                }
            case 3:
                if (i5 == 3) {
                    Layout layout5 = constraint.e;
                    layout5.n = i4;
                    layout5.o = -1;
                    layout5.r = -1;
                    layout5.s = -1;
                    layout5.t = -1;
                    return;
                }
                if (i5 != 4) {
                    throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                }
                Layout layout6 = constraint.e;
                layout6.o = i4;
                layout6.n = -1;
                layout6.r = -1;
                layout6.s = -1;
                layout6.t = -1;
                return;
            case 4:
                if (i5 == 4) {
                    Layout layout7 = constraint.e;
                    layout7.q = i4;
                    layout7.p = -1;
                    layout7.r = -1;
                    layout7.s = -1;
                    layout7.t = -1;
                    return;
                }
                if (i5 != 3) {
                    throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                }
                Layout layout8 = constraint.e;
                layout8.p = i4;
                layout8.q = -1;
                layout8.r = -1;
                layout8.s = -1;
                layout8.t = -1;
                return;
            case 5:
                if (i5 == 5) {
                    Layout layout9 = constraint.e;
                    layout9.r = i4;
                    layout9.q = -1;
                    layout9.p = -1;
                    layout9.n = -1;
                    layout9.o = -1;
                    return;
                }
                if (i5 == 3) {
                    Layout layout10 = constraint.e;
                    layout10.s = i4;
                    layout10.q = -1;
                    layout10.p = -1;
                    layout10.n = -1;
                    layout10.o = -1;
                    return;
                }
                if (i5 != 4) {
                    throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                }
                Layout layout11 = constraint.e;
                layout11.t = i4;
                layout11.q = -1;
                layout11.p = -1;
                layout11.n = -1;
                layout11.o = -1;
                return;
            case 6:
                if (i5 == 6) {
                    Layout layout12 = constraint.e;
                    layout12.v = i4;
                    layout12.u = -1;
                    return;
                } else {
                    if (i5 != 7) {
                        throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                    }
                    Layout layout13 = constraint.e;
                    layout13.u = i4;
                    layout13.v = -1;
                    return;
                }
            case 7:
                if (i5 == 7) {
                    Layout layout14 = constraint.e;
                    layout14.x = i4;
                    layout14.w = -1;
                    return;
                } else {
                    if (i5 != 6) {
                        throw new IllegalArgumentException("right to " + sideToString(i5) + " undefined");
                    }
                    Layout layout15 = constraint.e;
                    layout15.w = i4;
                    layout15.x = -1;
                    return;
                }
            default:
                throw new IllegalArgumentException(sideToString(i3) + " to " + sideToString(i5) + " unknown");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDeltaValue(Constraint constraint, int i2, String str) {
        if (i2 == 5) {
            constraint.e.A = str;
            return;
        }
        if (i2 == 65) {
            constraint.d.d = str;
            return;
        }
        if (i2 == 74) {
            Layout layout = constraint.e;
            layout.l0 = str;
            layout.k0 = null;
        } else if (i2 == 77) {
            constraint.e.m0 = str;
        } else if (i2 != 87) {
            if (i2 != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                constraint.d.l = str;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDeltaValue(Constraint constraint, int i2, boolean z) {
        if (i2 == 44) {
            constraint.f.m = z;
            return;
        }
        if (i2 == 75) {
            constraint.e.p0 = z;
            return;
        }
        if (i2 != 87) {
            if (i2 == 80) {
                constraint.e.n0 = z;
            } else if (i2 != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                constraint.e.o0 = z;
            }
        }
    }
}
