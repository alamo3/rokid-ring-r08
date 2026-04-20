package com.nineoldandroids.animation;

import android.util.Log;
import com.nineoldandroids.util.FloatProperty;
import com.nineoldandroids.util.IntProperty;
import com.nineoldandroids.util.Property;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class PropertyValuesHolder implements Cloneable {
    public static final TypeEvaluator k = new IntEvaluator();
    public static final TypeEvaluator l = new FloatEvaluator();
    public static Class[] m;
    public static Class[] n;
    public static Class[] o;
    public static final HashMap p;
    public static final HashMap q;
    public String a;
    public Property b;
    public Method c;
    public Method d;
    public Class e;
    public KeyframeSet f;
    public final ReentrantReadWriteLock g;
    public final Object[] h;
    public TypeEvaluator i;
    public Object j;

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        m = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        n = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        o = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        p = new HashMap();
        q = new HashMap();
    }

    public static String getMethodName(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }

    private Method getPropertyFunction(Class cls, String str, Class cls2) {
        String methodName = getMethodName(str, this.a);
        Method declaredMethod = null;
        if (cls2 == null) {
            try {
                return cls.getMethod(methodName, null);
            } catch (NoSuchMethodException e) {
                try {
                    declaredMethod = cls.getDeclaredMethod(methodName, null);
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException unused) {
                    Log.e("PropertyValuesHolder", "Couldn't find no-arg method for property " + this.a + ": " + e);
                }
            }
        } else {
            for (Class cls3 : this.e.equals(Float.class) ? m : this.e.equals(Integer.class) ? n : this.e.equals(Double.class) ? o : new Class[]{this.e}) {
                Class<?>[] clsArr = {cls3};
                try {
                    try {
                        Method method = cls.getMethod(methodName, clsArr);
                        this.e = cls3;
                        return method;
                    } catch (NoSuchMethodException unused2) {
                    }
                } catch (NoSuchMethodException unused3) {
                    declaredMethod = cls.getDeclaredMethod(methodName, clsArr);
                    declaredMethod.setAccessible(true);
                    this.e = cls3;
                    return declaredMethod;
                }
            }
            Log.e("PropertyValuesHolder", "Couldn't find setter/getter for property " + this.a + " with value type " + this.e);
        }
        return declaredMethod;
    }

    public static PropertyValuesHolder ofFloat(String str, float... fArr) {
        return new FloatPropertyValuesHolder(str, fArr);
    }

    public static PropertyValuesHolder ofInt(String str, int... iArr) {
        return new IntPropertyValuesHolder(str, iArr);
    }

    public static PropertyValuesHolder ofKeyframe(String str, Keyframe... keyframeArr) {
        KeyframeSet keyframeSetOfKeyframe = KeyframeSet.ofKeyframe(keyframeArr);
        if (keyframeSetOfKeyframe instanceof IntKeyframeSet) {
            return new IntPropertyValuesHolder(str, (IntKeyframeSet) keyframeSetOfKeyframe);
        }
        if (keyframeSetOfKeyframe instanceof FloatKeyframeSet) {
            return new FloatPropertyValuesHolder(str, (FloatKeyframeSet) keyframeSetOfKeyframe);
        }
        PropertyValuesHolder propertyValuesHolder = new PropertyValuesHolder(str);
        propertyValuesHolder.f = keyframeSetOfKeyframe;
        propertyValuesHolder.e = keyframeArr[0].getType();
        return propertyValuesHolder;
    }

    public static PropertyValuesHolder ofObject(String str, TypeEvaluator typeEvaluator, Object... objArr) {
        PropertyValuesHolder propertyValuesHolder = new PropertyValuesHolder(str);
        propertyValuesHolder.setObjectValues(objArr);
        propertyValuesHolder.setEvaluator(typeEvaluator);
        return propertyValuesHolder;
    }

    private void setupGetter(Class cls) {
        this.d = setupSetterOrGetter(cls, q, "get", null);
    }

    private Method setupSetterOrGetter(Class cls, HashMap<Class, HashMap<String, Method>> map, String str, Class cls2) {
        try {
            this.g.writeLock().lock();
            HashMap<String, Method> map2 = map.get(cls);
            Method propertyFunction = map2 != null ? map2.get(this.a) : null;
            if (propertyFunction == null) {
                propertyFunction = getPropertyFunction(cls, str, cls2);
                if (map2 == null) {
                    map2 = new HashMap<>();
                    map.put(cls, map2);
                }
                map2.put(this.a, propertyFunction);
            }
            this.g.writeLock().unlock();
            return propertyFunction;
        } catch (Throwable th) {
            this.g.writeLock().unlock();
            throw th;
        }
    }

    private void setupValue(Object obj, Keyframe keyframe) {
        Property property = this.b;
        if (property != null) {
            keyframe.setValue(property.get(obj));
        }
        try {
            if (this.d == null) {
                setupGetter(obj.getClass());
            }
            keyframe.setValue(this.d.invoke(obj, null));
        } catch (IllegalAccessException e) {
            Log.e("PropertyValuesHolder", e.toString());
        } catch (InvocationTargetException e2) {
            Log.e("PropertyValuesHolder", e2.toString());
        }
    }

    public void calculateValue(float f) {
        this.j = this.f.getValue(f);
    }

    public Object getAnimatedValue() {
        return this.j;
    }

    public String getPropertyName() {
        return this.a;
    }

    public void init() {
        if (this.i == null) {
            Class cls = this.e;
            this.i = cls == Integer.class ? k : cls == Float.class ? l : null;
        }
        TypeEvaluator typeEvaluator = this.i;
        if (typeEvaluator != null) {
            this.f.setEvaluator(typeEvaluator);
        }
    }

    public void setAnimatedValue(Object obj) {
        Property property = this.b;
        if (property != null) {
            property.set(obj, getAnimatedValue());
        }
        if (this.c != null) {
            try {
                this.h[0] = getAnimatedValue();
                this.c.invoke(obj, this.h);
            } catch (IllegalAccessException e) {
                Log.e("PropertyValuesHolder", e.toString());
            } catch (InvocationTargetException e2) {
                Log.e("PropertyValuesHolder", e2.toString());
            }
        }
    }

    public void setEvaluator(TypeEvaluator typeEvaluator) {
        this.i = typeEvaluator;
        this.f.setEvaluator(typeEvaluator);
    }

    public void setFloatValues(float... fArr) {
        this.e = Float.TYPE;
        this.f = KeyframeSet.ofFloat(fArr);
    }

    public void setIntValues(int... iArr) {
        this.e = Integer.TYPE;
        this.f = KeyframeSet.ofInt(iArr);
    }

    public void setKeyframes(Keyframe... keyframeArr) {
        int length = keyframeArr.length;
        Keyframe[] keyframeArr2 = new Keyframe[Math.max(length, 2)];
        this.e = keyframeArr[0].getType();
        for (int i = 0; i < length; i++) {
            keyframeArr2[i] = keyframeArr[i];
        }
        this.f = new KeyframeSet(keyframeArr2);
    }

    public void setObjectValues(Object... objArr) {
        this.e = objArr[0].getClass();
        this.f = KeyframeSet.ofObject(objArr);
    }

    public void setProperty(Property property) {
        this.b = property;
    }

    public void setPropertyName(String str) {
        this.a = str;
    }

    public void setupEndValue(Object obj) {
        setupValue(obj, (Keyframe) this.f.e.get(r0.size() - 1));
    }

    public void setupSetter(Class cls) {
        this.c = setupSetterOrGetter(cls, p, "set", this.e);
    }

    public void setupSetterAndGetter(Object obj) {
        Property property = this.b;
        if (property != null) {
            try {
                property.get(obj);
                for (Keyframe keyframe : this.f.e) {
                    if (!keyframe.hasValue()) {
                        keyframe.setValue(this.b.get(obj));
                    }
                }
                return;
            } catch (ClassCastException unused) {
                Log.e("PropertyValuesHolder", "No such property (" + this.b.getName() + ") on target object " + obj + ". Trying reflection instead");
                this.b = null;
            }
        }
        Class<?> cls = obj.getClass();
        if (this.c == null) {
            setupSetter(cls);
        }
        for (Keyframe keyframe2 : this.f.e) {
            if (!keyframe2.hasValue()) {
                if (this.d == null) {
                    setupGetter(cls);
                }
                try {
                    keyframe2.setValue(this.d.invoke(obj, null));
                } catch (IllegalAccessException e) {
                    Log.e("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    Log.e("PropertyValuesHolder", e2.toString());
                }
            }
        }
    }

    public void setupStartValue(Object obj) {
        setupValue(obj, (Keyframe) this.f.e.get(0));
    }

    public String toString() {
        return this.a + ": " + this.f.toString();
    }

    public static class FloatPropertyValuesHolder extends PropertyValuesHolder {
        public FloatProperty r;
        public FloatKeyframeSet s;
        public float t;

        public FloatPropertyValuesHolder(String str, FloatKeyframeSet floatKeyframeSet) {
            super(str);
            this.e = Float.TYPE;
            this.f = floatKeyframeSet;
            this.s = floatKeyframeSet;
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public void calculateValue(float f) {
            this.t = this.s.getFloatValue(f);
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public Object getAnimatedValue() {
            return Float.valueOf(this.t);
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public void setAnimatedValue(Object obj) {
            FloatProperty floatProperty = this.r;
            if (floatProperty != null) {
                floatProperty.setValue(obj, this.t);
                return;
            }
            Property property = this.b;
            if (property != null) {
                property.set(obj, Float.valueOf(this.t));
                return;
            }
            if (this.c != null) {
                try {
                    this.h[0] = Float.valueOf(this.t);
                    this.c.invoke(obj, this.h);
                } catch (IllegalAccessException e) {
                    Log.e("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    Log.e("PropertyValuesHolder", e2.toString());
                }
            }
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public void setFloatValues(float... fArr) {
            super.setFloatValues(fArr);
            this.s = (FloatKeyframeSet) this.f;
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public void setupSetter(Class cls) {
            if (this.b != null) {
                return;
            }
            super.setupSetter(cls);
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public FloatPropertyValuesHolder mo62clone() {
            FloatPropertyValuesHolder floatPropertyValuesHolder = (FloatPropertyValuesHolder) super.mo62clone();
            floatPropertyValuesHolder.s = (FloatKeyframeSet) floatPropertyValuesHolder.f;
            return floatPropertyValuesHolder;
        }

        public FloatPropertyValuesHolder(Property property, FloatKeyframeSet floatKeyframeSet) {
            super(property);
            this.e = Float.TYPE;
            this.f = floatKeyframeSet;
            this.s = floatKeyframeSet;
            if (property instanceof FloatProperty) {
                this.r = (FloatProperty) this.b;
            }
        }

        public FloatPropertyValuesHolder(String str, float... fArr) {
            super(str);
            setFloatValues(fArr);
        }

        public FloatPropertyValuesHolder(Property property, float... fArr) {
            super(property);
            setFloatValues(fArr);
            if (property instanceof FloatProperty) {
                this.r = (FloatProperty) this.b;
            }
        }
    }

    public static class IntPropertyValuesHolder extends PropertyValuesHolder {
        public IntProperty r;
        public IntKeyframeSet s;
        public int t;

        public IntPropertyValuesHolder(String str, IntKeyframeSet intKeyframeSet) {
            super(str);
            this.e = Integer.TYPE;
            this.f = intKeyframeSet;
            this.s = intKeyframeSet;
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public void calculateValue(float f) {
            this.t = this.s.getIntValue(f);
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public Object getAnimatedValue() {
            return Integer.valueOf(this.t);
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public void setAnimatedValue(Object obj) {
            IntProperty intProperty = this.r;
            if (intProperty != null) {
                intProperty.setValue(obj, this.t);
                return;
            }
            Property property = this.b;
            if (property != null) {
                property.set(obj, Integer.valueOf(this.t));
                return;
            }
            if (this.c != null) {
                try {
                    this.h[0] = Integer.valueOf(this.t);
                    this.c.invoke(obj, this.h);
                } catch (IllegalAccessException e) {
                    Log.e("PropertyValuesHolder", e.toString());
                } catch (InvocationTargetException e2) {
                    Log.e("PropertyValuesHolder", e2.toString());
                }
            }
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public void setIntValues(int... iArr) {
            super.setIntValues(iArr);
            this.s = (IntKeyframeSet) this.f;
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        public void setupSetter(Class cls) {
            if (this.b != null) {
                return;
            }
            super.setupSetter(cls);
        }

        @Override // com.nineoldandroids.animation.PropertyValuesHolder
        /* JADX INFO: renamed from: clone */
        public IntPropertyValuesHolder mo62clone() {
            IntPropertyValuesHolder intPropertyValuesHolder = (IntPropertyValuesHolder) super.mo62clone();
            intPropertyValuesHolder.s = (IntKeyframeSet) intPropertyValuesHolder.f;
            return intPropertyValuesHolder;
        }

        public IntPropertyValuesHolder(Property property, IntKeyframeSet intKeyframeSet) {
            super(property);
            this.e = Integer.TYPE;
            this.f = intKeyframeSet;
            this.s = intKeyframeSet;
            if (property instanceof IntProperty) {
                this.r = (IntProperty) this.b;
            }
        }

        public IntPropertyValuesHolder(String str, int... iArr) {
            super(str);
            setIntValues(iArr);
        }

        public IntPropertyValuesHolder(Property property, int... iArr) {
            super(property);
            setIntValues(iArr);
            if (property instanceof IntProperty) {
                this.r = (IntProperty) this.b;
            }
        }
    }

    public static PropertyValuesHolder ofFloat(Property<?, Float> property, float... fArr) {
        return new FloatPropertyValuesHolder(property, fArr);
    }

    public static PropertyValuesHolder ofInt(Property<?, Integer> property, int... iArr) {
        return new IntPropertyValuesHolder(property, iArr);
    }

    @Override // 
    /* JADX INFO: renamed from: clone */
    public PropertyValuesHolder mo62clone() {
        try {
            PropertyValuesHolder propertyValuesHolder = (PropertyValuesHolder) super.clone();
            propertyValuesHolder.a = this.a;
            propertyValuesHolder.b = this.b;
            propertyValuesHolder.f = this.f.mo60clone();
            propertyValuesHolder.i = this.i;
            return propertyValuesHolder;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    private PropertyValuesHolder(String str) {
        this.c = null;
        this.d = null;
        this.f = null;
        this.g = new ReentrantReadWriteLock();
        this.h = new Object[1];
        this.a = str;
    }

    public static <V> PropertyValuesHolder ofObject(Property property, TypeEvaluator<V> typeEvaluator, V... vArr) {
        PropertyValuesHolder propertyValuesHolder = new PropertyValuesHolder(property);
        propertyValuesHolder.setObjectValues(vArr);
        propertyValuesHolder.setEvaluator(typeEvaluator);
        return propertyValuesHolder;
    }

    public static PropertyValuesHolder ofKeyframe(Property property, Keyframe... keyframeArr) {
        KeyframeSet keyframeSetOfKeyframe = KeyframeSet.ofKeyframe(keyframeArr);
        if (keyframeSetOfKeyframe instanceof IntKeyframeSet) {
            return new IntPropertyValuesHolder(property, (IntKeyframeSet) keyframeSetOfKeyframe);
        }
        if (keyframeSetOfKeyframe instanceof FloatKeyframeSet) {
            return new FloatPropertyValuesHolder(property, (FloatKeyframeSet) keyframeSetOfKeyframe);
        }
        PropertyValuesHolder propertyValuesHolder = new PropertyValuesHolder(property);
        propertyValuesHolder.f = keyframeSetOfKeyframe;
        propertyValuesHolder.e = keyframeArr[0].getType();
        return propertyValuesHolder;
    }

    private PropertyValuesHolder(Property property) {
        this.c = null;
        this.d = null;
        this.f = null;
        this.g = new ReentrantReadWriteLock();
        this.h = new Object[1];
        this.b = property;
        if (property != null) {
            this.a = property.getName();
        }
    }
}
