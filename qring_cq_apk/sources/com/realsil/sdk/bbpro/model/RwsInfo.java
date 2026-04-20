package com.realsil.sdk.bbpro.model;

import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class RwsInfo {
    public int caseBatteryValue;
    public boolean isRws;
    public int leftBatteryValue;
    public boolean leftConnected;
    public int rightBatteryValue;
    public boolean rightConnected;
    public int activeBud = 1;
    public byte leftActiveChannel = 0;
    public byte rightActiveChannel = 0;
    public boolean caseBatterySupported = false;

    public int getActiveBatteryValue() {
        if (this.isRws && this.activeBud != 1) {
            return this.rightBatteryValue;
        }
        return this.leftBatteryValue;
    }

    public boolean isRwsEngaged() {
        return this.isRws && this.leftConnected && this.rightConnected;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RwsInfo {");
        Locale locale = Locale.US;
        sb.append(String.format(locale, "isRws=%b, activeBud=%d", Boolean.valueOf(this.isRws), Integer.valueOf(this.activeBud)));
        if (this.isRws) {
            sb.append(String.format(locale, "\n\tL: connected=%b, channel=%d, battery=%d\n\tR: connected=%b, channel=%d, battery=%d", Boolean.valueOf(this.leftConnected), Byte.valueOf(this.leftActiveChannel), Integer.valueOf(this.leftBatteryValue), Boolean.valueOf(this.rightConnected), Byte.valueOf(this.rightActiveChannel), Integer.valueOf(this.rightBatteryValue)));
        } else {
            sb.append(String.format(locale, "\n\tconnected=%b, channel=%d, battery=%d", Boolean.valueOf(this.leftConnected), Byte.valueOf(this.leftActiveChannel), Integer.valueOf(this.leftBatteryValue)));
        }
        if (this.caseBatterySupported) {
            sb.append(String.format(locale, "\n\tcaseBatteryValue=%d", Integer.valueOf(this.caseBatteryValue)));
        }
        sb.append("\n}");
        return sb.toString();
    }
}
