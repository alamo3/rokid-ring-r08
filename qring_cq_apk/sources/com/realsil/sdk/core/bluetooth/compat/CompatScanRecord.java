package com.realsil.sdk.core.bluetooth.compat;

import android.os.ParcelUuid;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.realsil.sdk.core.e.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class CompatScanRecord {
    public final int a;
    public final ArrayList b;
    public final ArrayList c;
    public final SparseArray d;
    public final Map e;
    public final int f;
    public final String g;
    public final byte[] h;

    public CompatScanRecord(ArrayList arrayList, ArrayList arrayList2, SparseArray sparseArray, Map map, int i, int i2, String str, byte[] bArr) {
        this.c = arrayList2;
        this.b = arrayList;
        this.d = sparseArray;
        this.e = map;
        this.g = str;
        this.a = i;
        this.f = i2;
        this.h = bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.realsil.sdk.core.bluetooth.compat.CompatScanRecord parseFromBytes(byte[] r16) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.core.bluetooth.compat.CompatScanRecord.parseFromBytes(byte[]):com.realsil.sdk.core.bluetooth.compat.CompatScanRecord");
    }

    public int getAdvertiseFlags() {
        return this.a;
    }

    public byte[] getBytes() {
        return this.h;
    }

    @Nullable
    public String getDeviceName() {
        return this.g;
    }

    public SparseArray<byte[]> getManufacturerSpecificData() {
        return this.d;
    }

    public Map<ParcelUuid, byte[]> getServiceData() {
        return this.e;
    }

    @NonNull
    public List<ParcelUuid> getServiceSolicitationUuids() {
        return this.c;
    }

    public List<ParcelUuid> getServiceUuids() {
        return this.b;
    }

    public int getTxPowerLevel() {
        return this.f;
    }

    public String toString() {
        return "ScanRecord [mAdvertiseFlags=" + this.a + ", mServiceUuids=" + this.b + ", mServiceSolicitationUuids=" + this.c + ", mManufacturerSpecificData=" + b.a(this.d) + ", mServiceData=" + b.a(this.e) + ", mTxPowerLevel=" + this.f + ", mDeviceName=" + this.g + "]";
    }

    @Nullable
    public byte[] getManufacturerSpecificData(int i) {
        SparseArray sparseArray = this.d;
        if (sparseArray == null) {
            return null;
        }
        return (byte[]) sparseArray.get(i);
    }

    @Nullable
    public byte[] getServiceData(ParcelUuid parcelUuid) {
        Map map;
        if (parcelUuid == null || (map = this.e) == null) {
            return null;
        }
        return (byte[]) map.get(parcelUuid);
    }
}
