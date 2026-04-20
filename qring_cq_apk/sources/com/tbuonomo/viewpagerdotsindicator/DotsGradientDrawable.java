package com.tbuonomo.viewpagerdotsindicator;

import android.graphics.drawable.GradientDrawable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/tbuonomo/viewpagerdotsindicator/DotsGradientDrawable;", "Landroid/graphics/drawable/GradientDrawable;", "<init>", "()V", "", "argb", "", "setColor", "(I)V", "<set-?>", "a", "I", "getCurrentColor", "()I", "currentColor", "viewpagerdotsindicator_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DotsGradientDrawable extends GradientDrawable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int currentColor;

    public final int getCurrentColor() {
        return this.currentColor;
    }

    @Override // android.graphics.drawable.GradientDrawable
    public void setColor(int argb) {
        super.setColor(argb);
        this.currentColor = argb;
    }
}
