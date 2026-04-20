package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.baidu.location.BDLocation;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MotionWidget implements TypedValues {
    public WidgetFrame a;
    public Motion b;
    public PropertySet c;
    public float d;
    public float e;

    public static class Motion {
        public int a = -1;
        public int b = 0;
        public String c = null;
        public int d = -1;
        public int e = 0;
        public float f = Float.NaN;
        public int g = -1;
        public float h = Float.NaN;
        public float i = Float.NaN;
        public int j = -1;
        public String k = null;
        public int l = -3;
        public int m = -1;
    }

    public static class PropertySet {
        public int a = 4;
        public int b = 0;
        public float c = 1.0f;
        public float d = Float.NaN;
    }

    public MotionWidget() {
        this.a = new WidgetFrame();
        this.b = new Motion();
        this.c = new PropertySet();
    }

    public MotionWidget findViewById(int i) {
        return null;
    }

    public float getAlpha() {
        return this.c.c;
    }

    public int getBottom() {
        return this.a.e;
    }

    public CustomVariable getCustomAttribute(String str) {
        return this.a.getCustomAttribute(str);
    }

    public Set<String> getCustomAttributeNames() {
        return this.a.getCustomAttributeNames();
    }

    public int getHeight() {
        WidgetFrame widgetFrame = this.a;
        return widgetFrame.e - widgetFrame.c;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(String str) {
        int id = TypedValues.AttributesType.getId(str);
        return id != -1 ? id : TypedValues.MotionType.getId(str);
    }

    public int getLeft() {
        return this.a.b;
    }

    public String getName() {
        return this.a.getId();
    }

    public MotionWidget getParent() {
        return null;
    }

    public float getPivotX() {
        return this.a.f;
    }

    public float getPivotY() {
        return this.a.g;
    }

    public int getRight() {
        return this.a.d;
    }

    public float getRotationX() {
        return this.a.h;
    }

    public float getRotationY() {
        return this.a.i;
    }

    public float getRotationZ() {
        return this.a.j;
    }

    public float getScaleX() {
        return this.a.n;
    }

    public float getScaleY() {
        return this.a.o;
    }

    public int getTop() {
        return this.a.c;
    }

    public float getTranslationX() {
        return this.a.k;
    }

    public float getTranslationY() {
        return this.a.l;
    }

    public float getTranslationZ() {
        return this.a.m;
    }

    public float getValueAttributes(int i) {
        switch (i) {
            case 303:
                return this.a.p;
            case 304:
                return this.a.k;
            case 305:
                return this.a.l;
            case 306:
                return this.a.m;
            case 307:
            default:
                return Float.NaN;
            case 308:
                return this.a.h;
            case 309:
                return this.a.i;
            case 310:
                return this.a.j;
            case 311:
                return this.a.n;
            case 312:
                return this.a.o;
            case 313:
                return this.a.f;
            case 314:
                return this.a.g;
            case 315:
                return this.d;
            case 316:
                return this.e;
        }
    }

    public int getVisibility() {
        return this.c.a;
    }

    public WidgetFrame getWidgetFrame() {
        return this.a;
    }

    public int getWidth() {
        WidgetFrame widgetFrame = this.a;
        return widgetFrame.d - widgetFrame.b;
    }

    public int getX() {
        return this.a.b;
    }

    public int getY() {
        return this.a.c;
    }

    public void layout(int i, int i2, int i3, int i4) {
        setBounds(i, i2, i3, i4);
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        if (this.a == null) {
            this.a = new WidgetFrame((ConstraintWidget) null);
        }
        WidgetFrame widgetFrame = this.a;
        widgetFrame.c = i2;
        widgetFrame.b = i;
        widgetFrame.d = i3;
        widgetFrame.e = i4;
    }

    public void setCustomAttribute(String str, int i, float f) {
        this.a.setCustomAttribute(str, i, f);
    }

    public void setInterpolatedValue(CustomAttribute customAttribute, float[] fArr) {
        this.a.setCustomAttribute(customAttribute.b, 901, fArr[0]);
    }

    public void setPivotX(float f) {
        this.a.f = f;
    }

    public void setPivotY(float f) {
        this.a.g = f;
    }

    public void setRotationX(float f) {
        this.a.h = f;
    }

    public void setRotationY(float f) {
        this.a.i = f;
    }

    public void setRotationZ(float f) {
        this.a.j = f;
    }

    public void setScaleX(float f) {
        this.a.n = f;
    }

    public void setScaleY(float f) {
        this.a.o = f;
    }

    public void setTranslationX(float f) {
        this.a.k = f;
    }

    public void setTranslationY(float f) {
        this.a.l = f;
    }

    public void setTranslationZ(float f) {
        this.a.m = f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, boolean z) {
        return false;
    }

    public boolean setValueAttributes(int i, float f) {
        switch (i) {
            case 303:
                this.a.p = f;
                return true;
            case 304:
                this.a.k = f;
                return true;
            case 305:
                this.a.l = f;
                return true;
            case 306:
                this.a.m = f;
                return true;
            case 307:
            default:
                return false;
            case 308:
                this.a.h = f;
                return true;
            case 309:
                this.a.i = f;
                return true;
            case 310:
                this.a.j = f;
                return true;
            case 311:
                this.a.n = f;
                return true;
            case 312:
                this.a.o = f;
                return true;
            case 313:
                this.a.f = f;
                return true;
            case 314:
                this.a.g = f;
                return true;
            case 315:
                this.d = f;
                return true;
            case 316:
                this.e = f;
                return true;
        }
    }

    public boolean setValueMotion(int i, int i2) {
        switch (i) {
            case 605:
                this.b.a = i2;
                return true;
            case 606:
                this.b.b = i2;
                return true;
            case 607:
                this.b.d = i2;
                return true;
            case 608:
                this.b.e = i2;
                return true;
            case 609:
                this.b.g = i2;
                return true;
            case 610:
                this.b.j = i2;
                return true;
            case 611:
                this.b.l = i2;
                return true;
            case 612:
                this.b.m = i2;
                return true;
            default:
                return false;
        }
    }

    public void setVisibility(int i) {
        this.c.a = i;
    }

    public String toString() {
        return this.a.b + ", " + this.a.c + ", " + this.a.d + ", " + this.a.e;
    }

    public void setCustomAttribute(String str, int i, int i2) {
        this.a.setCustomAttribute(str, i, i2);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, int i2) {
        return setValueAttributes(i, i2);
    }

    public void setCustomAttribute(String str, int i, boolean z) {
        this.a.setCustomAttribute(str, i, z);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, float f) {
        if (setValueAttributes(i, f)) {
            return true;
        }
        return setValueMotion(i, f);
    }

    public void setCustomAttribute(String str, int i, String str2) {
        this.a.setCustomAttribute(str, i, str2);
    }

    public MotionWidget(WidgetFrame widgetFrame) {
        this.a = new WidgetFrame();
        this.b = new Motion();
        this.c = new PropertySet();
        this.a = widgetFrame;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i, String str) {
        return setValueMotion(i, str);
    }

    public boolean setValueMotion(int i, String str) {
        if (i == 603) {
            this.b.c = str;
            return true;
        }
        if (i != 604) {
            return false;
        }
        this.b.k = str;
        return true;
    }

    public boolean setValueMotion(int i, float f) {
        switch (i) {
            case 600:
                this.b.f = f;
                return true;
            case BDLocation.TYPE_HD_LOCATION /* 601 */:
                this.b.h = f;
                return true;
            case BDLocation.TYPE_BMS_HD_LOCATION /* 602 */:
                this.b.i = f;
                return true;
            default:
                return false;
        }
    }
}
