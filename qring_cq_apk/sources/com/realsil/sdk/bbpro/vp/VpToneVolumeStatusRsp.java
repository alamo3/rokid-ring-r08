package com.realsil.sdk.bbpro.vp;

import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class VpToneVolumeStatusRsp {
    public byte leftCurVolumeLevel;
    public int leftMaxVolumeLevel;
    public int leftMinVolumeLevel;
    public byte rightCurVolumeLevel;
    public int rightMaxVolumeLevel;
    public int rightMinVolumeLevel;
    public boolean rwsSyncEnabled;
    public boolean rwsSyncSupported;

    public VpToneVolumeStatusRsp(int i, int i2, byte b, int i3, int i4, byte b2, boolean z, boolean z2) {
        this.leftMinVolumeLevel = i;
        this.leftMaxVolumeLevel = i2;
        this.leftCurVolumeLevel = b;
        this.rightMinVolumeLevel = i3;
        this.rightMaxVolumeLevel = i4;
        this.rightCurVolumeLevel = b2;
        this.rwsSyncSupported = z;
        this.rwsSyncEnabled = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.realsil.sdk.bbpro.vp.VpToneVolumeStatusRsp parse(byte[] r13) {
        /*
            if (r13 == 0) goto L3f
            int r0 = r13.length
            r1 = 6
            if (r0 >= r1) goto L7
            goto L3f
        L7:
            r0 = 0
            r2 = r13[r0]
            r3 = 255(0xff, float:3.57E-43)
            r5 = r2 & 255(0xff, float:3.57E-43)
            r2 = 1
            r4 = r13[r2]
            r6 = r4 & 255(0xff, float:3.57E-43)
            r4 = 2
            r7 = r13[r4]
            r4 = 3
            r4 = r13[r4]
            r8 = r4 & 255(0xff, float:3.57E-43)
            r4 = 4
            r4 = r13[r4]
            r9 = r4 & 255(0xff, float:3.57E-43)
            r4 = 5
            r10 = r13[r4]
            int r4 = r13.length
            r11 = 7
            if (r4 < r11) goto L36
            r13 = r13[r1]
            r1 = r13 & 255(0xff, float:3.57E-43)
            if (r1 == r3) goto L36
            r13 = r13 & r2
            if (r13 != r2) goto L33
            r11 = r2
        L31:
            r12 = r11
            goto L38
        L33:
            r12 = r0
            r11 = r2
            goto L38
        L36:
            r11 = r0
            goto L31
        L38:
            com.realsil.sdk.bbpro.vp.VpToneVolumeStatusRsp r13 = new com.realsil.sdk.bbpro.vp.VpToneVolumeStatusRsp
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
        L3f:
            java.lang.String r13 = "invalid packet"
            com.realsil.sdk.core.logger.ZLogger.v(r13)
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.bbpro.vp.VpToneVolumeStatusRsp.parse(byte[]):com.realsil.sdk.bbpro.vp.VpToneVolumeStatusRsp");
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VpToneVolumeStatusRsp {");
        if (this.rwsSyncSupported) {
            sb.append(String.format("\n\trwsSyncEnabled=%b", Boolean.valueOf(this.rwsSyncEnabled)));
        } else {
            sb.append(String.format("\n\trwsSyncSupported=%b", Boolean.FALSE));
        }
        Locale locale = Locale.US;
        sb.append(String.format(locale, "\n\tL=%d/(%d~%d)", Byte.valueOf(this.leftCurVolumeLevel), Integer.valueOf(this.leftMinVolumeLevel), Integer.valueOf(this.leftMaxVolumeLevel)));
        sb.append(String.format(locale, "\n\tR=%d/(%d~%d)", Byte.valueOf(this.rightCurVolumeLevel), Integer.valueOf(this.rightMinVolumeLevel), Integer.valueOf(this.rightMaxVolumeLevel)));
        sb.append("\n}");
        return sb.toString();
    }

    public VpVolumeInfo toVpVolumeInfo() {
        return new VpVolumeInfo(this.leftMinVolumeLevel, this.leftMaxVolumeLevel, this.leftCurVolumeLevel, this.rightMinVolumeLevel, this.rightMaxVolumeLevel, this.rightCurVolumeLevel, this.rwsSyncSupported, this.rwsSyncEnabled);
    }
}
