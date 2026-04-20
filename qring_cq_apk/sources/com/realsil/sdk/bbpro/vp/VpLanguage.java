package com.realsil.sdk.bbpro.vp;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class VpLanguage implements Parcelable {
    public static final byte CHINESE = 2;
    public static final Parcelable.Creator<VpLanguage> CREATOR = new a();
    public static final byte ENGLISH = 1;
    public static final byte FIT_SYSTEM = 0;
    public static final byte FRANCH = 3;
    public static final byte PORTUGUESE = 4;
    public byte a;
    public byte b;
    public byte c;

    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VpLanguage createFromParcel(Parcel parcel) {
            return new VpLanguage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VpLanguage[] newArray(int i) {
            return new VpLanguage[i];
        }
    }

    public VpLanguage() {
        this.a = (byte) 0;
        this.b = (byte) 0;
        this.c = (byte) 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getAppCurrentLanguage() {
        return this.c;
    }

    public byte getDspCurrentLanguage() {
        return this.b;
    }

    public byte getDspSupportedLanguage() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return "VpLanguage {" + String.format("\n\tactive=0x%02X(=0x%02X), supported=0x%02X\n", Byte.valueOf(this.b), Byte.valueOf(this.c), Byte.valueOf(this.a)) + "\n}";
    }

    public void updatePromptLanguage(int i, b bVar) {
        this.b = bVar.a();
        this.a = bVar.b();
        this.c = com.realsil.sdk.bbpro.l.a.b(i, bVar.a());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a);
        parcel.writeByte(this.b);
        parcel.writeByte(this.c);
    }

    public VpLanguage(Parcel parcel) {
        this.a = (byte) 0;
        this.b = (byte) 0;
        this.c = (byte) 0;
        this.a = parcel.readByte();
        this.b = parcel.readByte();
        this.c = parcel.readByte();
    }
}
