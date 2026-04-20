package com.realsil.sdk.core.bluetooth.connection;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceConfigInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceConfigInfo> CREATOR = new Parcelable.Creator<DeviceConfigInfo>() { // from class: com.realsil.sdk.core.bluetooth.connection.DeviceConfigInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceConfigInfo createFromParcel(Parcel parcel) {
            return new DeviceConfigInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceConfigInfo[] newArray(int i) {
            return new DeviceConfigInfo[i];
        }
    };
    public int a;
    public int b;
    public int c;

    public DeviceConfigInfo() {
        this.a = 0;
        this.b = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getRxPhy() {
        return this.b;
    }

    public int getTxMtu() {
        return this.c;
    }

    public int getTxPhy() {
        return this.a;
    }

    public void setPhy(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public void setTxMtu(int i) {
        this.c = i;
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "PHY: txPhy=0x%02X, rxPhy=0x%02X, txMtu=%d\n", Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public DeviceConfigInfo(Parcel parcel) {
        this.a = 0;
        this.b = 0;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }
}
