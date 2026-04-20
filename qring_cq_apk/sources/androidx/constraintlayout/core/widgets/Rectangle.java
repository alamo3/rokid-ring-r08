package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public class Rectangle {
    public int a;
    public int b;
    public int c;
    public int d;

    public boolean contains(int i, int i2) {
        int i3;
        int i4 = this.a;
        return i >= i4 && i < i4 + this.c && i2 >= (i3 = this.b) && i2 < i3 + this.d;
    }

    public int getCenterX() {
        return (this.a + this.c) / 2;
    }

    public int getCenterY() {
        return (this.b + this.d) / 2;
    }

    public void grow(int i, int i2) {
        this.a -= i;
        this.b -= i2;
        this.c += i * 2;
        this.d += i2 * 2;
    }

    public boolean intersects(Rectangle rectangle) {
        int i;
        int i2;
        int i3 = this.a;
        int i4 = rectangle.a;
        return i3 >= i4 && i3 < i4 + rectangle.c && (i = this.b) >= (i2 = rectangle.b) && i < i2 + rectangle.d;
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
