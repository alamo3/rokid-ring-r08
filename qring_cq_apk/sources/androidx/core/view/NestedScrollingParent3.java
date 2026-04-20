package androidx.core.view;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollingParent3 extends NestedScrollingParent2 {
    /* synthetic */ int getNestedScrollAxes();

    /* synthetic */ boolean onNestedFling(@NonNull View view, float f, float f2, boolean z);

    /* synthetic */ boolean onNestedPreFling(@NonNull View view, float f, float f2);

    /* synthetic */ void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr);

    /* synthetic */ void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr, int i3);

    /* synthetic */ void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4);

    /* synthetic */ void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4, int i5);

    void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr);

    /* synthetic */ void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i);

    /* synthetic */ void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i, int i2);

    /* synthetic */ boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i);

    /* synthetic */ boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i, int i2);

    /* synthetic */ void onStopNestedScroll(@NonNull View view);

    /* synthetic */ void onStopNestedScroll(@NonNull View view, int i);
}
