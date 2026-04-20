package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;

/* JADX INFO: loaded from: classes.dex */
public final class Version {
    public static final Version[] h = buildVersions();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ECBlocks f;
    public final int g;

    public static final class ECB {
        public final int a;
        public final int b;

        public int getCount() {
            return this.a;
        }

        public int getDataCodewords() {
            return this.b;
        }

        private ECB(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private Version(int i, int i2, int i3, int i4, int i5, ECBlocks eCBlocks) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = eCBlocks;
        int eCCodewords = eCBlocks.getECCodewords();
        int count = 0;
        for (ECB ecb : eCBlocks.getECBlocks()) {
            count += ecb.getCount() * (ecb.getDataCodewords() + eCCodewords);
        }
        this.g = count;
    }

    private static Version[] buildVersions() {
        int i = 1;
        int i2 = 5;
        Version version = new Version(1, 10, 10, 8, 8, new ECBlocks(i2, new ECB(i, 3)));
        Version version2 = new Version(2, 12, 12, 10, 10, new ECBlocks(7, new ECB(i, i2)));
        Version version3 = new Version(3, 14, 14, 12, 12, new ECBlocks(10, new ECB(i, 8)));
        int i3 = 12;
        Version version4 = new Version(4, 16, 16, 14, 14, new ECBlocks(i3, new ECB(i, i3)));
        int i4 = 18;
        Version version5 = new Version(5, 18, 18, 16, 16, new ECBlocks(14, new ECB(i, i4)));
        Version version6 = new Version(6, 20, 20, 18, 18, new ECBlocks(i4, new ECB(i, 22)));
        Version version7 = new Version(7, 22, 22, 20, 20, new ECBlocks(20, new ECB(i, 30)));
        int i5 = 36;
        Version version8 = new Version(8, 24, 24, 22, 22, new ECBlocks(24, new ECB(i, i5)));
        Version version9 = new Version(9, 26, 26, 24, 24, new ECBlocks(28, new ECB(i, 44)));
        Version version10 = new Version(10, 32, 32, 14, 14, new ECBlocks(i5, new ECB(i, 62)));
        int i6 = 42;
        Version version11 = new Version(11, 36, 36, 16, 16, new ECBlocks(i6, new ECB(i, 86)));
        Version version12 = new Version(12, 40, 40, 18, 18, new ECBlocks(48, new ECB(i, 114)));
        int i7 = 56;
        Version version13 = new Version(13, 44, 44, 20, 20, new ECBlocks(i7, new ECB(i, GattError.GATT_DUP_REG)));
        Version version14 = new Version(14, 48, 48, 22, 22, new ECBlocks(68, new ECB(i, 174)));
        int i8 = 2;
        Version version15 = new Version(15, 52, 52, 24, 24, new ECBlocks(i6, new ECB(i8, 102)));
        Version version16 = new Version(16, 64, 64, 14, 14, new ECBlocks(i7, new ECB(i8, GattError.GATT_SERVICE_STARTED)));
        int i9 = 4;
        Version version17 = new Version(17, 72, 72, 16, 16, new ECBlocks(36, new ECB(i9, 92)));
        Version version18 = new Version(18, 80, 80, 18, 18, new ECBlocks(48, new ECB(i9, 114)));
        Version version19 = new Version(19, 88, 88, 20, 20, new ECBlocks(i7, new ECB(i9, GattError.GATT_DUP_REG)));
        Version version20 = new Version(20, 96, 96, 22, 22, new ECBlocks(68, new ECB(i9, 174)));
        int i10 = 6;
        Version version21 = new Version(21, 104, 104, 24, 24, new ECBlocks(i7, new ECB(i10, GattError.GATT_PENDING)));
        Version version22 = new Version(22, 120, 120, 18, 18, new ECBlocks(68, new ECB(i10, 175)));
        int i11 = 32;
        return new Version[]{version, version2, version3, version4, version5, version6, version7, version8, version9, version10, version11, version12, version13, version14, version15, version16, version17, version18, version19, version20, version21, version22, new Version(23, GattError.GATT_BUSY, GattError.GATT_BUSY, 20, 20, new ECBlocks(62, new ECB(8, 163))), new Version(24, GattError.GATT_DUP_REG, GattError.GATT_DUP_REG, 22, 22, new ECBlocks(62, new ECB(8, 156), new ECB(i8, 155))), new Version(25, 8, 18, 6, 16, new ECBlocks(7, new ECB(1, 5))), new Version(26, 8, 32, 6, 14, new ECBlocks(11, new ECB(1, 10))), new Version(27, 12, 26, 10, 24, new ECBlocks(14, new ECB(1, 16))), new Version(28, 12, 36, 10, 16, new ECBlocks(18, new ECB(1, 22))), new Version(29, 16, 36, 14, 16, new ECBlocks(24, new ECB(1, i11))), new Version(30, 16, 48, 14, 22, new ECBlocks(28, new ECB(1, 49))), new Version(31, 8, 48, 6, 22, new ECBlocks(15, new ECB(1, 18))), new Version(32, 8, 64, 6, 14, new ECBlocks(18, new ECB(1, 24))), new Version(33, 8, 80, 6, 18, new ECBlocks(22, new ECB(1, i11))), new Version(34, 8, 96, 6, 22, new ECBlocks(28, new ECB(1, 38))), new Version(35, 8, 120, 6, 18, new ECBlocks(i11, new ECB(1, 49))), new Version(36, 8, GattError.GATT_DUP_REG, 6, 22, new ECBlocks(36, new ECB(1, 63))), new Version(37, 12, 64, 10, 14, new ECBlocks(27, new ECB(1, 43))), new Version(38, 12, 88, 10, 20, new ECBlocks(36, new ECB(1, 64))), new Version(39, 16, 64, 14, 14, new ECBlocks(36, new ECB(1, 62))), new Version(40, 20, 36, 18, 16, new ECBlocks(28, new ECB(1, 44))), new Version(41, 20, 44, 18, 20, new ECBlocks(34, new ECB(1, i7))), new Version(42, 20, 64, 18, 14, new ECBlocks(42, new ECB(1, 84))), new Version(43, 22, 48, 20, 22, new ECBlocks(38, new ECB(1, 72))), new Version(44, 24, 48, 22, 22, new ECBlocks(41, new ECB(1, 80))), new Version(45, 24, 64, 22, 14, new ECBlocks(46, new ECB(1, 108))), new Version(46, 26, 40, 24, 18, new ECBlocks(38, new ECB(1, 70))), new Version(47, 26, 48, 24, 22, new ECBlocks(42, new ECB(1, 90))), new Version(48, 26, 64, 24, 14, new ECBlocks(50, new ECB(1, 118)))};
    }

    public static Version getVersionForDimensions(int i, int i2) throws FormatException {
        if ((i & 1) != 0 || (i2 & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        for (Version version : h) {
            if (version.b == i && version.c == i2) {
                return version;
            }
        }
        throw FormatException.getFormatInstance();
    }

    public int getDataRegionSizeColumns() {
        return this.e;
    }

    public int getDataRegionSizeRows() {
        return this.d;
    }

    public ECBlocks getECBlocks() {
        return this.f;
    }

    public int getSymbolSizeColumns() {
        return this.c;
    }

    public int getSymbolSizeRows() {
        return this.b;
    }

    public int getTotalCodewords() {
        return this.g;
    }

    public int getVersionNumber() {
        return this.a;
    }

    public String toString() {
        return String.valueOf(this.a);
    }

    public static final class ECBlocks {
        public final int a;
        public final ECB[] b;

        public ECB[] getECBlocks() {
            return this.b;
        }

        public int getECCodewords() {
            return this.a;
        }

        private ECBlocks(int i, ECB ecb) {
            this.a = i;
            this.b = new ECB[]{ecb};
        }

        private ECBlocks(int i, ECB ecb, ECB ecb2) {
            this.a = i;
            this.b = new ECB[]{ecb, ecb2};
        }
    }
}
