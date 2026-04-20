package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class ChildHelper {
    public final Callback a;
    public final Bucket b = new Bucket();
    public final List c = new ArrayList();

    public static class Bucket {
        public long a = 0;
        public Bucket b;

        private void ensureNext() {
            if (this.b == null) {
                this.b = new Bucket();
            }
        }

        public void clear(int i) {
            if (i < 64) {
                this.a &= ~(1 << i);
                return;
            }
            Bucket bucket = this.b;
            if (bucket != null) {
                bucket.clear(i - 64);
            }
        }

        public int countOnesBefore(int i) {
            Bucket bucket = this.b;
            return bucket == null ? i >= 64 ? Long.bitCount(this.a) : Long.bitCount(this.a & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.a & ((1 << i) - 1)) : bucket.countOnesBefore(i - 64) + Long.bitCount(this.a);
        }

        public boolean get(int i) {
            if (i < 64) {
                return (this.a & (1 << i)) != 0;
            }
            ensureNext();
            return this.b.get(i - 64);
        }

        public void insert(int i, boolean z) {
            if (i >= 64) {
                ensureNext();
                this.b.insert(i - 64, z);
                return;
            }
            long j = this.a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.a = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                set(i);
            } else {
                clear(i);
            }
            if (z2 || this.b != null) {
                ensureNext();
                this.b.insert(0, z2);
            }
        }

        public boolean remove(int i) {
            if (i >= 64) {
                ensureNext();
                return this.b.remove(i - 64);
            }
            long j = 1 << i;
            long j2 = this.a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.a = j3;
            long j4 = j - 1;
            this.a = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            Bucket bucket = this.b;
            if (bucket != null) {
                if (bucket.get(0)) {
                    set(63);
                }
                this.b.remove(0);
            }
            return z;
        }

        public void reset() {
            this.a = 0L;
            Bucket bucket = this.b;
            if (bucket != null) {
                bucket.reset();
            }
        }

        public void set(int i) {
            if (i < 64) {
                this.a |= 1 << i;
            } else {
                ensureNext();
                this.b.set(i - 64);
            }
        }

        public String toString() {
            if (this.b == null) {
                return Long.toBinaryString(this.a);
            }
            return this.b.toString() + "xx" + Long.toBinaryString(this.a);
        }
    }

    public interface Callback {
        void addView(View view, int i);

        void attachViewToParent(View view, int i, ViewGroup.LayoutParams layoutParams);

        void detachViewFromParent(int i);

        View getChildAt(int i);

        int getChildCount();

        RecyclerView.ViewHolder getChildViewHolder(View view);

        int indexOfChild(View view);

        void onEnteredHiddenState(View view);

        void onLeftHiddenState(View view);

        void removeAllViews();

        void removeViewAt(int i);
    }

    public ChildHelper(Callback callback) {
        this.a = callback;
    }

    private int getOffset(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int iCountOnesBefore = i - (i2 - this.b.countOnesBefore(i2));
            if (iCountOnesBefore == 0) {
                while (this.b.get(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iCountOnesBefore;
        }
        return -1;
    }

    private void hideViewInternal(View view) {
        this.c.add(view);
        this.a.onEnteredHiddenState(view);
    }

    private boolean unhideViewInternal(View view) {
        if (!this.c.remove(view)) {
            return false;
        }
        this.a.onLeftHiddenState(view);
        return true;
    }

    public void addView(View view, boolean z) {
        addView(view, -1, z);
    }

    public void attachViewToParent(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int childCount = i < 0 ? this.a.getChildCount() : getOffset(i);
        this.b.insert(childCount, z);
        if (z) {
            hideViewInternal(view);
        }
        this.a.attachViewToParent(view, childCount, layoutParams);
    }

    public void detachViewFromParent(int i) {
        int offset = getOffset(i);
        this.b.remove(offset);
        this.a.detachViewFromParent(offset);
    }

    public View findHiddenNonRemovedView(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = (View) this.c.get(i2);
            RecyclerView.ViewHolder childViewHolder = this.a.getChildViewHolder(view);
            if (childViewHolder.getLayoutPosition() == i && !childViewHolder.isInvalid() && !childViewHolder.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    public View getChildAt(int i) {
        return this.a.getChildAt(getOffset(i));
    }

    public int getChildCount() {
        return this.a.getChildCount() - this.c.size();
    }

    public View getUnfilteredChildAt(int i) {
        return this.a.getChildAt(i);
    }

    public int getUnfilteredChildCount() {
        return this.a.getChildCount();
    }

    public void hide(View view) {
        int iIndexOfChild = this.a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.b.set(iIndexOfChild);
            hideViewInternal(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public int indexOfChild(View view) {
        int iIndexOfChild = this.a.indexOfChild(view);
        if (iIndexOfChild == -1 || this.b.get(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.b.countOnesBefore(iIndexOfChild);
    }

    public boolean isHidden(View view) {
        return this.c.contains(view);
    }

    public void removeAllViewsUnfiltered() {
        this.b.reset();
        for (int size = this.c.size() - 1; size >= 0; size--) {
            this.a.onLeftHiddenState((View) this.c.get(size));
            this.c.remove(size);
        }
        this.a.removeAllViews();
    }

    public void removeView(View view) {
        int iIndexOfChild = this.a.indexOfChild(view);
        if (iIndexOfChild < 0) {
            return;
        }
        if (this.b.remove(iIndexOfChild)) {
            unhideViewInternal(view);
        }
        this.a.removeViewAt(iIndexOfChild);
    }

    public void removeViewAt(int i) {
        int offset = getOffset(i);
        View childAt = this.a.getChildAt(offset);
        if (childAt == null) {
            return;
        }
        if (this.b.remove(offset)) {
            unhideViewInternal(childAt);
        }
        this.a.removeViewAt(offset);
    }

    public boolean removeViewIfHidden(View view) {
        int iIndexOfChild = this.a.indexOfChild(view);
        if (iIndexOfChild == -1) {
            unhideViewInternal(view);
            return true;
        }
        if (!this.b.get(iIndexOfChild)) {
            return false;
        }
        this.b.remove(iIndexOfChild);
        unhideViewInternal(view);
        this.a.removeViewAt(iIndexOfChild);
        return true;
    }

    public String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }

    public void unhide(View view) {
        int iIndexOfChild = this.a.indexOfChild(view);
        if (iIndexOfChild < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.b.get(iIndexOfChild)) {
            this.b.clear(iIndexOfChild);
            unhideViewInternal(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public void addView(View view, int i, boolean z) {
        int childCount = i < 0 ? this.a.getChildCount() : getOffset(i);
        this.b.insert(childCount, z);
        if (z) {
            hideViewInternal(view);
        }
        this.a.addView(view, childCount);
    }
}
