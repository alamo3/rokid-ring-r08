package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes.dex */
public class OnSwipe {
    public int a = 0;
    public int b = 0;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = 0;
    public int g = -1;
    public float h = 4.0f;
    public float i = 1.2f;
    public boolean j = true;
    public float k = 1.0f;
    public int l = 0;
    public float m = 10.0f;
    public float n = Float.NaN;
    public float o = 1.0f;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public int r = 0;
    public int s = 0;

    public int getAutoCompleteMode() {
        return this.s;
    }

    public int getDragDirection() {
        return this.a;
    }

    public float getDragScale() {
        return this.k;
    }

    public float getDragThreshold() {
        return this.m;
    }

    public int getLimitBoundsTo() {
        return this.e;
    }

    public float getMaxAcceleration() {
        return this.i;
    }

    public float getMaxVelocity() {
        return this.h;
    }

    public boolean getMoveWhenScrollAtTop() {
        return this.j;
    }

    public int getNestedScrollFlags() {
        return this.l;
    }

    public int getOnTouchUp() {
        return this.f;
    }

    public int getRotationCenterId() {
        return this.g;
    }

    public int getSpringBoundary() {
        return this.r;
    }

    public float getSpringDamping() {
        return this.n;
    }

    public float getSpringMass() {
        return this.o;
    }

    public float getSpringStiffness() {
        return this.p;
    }

    public float getSpringStopThreshold() {
        return this.q;
    }

    public int getTouchAnchorId() {
        return this.c;
    }

    public int getTouchAnchorSide() {
        return this.b;
    }

    public int getTouchRegionId() {
        return this.d;
    }

    public void setAutoCompleteMode(int i) {
        this.s = i;
    }

    public OnSwipe setDragDirection(int i) {
        this.a = i;
        return this;
    }

    public OnSwipe setDragScale(int i) {
        this.k = i;
        return this;
    }

    public OnSwipe setDragThreshold(int i) {
        this.m = i;
        return this;
    }

    public OnSwipe setLimitBoundsTo(int i) {
        this.e = i;
        return this;
    }

    public OnSwipe setMaxAcceleration(int i) {
        this.i = i;
        return this;
    }

    public OnSwipe setMaxVelocity(int i) {
        this.h = i;
        return this;
    }

    public OnSwipe setMoveWhenScrollAtTop(boolean z) {
        this.j = z;
        return this;
    }

    public OnSwipe setNestedScrollFlags(int i) {
        this.l = i;
        return this;
    }

    public OnSwipe setOnTouchUp(int i) {
        this.f = i;
        return this;
    }

    public OnSwipe setRotateCenter(int i) {
        this.g = i;
        return this;
    }

    public OnSwipe setSpringBoundary(int i) {
        this.r = i;
        return this;
    }

    public OnSwipe setSpringDamping(float f) {
        this.n = f;
        return this;
    }

    public OnSwipe setSpringMass(float f) {
        this.o = f;
        return this;
    }

    public OnSwipe setSpringStiffness(float f) {
        this.p = f;
        return this;
    }

    public OnSwipe setSpringStopThreshold(float f) {
        this.q = f;
        return this;
    }

    public OnSwipe setTouchAnchorId(int i) {
        this.c = i;
        return this;
    }

    public OnSwipe setTouchAnchorSide(int i) {
        this.b = i;
        return this;
    }

    public OnSwipe setTouchRegionId(int i) {
        this.d = i;
        return this;
    }
}
