package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AdapterHelper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class OpReorderer {
    public final Callback a;

    public interface Callback {
        AdapterHelper.UpdateOp obtainUpdateOp(int i, int i2, int i3, Object obj);

        void recycleUpdateOp(AdapterHelper.UpdateOp updateOp);
    }

    public OpReorderer(Callback callback) {
        this.a = callback;
    }

    private int getLastMoveOutOfOrder(List<AdapterHelper.UpdateOp> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).a != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    private void swapMoveAdd(List<AdapterHelper.UpdateOp> list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        int i3 = updateOp.d;
        int i4 = updateOp2.b;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = updateOp.b;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            updateOp.b = i6 + updateOp2.d;
        }
        int i7 = updateOp2.b;
        if (i7 <= i3) {
            updateOp.d = i3 + updateOp2.d;
        }
        updateOp2.b = i7 + i5;
        list.set(i, updateOp2);
        list.set(i2, updateOp);
    }

    private void swapMoveOp(List<AdapterHelper.UpdateOp> list, int i, int i2) {
        AdapterHelper.UpdateOp updateOp = list.get(i);
        AdapterHelper.UpdateOp updateOp2 = list.get(i2);
        int i3 = updateOp2.a;
        if (i3 == 1) {
            swapMoveAdd(list, i, updateOp, i2, updateOp2);
        } else if (i3 == 2) {
            swapMoveRemove(list, i, updateOp, i2, updateOp2);
        } else {
            if (i3 != 4) {
                return;
            }
            swapMoveUpdate(list, i, updateOp, i2, updateOp2);
        }
    }

    public void reorderOps(List<AdapterHelper.UpdateOp> list) {
        while (true) {
            int lastMoveOutOfOrder = getLastMoveOutOfOrder(list);
            if (lastMoveOutOfOrder == -1) {
                return;
            } else {
                swapMoveOp(list, lastMoveOutOfOrder, lastMoveOutOfOrder + 1);
            }
        }
    }

    public void swapMoveRemove(List<AdapterHelper.UpdateOp> list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        boolean z;
        int i3 = updateOp.b;
        int i4 = updateOp.d;
        boolean z2 = false;
        if (i3 < i4) {
            if (updateOp2.b == i3 && updateOp2.d == i4 - i3) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (updateOp2.b == i4 + 1 && updateOp2.d == i3 - i4) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i5 = updateOp2.b;
        if (i4 < i5) {
            updateOp2.b = i5 - 1;
        } else {
            int i6 = updateOp2.d;
            if (i4 < i5 + i6) {
                updateOp2.d = i6 - 1;
                updateOp.a = 2;
                updateOp.d = 1;
                if (updateOp2.d == 0) {
                    list.remove(i2);
                    this.a.recycleUpdateOp(updateOp2);
                    return;
                }
                return;
            }
        }
        int i7 = updateOp.b;
        int i8 = updateOp2.b;
        AdapterHelper.UpdateOp updateOpObtainUpdateOp = null;
        if (i7 <= i8) {
            updateOp2.b = i8 + 1;
        } else {
            int i9 = updateOp2.d;
            if (i7 < i8 + i9) {
                updateOpObtainUpdateOp = this.a.obtainUpdateOp(2, i7 + 1, (i8 + i9) - i7, null);
                updateOp2.d = updateOp.b - updateOp2.b;
            }
        }
        if (z2) {
            list.set(i, updateOp2);
            list.remove(i2);
            this.a.recycleUpdateOp(updateOp);
            return;
        }
        if (z) {
            if (updateOpObtainUpdateOp != null) {
                int i10 = updateOp.b;
                if (i10 > updateOpObtainUpdateOp.b) {
                    updateOp.b = i10 - updateOpObtainUpdateOp.d;
                }
                int i11 = updateOp.d;
                if (i11 > updateOpObtainUpdateOp.b) {
                    updateOp.d = i11 - updateOpObtainUpdateOp.d;
                }
            }
            int i12 = updateOp.b;
            if (i12 > updateOp2.b) {
                updateOp.b = i12 - updateOp2.d;
            }
            int i13 = updateOp.d;
            if (i13 > updateOp2.b) {
                updateOp.d = i13 - updateOp2.d;
            }
        } else {
            if (updateOpObtainUpdateOp != null) {
                int i14 = updateOp.b;
                if (i14 >= updateOpObtainUpdateOp.b) {
                    updateOp.b = i14 - updateOpObtainUpdateOp.d;
                }
                int i15 = updateOp.d;
                if (i15 >= updateOpObtainUpdateOp.b) {
                    updateOp.d = i15 - updateOpObtainUpdateOp.d;
                }
            }
            int i16 = updateOp.b;
            if (i16 >= updateOp2.b) {
                updateOp.b = i16 - updateOp2.d;
            }
            int i17 = updateOp.d;
            if (i17 >= updateOp2.b) {
                updateOp.d = i17 - updateOp2.d;
            }
        }
        list.set(i, updateOp2);
        if (updateOp.b != updateOp.d) {
            list.set(i2, updateOp);
        } else {
            list.remove(i2);
        }
        if (updateOpObtainUpdateOp != null) {
            list.add(i, updateOpObtainUpdateOp);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void swapMoveUpdate(java.util.List<androidx.recyclerview.widget.AdapterHelper.UpdateOp> r9, int r10, androidx.recyclerview.widget.AdapterHelper.UpdateOp r11, int r12, androidx.recyclerview.widget.AdapterHelper.UpdateOp r13) {
        /*
            r8 = this;
            int r0 = r11.d
            int r1 = r13.b
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.b = r1
            goto L20
        Ld:
            int r5 = r13.d
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.d = r5
            androidx.recyclerview.widget.OpReorderer$Callback r0 = r8.a
            int r1 = r11.b
            java.lang.Object r5 = r13.c
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r0 = r0.obtainUpdateOp(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.b
            int r5 = r13.b
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.b = r5
            goto L41
        L2b:
            int r6 = r13.d
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.OpReorderer$Callback r4 = r8.a
            int r1 = r1 + r3
            java.lang.Object r3 = r13.c
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r4 = r4.obtainUpdateOp(r2, r1, r5, r3)
            int r1 = r13.d
            int r1 = r1 - r5
            r13.d = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.d
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.OpReorderer$Callback r11 = r8.a
            r11.recycleUpdateOp(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.OpReorderer.swapMoveUpdate(java.util.List, int, androidx.recyclerview.widget.AdapterHelper$UpdateOp, int, androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }
}
