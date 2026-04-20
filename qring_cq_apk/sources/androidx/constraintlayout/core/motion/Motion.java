package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.key.MotionKey;
import androidx.constraintlayout.core.motion.key.MotionKeyAttributes;
import androidx.constraintlayout.core.motion.key.MotionKeyCycle;
import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle;
import androidx.constraintlayout.core.motion.key.MotionKeyTrigger;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.DifferentialInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.FloatRect;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.core.motion.utils.KeyFrameArray;
import androidx.constraintlayout.core.motion.utils.Rect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.motion.utils.Utils;
import androidx.constraintlayout.core.motion.utils.VelocityMatrix;
import androidx.constraintlayout.core.motion.utils.ViewState;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Motion implements TypedValues {
    public HashMap A;
    public MotionKeyTrigger[] B;
    public MotionWidget b;
    public CurveFit[] h;
    public CurveFit i;
    public float m;
    public float n;
    public int[] o;
    public double[] p;
    public double[] q;
    public String[] r;
    public int[] s;
    public HashMap y;
    public HashMap z;
    public Rect a = new Rect();
    public int c = -1;
    public MotionPaths d = new MotionPaths();
    public MotionPaths e = new MotionPaths();
    public MotionConstrainedPoint f = new MotionConstrainedPoint();
    public MotionConstrainedPoint g = new MotionConstrainedPoint();
    public float j = Float.NaN;
    public float k = 0.0f;
    public float l = 1.0f;
    public int t = 4;
    public float[] u = new float[4];
    public ArrayList v = new ArrayList();
    public float[] w = new float[1];
    public ArrayList x = new ArrayList();
    public int C = -1;
    public int D = -1;
    public MotionWidget E = null;
    public int F = -1;
    public float G = Float.NaN;
    public DifferentialInterpolator H = null;
    public boolean I = false;

    public Motion(MotionWidget motionWidget) {
        setView(motionWidget);
    }

    private float getAdjustedPosition(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.l;
            if (f3 != 1.0d) {
                float f4 = this.k;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        Easing easing = this.d.a;
        float f5 = Float.NaN;
        for (MotionPaths motionPaths : this.v) {
            Easing easing2 = motionPaths.a;
            if (easing2 != null) {
                float f6 = motionPaths.c;
                if (f6 < f) {
                    easing = easing2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = motionPaths.c;
                }
            }
        }
        if (easing != null) {
            float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f7;
            f = (((float) easing.get(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) easing.getDiff(d);
            }
        }
        return f;
    }

    private static DifferentialInterpolator getInterpolator(int i, String str, int i2) {
        if (i != -1) {
            return null;
        }
        final Easing interpolator = Easing.getInterpolator(str);
        return new DifferentialInterpolator() { // from class: androidx.constraintlayout.core.motion.Motion.1
            public float a;

            @Override // androidx.constraintlayout.core.motion.utils.DifferentialInterpolator
            public float getInterpolation(float f) {
                this.a = f;
                return (float) interpolator.get(f);
            }

            @Override // androidx.constraintlayout.core.motion.utils.DifferentialInterpolator
            public float getVelocity() {
                return (float) interpolator.getDiff(this.a);
            }
        };
    }

    private float getPreCycleDistance() {
        char c;
        float fHypot;
        float[] fArr = new float[2];
        float f = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        float f2 = 0.0f;
        int i = 0;
        while (i < 100) {
            float f3 = i * f;
            double d3 = f3;
            Easing easing = this.d.a;
            float f4 = Float.NaN;
            float f5 = 0.0f;
            for (MotionPaths motionPaths : this.v) {
                Easing easing2 = motionPaths.a;
                if (easing2 != null) {
                    float f6 = motionPaths.c;
                    if (f6 < f3) {
                        easing = easing2;
                        f5 = f6;
                    } else if (Float.isNaN(f4)) {
                        f4 = motionPaths.c;
                    }
                }
            }
            if (easing != null) {
                if (Float.isNaN(f4)) {
                    f4 = 1.0f;
                }
                d3 = (((float) easing.get((f3 - f5) / r17)) * (f4 - f5)) + f5;
            }
            this.h[0].getPos(d3, this.p);
            float f7 = f2;
            int i2 = i;
            this.d.getCenter(d3, this.o, this.p, fArr, 0);
            if (i2 > 0) {
                c = 0;
                fHypot = (float) (((double) f7) + Math.hypot(d2 - ((double) fArr[1]), d - ((double) fArr[0])));
            } else {
                c = 0;
                fHypot = f7;
            }
            d = fArr[c];
            i = i2 + 1;
            f2 = fHypot;
            d2 = fArr[1];
        }
        return f2;
    }

    private void insertKey(MotionPaths motionPaths) {
        MotionPaths motionPaths2 = null;
        for (MotionPaths motionPaths3 : this.v) {
            if (motionPaths.d == motionPaths3.d) {
                motionPaths2 = motionPaths3;
            }
        }
        if (motionPaths2 != null) {
            this.v.remove(motionPaths2);
        }
        if (Collections.binarySearch(this.v, motionPaths) == 0) {
            Utils.loge("MotionController", " KeyPath position \"" + motionPaths.d + "\" outside of range");
        }
        this.v.add((-r0) - 1, motionPaths);
    }

    private void readView(MotionPaths motionPaths) {
        motionPaths.setBounds(this.b.getX(), this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    public void addKey(MotionKey motionKey) {
        this.x.add(motionKey);
    }

    public void addKeys(ArrayList<MotionKey> arrayList) {
        this.x.addAll(arrayList);
    }

    public void buildBounds(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        HashMap map = this.z;
        if (map != null) {
        }
        HashMap map2 = this.z;
        if (map2 != null) {
        }
        HashMap map3 = this.A;
        if (map3 != null) {
        }
        HashMap map4 = this.A;
        if (map4 != null) {
        }
        for (int i2 = 0; i2 < i; i2++) {
            float fMin = i2 * f;
            float f2 = this.l;
            float f3 = 0.0f;
            if (f2 != 1.0f) {
                float f4 = this.k;
                if (fMin < f4) {
                    fMin = 0.0f;
                }
                if (fMin > f4 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f4) * f2, 1.0f);
                }
            }
            double d = fMin;
            Easing easing = this.d.a;
            float f5 = Float.NaN;
            for (MotionPaths motionPaths : this.v) {
                Easing easing2 = motionPaths.a;
                if (easing2 != null) {
                    float f6 = motionPaths.c;
                    if (f6 < fMin) {
                        easing = easing2;
                        f3 = f6;
                    } else if (Float.isNaN(f5)) {
                        f5 = motionPaths.c;
                    }
                }
            }
            if (easing != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                d = (((float) easing.get((fMin - f3) / r12)) * (f5 - f3)) + f3;
            }
            this.h[0].getPos(d, this.p);
            CurveFit curveFit = this.i;
            if (curveFit != null) {
                double[] dArr = this.p;
                if (dArr.length > 0) {
                    curveFit.getPos(d, dArr);
                }
            }
            this.d.getBounds(this.o, this.p, fArr, i2 * 2);
        }
    }

    public int buildKeyBounds(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.h[0].getTimePoints();
        if (iArr != null) {
            Iterator it = this.v.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = ((MotionPaths) it.next()).p;
                i++;
            }
        }
        int i2 = 0;
        for (double d : timePoints) {
            this.h[0].getPos(d, this.p);
            this.d.getBounds(this.o, this.p, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public int buildKeyFrames(float[] fArr, int[] iArr, int[] iArr2) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.h[0].getTimePoints();
        if (iArr != null) {
            Iterator it = this.v.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = ((MotionPaths) it.next()).p;
                i++;
            }
        }
        if (iArr2 != null) {
            Iterator it2 = this.v.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                iArr2[i2] = (int) (((MotionPaths) it2.next()).d * 100.0f);
                i2++;
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < timePoints.length; i4++) {
            this.h[0].getPos(timePoints[i4], this.p);
            this.d.getCenter(timePoints[i4], this.o, this.p, fArr, i3);
            i3 += 2;
        }
        return i3 / 2;
    }

    public void buildPath(float[] fArr, int i) {
        double d;
        float f = 1.0f;
        float f2 = 1.0f / (i - 1);
        HashMap map = this.z;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.z;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.A;
        KeyCycleOscillator keyCycleOscillator = map3 == null ? null : (KeyCycleOscillator) map3.get("translationX");
        HashMap map4 = this.A;
        KeyCycleOscillator keyCycleOscillator2 = map4 != null ? (KeyCycleOscillator) map4.get("translationY") : null;
        int i2 = 0;
        while (i2 < i) {
            float fMin = i2 * f2;
            float f3 = this.l;
            float f4 = 0.0f;
            if (f3 != f) {
                float f5 = this.k;
                if (fMin < f5) {
                    fMin = 0.0f;
                }
                if (fMin > f5 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f5) * f3, f);
                }
            }
            float f6 = fMin;
            double d2 = f6;
            Easing easing = this.d.a;
            float f7 = Float.NaN;
            for (MotionPaths motionPaths : this.v) {
                Easing easing2 = motionPaths.a;
                double d3 = d2;
                if (easing2 != null) {
                    float f8 = motionPaths.c;
                    if (f8 < f6) {
                        f4 = f8;
                        easing = easing2;
                    } else if (Float.isNaN(f7)) {
                        f7 = motionPaths.c;
                    }
                }
                d2 = d3;
            }
            double d4 = d2;
            if (easing != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                d = (((float) easing.get((f6 - f4) / r16)) * (f7 - f4)) + f4;
            } else {
                d = d4;
            }
            this.h[0].getPos(d, this.p);
            CurveFit curveFit = this.i;
            if (curveFit != null) {
                double[] dArr = this.p;
                if (dArr.length > 0) {
                    curveFit.getPos(d, dArr);
                }
            }
            int i3 = i2 * 2;
            int i4 = i2;
            this.d.getCenter(d, this.o, this.p, fArr, i3);
            if (keyCycleOscillator != null) {
                fArr[i3] = fArr[i3] + keyCycleOscillator.get(f6);
            } else if (splineSet != null) {
                fArr[i3] = fArr[i3] + splineSet.get(f6);
            }
            if (keyCycleOscillator2 != null) {
                int i5 = i3 + 1;
                fArr[i5] = fArr[i5] + keyCycleOscillator2.get(f6);
            } else if (splineSet2 != null) {
                int i6 = i3 + 1;
                fArr[i6] = fArr[i6] + splineSet2.get(f6);
            }
            i2 = i4 + 1;
            f = 1.0f;
        }
    }

    public void buildRect(float f, float[] fArr, int i) {
        this.h[0].getPos(getAdjustedPosition(f, null), this.p);
        this.d.getRect(this.o, this.p, fArr, i);
    }

    public void buildRectangles(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            this.h[0].getPos(getAdjustedPosition(i2 * f, null), this.p);
            this.d.getRect(this.o, this.p, fArr, i2 * 8);
        }
    }

    public void endTrigger(boolean z) {
    }

    public int getAnimateRelativeTo() {
        return this.d.l;
    }

    public int getAttributeValues(String str, float[] fArr, int i) {
        SplineSet splineSet = (SplineSet) this.z.get(str);
        if (splineSet == null) {
            return -1;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = splineSet.get(i2 / (fArr.length - 1));
        }
        return fArr.length;
    }

    public void getCenter(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.h[0].getPos(d, dArr);
        this.h[0].getSlope(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.d.getCenter(d, this.o, dArr, fArr, dArr2, fArr2);
    }

    public float getCenterX() {
        return this.m;
    }

    public float getCenterY() {
        return this.n;
    }

    public void getDpDt(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float adjustedPosition = getAdjustedPosition(f, this.w);
        CurveFit[] curveFitArr = this.h;
        int i = 0;
        if (curveFitArr == null) {
            MotionPaths motionPaths = this.e;
            float f4 = motionPaths.e;
            MotionPaths motionPaths2 = this.d;
            float f5 = f4 - motionPaths2.e;
            float f6 = motionPaths.f - motionPaths2.f;
            float f7 = (motionPaths.g - motionPaths2.g) + f5;
            float f8 = (motionPaths.h - motionPaths2.h) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = adjustedPosition;
        curveFitArr[0].getSlope(d, this.q);
        this.h[0].getPos(d, this.p);
        float f9 = this.w[0];
        while (true) {
            dArr = this.q;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * ((double) f9);
            i++;
        }
        CurveFit curveFit = this.i;
        if (curveFit == null) {
            this.d.setDpDt(f2, f3, fArr, this.o, dArr, this.p);
            return;
        }
        double[] dArr2 = this.p;
        if (dArr2.length > 0) {
            curveFit.getPos(d, dArr2);
            this.i.getSlope(d, this.q);
            this.d.setDpDt(f2, f3, fArr, this.o, this.q, this.p);
        }
    }

    public int getDrawPath() {
        int iMax = this.d.b;
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((MotionPaths) it.next()).b);
        }
        return Math.max(iMax, this.e.b);
    }

    public float getFinalHeight() {
        return this.e.h;
    }

    public float getFinalWidth() {
        return this.e.g;
    }

    public float getFinalX() {
        return this.e.e;
    }

    public float getFinalY() {
        return this.e.f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(String str) {
        return 0;
    }

    public MotionPaths getKeyFrame(int i) {
        return (MotionPaths) this.v.get(i);
    }

    public int getKeyFrameInfo(int i, int[] iArr) {
        float[] fArr = new float[2];
        int i2 = 0;
        int i3 = 0;
        for (MotionKey motionKey : this.x) {
            int i4 = motionKey.d;
            if (i4 == i || i != -1) {
                iArr[i3] = 0;
                iArr[i3 + 1] = i4;
                int i5 = motionKey.a;
                iArr[i3 + 2] = i5;
                double d = i5 / 100.0f;
                this.h[0].getPos(d, this.p);
                this.d.getCenter(d, this.o, this.p, fArr, 0);
                iArr[i3 + 3] = Float.floatToIntBits(fArr[0]);
                int i6 = i3 + 4;
                iArr[i6] = Float.floatToIntBits(fArr[1]);
                if (motionKey instanceof MotionKeyPosition) {
                    MotionKeyPosition motionKeyPosition = (MotionKeyPosition) motionKey;
                    iArr[i3 + 5] = motionKeyPosition.q;
                    iArr[i3 + 6] = Float.floatToIntBits(motionKeyPosition.m);
                    i6 = i3 + 7;
                    iArr[i6] = Float.floatToIntBits(motionKeyPosition.n);
                }
                int i7 = i6 + 1;
                iArr[i3] = i7 - i3;
                i2++;
                i3 = i7;
            }
        }
        return i2;
    }

    public float getKeyFrameParameter(int i, float f, float f2) {
        MotionPaths motionPaths = this.e;
        float f3 = motionPaths.e;
        MotionPaths motionPaths2 = this.d;
        float f4 = motionPaths2.e;
        float f5 = f3 - f4;
        float f6 = motionPaths.f;
        float f7 = motionPaths2.f;
        float f8 = f6 - f7;
        float f9 = f4 + (motionPaths2.g / 2.0f);
        float f10 = f7 + (motionPaths2.h / 2.0f);
        float fHypot = (float) Math.hypot(f5, f8);
        if (fHypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f11 = f - f9;
        float f12 = f2 - f10;
        if (((float) Math.hypot(f11, f12)) == 0.0f) {
            return 0.0f;
        }
        float f13 = (f11 * f5) + (f12 * f8);
        if (i == 0) {
            return f13 / fHypot;
        }
        if (i == 1) {
            return (float) Math.sqrt((fHypot * fHypot) - (f13 * f13));
        }
        if (i == 2) {
            return f11 / f5;
        }
        if (i == 3) {
            return f12 / f5;
        }
        if (i == 4) {
            return f11 / f8;
        }
        if (i != 5) {
            return 0.0f;
        }
        return f12 / f8;
    }

    public int getKeyFramePositions(int[] iArr, float[] fArr) {
        int i = 0;
        int i2 = 0;
        for (MotionKey motionKey : this.x) {
            int i3 = motionKey.a;
            iArr[i] = (motionKey.d * 1000) + i3;
            double d = i3 / 100.0f;
            this.h[0].getPos(d, this.p);
            this.d.getCenter(d, this.o, this.p, fArr, i2);
            i2 += 2;
            i++;
        }
        return i;
    }

    public double[] getPos(double d) {
        this.h[0].getPos(d, this.p);
        CurveFit curveFit = this.i;
        if (curveFit != null) {
            double[] dArr = this.p;
            if (dArr.length > 0) {
                curveFit.getPos(d, dArr);
            }
        }
        return this.p;
    }

    public MotionKeyPosition getPositionKeyframe(int i, int i2, float f, float f2) {
        FloatRect floatRect = new FloatRect();
        MotionPaths motionPaths = this.d;
        float f3 = motionPaths.e;
        floatRect.b = f3;
        float f4 = motionPaths.f;
        floatRect.d = f4;
        floatRect.c = f3 + motionPaths.g;
        floatRect.a = f4 + motionPaths.h;
        FloatRect floatRect2 = new FloatRect();
        MotionPaths motionPaths2 = this.e;
        float f5 = motionPaths2.e;
        floatRect2.b = f5;
        float f6 = motionPaths2.f;
        floatRect2.d = f6;
        floatRect2.c = f5 + motionPaths2.g;
        floatRect2.a = f6 + motionPaths2.h;
        for (MotionKey motionKey : this.x) {
            if (motionKey instanceof MotionKeyPosition) {
                MotionKeyPosition motionKeyPosition = (MotionKeyPosition) motionKey;
                if (motionKeyPosition.intersects(i, i2, floatRect, floatRect2, f, f2)) {
                    return motionKeyPosition;
                }
            }
        }
        return null;
    }

    public void getPostLayoutDvDp(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float adjustedPosition = getAdjustedPosition(f, this.w);
        HashMap map = this.z;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.z;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.z;
        SplineSet splineSet3 = map3 == null ? null : (SplineSet) map3.get("rotationZ");
        HashMap map4 = this.z;
        SplineSet splineSet4 = map4 == null ? null : (SplineSet) map4.get("scaleX");
        HashMap map5 = this.z;
        SplineSet splineSet5 = map5 == null ? null : (SplineSet) map5.get("scaleY");
        HashMap map6 = this.A;
        KeyCycleOscillator keyCycleOscillator = map6 == null ? null : (KeyCycleOscillator) map6.get("translationX");
        HashMap map7 = this.A;
        KeyCycleOscillator keyCycleOscillator2 = map7 == null ? null : (KeyCycleOscillator) map7.get("translationY");
        HashMap map8 = this.A;
        KeyCycleOscillator keyCycleOscillator3 = map8 == null ? null : (KeyCycleOscillator) map8.get("rotationZ");
        HashMap map9 = this.A;
        KeyCycleOscillator keyCycleOscillator4 = map9 == null ? null : (KeyCycleOscillator) map9.get("scaleX");
        HashMap map10 = this.A;
        KeyCycleOscillator keyCycleOscillator5 = map10 != null ? (KeyCycleOscillator) map10.get("scaleY") : null;
        VelocityMatrix velocityMatrix = new VelocityMatrix();
        velocityMatrix.clear();
        velocityMatrix.setRotationVelocity(splineSet3, adjustedPosition);
        velocityMatrix.setTranslationVelocity(splineSet, splineSet2, adjustedPosition);
        velocityMatrix.setScaleVelocity(splineSet4, splineSet5, adjustedPosition);
        velocityMatrix.setRotationVelocity(keyCycleOscillator3, adjustedPosition);
        velocityMatrix.setTranslationVelocity(keyCycleOscillator, keyCycleOscillator2, adjustedPosition);
        velocityMatrix.setScaleVelocity(keyCycleOscillator4, keyCycleOscillator5, adjustedPosition);
        CurveFit curveFit = this.i;
        if (curveFit != null) {
            double[] dArr = this.p;
            if (dArr.length > 0) {
                double d = adjustedPosition;
                curveFit.getPos(d, dArr);
                this.i.getSlope(d, this.q);
                this.d.setDpDt(f2, f3, fArr, this.o, this.q, this.p);
            }
            velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.h == null) {
            MotionPaths motionPaths = this.e;
            float f4 = motionPaths.e;
            MotionPaths motionPaths2 = this.d;
            float f5 = f4 - motionPaths2.e;
            KeyCycleOscillator keyCycleOscillator6 = keyCycleOscillator5;
            float f6 = motionPaths.f - motionPaths2.f;
            KeyCycleOscillator keyCycleOscillator7 = keyCycleOscillator4;
            float f7 = (motionPaths.g - motionPaths2.g) + f5;
            float f8 = (motionPaths.h - motionPaths2.h) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            velocityMatrix.clear();
            velocityMatrix.setRotationVelocity(splineSet3, adjustedPosition);
            velocityMatrix.setTranslationVelocity(splineSet, splineSet2, adjustedPosition);
            velocityMatrix.setScaleVelocity(splineSet4, splineSet5, adjustedPosition);
            velocityMatrix.setRotationVelocity(keyCycleOscillator3, adjustedPosition);
            velocityMatrix.setTranslationVelocity(keyCycleOscillator, keyCycleOscillator2, adjustedPosition);
            velocityMatrix.setScaleVelocity(keyCycleOscillator7, keyCycleOscillator6, adjustedPosition);
            velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        double adjustedPosition2 = getAdjustedPosition(adjustedPosition, this.w);
        this.h[0].getSlope(adjustedPosition2, this.q);
        this.h[0].getPos(adjustedPosition2, this.p);
        float f9 = this.w[0];
        while (true) {
            double[] dArr2 = this.q;
            if (i3 >= dArr2.length) {
                this.d.setDpDt(f2, f3, fArr, this.o, dArr2, this.p);
                velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * ((double) f9);
                i3++;
            }
        }
    }

    public float getStartHeight() {
        return this.d.h;
    }

    public float getStartWidth() {
        return this.d.g;
    }

    public float getStartX() {
        return this.d.e;
    }

    public float getStartY() {
        return this.d.f;
    }

    public int getTransformPivotTarget() {
        return this.D;
    }

    public MotionWidget getView() {
        return this.b;
    }

    public boolean interpolate(MotionWidget motionWidget, float f, long j, KeyCache keyCache) {
        double d;
        float adjustedPosition = getAdjustedPosition(f, null);
        int i = this.F;
        if (i != -1) {
            float f2 = 1.0f / i;
            float fFloor = ((float) Math.floor(adjustedPosition / f2)) * f2;
            float f3 = (adjustedPosition % f2) / f2;
            if (!Float.isNaN(this.G)) {
                f3 = (f3 + this.G) % 1.0f;
            }
            DifferentialInterpolator differentialInterpolator = this.H;
            adjustedPosition = ((differentialInterpolator != null ? differentialInterpolator.getInterpolation(f3) : ((double) f3) > 0.5d ? 1.0f : 0.0f) * f2) + fFloor;
        }
        float f4 = adjustedPosition;
        HashMap map = this.z;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((SplineSet) it.next()).setProperty(motionWidget, f4);
            }
        }
        CurveFit[] curveFitArr = this.h;
        if (curveFitArr != null) {
            double d2 = f4;
            curveFitArr[0].getPos(d2, this.p);
            this.h[0].getSlope(d2, this.q);
            CurveFit curveFit = this.i;
            if (curveFit != null) {
                double[] dArr = this.p;
                if (dArr.length > 0) {
                    curveFit.getPos(d2, dArr);
                    this.i.getSlope(d2, this.q);
                }
            }
            if (this.I) {
                d = d2;
            } else {
                d = d2;
                this.d.setView(f4, motionWidget, this.o, this.p, this.q, null);
            }
            if (this.D != -1) {
                if (this.E == null) {
                    this.E = motionWidget.getParent().findViewById(this.D);
                }
                if (this.E != null) {
                    float top2 = (r1.getTop() + this.E.getBottom()) / 2.0f;
                    float left = (this.E.getLeft() + this.E.getRight()) / 2.0f;
                    if (motionWidget.getRight() - motionWidget.getLeft() > 0 && motionWidget.getBottom() - motionWidget.getTop() > 0) {
                        motionWidget.setPivotX(left - motionWidget.getLeft());
                        motionWidget.setPivotY(top2 - motionWidget.getTop());
                    }
                }
            }
            int i2 = 1;
            while (true) {
                CurveFit[] curveFitArr2 = this.h;
                if (i2 >= curveFitArr2.length) {
                    break;
                }
                curveFitArr2[i2].getPos(d, this.u);
                ((CustomVariable) this.d.o.get(this.r[i2 - 1])).setInterpolatedValue(motionWidget, this.u);
                i2++;
            }
            MotionConstrainedPoint motionConstrainedPoint = this.f;
            if (motionConstrainedPoint.b == 0) {
                if (f4 <= 0.0f) {
                    motionWidget.setVisibility(motionConstrainedPoint.c);
                } else if (f4 >= 1.0f) {
                    motionWidget.setVisibility(this.g.c);
                } else if (this.g.c != motionConstrainedPoint.c) {
                    motionWidget.setVisibility(4);
                }
            }
            if (this.B != null) {
                int i3 = 0;
                while (true) {
                    MotionKeyTrigger[] motionKeyTriggerArr = this.B;
                    if (i3 >= motionKeyTriggerArr.length) {
                        break;
                    }
                    motionKeyTriggerArr[i3].conditionallyFire(f4, motionWidget);
                    i3++;
                }
            }
        } else {
            MotionPaths motionPaths = this.d;
            float f5 = motionPaths.e;
            MotionPaths motionPaths2 = this.e;
            float f6 = f5 + ((motionPaths2.e - f5) * f4);
            float f7 = motionPaths.f;
            float f8 = f7 + ((motionPaths2.f - f7) * f4);
            float f9 = motionPaths.g;
            float f10 = f9 + ((motionPaths2.g - f9) * f4);
            float f11 = motionPaths.h;
            float f12 = f6 + 0.5f;
            float f13 = f8 + 0.5f;
            motionWidget.layout((int) f12, (int) f13, (int) (f12 + f10), (int) (f13 + f11 + ((motionPaths2.h - f11) * f4)));
        }
        HashMap map2 = this.A;
        if (map2 == null) {
            return false;
        }
        for (KeyCycleOscillator keyCycleOscillator : map2.values()) {
            if (keyCycleOscillator instanceof KeyCycleOscillator.PathRotateSet) {
                double[] dArr2 = this.q;
                ((KeyCycleOscillator.PathRotateSet) keyCycleOscillator).setPathRotate(motionWidget, f4, dArr2[0], dArr2[1]);
            } else {
                keyCycleOscillator.setProperty(motionWidget, f4);
            }
        }
        return false;
    }

    public String name() {
        return this.b.getName();
    }

    public void positionKeyframe(MotionWidget motionWidget, MotionKeyPosition motionKeyPosition, float f, float f2, String[] strArr, float[] fArr) {
        FloatRect floatRect = new FloatRect();
        MotionPaths motionPaths = this.d;
        float f3 = motionPaths.e;
        floatRect.b = f3;
        float f4 = motionPaths.f;
        floatRect.d = f4;
        floatRect.c = f3 + motionPaths.g;
        floatRect.a = f4 + motionPaths.h;
        FloatRect floatRect2 = new FloatRect();
        MotionPaths motionPaths2 = this.e;
        float f5 = motionPaths2.e;
        floatRect2.b = f5;
        float f6 = motionPaths2.f;
        floatRect2.d = f6;
        floatRect2.c = f5 + motionPaths2.g;
        floatRect2.a = f6 + motionPaths2.h;
        motionKeyPosition.positionAttributes(motionWidget, floatRect, floatRect2, f, f2, strArr, fArr);
    }

    public void rotate(Rect rect, Rect rect2, int i, int i2, int i3) {
        if (i == 1) {
            int i4 = rect.b + rect.c;
            rect2.b = ((rect.d + rect.a) - rect.width()) / 2;
            rect2.d = i3 - ((i4 + rect.height()) / 2);
            rect2.c = rect2.b + rect.width();
            rect2.a = rect2.d + rect.height();
            return;
        }
        if (i == 2) {
            int i5 = rect.b + rect.c;
            rect2.b = i2 - (((rect.d + rect.a) + rect.width()) / 2);
            rect2.d = (i5 - rect.height()) / 2;
            rect2.c = rect2.b + rect.width();
            rect2.a = rect2.d + rect.height();
            return;
        }
        if (i == 3) {
            int i6 = rect.b + rect.c;
            rect2.b = ((rect.height() / 2) + rect.d) - (i6 / 2);
            rect2.d = i3 - ((i6 + rect.height()) / 2);
            rect2.c = rect2.b + rect.width();
            rect2.a = rect2.d + rect.height();
            return;
        }
        if (i != 4) {
            return;
        }
        int i7 = rect.b + rect.c;
        rect2.b = i2 - (((rect.a + rect.d) + rect.width()) / 2);
        rect2.d = (i7 - rect.height()) / 2;
        rect2.c = rect2.b + rect.width();
        rect2.a = rect2.d + rect.height();
    }

    public void setBothStates(MotionWidget motionWidget) {
        MotionPaths motionPaths = this.d;
        motionPaths.c = 0.0f;
        motionPaths.d = 0.0f;
        this.I = true;
        motionPaths.setBounds(motionWidget.getX(), motionWidget.getY(), motionWidget.getWidth(), motionWidget.getHeight());
        this.e.setBounds(motionWidget.getX(), motionWidget.getY(), motionWidget.getWidth(), motionWidget.getHeight());
        this.f.setState(motionWidget);
        this.g.setState(motionWidget);
    }

    public void setDrawPath(int i) {
        this.d.b = i;
    }

    public void setEnd(MotionWidget motionWidget) {
        MotionPaths motionPaths = this.e;
        motionPaths.c = 1.0f;
        motionPaths.d = 1.0f;
        readView(motionPaths);
        this.e.setBounds(motionWidget.getLeft(), motionWidget.getTop(), motionWidget.getWidth(), motionWidget.getHeight());
        this.e.applyParameters(motionWidget);
        this.g.setState(motionWidget);
    }

    public void setPathMotionArc(int i) {
        this.C = i;
    }

    public void setStart(MotionWidget motionWidget) {
        MotionPaths motionPaths = this.d;
        motionPaths.c = 0.0f;
        motionPaths.d = 0.0f;
        motionPaths.setBounds(motionWidget.getX(), motionWidget.getY(), motionWidget.getWidth(), motionWidget.getHeight());
        this.d.applyParameters(motionWidget);
        this.f.setState(motionWidget);
    }

    public void setStartState(ViewState viewState, MotionWidget motionWidget, int i, int i2, int i3) {
        MotionPaths motionPaths = this.d;
        motionPaths.c = 0.0f;
        motionPaths.d = 0.0f;
        Rect rect = new Rect();
        if (i == 1) {
            int i4 = viewState.b + viewState.d;
            rect.b = ((viewState.c + viewState.e) - viewState.width()) / 2;
            rect.d = i2 - ((i4 + viewState.height()) / 2);
            rect.c = rect.b + viewState.width();
            rect.a = rect.d + viewState.height();
        } else if (i == 2) {
            int i5 = viewState.b + viewState.d;
            rect.b = i3 - (((viewState.c + viewState.e) + viewState.width()) / 2);
            rect.d = (i5 - viewState.height()) / 2;
            rect.c = rect.b + viewState.width();
            rect.a = rect.d + viewState.height();
        }
        this.d.setBounds(rect.b, rect.d, rect.width(), rect.height());
        this.f.setState(rect, motionWidget, i, viewState.a);
    }

    public void setTransformPivotTarget(int i) {
        this.D = i;
        this.E = null;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, float f) {
        return false;
    }

    public void setView(MotionWidget motionWidget) {
        this.b = motionWidget;
    }

    public void setup(int i, int i2, float f, long j) {
        ArrayList arrayList;
        String[] strArr;
        int i3;
        int i4;
        CustomVariable customVariable;
        SplineSet splineSetMakeSpline;
        CustomVariable customVariable2;
        Integer num;
        SplineSet splineSetMakeSpline2;
        CustomVariable customVariable3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i5 = this.C;
        if (i5 != -1) {
            this.d.k = i5;
        }
        this.f.different(this.g, hashSet2);
        ArrayList<MotionKey> arrayList2 = this.x;
        if (arrayList2 != null) {
            arrayList = null;
            for (MotionKey motionKey : arrayList2) {
                if (motionKey instanceof MotionKeyPosition) {
                    MotionKeyPosition motionKeyPosition = (MotionKeyPosition) motionKey;
                    insertKey(new MotionPaths(i, i2, motionKeyPosition, this.d, this.e));
                    int i6 = motionKeyPosition.g;
                    if (i6 != -1) {
                        this.c = i6;
                    }
                } else if (motionKey instanceof MotionKeyCycle) {
                    motionKey.getAttributeNames(hashSet3);
                } else if (motionKey instanceof MotionKeyTimeCycle) {
                    motionKey.getAttributeNames(hashSet);
                } else if (motionKey instanceof MotionKeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((MotionKeyTrigger) motionKey);
                } else {
                    motionKey.setInterpolation(map);
                    motionKey.getAttributeNames(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.B = (MotionKeyTrigger[]) arrayList.toArray(new MotionKeyTrigger[0]);
        }
        char c = 1;
        if (!hashSet2.isEmpty()) {
            this.z = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    KeyFrameArray.CustomVar customVar = new KeyFrameArray.CustomVar();
                    String str2 = str.split(",")[c];
                    for (MotionKey motionKey2 : this.x) {
                        HashMap map2 = motionKey2.e;
                        if (map2 != null && (customVariable3 = (CustomVariable) map2.get(str2)) != null) {
                            customVar.append(motionKey2.a, customVariable3);
                        }
                    }
                    splineSetMakeSpline2 = SplineSet.makeCustomSplineSet(str, customVar);
                } else {
                    splineSetMakeSpline2 = SplineSet.makeSpline(str, j);
                }
                if (splineSetMakeSpline2 != null) {
                    splineSetMakeSpline2.setType(str);
                    this.z.put(str, splineSetMakeSpline2);
                }
                c = 1;
            }
            ArrayList<MotionKey> arrayList3 = this.x;
            if (arrayList3 != null) {
                for (MotionKey motionKey3 : arrayList3) {
                    if (motionKey3 instanceof MotionKeyAttributes) {
                        motionKey3.addValues(this.z);
                    }
                }
            }
            this.f.addValues(this.z, 0);
            this.g.addValues(this.z, 100);
            for (String str3 : this.z.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                SplineSet splineSet = (SplineSet) this.z.get(str3);
                if (splineSet != null) {
                    splineSet.setup(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.y == null) {
                this.y = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.y.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        KeyFrameArray.CustomVar customVar2 = new KeyFrameArray.CustomVar();
                        String str5 = str4.split(",")[1];
                        for (MotionKey motionKey4 : this.x) {
                            HashMap map3 = motionKey4.e;
                            if (map3 != null && (customVariable2 = (CustomVariable) map3.get(str5)) != null) {
                                customVar2.append(motionKey4.a, customVariable2);
                            }
                        }
                        splineSetMakeSpline = SplineSet.makeCustomSplineSet(str4, customVar2);
                    } else {
                        splineSetMakeSpline = SplineSet.makeSpline(str4, j);
                    }
                    if (splineSetMakeSpline != null) {
                        splineSetMakeSpline.setType(str4);
                    }
                }
            }
            ArrayList<MotionKey> arrayList4 = this.x;
            if (arrayList4 != null) {
                for (MotionKey motionKey5 : arrayList4) {
                    if (motionKey5 instanceof MotionKeyTimeCycle) {
                        ((MotionKeyTimeCycle) motionKey5).addTimeValues(this.y);
                    }
                }
            }
            for (String str6 : this.y.keySet()) {
                ((TimeCycleSplineSet) this.y.get(str6)).setup(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.v.size();
        int i7 = size + 2;
        MotionPaths[] motionPathsArr = new MotionPaths[i7];
        motionPathsArr[0] = this.d;
        motionPathsArr[size + 1] = this.e;
        if (this.v.size() > 0 && this.c == MotionKey.f) {
            this.c = 0;
        }
        Iterator it = this.v.iterator();
        int i8 = 1;
        while (it.hasNext()) {
            motionPathsArr[i8] = (MotionPaths) it.next();
            i8++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.e.o.keySet()) {
            if (this.d.o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.r = strArr2;
        this.s = new int[strArr2.length];
        int i9 = 0;
        while (true) {
            strArr = this.r;
            if (i9 >= strArr.length) {
                break;
            }
            String str8 = strArr[i9];
            this.s[i9] = 0;
            int i10 = 0;
            while (true) {
                if (i10 >= i7) {
                    break;
                }
                if (motionPathsArr[i10].o.containsKey(str8) && (customVariable = (CustomVariable) motionPathsArr[i10].o.get(str8)) != null) {
                    int[] iArr = this.s;
                    iArr[i9] = iArr[i9] + customVariable.numberOfInterpolatedValues();
                    break;
                }
                i10++;
            }
            i9++;
        }
        boolean z = motionPathsArr[0].k != -1;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i11 = 1; i11 < i7; i11++) {
            motionPathsArr[i11].different(motionPathsArr[i11 - 1], zArr, this.r, z);
        }
        int i12 = 0;
        for (int i13 = 1; i13 < length; i13++) {
            if (zArr[i13]) {
                i12++;
            }
        }
        this.o = new int[i12];
        int i14 = 2;
        int iMax = Math.max(2, i12);
        this.p = new double[iMax];
        this.q = new double[iMax];
        int i15 = 0;
        for (int i16 = 1; i16 < length; i16++) {
            if (zArr[i16]) {
                this.o[i15] = i16;
                i15++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i7, this.o.length);
        double[] dArr2 = new double[i7];
        for (int i17 = 0; i17 < i7; i17++) {
            motionPathsArr[i17].fillStandard(dArr[i17], this.o);
            dArr2[i17] = motionPathsArr[i17].c;
        }
        int i18 = 0;
        while (true) {
            int[] iArr2 = this.o;
            if (i18 >= iArr2.length) {
                break;
            }
            if (iArr2[i18] < MotionPaths.t.length) {
                String str9 = MotionPaths.t[this.o[i18]] + " [";
                for (int i19 = 0; i19 < i7; i19++) {
                    str9 = str9 + dArr[i19][i18];
                }
            }
            i18++;
        }
        this.h = new CurveFit[this.r.length + 1];
        int i20 = 0;
        while (true) {
            String[] strArr3 = this.r;
            if (i20 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i20];
            int i21 = 0;
            int i22 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i21 < i7) {
                if (motionPathsArr[i21].hasCustomData(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i7];
                        int[] iArr3 = new int[i14];
                        iArr3[1] = motionPathsArr[i21].getCustomDataCount(str10);
                        i4 = 0;
                        iArr3[0] = i7;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    } else {
                        i4 = 0;
                    }
                    MotionPaths motionPaths = motionPathsArr[i21];
                    i3 = i7;
                    dArr3[i22] = motionPaths.c;
                    motionPaths.getCustomData(str10, dArr4[i22], i4);
                    i22++;
                } else {
                    i3 = i7;
                }
                i21++;
                i7 = i3;
                i14 = 2;
            }
            i20++;
            this.h[i20] = CurveFit.get(this.c, Arrays.copyOf(dArr3, i22), (double[][]) Arrays.copyOf(dArr4, i22));
            i7 = i7;
            i14 = 2;
        }
        int i23 = i7;
        this.h[0] = CurveFit.get(this.c, dArr2, dArr);
        if (motionPathsArr[0].k != -1) {
            int[] iArr4 = new int[i23];
            double[] dArr5 = new double[i23];
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i23, 2);
            for (int i24 = 0; i24 < i23; i24++) {
                iArr4[i24] = motionPathsArr[i24].k;
                dArr5[i24] = r7.c;
                double[] dArr7 = dArr6[i24];
                dArr7[0] = r7.e;
                dArr7[1] = r7.f;
            }
            this.i = CurveFit.getArc(iArr4, dArr5, dArr6);
        }
        this.A = new HashMap();
        if (this.x != null) {
            float preCycleDistance = Float.NaN;
            for (String str11 : hashSet3) {
                KeyCycleOscillator keyCycleOscillatorMakeWidgetCycle = KeyCycleOscillator.makeWidgetCycle(str11);
                if (keyCycleOscillatorMakeWidgetCycle != null) {
                    if (keyCycleOscillatorMakeWidgetCycle.variesByPath() && Float.isNaN(preCycleDistance)) {
                        preCycleDistance = getPreCycleDistance();
                    }
                    keyCycleOscillatorMakeWidgetCycle.setType(str11);
                    this.A.put(str11, keyCycleOscillatorMakeWidgetCycle);
                }
            }
            for (MotionKey motionKey6 : this.x) {
                if (motionKey6 instanceof MotionKeyCycle) {
                    ((MotionKeyCycle) motionKey6).addCycleValues(this.A);
                }
            }
            Iterator it2 = this.A.values().iterator();
            while (it2.hasNext()) {
                ((KeyCycleOscillator) it2.next()).setup(preCycleDistance);
            }
        }
    }

    public void setupRelative(Motion motion) {
        this.d.setupRelative(motion, motion.d);
        this.e.setupRelative(motion, motion.e);
    }

    public String toString() {
        return " start: x: " + this.d.e + " y: " + this.d.f + " end: x: " + this.e.e + " y: " + this.e.f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, boolean z) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, int i2) {
        if (i != 509) {
            return i == 704;
        }
        setPathMotionArc(i2);
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, String str) {
        if (705 == i) {
            System.out.println("TYPE_INTERPOLATOR  " + str);
            this.H = getInterpolator(-1, str, 0);
        }
        return false;
    }
}
