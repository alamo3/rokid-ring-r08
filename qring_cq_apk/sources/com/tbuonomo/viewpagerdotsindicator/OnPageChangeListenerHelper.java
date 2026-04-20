package com.tbuonomo.viewpagerdotsindicator;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H ¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00048 X \u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/OnPageChangeListenerHelper;", "", "<init>", "()V", "", "position", "", "positionOffset", "", "onPageScrolled", "(IF)V", "selectedPosition", "nextPosition", "onPageScrolled$viewpagerdotsindicator_release", "(IIF)V", "resetPosition$viewpagerdotsindicator_release", "(I)V", "resetPosition", "a", "I", "lastLeftPosition", "b", "lastRightPosition", "getPageCount$viewpagerdotsindicator_release", "()I", "pageCount", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class OnPageChangeListenerHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int lastLeftPosition = -1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int lastRightPosition = -1;

    public abstract int getPageCount$viewpagerdotsindicator_release();

    public final void onPageScrolled(int position, float positionOffset) {
        float f = position + positionOffset;
        float pageCount$viewpagerdotsindicator_release = getPageCount$viewpagerdotsindicator_release() - 1;
        if (f == pageCount$viewpagerdotsindicator_release) {
            f = pageCount$viewpagerdotsindicator_release - 1.0E-4f;
        }
        int i = (int) f;
        int i2 = i + 1;
        if (i2 > pageCount$viewpagerdotsindicator_release || i < 0) {
            return;
        }
        onPageScrolled$viewpagerdotsindicator_release(i, i2, f % 1);
        int i3 = this.lastLeftPosition;
        if (i3 != -1) {
            if (i > i3) {
                Iterator<Integer> it = RangesKt.until(i3, i).iterator();
                while (it.hasNext()) {
                    resetPosition$viewpagerdotsindicator_release(((IntIterator) it).nextInt());
                }
            }
            int i4 = this.lastRightPosition;
            if (i2 < i4) {
                resetPosition$viewpagerdotsindicator_release(i4);
                Iterator<Integer> it2 = new IntRange(i + 2, this.lastRightPosition).iterator();
                while (it2.hasNext()) {
                    resetPosition$viewpagerdotsindicator_release(((IntIterator) it2).nextInt());
                }
            }
        }
        this.lastLeftPosition = i;
        this.lastRightPosition = i2;
    }

    public abstract void onPageScrolled$viewpagerdotsindicator_release(int selectedPosition, int nextPosition, float positionOffset);

    public abstract void resetPosition$viewpagerdotsindicator_release(int position);
}
