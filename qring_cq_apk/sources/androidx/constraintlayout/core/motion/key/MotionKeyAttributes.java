package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MotionKeyAttributes extends MotionKey {
    public String g;
    public int h = -1;
    public int i = 0;
    public float j = Float.NaN;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = Float.NaN;
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;
    public float u = Float.NaN;
    public float v = Float.NaN;
    public float w = Float.NaN;

    public MotionKeyAttributes() {
        this.d = 1;
        this.e = new HashMap();
    }

    private float getFloatValue(int i) {
        if (i == 100) {
            return this.a;
        }
        switch (i) {
            case 303:
                return this.j;
            case 304:
                return this.t;
            case 305:
                return this.u;
            case 306:
                return this.v;
            case 307:
                return this.k;
            case 308:
                return this.m;
            case 309:
                return this.n;
            case 310:
                return this.l;
            case 311:
                return this.r;
            case 312:
                return this.s;
            case 313:
                return this.o;
            case 314:
                return this.p;
            case 315:
                return this.w;
            case 316:
                return this.q;
            default:
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public void addValues(HashMap<String, SplineSet> map) {
        for (String str : map.keySet()) {
            SplineSet splineSet = map.get(str);
            if (splineSet != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.m)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.m);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.n)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.n);
                                break;
                            }
                            break;
                        case "rotationZ":
                            if (Float.isNaN(this.l)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.l);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.t)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.t);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.u)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.u);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.v)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.v);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.w)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.w);
                                break;
                            }
                            break;
                        case "pivotX":
                            if (Float.isNaN(this.m)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.o);
                                break;
                            }
                            break;
                        case "pivotY":
                            if (Float.isNaN(this.n)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.p);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.r)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.r);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.s)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.s);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.k)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.k);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.j)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.j);
                                break;
                            }
                            break;
                        case "pathRotate":
                            if (Float.isNaN(this.q)) {
                                break;
                            } else {
                                splineSet.setPoint(this.a, this.q);
                                break;
                            }
                            break;
                        default:
                            System.err.println("not supported by KeyAttributes " + str);
                            break;
                    }
                } else {
                    CustomVariable customVariable = (CustomVariable) this.e.get(str.substring(7));
                    if (customVariable != null) {
                        ((SplineSet.CustomSpline) splineSet).setPoint(this.a, customVariable);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: clone */
    public MotionKey mo3clone() {
        return null;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.l)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.o)) {
            hashSet.add("pivotX");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("pivotY");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.w)) {
            hashSet.add("progress");
        }
        if (this.e.size() > 0) {
            Iterator it = this.e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    public int getCurveFit() {
        return this.h;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(String str) {
        return TypedValues.AttributesType.getId(str);
    }

    public void printAttributes() {
        HashSet<String> hashSet = new HashSet<>();
        getAttributeNames(hashSet);
        System.out.println(" ------------- " + this.a + " -------------");
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i = 0; i < strArr.length; i++) {
            int id = TypedValues.AttributesType.getId(strArr[i]);
            System.out.println(strArr[i] + ":" + getFloatValue(id));
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    public void setInterpolation(HashMap<String, Integer> map) {
        if (!Float.isNaN(this.j)) {
            map.put("alpha", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.k)) {
            map.put("elevation", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.l)) {
            map.put("rotationZ", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.m)) {
            map.put("rotationX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.n)) {
            map.put("rotationY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.o)) {
            map.put("pivotX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.p)) {
            map.put("pivotY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.t)) {
            map.put("translationX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.u)) {
            map.put("translationY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.v)) {
            map.put("translationZ", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.q)) {
            map.put("pathRotate", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.r)) {
            map.put("scaleX", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.s)) {
            map.put("scaleY", Integer.valueOf(this.h));
        }
        if (!Float.isNaN(this.w)) {
            map.put("progress", Integer.valueOf(this.h));
        }
        if (this.e.size() > 0) {
            Iterator it = this.e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.h));
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, int i2) {
        if (i == 100) {
            this.a = i2;
            return true;
        }
        if (i == 301) {
            this.h = i2;
            return true;
        }
        if (i == 302) {
            this.i = i2;
            return true;
        }
        if (setValue(i, i2)) {
            return true;
        }
        return super.setValue(i, i2);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, float f) {
        if (i != 100) {
            switch (i) {
                case 303:
                    this.j = f;
                    return true;
                case 304:
                    this.t = f;
                    return true;
                case 305:
                    this.u = f;
                    return true;
                case 306:
                    this.v = f;
                    return true;
                case 307:
                    this.k = f;
                    return true;
                case 308:
                    this.m = f;
                    return true;
                case 309:
                    this.n = f;
                    return true;
                case 310:
                    this.l = f;
                    return true;
                case 311:
                    this.r = f;
                    return true;
                case 312:
                    this.s = f;
                    return true;
                case 313:
                    this.o = f;
                    return true;
                case 314:
                    this.p = f;
                    return true;
                case 315:
                    this.w = f;
                    return true;
                case 316:
                    this.q = f;
                    return true;
                default:
                    return super.setValue(i, f);
            }
        }
        this.q = f;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, String str) {
        if (i == 101) {
            this.c = str;
            return true;
        }
        if (i != 317) {
            return super.setValue(i, str);
        }
        this.g = str;
        return true;
    }
}
