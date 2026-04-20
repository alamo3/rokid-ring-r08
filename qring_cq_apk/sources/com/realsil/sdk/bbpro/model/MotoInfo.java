package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class MotoInfo implements Parcelable {
    public static final Parcelable.Creator<MotoInfo> CREATOR = new Parcelable.Creator<MotoInfo>() { // from class: com.realsil.sdk.bbpro.model.MotoInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotoInfo createFromParcel(Parcel parcel) {
            return new MotoInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotoInfo[] newArray(int i) {
            return new MotoInfo[i];
        }
    };
    public static final byte MOTOR_STATUS_DISABLE = 0;
    public static final byte MOTOR_STATUS_ENABLE = 1;
    public byte a;
    public byte b;
    public byte c;
    public int d;
    public int e;
    public int f;

    public MotoInfo() {
        this.a = (byte) 0;
        this.b = (byte) 0;
        this.c = (byte) 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getMotorStatus() {
        return this.b;
    }

    public int getVibrateCount() {
        return this.f;
    }

    public int getVibrateOffTime() {
        return this.e;
    }

    public int getVibrateOnTime() {
        return this.d;
    }

    public byte getVibrationStatus() {
        return this.c;
    }

    public boolean isFeatureSupported() {
        return this.a == 1;
    }

    public void setMotorFeature(byte b) {
        this.a = b;
    }

    public void setMotorStatus(byte b) {
        this.b = b;
    }

    public void setVibrateCount(int i) {
        this.f = i;
    }

    public void setVibrateOffTime(int i) {
        this.e = i;
    }

    public void setVibrateOnTime(int i) {
        this.d = i;
    }

    public void setVibrationStatus(byte b) {
        this.c = b;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MotoInfo {");
        Locale locale = Locale.US;
        sb.append(String.format(locale, "\n\tsupported=%b", Boolean.valueOf(isFeatureSupported())));
        if (isFeatureSupported()) {
            sb.append(String.format(locale, "\n\tmotorStatus=%d, vibrationStatus=%d", Byte.valueOf(this.b), Byte.valueOf(this.c)));
            sb.append(String.format(locale, "\n\tvibrateOnTime=%d, vibrateOffTime=%d, vibrateCount=%d", Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f)));
        }
        sb.append("\n}");
        return sb.toString();
    }

    public boolean updateParameters(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        int i = ((bArr[0] & 255) | (bArr[1] << 8)) & 65535;
        int i2 = 65535 & ((bArr[3] << 8) | (bArr[2] & 255));
        setVibrateOnTime(i);
        setVibrateOffTime(i2);
        setVibrateCount(bArr[4] & 255);
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a);
        parcel.writeByte(this.b);
        parcel.writeByte(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
    }

    public MotoInfo(Parcel parcel) {
        this.a = (byte) 0;
        this.b = (byte) 0;
        this.c = (byte) 0;
        this.a = parcel.readByte();
        this.b = parcel.readByte();
        this.c = parcel.readByte();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
    }
}
