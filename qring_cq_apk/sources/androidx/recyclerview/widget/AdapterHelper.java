package androidx.recyclerview.widget;

import androidx.core.util.Pools;
import androidx.recyclerview.widget.OpReorderer;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class AdapterHelper implements OpReorderer.Callback {
    public Pools.Pool a;
    public final ArrayList b;
    public final ArrayList c;
    public final Callback d;
    public Runnable e;
    public final boolean f;
    public final OpReorderer g;
    public int h;

    public interface Callback {
        RecyclerView.ViewHolder findViewHolder(int i);

        void markViewHoldersUpdated(int i, int i2, Object obj);

        void offsetPositionsForAdd(int i, int i2);

        void offsetPositionsForMove(int i, int i2);

        void offsetPositionsForRemovingInvisible(int i, int i2);

        void offsetPositionsForRemovingLaidOutOrNewView(int i, int i2);

        void onDispatchFirstPass(UpdateOp updateOp);

        void onDispatchSecondPass(UpdateOp updateOp);
    }

    public static final class UpdateOp {
        public int a;
        public int b;
        public Object c;
        public int d;

        public UpdateOp(int i, int i2, int i3, Object obj) {
            this.a = i;
            this.b = i2;
            this.d = i3;
            this.c = obj;
        }

        public String cmdToString() {
            int i = this.a;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateOp)) {
                return false;
            }
            UpdateOp updateOp = (UpdateOp) obj;
            int i = this.a;
            if (i != updateOp.a) {
                return false;
            }
            if (i == 8 && Math.abs(this.d - this.b) == 1 && this.d == updateOp.b && this.b == updateOp.d) {
                return true;
            }
            if (this.d != updateOp.d || this.b != updateOp.b) {
                return false;
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                if (!obj2.equals(updateOp.c)) {
                    return false;
                }
            } else if (updateOp.c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + cmdToString() + ",s:" + this.b + "c:" + this.d + ",p:" + this.c + "]";
        }
    }

    public AdapterHelper(Callback callback) {
        this(callback, false);
    }

    private void applyAdd(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyMove(UpdateOp updateOp) {
        postponeAndUpdateViewHolders(updateOp);
    }

    private void applyRemove(UpdateOp updateOp) {
        boolean z;
        byte b;
        int i = updateOp.b;
        int i2 = updateOp.d + i;
        byte b2 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.d.findViewHolder(i3) != null || canFindInPreLayout(i3)) {
                if (b2 == 0) {
                    dispatchAndUpdateViewHolders(obtainUpdateOp(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 1;
            } else {
                if (b2 == 1) {
                    postponeAndUpdateViewHolders(obtainUpdateOp(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b2 = b;
        }
        if (i4 != updateOp.d) {
            recycleUpdateOp(updateOp);
            updateOp = obtainUpdateOp(2, i, i4, null);
        }
        if (b2 == 0) {
            dispatchAndUpdateViewHolders(updateOp);
        } else {
            postponeAndUpdateViewHolders(updateOp);
        }
    }

    private void applyUpdate(UpdateOp updateOp) {
        int i = updateOp.b;
        int i2 = updateOp.d + i;
        int i3 = 0;
        byte b = -1;
        int i4 = i;
        while (i < i2) {
            if (this.d.findViewHolder(i) != null || canFindInPreLayout(i)) {
                if (b == 0) {
                    dispatchAndUpdateViewHolders(obtainUpdateOp(4, i4, i3, updateOp.c));
                    i4 = i;
                    i3 = 0;
                }
                b = 1;
            } else {
                if (b == 1) {
                    postponeAndUpdateViewHolders(obtainUpdateOp(4, i4, i3, updateOp.c));
                    i4 = i;
                    i3 = 0;
                }
                b = 0;
            }
            i3++;
            i++;
        }
        if (i3 != updateOp.d) {
            Object obj = updateOp.c;
            recycleUpdateOp(updateOp);
            updateOp = obtainUpdateOp(4, i4, i3, obj);
        }
        if (b == 0) {
            dispatchAndUpdateViewHolders(updateOp);
        } else {
            postponeAndUpdateViewHolders(updateOp);
        }
    }

    private boolean canFindInPreLayout(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = (UpdateOp) this.c.get(i2);
            int i3 = updateOp.a;
            if (i3 == 8) {
                if (findPositionOffset(updateOp.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = updateOp.b;
                int i5 = updateOp.d + i4;
                while (i4 < i5) {
                    if (findPositionOffset(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void dispatchAndUpdateViewHolders(UpdateOp updateOp) {
        int i;
        int i2 = updateOp.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iUpdatePositionWithPostponed = updatePositionWithPostponed(updateOp.b, i2);
        int i3 = updateOp.b;
        int i4 = updateOp.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + updateOp);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < updateOp.d; i6++) {
            int iUpdatePositionWithPostponed2 = updatePositionWithPostponed(updateOp.b + (i * i6), updateOp.a);
            int i7 = updateOp.a;
            if (i7 == 2 ? iUpdatePositionWithPostponed2 != iUpdatePositionWithPostponed : !(i7 == 4 && iUpdatePositionWithPostponed2 == iUpdatePositionWithPostponed + 1)) {
                UpdateOp updateOpObtainUpdateOp = obtainUpdateOp(i7, iUpdatePositionWithPostponed, i5, updateOp.c);
                dispatchFirstPassAndUpdateViewHolders(updateOpObtainUpdateOp, i3);
                recycleUpdateOp(updateOpObtainUpdateOp);
                if (updateOp.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iUpdatePositionWithPostponed = iUpdatePositionWithPostponed2;
            } else {
                i5++;
            }
        }
        Object obj = updateOp.c;
        recycleUpdateOp(updateOp);
        if (i5 > 0) {
            UpdateOp updateOpObtainUpdateOp2 = obtainUpdateOp(updateOp.a, iUpdatePositionWithPostponed, i5, obj);
            dispatchFirstPassAndUpdateViewHolders(updateOpObtainUpdateOp2, i3);
            recycleUpdateOp(updateOpObtainUpdateOp2);
        }
    }

    private void postponeAndUpdateViewHolders(UpdateOp updateOp) {
        this.c.add(updateOp);
        int i = updateOp.a;
        if (i == 1) {
            this.d.offsetPositionsForAdd(updateOp.b, updateOp.d);
            return;
        }
        if (i == 2) {
            this.d.offsetPositionsForRemovingLaidOutOrNewView(updateOp.b, updateOp.d);
            return;
        }
        if (i == 4) {
            this.d.markViewHoldersUpdated(updateOp.b, updateOp.d, updateOp.c);
        } else {
            if (i == 8) {
                this.d.offsetPositionsForMove(updateOp.b, updateOp.d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + updateOp);
        }
    }

    private int updatePositionWithPostponed(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            UpdateOp updateOp = (UpdateOp) this.c.get(size);
            int i5 = updateOp.a;
            if (i5 == 8) {
                int i6 = updateOp.b;
                int i7 = updateOp.d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            updateOp.b = i6 + 1;
                            updateOp.d = i7 + 1;
                        } else if (i2 == 2) {
                            updateOp.b = i6 - 1;
                            updateOp.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        updateOp.d = i7 + 1;
                    } else if (i2 == 2) {
                        updateOp.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        updateOp.b = i6 + 1;
                    } else if (i2 == 2) {
                        updateOp.b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = updateOp.b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= updateOp.d;
                    } else if (i5 == 2) {
                        i += updateOp.d;
                    }
                } else if (i2 == 1) {
                    updateOp.b = i8 + 1;
                } else if (i2 == 2) {
                    updateOp.b = i8 - 1;
                }
            }
        }
        for (int size2 = this.c.size() - 1; size2 >= 0; size2--) {
            UpdateOp updateOp2 = (UpdateOp) this.c.get(size2);
            if (updateOp2.a == 8) {
                int i9 = updateOp2.d;
                if (i9 == updateOp2.b || i9 < 0) {
                    this.c.remove(size2);
                    recycleUpdateOp(updateOp2);
                }
            } else if (updateOp2.d <= 0) {
                this.c.remove(size2);
                recycleUpdateOp(updateOp2);
            }
        }
        return i;
    }

    public AdapterHelper addUpdateOp(UpdateOp... updateOpArr) {
        Collections.addAll(this.b, updateOpArr);
        return this;
    }

    public int applyPendingUpdatesToPosition(int i) {
        int size = this.b.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = (UpdateOp) this.b.get(i2);
            int i3 = updateOp.a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = updateOp.b;
                    if (i4 <= i) {
                        int i5 = updateOp.d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = updateOp.b;
                    if (i6 == i) {
                        i = updateOp.d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (updateOp.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (updateOp.b <= i) {
                i += updateOp.d;
            }
        }
        return i;
    }

    public void consumePostponedUpdates() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            this.d.onDispatchSecondPass((UpdateOp) this.c.get(i));
        }
        recycleUpdateOpsAndClearList(this.c);
        this.h = 0;
    }

    public void consumeUpdatesInOnePass() {
        consumePostponedUpdates();
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = (UpdateOp) this.b.get(i);
            int i2 = updateOp.a;
            if (i2 == 1) {
                this.d.onDispatchSecondPass(updateOp);
                this.d.offsetPositionsForAdd(updateOp.b, updateOp.d);
            } else if (i2 == 2) {
                this.d.onDispatchSecondPass(updateOp);
                this.d.offsetPositionsForRemovingInvisible(updateOp.b, updateOp.d);
            } else if (i2 == 4) {
                this.d.onDispatchSecondPass(updateOp);
                this.d.markViewHoldersUpdated(updateOp.b, updateOp.d, updateOp.c);
            } else if (i2 == 8) {
                this.d.onDispatchSecondPass(updateOp);
                this.d.offsetPositionsForMove(updateOp.b, updateOp.d);
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
        }
        recycleUpdateOpsAndClearList(this.b);
        this.h = 0;
    }

    public void dispatchFirstPassAndUpdateViewHolders(UpdateOp updateOp, int i) {
        this.d.onDispatchFirstPass(updateOp);
        int i2 = updateOp.a;
        if (i2 == 2) {
            this.d.offsetPositionsForRemovingInvisible(i, updateOp.d);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.d.markViewHoldersUpdated(i, updateOp.d, updateOp.c);
        }
    }

    public int findPositionOffset(int i) {
        return findPositionOffset(i, 0);
    }

    public boolean hasAnyUpdateTypes(int i) {
        return (i & this.h) != 0;
    }

    public boolean hasPendingUpdates() {
        return this.b.size() > 0;
    }

    public boolean hasUpdates() {
        return (this.c.isEmpty() || this.b.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public UpdateOp obtainUpdateOp(int i, int i2, int i3, Object obj) {
        UpdateOp updateOp = (UpdateOp) this.a.acquire();
        if (updateOp == null) {
            return new UpdateOp(i, i2, i3, obj);
        }
        updateOp.a = i;
        updateOp.b = i2;
        updateOp.d = i3;
        updateOp.c = obj;
        return updateOp;
    }

    public boolean onItemRangeChanged(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.b.add(obtainUpdateOp(4, i, i2, obj));
        this.h |= 4;
        return this.b.size() == 1;
    }

    public boolean onItemRangeInserted(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.b.add(obtainUpdateOp(1, i, i2, null));
        this.h |= 1;
        return this.b.size() == 1;
    }

    public boolean onItemRangeMoved(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.b.add(obtainUpdateOp(8, i, i2, null));
        this.h |= 8;
        return this.b.size() == 1;
    }

    public boolean onItemRangeRemoved(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.b.add(obtainUpdateOp(2, i, i2, null));
        this.h |= 2;
        return this.b.size() == 1;
    }

    public void preProcess() {
        this.g.reorderOps(this.b);
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = (UpdateOp) this.b.get(i);
            int i2 = updateOp.a;
            if (i2 == 1) {
                applyAdd(updateOp);
            } else if (i2 == 2) {
                applyRemove(updateOp);
            } else if (i2 == 4) {
                applyUpdate(updateOp);
            } else if (i2 == 8) {
                applyMove(updateOp);
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.b.clear();
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    public void recycleUpdateOp(UpdateOp updateOp) {
        if (this.f) {
            return;
        }
        updateOp.c = null;
        this.a.release(updateOp);
    }

    public void recycleUpdateOpsAndClearList(List<UpdateOp> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            recycleUpdateOp(list.get(i));
        }
        list.clear();
    }

    public void reset() {
        recycleUpdateOpsAndClearList(this.b);
        recycleUpdateOpsAndClearList(this.c);
        this.h = 0;
    }

    public AdapterHelper(Callback callback, boolean z) {
        this.a = new Pools.SimplePool(30);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.h = 0;
        this.d = callback;
        this.f = z;
        this.g = new OpReorderer(this);
    }

    public int findPositionOffset(int i, int i2) {
        int size = this.c.size();
        while (i2 < size) {
            UpdateOp updateOp = (UpdateOp) this.c.get(i2);
            int i3 = updateOp.a;
            if (i3 == 8) {
                int i4 = updateOp.b;
                if (i4 == i) {
                    i = updateOp.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (updateOp.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = updateOp.b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = updateOp.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += updateOp.d;
                }
            }
            i2++;
        }
        return i;
    }
}
