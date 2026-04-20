package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
interface ViewGroupOverlayImpl extends ViewOverlayImpl {
    @Override // androidx.transition.ViewOverlayImpl
    /* synthetic */ void add(@NonNull Drawable drawable);

    void add(@NonNull View view);

    @Override // androidx.transition.ViewOverlayImpl
    /* synthetic */ void remove(@NonNull Drawable drawable);

    void remove(@NonNull View view);
}
