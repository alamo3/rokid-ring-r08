package com.realsil.sdk.core.bluetooth.connection.le;

import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class GattConnParams {
    public static final int ATT_MTU_SIZE_BLE = 256;
    public static final int GATT_MAX_MTU_SIZE = 517;
    public static final int MAX_RECONNECT_TIMES = 2;
    public static final int MIN_ATT_MTU_SIZE_BR_EDR = 48;
    public static final int MIN_ATT_MTU_SIZE_LE = 20;
    public static final int PHY_HIGH_SPEED = 1;
    public static final int PHY_LONG_RANGE_X2 = 2;
    public static final int PHY_LONG_RANGE_X4 = 3;
    public static final int PHY_NORMAL = 0;
    public static final int TRANSPORT_AUTO = 0;
    public static final int TRANSPORT_BREDR = 1;
    public static final int TRANSPORT_LE = 2;
    public final String a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public int phyLevel;

    public static class Builder {
        public String a;
        public boolean b;
        public boolean d;
        public boolean g;
        public int c = 2;
        public int e = 1;
        public int f = 2;
        public boolean h = true;
        public boolean i = true;
        public int j = 20;
        public boolean k = false;
        public int phyLevel = 0;
        public boolean l = false;
        public boolean m = false;

        public Builder a2dp(boolean z) {
            this.l = z;
            return this;
        }

        public Builder address(String str) {
            this.a = str;
            return this;
        }

        public GattConnParams build() {
            return new GattConnParams(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.phyLevel, this.l, this.m);
        }

        @Deprecated
        public Builder createBond(boolean z) {
            this.b = z;
            return this;
        }

        public Builder hfp(boolean z) {
            this.m = z;
            return this;
        }

        public Builder hid(boolean z) {
            this.d = z;
            return this;
        }

        public Builder ignoreEnableNotificationResponse(boolean z) {
            this.h = z;
            return this;
        }

        public Builder phy(boolean z, int i) {
            this.k = z;
            this.phyLevel = i;
            return this;
        }

        public Builder reconnectTimes(int i) {
            this.e = i;
            return this;
        }

        public Builder refreshCache(boolean z) {
            this.g = z;
            return this;
        }

        public Builder requestMtu(boolean z) {
            this.i = z;
            return this;
        }

        public Builder transport(int i) {
            this.f = i;
            return this;
        }

        public Builder createBond(boolean z, int i) {
            this.b = z;
            this.c = i;
            return this;
        }

        public Builder requestMtu(boolean z, int i) {
            this.i = z;
            this.j = i;
            return this;
        }
    }

    public GattConnParams(String str, boolean z, int i, boolean z2, int i2, int i3, boolean z3, boolean z4, boolean z5, int i4, boolean z6, int i5, boolean z7, boolean z8) {
        this.a = str;
        this.b = z;
        this.c = i;
        this.d = z2;
        this.e = i2;
        this.f = i3;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = i4;
        this.k = z6;
        this.phyLevel = i5;
        this.l = z7;
        this.m = z8;
    }

    public String getAddress() {
        return this.a;
    }

    public int getBondTransport() {
        return this.c;
    }

    public int getConnectionTransport() {
        return this.f;
    }

    public int getDefaultMtuSize() {
        return this.j;
    }

    public int getReconnectTimes() {
        return this.e;
    }

    public boolean ignoreEnableNotificationResponse() {
        return this.h;
    }

    public boolean isA2dpEnabled() {
        return this.l;
    }

    public boolean isCreateBond() {
        return this.b;
    }

    public boolean isHfpEnabled() {
        return this.m;
    }

    public boolean isHid() {
        return this.d;
    }

    public boolean isIgnoreEnableNotificationResponse() {
        return this.h;
    }

    public boolean isPhyEnabled() {
        return this.k;
    }

    public boolean isRefreshCache() {
        return this.g;
    }

    public boolean isRequestMtuEnabled() {
        return this.i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GattConnParams {");
        sb.append("\n\taddress=" + BluetoothHelper.formatAddress(this.a, true) + ", isHid=" + this.d + ", a2dp=" + this.l + ", hfp=" + this.m);
        Locale locale = Locale.US;
        boolean z = this.b;
        int i = this.c;
        StringBuilder sb2 = new StringBuilder("\n\tcreateBond=");
        sb2.append(z);
        sb2.append(",transport=");
        sb2.append(i);
        sb.append(sb2.toString());
        sb.append("\n\tmtu=" + this.i + "(" + this.j + ")");
        boolean z2 = this.k;
        StringBuilder sb3 = new StringBuilder("\n\tphy=");
        sb3.append(z2);
        sb.append(sb3.toString());
        sb.append("\n\tconnectionTransport=" + this.f);
        sb.append("\n\trefreshCache=" + this.g);
        sb.append("\n\treconnectTimes=" + this.e);
        sb.append("\n}");
        return sb.toString();
    }
}
