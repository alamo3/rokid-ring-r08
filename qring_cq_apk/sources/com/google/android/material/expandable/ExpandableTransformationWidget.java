package com.google.android.material.expandable;

import androidx.annotation.IdRes;

/* JADX INFO: loaded from: classes2.dex */
public interface ExpandableTransformationWidget extends ExpandableWidget {
    @IdRes
    int getExpandedComponentIdHint();

    @Override // com.google.android.material.expandable.ExpandableWidget
    /* synthetic */ boolean isExpanded();

    @Override // com.google.android.material.expandable.ExpandableWidget
    /* synthetic */ boolean setExpanded(boolean z);

    void setExpandedComponentIdHint(@IdRes int i);
}
