package com.qcwireless.smart.ui.base.bean.device;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003Jm\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u00102\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016¨\u00067"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/device/OneKeySupport;", "", "mac", "", "supportBloodOxygen", "", "supportBloodPressure", "supportFeature", "supportTemp", "supportManualHeart", "supportECard", "supportLocation", "supportPressure", "supportHrv", "(Ljava/lang/String;ZZZZZZZZZ)V", "getMac", "()Ljava/lang/String;", "setMac", "(Ljava/lang/String;)V", "getSupportBloodOxygen", "()Z", "setSupportBloodOxygen", "(Z)V", "getSupportBloodPressure", "setSupportBloodPressure", "getSupportECard", "setSupportECard", "getSupportFeature", "setSupportFeature", "getSupportHrv", "setSupportHrv", "getSupportLocation", "setSupportLocation", "getSupportManualHeart", "setSupportManualHeart", "getSupportPressure", "setSupportPressure", "getSupportTemp", "setSupportTemp", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class OneKeySupport {

    @NotNull
    private String mac;
    private boolean supportBloodOxygen;
    private boolean supportBloodPressure;
    private boolean supportECard;
    private boolean supportFeature;
    private boolean supportHrv;
    private boolean supportLocation;
    private boolean supportManualHeart;
    private boolean supportPressure;
    private boolean supportTemp;

    public OneKeySupport(@NotNull String mac, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.mac = mac;
        this.supportBloodOxygen = z;
        this.supportBloodPressure = z2;
        this.supportFeature = z3;
        this.supportTemp = z4;
        this.supportManualHeart = z5;
        this.supportECard = z6;
        this.supportLocation = z7;
        this.supportPressure = z8;
        this.supportHrv = z9;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getSupportHrv() {
        return this.supportHrv;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSupportBloodOxygen() {
        return this.supportBloodOxygen;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSupportBloodPressure() {
        return this.supportBloodPressure;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSupportFeature() {
        return this.supportFeature;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSupportTemp() {
        return this.supportTemp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSupportManualHeart() {
        return this.supportManualHeart;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSupportECard() {
        return this.supportECard;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSupportLocation() {
        return this.supportLocation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getSupportPressure() {
        return this.supportPressure;
    }

    @NotNull
    public final OneKeySupport copy(@NotNull String mac, boolean supportBloodOxygen, boolean supportBloodPressure, boolean supportFeature, boolean supportTemp, boolean supportManualHeart, boolean supportECard, boolean supportLocation, boolean supportPressure, boolean supportHrv) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return new OneKeySupport(mac, supportBloodOxygen, supportBloodPressure, supportFeature, supportTemp, supportManualHeart, supportECard, supportLocation, supportPressure, supportHrv);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeySupport)) {
            return false;
        }
        OneKeySupport oneKeySupport = (OneKeySupport) other;
        return Intrinsics.areEqual(this.mac, oneKeySupport.mac) && this.supportBloodOxygen == oneKeySupport.supportBloodOxygen && this.supportBloodPressure == oneKeySupport.supportBloodPressure && this.supportFeature == oneKeySupport.supportFeature && this.supportTemp == oneKeySupport.supportTemp && this.supportManualHeart == oneKeySupport.supportManualHeart && this.supportECard == oneKeySupport.supportECard && this.supportLocation == oneKeySupport.supportLocation && this.supportPressure == oneKeySupport.supportPressure && this.supportHrv == oneKeySupport.supportHrv;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public final boolean getSupportBloodOxygen() {
        return this.supportBloodOxygen;
    }

    public final boolean getSupportBloodPressure() {
        return this.supportBloodPressure;
    }

    public final boolean getSupportECard() {
        return this.supportECard;
    }

    public final boolean getSupportFeature() {
        return this.supportFeature;
    }

    public final boolean getSupportHrv() {
        return this.supportHrv;
    }

    public final boolean getSupportLocation() {
        return this.supportLocation;
    }

    public final boolean getSupportManualHeart() {
        return this.supportManualHeart;
    }

    public final boolean getSupportPressure() {
        return this.supportPressure;
    }

    public final boolean getSupportTemp() {
        return this.supportTemp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = this.mac.hashCode() * 31;
        boolean z = this.supportBloodOxygen;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.supportBloodPressure;
        ?? r12 = z2;
        if (z2) {
            r12 = 1;
        }
        int i2 = (i + r12) * 31;
        boolean z3 = this.supportFeature;
        ?? r13 = z3;
        if (z3) {
            r13 = 1;
        }
        int i3 = (i2 + r13) * 31;
        boolean z4 = this.supportTemp;
        ?? r14 = z4;
        if (z4) {
            r14 = 1;
        }
        int i4 = (i3 + r14) * 31;
        boolean z5 = this.supportManualHeart;
        ?? r15 = z5;
        if (z5) {
            r15 = 1;
        }
        int i5 = (i4 + r15) * 31;
        boolean z6 = this.supportECard;
        ?? r16 = z6;
        if (z6) {
            r16 = 1;
        }
        int i6 = (i5 + r16) * 31;
        boolean z7 = this.supportLocation;
        ?? r17 = z7;
        if (z7) {
            r17 = 1;
        }
        int i7 = (i6 + r17) * 31;
        boolean z8 = this.supportPressure;
        ?? r18 = z8;
        if (z8) {
            r18 = 1;
        }
        int i8 = (i7 + r18) * 31;
        boolean z9 = this.supportHrv;
        return i8 + (z9 ? 1 : z9);
    }

    public final void setMac(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mac = str;
    }

    public final void setSupportBloodOxygen(boolean z) {
        this.supportBloodOxygen = z;
    }

    public final void setSupportBloodPressure(boolean z) {
        this.supportBloodPressure = z;
    }

    public final void setSupportECard(boolean z) {
        this.supportECard = z;
    }

    public final void setSupportFeature(boolean z) {
        this.supportFeature = z;
    }

    public final void setSupportHrv(boolean z) {
        this.supportHrv = z;
    }

    public final void setSupportLocation(boolean z) {
        this.supportLocation = z;
    }

    public final void setSupportManualHeart(boolean z) {
        this.supportManualHeart = z;
    }

    public final void setSupportPressure(boolean z) {
        this.supportPressure = z;
    }

    public final void setSupportTemp(boolean z) {
        this.supportTemp = z;
    }

    @NotNull
    public String toString() {
        return "OneKeySupport(mac=" + this.mac + ", supportBloodOxygen=" + this.supportBloodOxygen + ", supportBloodPressure=" + this.supportBloodPressure + ", supportFeature=" + this.supportFeature + ", supportTemp=" + this.supportTemp + ", supportManualHeart=" + this.supportManualHeart + ", supportECard=" + this.supportECard + ", supportLocation=" + this.supportLocation + ", supportPressure=" + this.supportPressure + ", supportHrv=" + this.supportHrv + ")";
    }
}
