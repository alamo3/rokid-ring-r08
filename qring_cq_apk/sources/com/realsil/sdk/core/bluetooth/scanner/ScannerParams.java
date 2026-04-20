package com.realsil.sdk.core.bluetooth.scanner;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.realsil.sdk.core.bluetooth.compat.BluetoothUuidCompat;
import com.realsil.sdk.core.bluetooth.scanner.DispatcherFilter;
import com.realsil.sdk.core.bluetooth.scanner.compat.CompatScanFilter;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class ScannerParams implements Parcelable {
    public static final Parcelable.Creator<ScannerParams> CREATOR = new Parcelable.Creator<ScannerParams>() { // from class: com.realsil.sdk.core.bluetooth.scanner.ScannerParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScannerParams createFromParcel(Parcel parcel) {
            return new ScannerParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScannerParams[] newArray(int i) {
            return new ScannerParams[i];
        }
    };
    public static final long EXPIRATION_TIMEOUT = 10000;
    public static final int SCAN_MECHANISM_ALL = 0;
    public static final int SCAN_MECHANISM_FILTER_ONE = 1;
    public static final int SCAN_MODE_DUAL = 0;
    public static final int SCAN_MODE_GATT = 17;
    public static final int SCAN_MODE_GATT_STRICT = 18;
    public static final int SCAN_MODE_NA = 0;
    public static final int SCAN_MODE_SPP = 32;
    public static final int SCAN_MODE_SPP_STRICT = 33;
    public int a;
    public int b;
    public String c;
    public boolean d;
    public boolean e;
    public String f;
    public int g;
    public long h;
    public boolean i;
    public long j;
    public boolean k;
    public int l;
    public boolean m;
    public int n;
    public int o;
    public List p;
    public List q;
    public boolean r;
    public boolean s;
    public long t;

    public ScannerParams() {
        this(0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddressFilter() {
        return this.f;
    }

    public long getAutoScanDelay() {
        return this.j;
    }

    public List<DispatcherFilter> getDispatchFilters() {
        return this.q;
    }

    public long getExpirationTimeout() {
        return this.t;
    }

    public int getFilterProfile() {
        return this.n;
    }

    public int getMajorDeviceClass() {
        return this.o;
    }

    public String getNameFilter() {
        return this.c;
    }

    public int getPhy() {
        return this.l;
    }

    public int getRssiFilter() {
        return this.g;
    }

    public List<CompatScanFilter> getScanFilters() {
        return this.p;
    }

    public int getScanMechanism() {
        return this.b;
    }

    public int getScanMode() {
        return this.a;
    }

    public long getScanPeriod() {
        return this.h;
    }

    public boolean isAutoDiscovery() {
        return this.i;
    }

    public boolean isConnectable() {
        return this.m;
    }

    public boolean isDuplicateCheckEnabled() {
        return this.r;
    }

    public boolean isExpirationCheckEnabled() {
        return this.s;
    }

    public boolean isNameFuzzyMatchEnable() {
        return this.d;
    }

    public boolean isNameNullable() {
        return this.e;
    }

    public boolean isReusePairedDeviceEnabled() {
        return this.k;
    }

    public void setAddressFilter(String str) {
        this.f = str;
    }

    public void setAutoDiscovery(boolean z) {
        this.i = z;
    }

    public void setAutoScanDelay(long j) {
        this.j = j;
    }

    public void setConnectable(boolean z) {
        this.m = z;
    }

    public void setDispatchFilters(List<DispatcherFilter> list) {
        this.q = list;
    }

    public void setDuplicateCheckEnabled(boolean z) {
        this.r = z;
    }

    public void setExpirationCheckEnabled(boolean z) {
        this.s = z;
    }

    public void setExpirationTimeout(long j) {
        this.t = j;
    }

    @Deprecated
    public void setFilterProfile(int i) {
        this.n = i;
        if (1 == i) {
            DispatcherFilter dispatcherFilterBuild = new DispatcherFilter.Builder().setFilterUuids(BluetoothUuidCompat.HEADSET_PROFILE_UUIDS).build();
            if (this.q == null) {
                this.q = new ArrayList();
            }
            this.q.add(dispatcherFilterBuild);
            setDispatchFilters(this.q);
            this.o = EqConstants.CodeIndex.REALTIME_EQ_2;
        }
    }

    @Deprecated
    public void setFilterUuids(ParcelUuid[] parcelUuidArr) {
        DispatcherFilter dispatcherFilterBuild = new DispatcherFilter.Builder().setFilterUuids(parcelUuidArr).build();
        if (this.q == null) {
            this.q = new ArrayList();
        }
        this.q.add(dispatcherFilterBuild);
        setDispatchFilters(this.q);
    }

    public void setMajorDeviceClass(int i) {
        this.o = i;
    }

    public void setNameFilter(String str) {
        this.c = str;
    }

    public void setNameFuzzyMatchEnable(boolean z) {
        this.d = z;
    }

    public void setNameNullable(boolean z) {
        this.e = z;
    }

    public void setPhy(int i) {
        this.l = i;
    }

    public void setReusePairedDeviceEnabled(boolean z) {
        this.k = z;
    }

    public void setRssiFilter(int i) {
        this.g = i;
    }

    public void setScanFilters(List<CompatScanFilter> list) {
        this.p = list;
    }

    public void setScanMechanism(int i) {
        this.b = i;
    }

    public void setScanMode(int i) {
        this.a = i;
    }

    public void setScanPeriod(long j) {
        this.h = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ScannerParams {");
        Locale locale = Locale.US;
        sb.append("\n\tscanMode:" + this.a + ",scanMechanism:" + this.b + ",scanPeriod=" + this.h + "(ms)");
        sb.append(String.format(locale, "\n\tmajorDeviceClass=0x%04X,filterProfile=%d, connectable=%b", Integer.valueOf(this.o), Integer.valueOf(this.n), Boolean.valueOf(this.m)));
        sb.append("\n\tnameFilter:" + this.c + ",fuzzyMatchEnable=" + this.d + ",nullable=" + this.e);
        sb.append("\n\tautoDiscovery:" + this.i + ",autoScanDelay=" + this.j);
        int i = this.g;
        StringBuilder sb2 = new StringBuilder("\n\trssiFilter=");
        sb2.append(i);
        sb.append(sb2.toString());
        List list = this.q;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ZLogger.v(((DispatcherFilter) it.next()).toString());
            }
        }
        sb.append("\n}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeLong(this.h);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.j);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.l);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
        parcel.writeTypedList(this.p);
        parcel.writeTypedList(this.q);
        parcel.writeByte(this.r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.t);
    }

    public ScannerParams(int i) {
        this.a = 0;
        this.b = 0;
        this.c = "";
        this.d = false;
        this.e = true;
        this.g = ExtendedBluetoothDevice.NO_RSSI;
        this.h = 10000L;
        this.j = 6000L;
        this.k = true;
        this.l = 255;
        this.m = true;
        this.o = 7936;
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = false;
        this.s = false;
        this.t = 10000L;
        this.a = i;
        if (i == 17 || i == 18) {
            this.h = 60000L;
        } else {
            this.h = 15000L;
        }
        this.i = false;
        this.b = 0;
    }

    public ScannerParams(Parcel parcel) {
        this.a = 0;
        this.b = 0;
        this.c = "";
        this.d = false;
        this.e = true;
        this.g = ExtendedBluetoothDevice.NO_RSSI;
        this.h = 10000L;
        this.j = 6000L;
        this.k = true;
        this.l = 255;
        this.m = true;
        this.o = 7936;
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = false;
        this.s = false;
        this.t = 10000L;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.d = parcel.readByte() != 0;
        this.e = parcel.readByte() != 0;
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readLong();
        this.i = parcel.readByte() != 0;
        this.j = parcel.readLong();
        this.k = parcel.readByte() != 0;
        this.l = parcel.readInt();
        this.m = parcel.readByte() != 0;
        this.n = parcel.readInt();
        this.o = parcel.readInt();
        this.p = parcel.createTypedArrayList(CompatScanFilter.CREATOR);
        this.q = parcel.createTypedArrayList(DispatcherFilter.CREATOR);
        this.r = parcel.readByte() != 0;
        this.s = parcel.readByte() != 0;
        this.t = parcel.readLong();
    }
}
