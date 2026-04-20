package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.e.a;
import com.realsil.sdk.bbpro.e.b;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class GamingModeInfo implements Parcelable {
    public static final Parcelable.Creator<GamingModeInfo> CREATOR = new Parcelable.Creator<GamingModeInfo>() { // from class: com.realsil.sdk.bbpro.model.GamingModeInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GamingModeInfo createFromParcel(Parcel parcel) {
            return new GamingModeInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GamingModeInfo[] newArray(int i) {
            return new GamingModeInfo[i];
        }
    };
    public boolean a;
    public int b;
    public int c;
    public int d;

    public GamingModeInfo() {
        this.a = false;
        this.b = 0;
        this.c = -1;
        this.d = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCurrentLatencyLevel() {
        return this.d;
    }

    public int getLatencyValue() {
        return this.b;
    }

    public int getMaxLatencyLevel() {
        return this.c;
    }

    public boolean isGamingModeEnabled() {
        return this.a;
    }

    public void setGamingModeEnabled(boolean z) {
        this.a = z;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("GamingModeInfo {");
        sb.append("\n\tenabled=" + this.a);
        if (this.a) {
            Locale locale = Locale.US;
            sb.append(String.format(locale, "\n\tlatencyValue=%d", Integer.valueOf(this.b)));
            sb.append(String.format(locale, "\n\tlatencyLevel=%d/%d", Integer.valueOf(this.d), Integer.valueOf(this.c)));
        }
        sb.append("\n}");
        return sb.toString();
    }

    public void updateLowLatencyInfo(@NonNull a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
    }

    public void updateLowLatencyLevelReport(@NonNull b bVar) {
        this.b = bVar.b;
        this.d = bVar.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }

    public GamingModeInfo(Parcel parcel) {
        this.a = false;
        this.b = 0;
        this.c = -1;
        this.d = -1;
        this.a = parcel.readByte() != 0;
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
    }
}
