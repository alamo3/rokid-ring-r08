package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {
    public static String[] D = {"position", "x", "y", "width", "height", "pathRotate"};
    public int c;
    public Easing p;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float a = 1.0f;
    public int b = 0;
    public boolean d = false;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 1.0f;
    public float j = 1.0f;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = 0.0f;
    public float n = 0.0f;
    public float o = 0.0f;
    public int q = 0;
    public float w = Float.NaN;
    public float x = Float.NaN;
    public int y = -1;
    public LinkedHashMap z = new LinkedHashMap();
    public int A = 0;
    public double[] B = new double[18];
    public double[] C = new double[18];

    private boolean diff(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    public void addValues(HashMap<String, ViewSpline> map, int i) {
        ViewSpline viewSpline;
        for (String str : map.keySet()) {
            viewSpline = map.get(str);
            str.hashCode();
            switch (str) {
                case "rotationX":
                    viewSpline.setPoint(i, Float.isNaN(this.g) ? 0.0f : this.g);
                    break;
                case "rotationY":
                    viewSpline.setPoint(i, Float.isNaN(this.h) ? 0.0f : this.h);
                    break;
                case "translationX":
                    viewSpline.setPoint(i, Float.isNaN(this.m) ? 0.0f : this.m);
                    break;
                case "translationY":
                    viewSpline.setPoint(i, Float.isNaN(this.n) ? 0.0f : this.n);
                    break;
                case "translationZ":
                    viewSpline.setPoint(i, Float.isNaN(this.o) ? 0.0f : this.o);
                    break;
                case "progress":
                    viewSpline.setPoint(i, Float.isNaN(this.x) ? 0.0f : this.x);
                    break;
                case "scaleX":
                    viewSpline.setPoint(i, Float.isNaN(this.i) ? 1.0f : this.i);
                    break;
                case "scaleY":
                    viewSpline.setPoint(i, Float.isNaN(this.j) ? 1.0f : this.j);
                    break;
                case "transformPivotX":
                    viewSpline.setPoint(i, Float.isNaN(this.k) ? 0.0f : this.k);
                    break;
                case "transformPivotY":
                    viewSpline.setPoint(i, Float.isNaN(this.l) ? 0.0f : this.l);
                    break;
                case "rotation":
                    viewSpline.setPoint(i, Float.isNaN(this.f) ? 0.0f : this.f);
                    break;
                case "elevation":
                    viewSpline.setPoint(i, Float.isNaN(this.e) ? 0.0f : this.e);
                    break;
                case "transitionPathRotate":
                    viewSpline.setPoint(i, Float.isNaN(this.w) ? 0.0f : this.w);
                    break;
                case "alpha":
                    viewSpline.setPoint(i, Float.isNaN(this.a) ? 1.0f : this.a);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        if (this.z.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.z.get(str2);
                            if (viewSpline instanceof ViewSpline.CustomSet) {
                                ((ViewSpline.CustomSet) viewSpline).setPoint(i, constraintAttribute);
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i + ", value" + constraintAttribute.getValueToInterpolate() + viewSpline);
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public void applyParameters(View view) {
        this.c = view.getVisibility();
        this.a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.d = false;
        this.e = view.getElevation();
        this.f = view.getRotation();
        this.g = view.getRotationX();
        this.h = view.getRotationY();
        this.i = view.getScaleX();
        this.j = view.getScaleY();
        this.k = view.getPivotX();
        this.l = view.getPivotY();
        this.m = view.getTranslationX();
        this.n = view.getTranslationY();
        this.o = view.getTranslationZ();
    }

    public void different(MotionConstrainedPoint motionConstrainedPoint, HashSet<String> hashSet) {
        if (diff(this.a, motionConstrainedPoint.a)) {
            hashSet.add("alpha");
        }
        if (diff(this.e, motionConstrainedPoint.e)) {
            hashSet.add("elevation");
        }
        int i = this.c;
        int i2 = motionConstrainedPoint.c;
        if (i != i2 && this.b == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (diff(this.f, motionConstrainedPoint.f)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.w) || !Float.isNaN(motionConstrainedPoint.w)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.x) || !Float.isNaN(motionConstrainedPoint.x)) {
            hashSet.add("progress");
        }
        if (diff(this.g, motionConstrainedPoint.g)) {
            hashSet.add("rotationX");
        }
        if (diff(this.h, motionConstrainedPoint.h)) {
            hashSet.add("rotationY");
        }
        if (diff(this.k, motionConstrainedPoint.k)) {
            hashSet.add("transformPivotX");
        }
        if (diff(this.l, motionConstrainedPoint.l)) {
            hashSet.add("transformPivotY");
        }
        if (diff(this.i, motionConstrainedPoint.i)) {
            hashSet.add("scaleX");
        }
        if (diff(this.j, motionConstrainedPoint.j)) {
            hashSet.add("scaleY");
        }
        if (diff(this.m, motionConstrainedPoint.m)) {
            hashSet.add("translationX");
        }
        if (diff(this.n, motionConstrainedPoint.n)) {
            hashSet.add("translationY");
        }
        if (diff(this.o, motionConstrainedPoint.o)) {
            hashSet.add("translationZ");
        }
    }

    public void fillStandard(double[] dArr, int[] iArr) {
        int i = 0;
        float[] fArr = {this.r, this.s, this.t, this.u, this.v, this.a, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.w};
        for (int i2 : iArr) {
            if (i2 < 18) {
                dArr[i] = fArr[r5];
                i++;
            }
        }
    }

    public int getCustomData(String str, double[] dArr, int i) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.z.get(str);
        if (constraintAttribute.numberOfInterpolatedValues() == 1) {
            dArr[i] = constraintAttribute.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = constraintAttribute.numberOfInterpolatedValues();
        constraintAttribute.getValuesToInterpolate(new float[iNumberOfInterpolatedValues]);
        int i2 = 0;
        while (i2 < iNumberOfInterpolatedValues) {
            dArr[i] = r1[i2];
            i2++;
            i++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int getCustomDataCount(String str) {
        return ((ConstraintAttribute) this.z.get(str)).numberOfInterpolatedValues();
    }

    public boolean hasCustomData(String str) {
        return this.z.containsKey(str);
    }

    public void setBounds(float f, float f2, float f3, float f4) {
        this.s = f;
        this.t = f2;
        this.u = f3;
        this.v = f4;
    }

    public void setState(View view) {
        setBounds(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        applyParameters(view);
    }

    @Override // java.lang.Comparable
    public int compareTo(MotionConstrainedPoint motionConstrainedPoint) {
        return Float.compare(this.r, motionConstrainedPoint.r);
    }

    public void setState(Rect rect, View view, int i, float f) {
        setBounds(rect.left, rect.top, rect.width(), rect.height());
        applyParameters(view);
        this.k = Float.NaN;
        this.l = Float.NaN;
        if (i == 1) {
            this.f = f - 90.0f;
        } else {
            if (i != 2) {
                return;
            }
            this.f = f + 90.0f;
        }
    }

    public void setState(Rect rect, ConstraintSet constraintSet, int i, int i2) {
        setBounds(rect.left, rect.top, rect.width(), rect.height());
        applyParameters(constraintSet.getParameters(i2));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                }
            }
            float f = this.f + 90.0f;
            this.f = f;
            if (f > 180.0f) {
                this.f = f - 360.0f;
                return;
            }
            return;
        }
        this.f -= 90.0f;
    }

    public void applyParameters(ConstraintSet.Constraint constraint) {
        ConstraintSet.PropertySet propertySet = constraint.c;
        int i = propertySet.c;
        this.b = i;
        int i2 = propertySet.b;
        this.c = i2;
        this.a = (i2 == 0 || i != 0) ? propertySet.d : 0.0f;
        ConstraintSet.Transform transform = constraint.f;
        this.d = transform.m;
        this.e = transform.n;
        this.f = transform.b;
        this.g = transform.c;
        this.h = transform.d;
        this.i = transform.e;
        this.j = transform.f;
        this.k = transform.g;
        this.l = transform.h;
        this.m = transform.j;
        this.n = transform.k;
        this.o = transform.l;
        this.p = Easing.getInterpolator(constraint.d.d);
        ConstraintSet.Motion motion = constraint.d;
        this.w = motion.i;
        this.q = motion.f;
        this.y = motion.b;
        this.x = constraint.c.e;
        for (String str : constraint.g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) constraint.g.get(str);
            if (constraintAttribute.isContinuous()) {
                this.z.put(str, constraintAttribute);
            }
        }
    }

    public void different(MotionConstrainedPoint motionConstrainedPoint, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | diff(this.r, motionConstrainedPoint.r);
        zArr[1] = zArr[1] | diff(this.s, motionConstrainedPoint.s);
        zArr[2] = zArr[2] | diff(this.t, motionConstrainedPoint.t);
        zArr[3] = zArr[3] | diff(this.u, motionConstrainedPoint.u);
        zArr[4] = diff(this.v, motionConstrainedPoint.v) | zArr[4];
    }
}
