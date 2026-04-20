package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class MotionKey implements TypedValues {
    public static int f = -1;
    public int a;
    public int b;
    public String c;
    public int d;
    public HashMap e;

    public MotionKey() {
        int i = f;
        this.a = i;
        this.b = i;
        this.c = null;
    }

    public abstract void addValues(HashMap<String, SplineSet> map);

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract MotionKey mo3clone();

    public MotionKey copy(MotionKey motionKey) {
        this.a = motionKey.a;
        this.b = motionKey.b;
        this.c = motionKey.c;
        this.d = motionKey.d;
        return this;
    }

    public abstract void getAttributeNames(HashSet<String> hashSet);

    public int getFramePosition() {
        return this.a;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public abstract /* synthetic */ int getId(String str);

    public boolean matches(String str) {
        String str2 = this.c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void setCustomAttribute(String str, int i, float f2) {
        this.e.put(str, new CustomVariable(str, i, f2));
    }

    public void setFramePosition(int i) {
        this.a = i;
    }

    public void setInterpolation(HashMap<String, Integer> map) {
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, float f2) {
        return false;
    }

    public MotionKey setViewId(int i) {
        this.b = i;
        return this;
    }

    public boolean toBoolean(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    public float toFloat(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    public int toInt(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }

    public void setCustomAttribute(String str, int i, int i2) {
        this.e.put(str, new CustomVariable(str, i, i2));
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, boolean z) {
        return false;
    }

    public void setCustomAttribute(String str, int i, boolean z) {
        this.e.put(str, new CustomVariable(str, i, z));
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, int i2) {
        if (i != 100) {
            return false;
        }
        this.a = i2;
        return true;
    }

    public void setCustomAttribute(String str, int i, String str2) {
        this.e.put(str, new CustomVariable(str, i, str2));
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, String str) {
        if (i != 101) {
            return false;
        }
        this.c = str;
        return true;
    }
}
