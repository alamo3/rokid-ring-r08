package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.Rect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.Utils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {
    public static String[] C = {"position", "x", "y", "width", "height", "pathRotate"};
    public int c;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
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
    public int p = 0;
    public float v = Float.NaN;
    public float w = Float.NaN;
    public int x = -1;
    public LinkedHashMap y = new LinkedHashMap();
    public int z = 0;
    public double[] A = new double[18];
    public double[] B = new double[18];

    private boolean diff(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    public void addValues(HashMap<String, SplineSet> map, int i) {
        SplineSet splineSet;
        for (String str : map.keySet()) {
            splineSet = map.get(str);
            str.hashCode();
            switch (str) {
                case "rotationX":
                    splineSet.setPoint(i, Float.isNaN(this.g) ? 0.0f : this.g);
                    break;
                case "rotationY":
                    splineSet.setPoint(i, Float.isNaN(this.h) ? 0.0f : this.h);
                    break;
                case "rotationZ":
                    splineSet.setPoint(i, Float.isNaN(this.f) ? 0.0f : this.f);
                    break;
                case "translationX":
                    splineSet.setPoint(i, Float.isNaN(this.m) ? 0.0f : this.m);
                    break;
                case "translationY":
                    splineSet.setPoint(i, Float.isNaN(this.n) ? 0.0f : this.n);
                    break;
                case "translationZ":
                    splineSet.setPoint(i, Float.isNaN(this.o) ? 0.0f : this.o);
                    break;
                case "progress":
                    splineSet.setPoint(i, Float.isNaN(this.w) ? 0.0f : this.w);
                    break;
                case "pivotX":
                    splineSet.setPoint(i, Float.isNaN(this.k) ? 0.0f : this.k);
                    break;
                case "pivotY":
                    splineSet.setPoint(i, Float.isNaN(this.l) ? 0.0f : this.l);
                    break;
                case "scaleX":
                    splineSet.setPoint(i, Float.isNaN(this.i) ? 1.0f : this.i);
                    break;
                case "scaleY":
                    splineSet.setPoint(i, Float.isNaN(this.j) ? 1.0f : this.j);
                    break;
                case "alpha":
                    splineSet.setPoint(i, Float.isNaN(this.a) ? 1.0f : this.a);
                    break;
                case "pathRotate":
                    splineSet.setPoint(i, Float.isNaN(this.v) ? 0.0f : this.v);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        Utils.loge("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        if (this.y.containsKey(str2)) {
                            CustomVariable customVariable = (CustomVariable) this.y.get(str2);
                            if (splineSet instanceof SplineSet.CustomSpline) {
                                ((SplineSet.CustomSpline) splineSet).setPoint(i, customVariable);
                            } else {
                                Utils.loge("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i + ", value" + customVariable.getValueToInterpolate() + splineSet);
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public void applyParameters(MotionWidget motionWidget) {
        this.c = motionWidget.getVisibility();
        this.a = motionWidget.getVisibility() != 4 ? 0.0f : motionWidget.getAlpha();
        this.d = false;
        this.f = motionWidget.getRotationZ();
        this.g = motionWidget.getRotationX();
        this.h = motionWidget.getRotationY();
        this.i = motionWidget.getScaleX();
        this.j = motionWidget.getScaleY();
        this.k = motionWidget.getPivotX();
        this.l = motionWidget.getPivotY();
        this.m = motionWidget.getTranslationX();
        this.n = motionWidget.getTranslationY();
        this.o = motionWidget.getTranslationZ();
        for (String str : motionWidget.getCustomAttributeNames()) {
            CustomVariable customAttribute = motionWidget.getCustomAttribute(str);
            if (customAttribute != null && customAttribute.isContinuous()) {
                this.y.put(str, customAttribute);
            }
        }
    }

    public void different(MotionConstrainedPoint motionConstrainedPoint, HashSet<String> hashSet) {
        if (diff(this.a, motionConstrainedPoint.a)) {
            hashSet.add("alpha");
        }
        if (diff(this.e, motionConstrainedPoint.e)) {
            hashSet.add("translationZ");
        }
        int i = this.c;
        int i2 = motionConstrainedPoint.c;
        if (i != i2 && this.b == 0 && (i == 4 || i2 == 4)) {
            hashSet.add("alpha");
        }
        if (diff(this.f, motionConstrainedPoint.f)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.v) || !Float.isNaN(motionConstrainedPoint.v)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.w) || !Float.isNaN(motionConstrainedPoint.w)) {
            hashSet.add("progress");
        }
        if (diff(this.g, motionConstrainedPoint.g)) {
            hashSet.add("rotationX");
        }
        if (diff(this.h, motionConstrainedPoint.h)) {
            hashSet.add("rotationY");
        }
        if (diff(this.k, motionConstrainedPoint.k)) {
            hashSet.add("pivotX");
        }
        if (diff(this.l, motionConstrainedPoint.l)) {
            hashSet.add("pivotY");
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
        if (diff(this.e, motionConstrainedPoint.e)) {
            hashSet.add("elevation");
        }
    }

    public void fillStandard(double[] dArr, int[] iArr) {
        int i = 0;
        float[] fArr = {this.q, this.r, this.s, this.t, this.u, this.a, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.v};
        for (int i2 : iArr) {
            if (i2 < 18) {
                dArr[i] = fArr[r5];
                i++;
            }
        }
    }

    public int getCustomData(String str, double[] dArr, int i) {
        CustomVariable customVariable = (CustomVariable) this.y.get(str);
        if (customVariable.numberOfInterpolatedValues() == 1) {
            dArr[i] = customVariable.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = customVariable.numberOfInterpolatedValues();
        customVariable.getValuesToInterpolate(new float[iNumberOfInterpolatedValues]);
        int i2 = 0;
        while (i2 < iNumberOfInterpolatedValues) {
            dArr[i] = r1[i2];
            i2++;
            i++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int getCustomDataCount(String str) {
        return ((CustomVariable) this.y.get(str)).numberOfInterpolatedValues();
    }

    public boolean hasCustomData(String str) {
        return this.y.containsKey(str);
    }

    public void setBounds(float f, float f2, float f3, float f4) {
        this.r = f;
        this.s = f2;
        this.t = f3;
        this.u = f4;
    }

    public void setState(MotionWidget motionWidget) {
        setBounds(motionWidget.getX(), motionWidget.getY(), motionWidget.getWidth(), motionWidget.getHeight());
        applyParameters(motionWidget);
    }

    @Override // java.lang.Comparable
    public int compareTo(MotionConstrainedPoint motionConstrainedPoint) {
        return Float.compare(this.q, motionConstrainedPoint.q);
    }

    public void setState(Rect rect, MotionWidget motionWidget, int i, float f) {
        setBounds(rect.b, rect.d, rect.width(), rect.height());
        applyParameters(motionWidget);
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

    public void different(MotionConstrainedPoint motionConstrainedPoint, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | diff(this.q, motionConstrainedPoint.q);
        zArr[1] = zArr[1] | diff(this.r, motionConstrainedPoint.r);
        zArr[2] = zArr[2] | diff(this.s, motionConstrainedPoint.s);
        zArr[3] = zArr[3] | diff(this.t, motionConstrainedPoint.t);
        zArr[4] = diff(this.u, motionConstrainedPoint.u) | zArr[4];
    }
}
