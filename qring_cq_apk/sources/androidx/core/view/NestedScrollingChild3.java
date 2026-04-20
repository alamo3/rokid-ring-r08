package androidx.core.view;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollingChild3 extends NestedScrollingChild2 {
    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean dispatchNestedFling(float f, float f2, boolean z);

    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean dispatchNestedPreFling(float f, float f2);

    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean dispatchNestedPreScroll(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2);

    @Override // androidx.core.view.NestedScrollingChild2
    /* synthetic */ boolean dispatchNestedPreScroll(int i, int i2, @Nullable int[] iArr, @Nullable int[] iArr2, int i3);

    void dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @NonNull int[] iArr2);

    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr);

    @Override // androidx.core.view.NestedScrollingChild2
    /* synthetic */ boolean dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5);

    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean hasNestedScrollingParent();

    @Override // androidx.core.view.NestedScrollingChild2
    /* synthetic */ boolean hasNestedScrollingParent(int i);

    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean isNestedScrollingEnabled();

    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ void setNestedScrollingEnabled(boolean z);

    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ boolean startNestedScroll(int i);

    @Override // androidx.core.view.NestedScrollingChild2
    /* synthetic */ boolean startNestedScroll(int i, int i2);

    @Override // androidx.core.view.NestedScrollingChild2, androidx.core.view.NestedScrollingChild
    /* synthetic */ void stopNestedScroll();

    @Override // androidx.core.view.NestedScrollingChild2
    /* synthetic */ void stopNestedScroll(int i);
}
