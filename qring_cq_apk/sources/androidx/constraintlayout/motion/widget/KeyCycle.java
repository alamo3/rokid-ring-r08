package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class KeyCycle extends Key {
    public String g = null;
    public int h = 0;
    public int i = -1;
    public String j = null;
    public float k = Float.NaN;
    public float l = 0.0f;
    public float m = 0.0f;
    public float n = Float.NaN;
    public int o = -1;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;
    public float u = Float.NaN;
    public float v = Float.NaN;
    public float w = Float.NaN;
    public float x = Float.NaN;
    public float y = Float.NaN;
    public float z = Float.NaN;

    public static class Loader {
        public static SparseIntArray a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            a = sparseIntArray;
            sparseIntArray.append(R.styleable.KeyCycle_motionTarget, 1);
            a.append(R.styleable.KeyCycle_framePosition, 2);
            a.append(R.styleable.KeyCycle_transitionEasing, 3);
            a.append(R.styleable.KeyCycle_curveFit, 4);
            a.append(R.styleable.KeyCycle_waveShape, 5);
            a.append(R.styleable.KeyCycle_wavePeriod, 6);
            a.append(R.styleable.KeyCycle_waveOffset, 7);
            a.append(R.styleable.KeyCycle_waveVariesBy, 8);
            a.append(R.styleable.KeyCycle_android_alpha, 9);
            a.append(R.styleable.KeyCycle_android_elevation, 10);
            a.append(R.styleable.KeyCycle_android_rotation, 11);
            a.append(R.styleable.KeyCycle_android_rotationX, 12);
            a.append(R.styleable.KeyCycle_android_rotationY, 13);
            a.append(R.styleable.KeyCycle_transitionPathRotate, 14);
            a.append(R.styleable.KeyCycle_android_scaleX, 15);
            a.append(R.styleable.KeyCycle_android_scaleY, 16);
            a.append(R.styleable.KeyCycle_android_translationX, 17);
            a.append(R.styleable.KeyCycle_android_translationY, 18);
            a.append(R.styleable.KeyCycle_android_translationZ, 19);
            a.append(R.styleable.KeyCycle_motionProgress, 20);
            a.append(R.styleable.KeyCycle_wavePhase, 21);
        }

        private Loader() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void read(KeyCycle keyCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                switch (a.get(index)) {
                    case 1:
                        if (MotionLayout.j1) {
                            int resourceId = typedArray.getResourceId(index, keyCycle.b);
                            keyCycle.b = resourceId;
                            if (resourceId == -1) {
                                keyCycle.c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyCycle.c = typedArray.getString(index);
                        } else {
                            keyCycle.b = typedArray.getResourceId(index, keyCycle.b);
                        }
                        break;
                    case 2:
                        keyCycle.a = typedArray.getInt(index, keyCycle.a);
                        break;
                    case 3:
                        keyCycle.g = typedArray.getString(index);
                        break;
                    case 4:
                        keyCycle.h = typedArray.getInteger(index, keyCycle.h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            keyCycle.j = typedArray.getString(index);
                            keyCycle.i = 7;
                        } else {
                            keyCycle.i = typedArray.getInt(index, keyCycle.i);
                        }
                        break;
                    case 6:
                        keyCycle.k = typedArray.getFloat(index, keyCycle.k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            keyCycle.l = typedArray.getDimension(index, keyCycle.l);
                        } else {
                            keyCycle.l = typedArray.getFloat(index, keyCycle.l);
                        }
                        break;
                    case 8:
                        keyCycle.o = typedArray.getInt(index, keyCycle.o);
                        break;
                    case 9:
                        keyCycle.p = typedArray.getFloat(index, keyCycle.p);
                        break;
                    case 10:
                        keyCycle.q = typedArray.getDimension(index, keyCycle.q);
                        break;
                    case 11:
                        keyCycle.r = typedArray.getFloat(index, keyCycle.r);
                        break;
                    case 12:
                        keyCycle.t = typedArray.getFloat(index, keyCycle.t);
                        break;
                    case 13:
                        keyCycle.u = typedArray.getFloat(index, keyCycle.u);
                        break;
                    case 14:
                        keyCycle.s = typedArray.getFloat(index, keyCycle.s);
                        break;
                    case 15:
                        keyCycle.v = typedArray.getFloat(index, keyCycle.v);
                        break;
                    case 16:
                        keyCycle.w = typedArray.getFloat(index, keyCycle.w);
                        break;
                    case 17:
                        keyCycle.x = typedArray.getDimension(index, keyCycle.x);
                        break;
                    case 18:
                        keyCycle.y = typedArray.getDimension(index, keyCycle.y);
                        break;
                    case 19:
                        keyCycle.z = typedArray.getDimension(index, keyCycle.z);
                        break;
                    case 20:
                        keyCycle.n = typedArray.getFloat(index, keyCycle.n);
                        break;
                    case 21:
                        keyCycle.m = typedArray.getFloat(index, keyCycle.m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + a.get(index));
                        break;
                }
            }
        }
    }

    public KeyCycle() {
        this.d = 4;
        this.e = new HashMap();
    }

    public void addCycleValues(HashMap<String, ViewOscillator> map) {
        ViewOscillator viewOscillator;
        ViewOscillator viewOscillator2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.e.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.getType() == ConstraintAttribute.AttributeType.FLOAT_TYPE && (viewOscillator = map.get(str)) != null) {
                    viewOscillator.setPoint(this.a, this.i, this.j, this.o, this.k, this.l, this.m, constraintAttribute.getValueToInterpolate(), constraintAttribute);
                }
            } else {
                float value = getValue(str);
                if (!Float.isNaN(value) && (viewOscillator2 = map.get(str)) != null) {
                    viewOscillator2.setPoint(this.a, this.i, this.j, this.o, this.k, this.l, this.m, value);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public void addValues(HashMap<String, ViewSpline> map) {
        Debug.logStack("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            ViewSpline viewSpline = map.get(str);
            if (viewSpline != null) {
                str.hashCode();
                switch (str) {
                    case "rotationX":
                        viewSpline.setPoint(this.a, this.t);
                        break;
                    case "rotationY":
                        viewSpline.setPoint(this.a, this.u);
                        break;
                    case "translationX":
                        viewSpline.setPoint(this.a, this.x);
                        break;
                    case "translationY":
                        viewSpline.setPoint(this.a, this.y);
                        break;
                    case "translationZ":
                        viewSpline.setPoint(this.a, this.z);
                        break;
                    case "progress":
                        viewSpline.setPoint(this.a, this.n);
                        break;
                    case "scaleX":
                        viewSpline.setPoint(this.a, this.v);
                        break;
                    case "scaleY":
                        viewSpline.setPoint(this.a, this.w);
                        break;
                    case "rotation":
                        viewSpline.setPoint(this.a, this.r);
                        break;
                    case "elevation":
                        viewSpline.setPoint(this.a, this.q);
                        break;
                    case "transitionPathRotate":
                        viewSpline.setPoint(this.a, this.s);
                        break;
                    case "alpha":
                        viewSpline.setPoint(this.a, this.p);
                        break;
                    case "waveOffset":
                        viewSpline.setPoint(this.a, this.l);
                        break;
                    case "wavePhase":
                        viewSpline.setPoint(this.a, this.m);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            break;
                        } else {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                            break;
                        }
                        break;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public Key copy(Key key) {
        super.copy(key);
        KeyCycle keyCycle = (KeyCycle) key;
        this.g = keyCycle.g;
        this.h = keyCycle.h;
        this.i = keyCycle.i;
        this.j = keyCycle.j;
        this.k = keyCycle.k;
        this.l = keyCycle.l;
        this.m = keyCycle.m;
        this.n = keyCycle.n;
        this.o = keyCycle.o;
        this.p = keyCycle.p;
        this.q = keyCycle.q;
        this.r = keyCycle.r;
        this.s = keyCycle.s;
        this.t = keyCycle.t;
        this.u = keyCycle.u;
        this.v = keyCycle.v;
        this.w = keyCycle.w;
        this.x = keyCycle.x;
        this.y = keyCycle.y;
        this.z = keyCycle.z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.z)) {
            hashSet.add("translationZ");
        }
        if (this.e.size() > 0) {
            Iterator it = this.e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    public float getValue(String str) {
        str.hashCode();
        switch (str) {
            case "rotationX":
                return this.t;
            case "rotationY":
                return this.u;
            case "translationX":
                return this.x;
            case "translationY":
                return this.y;
            case "translationZ":
                return this.z;
            case "progress":
                return this.n;
            case "scaleX":
                return this.v;
            case "scaleY":
                return this.w;
            case "rotation":
                return this.r;
            case "elevation":
                return this.q;
            case "transitionPathRotate":
                return this.s;
            case "alpha":
                return this.p;
            case "waveOffset":
                return this.l;
            case "wavePhase":
                return this.m;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public void load(Context context, AttributeSet attributeSet) {
        Loader.read(this, context.obtainStyledAttributes(attributeSet, R.styleable.KeyCycle));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    public void setValue(String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "motionProgress":
                this.n = toFloat(obj);
                break;
            case "transitionEasing":
                this.g = obj.toString();
                break;
            case "rotationX":
                this.t = toFloat(obj);
                break;
            case "rotationY":
                this.u = toFloat(obj);
                break;
            case "translationX":
                this.x = toFloat(obj);
                break;
            case "translationY":
                this.y = toFloat(obj);
                break;
            case "translationZ":
                this.z = toFloat(obj);
                break;
            case "scaleX":
                this.v = toFloat(obj);
                break;
            case "scaleY":
                this.w = toFloat(obj);
                break;
            case "rotation":
                this.r = toFloat(obj);
                break;
            case "elevation":
                this.q = toFloat(obj);
                break;
            case "transitionPathRotate":
                this.s = toFloat(obj);
                break;
            case "alpha":
                this.p = toFloat(obj);
                break;
            case "waveOffset":
                this.l = toFloat(obj);
                break;
            case "wavePeriod":
                this.k = toFloat(obj);
                break;
            case "curveFit":
                this.h = toInt(obj);
                break;
            case "wavePhase":
                this.m = toFloat(obj);
                break;
            case "waveShape":
                if (!(obj instanceof Integer)) {
                    this.i = 7;
                    this.j = obj.toString();
                    break;
                } else {
                    this.i = toInt(obj);
                    break;
                }
                break;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: clone */
    public Key mo4clone() {
        return new KeyCycle().copy(this);
    }
}
