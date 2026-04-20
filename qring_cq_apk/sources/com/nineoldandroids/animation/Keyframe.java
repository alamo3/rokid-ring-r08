package com.nineoldandroids.animation;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Keyframe implements Cloneable {
    public float a;
    public Class b;
    public Interpolator c = null;
    public boolean d = false;

    public static Keyframe ofFloat(float f, float f2) {
        return new FloatKeyframe(f, f2);
    }

    public static Keyframe ofInt(float f, int i) {
        return new IntKeyframe(f, i);
    }

    public static Keyframe ofObject(float f, Object obj) {
        return new ObjectKeyframe(f, obj);
    }

    @Override // 
    /* JADX INFO: renamed from: clone */
    public abstract Keyframe mo61clone();

    public float getFraction() {
        return this.a;
    }

    public Interpolator getInterpolator() {
        return this.c;
    }

    public Class getType() {
        return this.b;
    }

    public abstract Object getValue();

    public boolean hasValue() {
        return this.d;
    }

    public void setFraction(float f) {
        this.a = f;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.c = interpolator;
    }

    public abstract void setValue(Object obj);

    public static class FloatKeyframe extends Keyframe {
        public float e;

        public FloatKeyframe(float f, float f2) {
            this.a = f;
            this.e = f2;
            this.b = Float.TYPE;
            this.d = true;
        }

        public float getFloatValue() {
            return this.e;
        }

        @Override // com.nineoldandroids.animation.Keyframe
        public Object getValue() {
            return Float.valueOf(this.e);
        }

        @Override // com.nineoldandroids.animation.Keyframe
        public void setValue(Object obj) {
            if (obj == null || obj.getClass() != Float.class) {
                return;
            }
            this.e = ((Float) obj).floatValue();
            this.d = true;
        }

        @Override // com.nineoldandroids.animation.Keyframe
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public FloatKeyframe mo61clone() {
            FloatKeyframe floatKeyframe = new FloatKeyframe(getFraction(), this.e);
            floatKeyframe.setInterpolator(getInterpolator());
            return floatKeyframe;
        }

        public FloatKeyframe(float f) {
            this.a = f;
            this.b = Float.TYPE;
        }
    }

    public static class IntKeyframe extends Keyframe {
        public int e;

        public IntKeyframe(float f, int i) {
            this.a = f;
            this.e = i;
            this.b = Integer.TYPE;
            this.d = true;
        }

        public int getIntValue() {
            return this.e;
        }

        @Override // com.nineoldandroids.animation.Keyframe
        public Object getValue() {
            return Integer.valueOf(this.e);
        }

        @Override // com.nineoldandroids.animation.Keyframe
        public void setValue(Object obj) {
            if (obj == null || obj.getClass() != Integer.class) {
                return;
            }
            this.e = ((Integer) obj).intValue();
            this.d = true;
        }

        @Override // com.nineoldandroids.animation.Keyframe
        /* JADX INFO: renamed from: clone */
        public IntKeyframe mo61clone() {
            IntKeyframe intKeyframe = new IntKeyframe(getFraction(), this.e);
            intKeyframe.setInterpolator(getInterpolator());
            return intKeyframe;
        }

        public IntKeyframe(float f) {
            this.a = f;
            this.b = Integer.TYPE;
        }
    }

    public static class ObjectKeyframe extends Keyframe {
        public Object e;

        public ObjectKeyframe(float f, Object obj) {
            this.a = f;
            this.e = obj;
            boolean z = obj != null;
            this.d = z;
            this.b = z ? obj.getClass() : Object.class;
        }

        @Override // com.nineoldandroids.animation.Keyframe
        public Object getValue() {
            return this.e;
        }

        @Override // com.nineoldandroids.animation.Keyframe
        public void setValue(Object obj) {
            this.e = obj;
            this.d = obj != null;
        }

        @Override // com.nineoldandroids.animation.Keyframe
        /* JADX INFO: renamed from: clone */
        public ObjectKeyframe mo61clone() {
            ObjectKeyframe objectKeyframe = new ObjectKeyframe(getFraction(), this.e);
            objectKeyframe.setInterpolator(getInterpolator());
            return objectKeyframe;
        }
    }

    public static Keyframe ofFloat(float f) {
        return new FloatKeyframe(f);
    }

    public static Keyframe ofInt(float f) {
        return new IntKeyframe(f);
    }

    public static Keyframe ofObject(float f) {
        return new ObjectKeyframe(f, null);
    }
}
