package androidx.recyclerview.widget;

import android.view.View;
import com.baidu.location.LocationConst;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
class ViewBoundsCheck {
    public final Callback a;
    public BoundFlags b = new BoundFlags();

    public static class BoundFlags {
        public int a = 0;
        public int b;
        public int c;
        public int d;
        public int e;

        public void addFlags(int i) {
            this.a = i | this.a;
        }

        public boolean boundsMatch() {
            int i = this.a;
            if ((i & 7) != 0 && (i & compare(this.d, this.b)) == 0) {
                return false;
            }
            int i2 = this.a;
            if ((i2 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 0 && (i2 & (compare(this.d, this.c) << 4)) == 0) {
                return false;
            }
            int i3 = this.a;
            if ((i3 & 1792) != 0 && (i3 & (compare(this.e, this.b) << 8)) == 0) {
                return false;
            }
            int i4 = this.a;
            return (i4 & 28672) == 0 || (i4 & (compare(this.e, this.c) << 12)) != 0;
        }

        public int compare(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        public void resetFlags() {
            this.a = 0;
        }

        public void setBounds(int i, int i2, int i3, int i4) {
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    public interface Callback {
        View getChildAt(int i);

        int getChildEnd(View view);

        int getChildStart(View view);

        int getParentEnd();

        int getParentStart();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    public ViewBoundsCheck(Callback callback) {
        this.a = callback;
    }

    public View findOneViewWithinBoundFlags(int i, int i2, int i3, int i4) {
        int parentStart = this.a.getParentStart();
        int parentEnd = this.a.getParentEnd();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View childAt = this.a.getChildAt(i);
            this.b.setBounds(parentStart, parentEnd, this.a.getChildStart(childAt), this.a.getChildEnd(childAt));
            if (i3 != 0) {
                this.b.resetFlags();
                this.b.addFlags(i3);
                if (this.b.boundsMatch()) {
                    return childAt;
                }
            }
            if (i4 != 0) {
                this.b.resetFlags();
                this.b.addFlags(i4);
                if (this.b.boundsMatch()) {
                    view = childAt;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean isViewWithinBoundFlags(View view, int i) {
        this.b.setBounds(this.a.getParentStart(), this.a.getParentEnd(), this.a.getChildStart(view), this.a.getChildEnd(view));
        if (i == 0) {
            return false;
        }
        this.b.resetFlags();
        this.b.addFlags(i);
        return this.b.boundsMatch();
    }
}
