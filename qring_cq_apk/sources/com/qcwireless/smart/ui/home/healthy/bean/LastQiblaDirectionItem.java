package com.qcwireless.smart.ui.home.healthy.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LastQiblaDirectionItem;", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "()V", "itemType", "", "getItemType", "()I", "normalizedAzimuth", "", "getNormalizedAzimuth", "()F", "setNormalizedAzimuth", "(F)V", "qiblaAngle", "getQiblaAngle", "setQiblaAngle", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LastQiblaDirectionItem implements MultiItemEntity {
    private float normalizedAzimuth;
    private float qiblaAngle;

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 18;
    }

    public final float getNormalizedAzimuth() {
        return this.normalizedAzimuth;
    }

    public final float getQiblaAngle() {
        return this.qiblaAngle;
    }

    public final void setNormalizedAzimuth(float f) {
        this.normalizedAzimuth = f;
    }

    public final void setQiblaAngle(float f) {
        this.qiblaAngle = f;
    }
}
