package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.VelocityMatrix;
import androidx.constraintlayout.motion.utils.CustomSupport;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.motion.utils.ViewState;
import androidx.constraintlayout.motion.utils.ViewTimeCycle;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MotionController {
    public HashMap B;
    public HashMap C;
    public HashMap D;
    public KeyTrigger[] E;
    public int F;
    public int G;
    public View H;
    public int I;
    public float J;
    public Interpolator K;
    public boolean L;
    public View b;
    public int c;
    public String e;
    public CurveFit[] k;
    public CurveFit l;
    public float p;
    public float q;
    public int[] r;
    public double[] s;
    public double[] t;
    public String[] u;
    public int[] v;
    public Rect a = new Rect();
    public boolean d = false;
    public int f = -1;
    public MotionPaths g = new MotionPaths();
    public MotionPaths h = new MotionPaths();
    public MotionConstrainedPoint i = new MotionConstrainedPoint();
    public MotionConstrainedPoint j = new MotionConstrainedPoint();
    public float m = Float.NaN;
    public float n = 0.0f;
    public float o = 1.0f;
    public int w = 4;
    public float[] x = new float[4];
    public ArrayList y = new ArrayList();
    public float[] z = new float[1];
    public ArrayList A = new ArrayList();

    public MotionController(View view) {
        int i = Key.f;
        this.F = i;
        this.G = i;
        this.H = null;
        this.I = i;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        setView(view);
    }

    private float getAdjustedPosition(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.o;
            if (f3 != 1.0d) {
                float f4 = this.n;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        Easing easing = this.g.a;
        float f5 = Float.NaN;
        for (MotionPaths motionPaths : this.y) {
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

    private static Interpolator getInterpolator(Context context, int i, String str, int i2) {
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, i2);
        }
        if (i == -1) {
            final Easing interpolator = Easing.getInterpolator(str);
            return new Interpolator() { // from class: androidx.constraintlayout.motion.widget.MotionController.1
                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                    return (float) interpolator.get(f);
                }
            };
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i != 5) {
            return null;
        }
        return new OvershootInterpolator();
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
            Easing easing = this.g.a;
            float f4 = Float.NaN;
            float f5 = 0.0f;
            for (MotionPaths motionPaths : this.y) {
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
            this.k[0].getPos(d3, this.s);
            float f7 = f2;
            int i2 = i;
            this.g.getCenter(d3, this.r, this.s, fArr, 0);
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
        if (Collections.binarySearch(this.y, motionPaths) == 0) {
            Log.e("MotionController", " KeyPath position \"" + motionPaths.d + "\" outside of range");
        }
        this.y.add((-r0) - 1, motionPaths);
    }

    private void readView(MotionPaths motionPaths) {
        motionPaths.setBounds((int) this.b.getX(), (int) this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    public void addKey(Key key) {
        this.A.add(key);
    }

    public void addKeys(ArrayList<Key> arrayList) {
        this.A.addAll(arrayList);
    }

    public void buildBounds(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        HashMap map = this.C;
        if (map != null) {
        }
        HashMap map2 = this.C;
        if (map2 != null) {
        }
        HashMap map3 = this.D;
        if (map3 != null) {
        }
        HashMap map4 = this.D;
        if (map4 != null) {
        }
        for (int i2 = 0; i2 < i; i2++) {
            float fMin = i2 * f;
            float f2 = this.o;
            float f3 = 0.0f;
            if (f2 != 1.0f) {
                float f4 = this.n;
                if (fMin < f4) {
                    fMin = 0.0f;
                }
                if (fMin > f4 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f4) * f2, 1.0f);
                }
            }
            double d = fMin;
            Easing easing = this.g.a;
            float f5 = Float.NaN;
            for (MotionPaths motionPaths : this.y) {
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
            this.k[0].getPos(d, this.s);
            CurveFit curveFit = this.l;
            if (curveFit != null) {
                double[] dArr = this.s;
                if (dArr.length > 0) {
                    curveFit.getPos(d, dArr);
                }
            }
            this.g.getBounds(this.r, this.s, fArr, i2 * 2);
        }
    }

    public int buildKeyBounds(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.k[0].getTimePoints();
        if (iArr != null) {
            Iterator it = this.y.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = ((MotionPaths) it.next()).p;
                i++;
            }
        }
        int i2 = 0;
        for (double d : timePoints) {
            this.k[0].getPos(d, this.s);
            this.g.getBounds(this.r, this.s, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public int buildKeyFrames(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.k[0].getTimePoints();
        if (iArr != null) {
            Iterator it = this.y.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = ((MotionPaths) it.next()).p;
                i++;
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < timePoints.length; i3++) {
            this.k[0].getPos(timePoints[i3], this.s);
            this.g.getCenter(timePoints[i3], this.r, this.s, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public void buildPath(float[] fArr, int i) {
        double d;
        float f = 1.0f;
        float f2 = 1.0f / (i - 1);
        HashMap map = this.C;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.C;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.D;
        ViewOscillator viewOscillator = map3 == null ? null : (ViewOscillator) map3.get("translationX");
        HashMap map4 = this.D;
        ViewOscillator viewOscillator2 = map4 != null ? (ViewOscillator) map4.get("translationY") : null;
        int i2 = 0;
        while (i2 < i) {
            float fMin = i2 * f2;
            float f3 = this.o;
            float f4 = 0.0f;
            if (f3 != f) {
                float f5 = this.n;
                if (fMin < f5) {
                    fMin = 0.0f;
                }
                if (fMin > f5 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f5) * f3, f);
                }
            }
            float f6 = fMin;
            double d2 = f6;
            Easing easing = this.g.a;
            float f7 = Float.NaN;
            for (MotionPaths motionPaths : this.y) {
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
            this.k[0].getPos(d, this.s);
            CurveFit curveFit = this.l;
            if (curveFit != null) {
                double[] dArr = this.s;
                if (dArr.length > 0) {
                    curveFit.getPos(d, dArr);
                }
            }
            int i3 = i2 * 2;
            int i4 = i2;
            this.g.getCenter(d, this.r, this.s, fArr, i3);
            if (viewOscillator != null) {
                fArr[i3] = fArr[i3] + viewOscillator.get(f6);
            } else if (splineSet != null) {
                fArr[i3] = fArr[i3] + splineSet.get(f6);
            }
            if (viewOscillator2 != null) {
                int i5 = i3 + 1;
                fArr[i5] = fArr[i5] + viewOscillator2.get(f6);
            } else if (splineSet2 != null) {
                int i6 = i3 + 1;
                fArr[i6] = fArr[i6] + splineSet2.get(f6);
            }
            i2 = i4 + 1;
            f = 1.0f;
        }
    }

    public void buildRect(float f, float[] fArr, int i) {
        this.k[0].getPos(getAdjustedPosition(f, null), this.s);
        this.g.getRect(this.r, this.s, fArr, i);
    }

    public void buildRectangles(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            this.k[0].getPos(getAdjustedPosition(i2 * f, null), this.s);
            this.g.getRect(this.r, this.s, fArr, i2 * 8);
        }
    }

    public void endTrigger(boolean z) {
        if (!"button".equals(Debug.getName(this.b)) || this.E == null) {
            return;
        }
        int i = 0;
        while (true) {
            KeyTrigger[] keyTriggerArr = this.E;
            if (i >= keyTriggerArr.length) {
                return;
            }
            keyTriggerArr[i].conditionallyFire(z ? -100.0f : 100.0f, this.b);
            i++;
        }
    }

    public int getAnimateRelativeTo() {
        return this.g.l;
    }

    public int getAttributeValues(String str, float[] fArr, int i) {
        SplineSet splineSet = (SplineSet) this.C.get(str);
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
        this.k[0].getPos(d, dArr);
        this.k[0].getSlope(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.g.getCenter(d, this.r, dArr, fArr, dArr2, fArr2);
    }

    public float getCenterX() {
        return this.p;
    }

    public float getCenterY() {
        return this.q;
    }

    public void getDpDt(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float adjustedPosition = getAdjustedPosition(f, this.z);
        CurveFit[] curveFitArr = this.k;
        int i = 0;
        if (curveFitArr == null) {
            MotionPaths motionPaths = this.h;
            float f4 = motionPaths.e;
            MotionPaths motionPaths2 = this.g;
            float f5 = f4 - motionPaths2.e;
            float f6 = motionPaths.f - motionPaths2.f;
            float f7 = (motionPaths.g - motionPaths2.g) + f5;
            float f8 = (motionPaths.h - motionPaths2.h) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = adjustedPosition;
        curveFitArr[0].getSlope(d, this.t);
        this.k[0].getPos(d, this.s);
        float f9 = this.z[0];
        while (true) {
            dArr = this.t;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * ((double) f9);
            i++;
        }
        CurveFit curveFit = this.l;
        if (curveFit == null) {
            this.g.setDpDt(f2, f3, fArr, this.r, dArr, this.s);
            return;
        }
        double[] dArr2 = this.s;
        if (dArr2.length > 0) {
            curveFit.getPos(d, dArr2);
            this.l.getSlope(d, this.t);
            this.g.setDpDt(f2, f3, fArr, this.r, this.t, this.s);
        }
    }

    public int getDrawPath() {
        int iMax = this.g.b;
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((MotionPaths) it.next()).b);
        }
        return Math.max(iMax, this.h.b);
    }

    public float getFinalHeight() {
        return this.h.h;
    }

    public float getFinalWidth() {
        return this.h.g;
    }

    public float getFinalX() {
        return this.h.e;
    }

    public float getFinalY() {
        return this.h.f;
    }

    public MotionPaths getKeyFrame(int i) {
        return (MotionPaths) this.y.get(i);
    }

    public int getKeyFrameInfo(int i, int[] iArr) {
        float[] fArr = new float[2];
        int i2 = 0;
        int i3 = 0;
        for (Key key : this.A) {
            int i4 = key.d;
            if (i4 == i || i != -1) {
                iArr[i3] = 0;
                iArr[i3 + 1] = i4;
                int i5 = key.a;
                iArr[i3 + 2] = i5;
                double d = i5 / 100.0f;
                this.k[0].getPos(d, this.s);
                this.g.getCenter(d, this.r, this.s, fArr, 0);
                iArr[i3 + 3] = Float.floatToIntBits(fArr[0]);
                int i6 = i3 + 4;
                iArr[i6] = Float.floatToIntBits(fArr[1]);
                if (key instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) key;
                    iArr[i3 + 5] = keyPosition.q;
                    iArr[i3 + 6] = Float.floatToIntBits(keyPosition.m);
                    i6 = i3 + 7;
                    iArr[i6] = Float.floatToIntBits(keyPosition.n);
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
        MotionPaths motionPaths = this.h;
        float f3 = motionPaths.e;
        MotionPaths motionPaths2 = this.g;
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
        for (Key key : this.A) {
            int i3 = key.a;
            iArr[i] = (key.d * 1000) + i3;
            double d = i3 / 100.0f;
            this.k[0].getPos(d, this.s);
            this.g.getCenter(d, this.r, this.s, fArr, i2);
            i2 += 2;
            i++;
        }
        return i;
    }

    public double[] getPos(double d) {
        this.k[0].getPos(d, this.s);
        CurveFit curveFit = this.l;
        if (curveFit != null) {
            double[] dArr = this.s;
            if (dArr.length > 0) {
                curveFit.getPos(d, dArr);
            }
        }
        return this.s;
    }

    public KeyPositionBase getPositionKeyframe(int i, int i2, float f, float f2) {
        RectF rectF = new RectF();
        MotionPaths motionPaths = this.g;
        float f3 = motionPaths.e;
        rectF.left = f3;
        float f4 = motionPaths.f;
        rectF.top = f4;
        rectF.right = f3 + motionPaths.g;
        rectF.bottom = f4 + motionPaths.h;
        RectF rectF2 = new RectF();
        MotionPaths motionPaths2 = this.h;
        float f5 = motionPaths2.e;
        rectF2.left = f5;
        float f6 = motionPaths2.f;
        rectF2.top = f6;
        rectF2.right = f5 + motionPaths2.g;
        rectF2.bottom = f6 + motionPaths2.h;
        for (Key key : this.A) {
            if (key instanceof KeyPositionBase) {
                KeyPositionBase keyPositionBase = (KeyPositionBase) key;
                if (keyPositionBase.intersects(i, i2, rectF, rectF2, f, f2)) {
                    return keyPositionBase;
                }
            }
        }
        return null;
    }

    public void getPostLayoutDvDp(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float adjustedPosition = getAdjustedPosition(f, this.z);
        HashMap map = this.C;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.C;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.C;
        SplineSet splineSet3 = map3 == null ? null : (SplineSet) map3.get("rotation");
        HashMap map4 = this.C;
        SplineSet splineSet4 = map4 == null ? null : (SplineSet) map4.get("scaleX");
        HashMap map5 = this.C;
        SplineSet splineSet5 = map5 == null ? null : (SplineSet) map5.get("scaleY");
        HashMap map6 = this.D;
        ViewOscillator viewOscillator = map6 == null ? null : (ViewOscillator) map6.get("translationX");
        HashMap map7 = this.D;
        ViewOscillator viewOscillator2 = map7 == null ? null : (ViewOscillator) map7.get("translationY");
        HashMap map8 = this.D;
        ViewOscillator viewOscillator3 = map8 == null ? null : (ViewOscillator) map8.get("rotation");
        HashMap map9 = this.D;
        ViewOscillator viewOscillator4 = map9 == null ? null : (ViewOscillator) map9.get("scaleX");
        HashMap map10 = this.D;
        ViewOscillator viewOscillator5 = map10 != null ? (ViewOscillator) map10.get("scaleY") : null;
        VelocityMatrix velocityMatrix = new VelocityMatrix();
        velocityMatrix.clear();
        velocityMatrix.setRotationVelocity(splineSet3, adjustedPosition);
        velocityMatrix.setTranslationVelocity(splineSet, splineSet2, adjustedPosition);
        velocityMatrix.setScaleVelocity(splineSet4, splineSet5, adjustedPosition);
        velocityMatrix.setRotationVelocity(viewOscillator3, adjustedPosition);
        velocityMatrix.setTranslationVelocity(viewOscillator, viewOscillator2, adjustedPosition);
        velocityMatrix.setScaleVelocity(viewOscillator4, viewOscillator5, adjustedPosition);
        CurveFit curveFit = this.l;
        if (curveFit != null) {
            double[] dArr = this.s;
            if (dArr.length > 0) {
                double d = adjustedPosition;
                curveFit.getPos(d, dArr);
                this.l.getSlope(d, this.t);
                this.g.setDpDt(f2, f3, fArr, this.r, this.t, this.s);
            }
            velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.k == null) {
            MotionPaths motionPaths = this.h;
            float f4 = motionPaths.e;
            MotionPaths motionPaths2 = this.g;
            float f5 = f4 - motionPaths2.e;
            ViewOscillator viewOscillator6 = viewOscillator5;
            float f6 = motionPaths.f - motionPaths2.f;
            ViewOscillator viewOscillator7 = viewOscillator4;
            float f7 = (motionPaths.g - motionPaths2.g) + f5;
            float f8 = (motionPaths.h - motionPaths2.h) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            velocityMatrix.clear();
            velocityMatrix.setRotationVelocity(splineSet3, adjustedPosition);
            velocityMatrix.setTranslationVelocity(splineSet, splineSet2, adjustedPosition);
            velocityMatrix.setScaleVelocity(splineSet4, splineSet5, adjustedPosition);
            velocityMatrix.setRotationVelocity(viewOscillator3, adjustedPosition);
            velocityMatrix.setTranslationVelocity(viewOscillator, viewOscillator2, adjustedPosition);
            velocityMatrix.setScaleVelocity(viewOscillator7, viewOscillator6, adjustedPosition);
            velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        double adjustedPosition2 = getAdjustedPosition(adjustedPosition, this.z);
        this.k[0].getSlope(adjustedPosition2, this.t);
        this.k[0].getPos(adjustedPosition2, this.s);
        float f9 = this.z[0];
        while (true) {
            double[] dArr2 = this.t;
            if (i3 >= dArr2.length) {
                this.g.setDpDt(f2, f3, fArr, this.r, dArr2, this.s);
                velocityMatrix.applyTransform(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * ((double) f9);
                i3++;
            }
        }
    }

    public float getStartHeight() {
        return this.g.h;
    }

    public float getStartWidth() {
        return this.g.g;
    }

    public float getStartX() {
        return this.g.e;
    }

    public float getStartY() {
        return this.g.f;
    }

    public int getTransformPivotTarget() {
        return this.G;
    }

    public View getView() {
        return this.b;
    }

    public boolean interpolate(View view, float f, long j, KeyCache keyCache) {
        ViewTimeCycle.PathRotate pathRotate;
        boolean pathRotate2;
        int i;
        double d;
        float adjustedPosition = getAdjustedPosition(f, null);
        int i2 = this.I;
        if (i2 != Key.f) {
            float f2 = 1.0f / i2;
            float fFloor = ((float) Math.floor(adjustedPosition / f2)) * f2;
            float f3 = (adjustedPosition % f2) / f2;
            if (!Float.isNaN(this.J)) {
                f3 = (f3 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            adjustedPosition = ((interpolator != null ? interpolator.getInterpolation(f3) : ((double) f3) > 0.5d ? 1.0f : 0.0f) * f2) + fFloor;
        }
        float f4 = adjustedPosition;
        HashMap map = this.C;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((ViewSpline) it.next()).setProperty(view, f4);
            }
        }
        HashMap map2 = this.B;
        if (map2 != null) {
            ViewTimeCycle.PathRotate pathRotate3 = null;
            boolean property = false;
            for (ViewTimeCycle viewTimeCycle : map2.values()) {
                if (viewTimeCycle instanceof ViewTimeCycle.PathRotate) {
                    pathRotate3 = (ViewTimeCycle.PathRotate) viewTimeCycle;
                } else {
                    property |= viewTimeCycle.setProperty(view, f4, j, keyCache);
                }
            }
            pathRotate2 = property;
            pathRotate = pathRotate3;
        } else {
            pathRotate = null;
            pathRotate2 = false;
        }
        CurveFit[] curveFitArr = this.k;
        if (curveFitArr != null) {
            double d2 = f4;
            curveFitArr[0].getPos(d2, this.s);
            this.k[0].getSlope(d2, this.t);
            CurveFit curveFit = this.l;
            if (curveFit != null) {
                double[] dArr = this.s;
                if (dArr.length > 0) {
                    curveFit.getPos(d2, dArr);
                    this.l.getSlope(d2, this.t);
                }
            }
            if (this.L) {
                d = d2;
            } else {
                d = d2;
                this.g.setView(f4, view, this.r, this.s, this.t, null, this.d);
                this.d = false;
            }
            if (this.G != Key.f) {
                if (this.H == null) {
                    this.H = ((View) view.getParent()).findViewById(this.G);
                }
                if (this.H != null) {
                    float top2 = (r1.getTop() + this.H.getBottom()) / 2.0f;
                    float left = (this.H.getLeft() + this.H.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        view.setPivotX(left - view.getLeft());
                        view.setPivotY(top2 - view.getTop());
                    }
                }
            }
            HashMap map3 = this.C;
            if (map3 != null) {
                for (SplineSet splineSet : map3.values()) {
                    if (splineSet instanceof ViewSpline.PathRotate) {
                        double[] dArr2 = this.t;
                        if (dArr2.length > 1) {
                            ((ViewSpline.PathRotate) splineSet).setPathRotate(view, f4, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (pathRotate != null) {
                double[] dArr3 = this.t;
                i = 1;
                pathRotate2 |= pathRotate.setPathRotate(view, keyCache, f4, j, dArr3[0], dArr3[1]);
            } else {
                i = 1;
            }
            int i3 = i;
            while (true) {
                CurveFit[] curveFitArr2 = this.k;
                if (i3 >= curveFitArr2.length) {
                    break;
                }
                curveFitArr2[i3].getPos(d, this.x);
                CustomSupport.setInterpolatedValue((ConstraintAttribute) this.g.o.get(this.u[i3 - 1]), view, this.x);
                i3++;
            }
            MotionConstrainedPoint motionConstrainedPoint = this.i;
            if (motionConstrainedPoint.b == 0) {
                if (f4 <= 0.0f) {
                    view.setVisibility(motionConstrainedPoint.c);
                } else if (f4 >= 1.0f) {
                    view.setVisibility(this.j.c);
                } else if (this.j.c != motionConstrainedPoint.c) {
                    view.setVisibility(0);
                }
            }
            if (this.E != null) {
                int i4 = 0;
                while (true) {
                    KeyTrigger[] keyTriggerArr = this.E;
                    if (i4 >= keyTriggerArr.length) {
                        break;
                    }
                    keyTriggerArr[i4].conditionallyFire(f4, view);
                    i4++;
                }
            }
        } else {
            i = 1;
            MotionPaths motionPaths = this.g;
            float f5 = motionPaths.e;
            MotionPaths motionPaths2 = this.h;
            float f6 = f5 + ((motionPaths2.e - f5) * f4);
            float f7 = motionPaths.f;
            float f8 = f7 + ((motionPaths2.f - f7) * f4);
            float f9 = motionPaths.g;
            float f10 = motionPaths2.g;
            float f11 = motionPaths.h;
            float f12 = motionPaths2.h;
            float f13 = f6 + 0.5f;
            int i5 = (int) f13;
            float f14 = f8 + 0.5f;
            int i6 = (int) f14;
            int i7 = (int) (f13 + ((f10 - f9) * f4) + f9);
            int i8 = (int) (f14 + ((f12 - f11) * f4) + f11);
            int i9 = i7 - i5;
            int i10 = i8 - i6;
            if (f10 != f9 || f12 != f11 || this.d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                this.d = false;
            }
            view.layout(i5, i6, i7, i8);
        }
        HashMap map4 = this.D;
        if (map4 != null) {
            for (ViewOscillator viewOscillator : map4.values()) {
                if (viewOscillator instanceof ViewOscillator.PathRotateSet) {
                    double[] dArr4 = this.t;
                    ((ViewOscillator.PathRotateSet) viewOscillator).setPathRotate(view, f4, dArr4[0], dArr4[i]);
                } else {
                    viewOscillator.setProperty(view, f4);
                }
            }
        }
        return pathRotate2;
    }

    public String name() {
        return this.b.getContext().getResources().getResourceEntryName(this.b.getId());
    }

    public void positionKeyframe(View view, KeyPositionBase keyPositionBase, float f, float f2, String[] strArr, float[] fArr) {
        RectF rectF = new RectF();
        MotionPaths motionPaths = this.g;
        float f3 = motionPaths.e;
        rectF.left = f3;
        float f4 = motionPaths.f;
        rectF.top = f4;
        rectF.right = f3 + motionPaths.g;
        rectF.bottom = f4 + motionPaths.h;
        RectF rectF2 = new RectF();
        MotionPaths motionPaths2 = this.h;
        float f5 = motionPaths2.e;
        rectF2.left = f5;
        float f6 = motionPaths2.f;
        rectF2.top = f6;
        rectF2.right = f5 + motionPaths2.g;
        rectF2.bottom = f6 + motionPaths2.h;
        keyPositionBase.positionAttributes(view, rectF, rectF2, f, f2, strArr, fArr);
    }

    public void remeasure() {
        this.d = true;
    }

    public void rotate(Rect rect, Rect rect2, int i, int i2, int i3) {
        if (i == 1) {
            int i4 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i3 - ((i4 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i == 2) {
            int i5 = rect.left + rect.right;
            rect2.left = i2 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i5 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i == 3) {
            int i6 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i6 / 2);
            rect2.top = i3 - ((i6 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i != 4) {
            return;
        }
        int i7 = rect.left + rect.right;
        rect2.left = i2 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i7 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    public void setBothStates(View view) {
        MotionPaths motionPaths = this.g;
        motionPaths.c = 0.0f;
        motionPaths.d = 0.0f;
        this.L = true;
        motionPaths.setBounds(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.h.setBounds(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.i.setState(view);
        this.j.setState(view);
    }

    public void setDrawPath(int i) {
        this.g.b = i;
    }

    public void setEndState(Rect rect, ConstraintSet constraintSet, int i, int i2) {
        int i3 = constraintSet.d;
        if (i3 != 0) {
            rotate(rect, this.a, i3, i, i2);
            rect = this.a;
        }
        MotionPaths motionPaths = this.h;
        motionPaths.c = 1.0f;
        motionPaths.d = 1.0f;
        readView(motionPaths);
        this.h.setBounds(rect.left, rect.top, rect.width(), rect.height());
        this.h.applyParameters(constraintSet.getParameters(this.c));
        this.j.setState(rect, constraintSet, i3, this.c);
    }

    public void setPathMotionArc(int i) {
        this.F = i;
    }

    public void setStartCurrentState(View view) {
        MotionPaths motionPaths = this.g;
        motionPaths.c = 0.0f;
        motionPaths.d = 0.0f;
        motionPaths.setBounds(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.i.setState(view);
    }

    public void setStartState(ViewState viewState, View view, int i, int i2, int i3) {
        MotionPaths motionPaths = this.g;
        motionPaths.c = 0.0f;
        motionPaths.d = 0.0f;
        Rect rect = new Rect();
        if (i == 1) {
            int i4 = viewState.b + viewState.d;
            rect.left = ((viewState.c + viewState.e) - viewState.width()) / 2;
            rect.top = i2 - ((i4 + viewState.height()) / 2);
            rect.right = rect.left + viewState.width();
            rect.bottom = rect.top + viewState.height();
        } else if (i == 2) {
            int i5 = viewState.b + viewState.d;
            rect.left = i3 - (((viewState.c + viewState.e) + viewState.width()) / 2);
            rect.top = (i5 - viewState.height()) / 2;
            rect.right = rect.left + viewState.width();
            rect.bottom = rect.top + viewState.height();
        }
        this.g.setBounds(rect.left, rect.top, rect.width(), rect.height());
        this.i.setState(rect, view, i, viewState.a);
    }

    public void setTransformPivotTarget(int i) {
        this.G = i;
        this.H = null;
    }

    public void setView(View view) {
        this.b = view;
        this.c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.e = ((ConstraintLayout.LayoutParams) layoutParams).getConstraintTag();
        }
    }

    public void setup(int i, int i2, float f, long j) {
        ArrayList arrayList;
        String[] strArr;
        double[][] dArr;
        ConstraintAttribute constraintAttribute;
        ViewTimeCycle viewTimeCycleMakeSpline;
        ConstraintAttribute constraintAttribute2;
        Integer num;
        ViewSpline viewSplineMakeSpline;
        ConstraintAttribute constraintAttribute3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i3 = this.F;
        if (i3 != Key.f) {
            this.g.k = i3;
        }
        this.i.different(this.j, hashSet2);
        ArrayList<Key> arrayList2 = this.A;
        if (arrayList2 != null) {
            arrayList = null;
            for (Key key : arrayList2) {
                if (key instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) key;
                    insertKey(new MotionPaths(i, i2, keyPosition, this.g, this.h));
                    int i4 = keyPosition.g;
                    if (i4 != Key.f) {
                        this.f = i4;
                    }
                } else if (key instanceof KeyCycle) {
                    key.getAttributeNames(hashSet3);
                } else if (key instanceof KeyTimeCycle) {
                    key.getAttributeNames(hashSet);
                } else if (key instanceof KeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((KeyTrigger) key);
                } else {
                    key.setInterpolation(map);
                    key.getAttributeNames(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.E = (KeyTrigger[]) arrayList.toArray(new KeyTrigger[0]);
        }
        char c = 1;
        if (!hashSet2.isEmpty()) {
            this.C = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    for (Key key2 : this.A) {
                        HashMap map2 = key2.e;
                        if (map2 != null && (constraintAttribute3 = (ConstraintAttribute) map2.get(str2)) != null) {
                            sparseArray.append(key2.a, constraintAttribute3);
                        }
                    }
                    viewSplineMakeSpline = ViewSpline.makeCustomSpline(str, (SparseArray<ConstraintAttribute>) sparseArray);
                } else {
                    viewSplineMakeSpline = ViewSpline.makeSpline(str);
                }
                if (viewSplineMakeSpline != null) {
                    viewSplineMakeSpline.setType(str);
                    this.C.put(str, viewSplineMakeSpline);
                }
            }
            ArrayList<Key> arrayList3 = this.A;
            if (arrayList3 != null) {
                for (Key key3 : arrayList3) {
                    if (key3 instanceof KeyAttributes) {
                        key3.addValues(this.C);
                    }
                }
            }
            this.i.addValues(this.C, 0);
            this.j.addValues(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                SplineSet splineSet = (SplineSet) this.C.get(str3);
                if (splineSet != null) {
                    splineSet.setup(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        for (Key key4 : this.A) {
                            HashMap map3 = key4.e;
                            if (map3 != null && (constraintAttribute2 = (ConstraintAttribute) map3.get(str5)) != null) {
                                sparseArray2.append(key4.a, constraintAttribute2);
                            }
                        }
                        viewTimeCycleMakeSpline = ViewTimeCycle.makeCustomSpline(str4, sparseArray2);
                    } else {
                        viewTimeCycleMakeSpline = ViewTimeCycle.makeSpline(str4, j);
                    }
                    if (viewTimeCycleMakeSpline != null) {
                        viewTimeCycleMakeSpline.setType(str4);
                        this.B.put(str4, viewTimeCycleMakeSpline);
                    }
                }
            }
            ArrayList<Key> arrayList4 = this.A;
            if (arrayList4 != null) {
                for (Key key5 : arrayList4) {
                    if (key5 instanceof KeyTimeCycle) {
                        ((KeyTimeCycle) key5).addTimeValues(this.B);
                    }
                }
            }
            for (String str6 : this.B.keySet()) {
                ((ViewTimeCycle) this.B.get(str6)).setup(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.y.size();
        int i5 = size + 2;
        MotionPaths[] motionPathsArr = new MotionPaths[i5];
        motionPathsArr[0] = this.g;
        motionPathsArr[size + 1] = this.h;
        if (this.y.size() > 0 && this.f == -1) {
            this.f = 0;
        }
        Iterator it = this.y.iterator();
        int i6 = 1;
        while (it.hasNext()) {
            motionPathsArr[i6] = (MotionPaths) it.next();
            i6++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.h.o.keySet()) {
            if (this.g.o.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.u = strArr2;
        this.v = new int[strArr2.length];
        int i7 = 0;
        while (true) {
            strArr = this.u;
            if (i7 >= strArr.length) {
                break;
            }
            String str8 = strArr[i7];
            this.v[i7] = 0;
            int i8 = 0;
            while (true) {
                if (i8 >= i5) {
                    break;
                }
                if (motionPathsArr[i8].o.containsKey(str8) && (constraintAttribute = (ConstraintAttribute) motionPathsArr[i8].o.get(str8)) != null) {
                    int[] iArr = this.v;
                    iArr[i7] = iArr[i7] + constraintAttribute.numberOfInterpolatedValues();
                    break;
                }
                i8++;
            }
            i7++;
        }
        boolean z = motionPathsArr[0].k != Key.f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i9 = 1; i9 < i5; i9++) {
            motionPathsArr[i9].different(motionPathsArr[i9 - 1], zArr, this.u, z);
        }
        int i10 = 0;
        for (int i11 = 1; i11 < length; i11++) {
            if (zArr[i11]) {
                i10++;
            }
        }
        this.r = new int[i10];
        int i12 = 2;
        int iMax = Math.max(2, i10);
        this.s = new double[iMax];
        this.t = new double[iMax];
        int i13 = 0;
        for (int i14 = 1; i14 < length; i14++) {
            if (zArr[i14]) {
                this.r[i13] = i14;
                i13++;
            }
        }
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, this.r.length);
        double[] dArr3 = new double[i5];
        for (int i15 = 0; i15 < i5; i15++) {
            motionPathsArr[i15].fillStandard(dArr2[i15], this.r);
            dArr3[i15] = motionPathsArr[i15].c;
        }
        int i16 = 0;
        while (true) {
            int[] iArr2 = this.r;
            if (i16 >= iArr2.length) {
                break;
            }
            if (iArr2[i16] < MotionPaths.t.length) {
                String str9 = MotionPaths.t[this.r[i16]] + " [";
                for (int i17 = 0; i17 < i5; i17++) {
                    str9 = str9 + dArr2[i17][i16];
                }
            }
            i16++;
        }
        this.k = new CurveFit[this.u.length + 1];
        int i18 = 0;
        while (true) {
            String[] strArr3 = this.u;
            if (i18 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i18];
            int i19 = 0;
            int i20 = 0;
            double[] dArr4 = null;
            double[][] dArr5 = null;
            while (i19 < i5) {
                if (motionPathsArr[i19].hasCustomData(str10)) {
                    if (dArr5 == null) {
                        dArr4 = new double[i5];
                        int[] iArr3 = new int[i12];
                        iArr3[c] = motionPathsArr[i19].getCustomDataCount(str10);
                        iArr3[0] = i5;
                        dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    }
                    MotionPaths motionPaths = motionPathsArr[i19];
                    dArr = dArr2;
                    dArr4[i20] = motionPaths.c;
                    motionPaths.getCustomData(str10, dArr5[i20], 0);
                    i20++;
                } else {
                    dArr = dArr2;
                }
                i19++;
                dArr2 = dArr;
                i12 = 2;
                c = 1;
            }
            i18++;
            this.k[i18] = CurveFit.get(this.f, Arrays.copyOf(dArr4, i20), (double[][]) Arrays.copyOf(dArr5, i20));
            dArr2 = dArr2;
            i12 = 2;
            c = 1;
        }
        this.k[0] = CurveFit.get(this.f, dArr3, dArr2);
        if (motionPathsArr[0].k != Key.f) {
            int[] iArr4 = new int[i5];
            double[] dArr6 = new double[i5];
            double[][] dArr7 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i5, 2);
            for (int i21 = 0; i21 < i5; i21++) {
                iArr4[i21] = motionPathsArr[i21].k;
                dArr6[i21] = r9.c;
                double[] dArr8 = dArr7[i21];
                dArr8[0] = r9.e;
                dArr8[1] = r9.f;
            }
            this.l = CurveFit.getArc(iArr4, dArr6, dArr7);
        }
        this.D = new HashMap();
        if (this.A != null) {
            float preCycleDistance = Float.NaN;
            for (String str11 : hashSet3) {
                ViewOscillator viewOscillatorMakeSpline = ViewOscillator.makeSpline(str11);
                if (viewOscillatorMakeSpline != null) {
                    if (viewOscillatorMakeSpline.variesByPath() && Float.isNaN(preCycleDistance)) {
                        preCycleDistance = getPreCycleDistance();
                    }
                    viewOscillatorMakeSpline.setType(str11);
                    this.D.put(str11, viewOscillatorMakeSpline);
                }
            }
            for (Key key6 : this.A) {
                if (key6 instanceof KeyCycle) {
                    ((KeyCycle) key6).addCycleValues(this.D);
                }
            }
            Iterator it2 = this.D.values().iterator();
            while (it2.hasNext()) {
                ((ViewOscillator) it2.next()).setup(preCycleDistance);
            }
        }
    }

    public void setupRelative(MotionController motionController) {
        this.g.setupRelative(motionController, motionController.g);
        this.h.setupRelative(motionController, motionController.h);
    }

    public String toString() {
        return " start: x: " + this.g.e + " y: " + this.g.f + " end: x: " + this.h.e + " y: " + this.h.f;
    }

    public void setStartState(Rect rect, ConstraintSet constraintSet, int i, int i2) {
        int i3 = constraintSet.d;
        if (i3 != 0) {
            rotate(rect, this.a, i3, i, i2);
        }
        MotionPaths motionPaths = this.g;
        motionPaths.c = 0.0f;
        motionPaths.d = 0.0f;
        readView(motionPaths);
        this.g.setBounds(rect.left, rect.top, rect.width(), rect.height());
        ConstraintSet.Constraint parameters = constraintSet.getParameters(this.c);
        this.g.applyParameters(parameters);
        this.m = parameters.d.g;
        this.i.setState(rect, constraintSet, i3, this.c);
        this.G = parameters.f.i;
        ConstraintSet.Motion motion = parameters.d;
        this.I = motion.k;
        this.J = motion.j;
        Context context = this.b.getContext();
        ConstraintSet.Motion motion2 = parameters.d;
        this.K = getInterpolator(context, motion2.m, motion2.l, motion2.n);
    }
}
