package com.scwang.smart.refresh.layout.api;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;

/* JADX INFO: loaded from: classes4.dex */
public interface RefreshFooter extends RefreshComponent {
    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @NonNull
    /* synthetic */ SpinnerStyle getSpinnerStyle();

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @NonNull
    /* synthetic */ View getView();

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    /* synthetic */ boolean isSupportHorizontalDrag();

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    /* synthetic */ int onFinish(@NonNull RefreshLayout refreshLayout, boolean z);

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    /* synthetic */ void onHorizontalDrag(float f, int i, int i2);

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    /* synthetic */ void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2);

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    /* synthetic */ void onMoving(boolean z, float f, int i, int i2, int i3);

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    /* synthetic */ void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2);

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    /* synthetic */ void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2);

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent, com.scwang.smart.refresh.layout.listener.OnStateChangedListener, com.scwang.smart.refresh.layout.api.RefreshHeader
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    /* synthetic */ void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2);

    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    boolean setNoMoreData(boolean z);

    @Override // com.scwang.smart.refresh.layout.api.RefreshComponent
    @RestrictTo({RestrictTo.Scope.LIBRARY, RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.SUBCLASSES})
    /* synthetic */ void setPrimaryColors(@ColorInt int... iArr);
}
