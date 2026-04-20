package androidx.core.view;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollingChild2 extends NestedScrollingChild {
    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean dispatchNestedFling(float f, float f2, boolean z);

    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean dispatchNestedPreFling(float f, float f2);

    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean dispatchNestedPreScroll(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2);

    boolean dispatchNestedPreScroll(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3);

    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr);

    boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5);

    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean hasNestedScrollingParent();

    boolean hasNestedScrollingParent(int i);

    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean isNestedScrollingEnabled();

    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ void setNestedScrollingEnabled(boolean z);

    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean startNestedScroll(int i);

    boolean startNestedScroll(int i, int i2);

    @Override // androidx.core.view.NestedScrollingChild
    /* synthetic */ void stopNestedScroll();

    void stopNestedScroll(int i);
}
