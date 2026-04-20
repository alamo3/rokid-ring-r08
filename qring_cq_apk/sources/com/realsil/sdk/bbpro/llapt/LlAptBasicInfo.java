package com.realsil.sdk.bbpro.llapt;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class LlAptBasicInfo implements Parcelable {
    public static final Parcelable.Creator<LlAptBasicInfo> CREATOR = new a();
    public static final byte INVALID_GROUP_INDEX = -1;
    public static final byte INVALID_SCENARIO = -1;
    public static final byte LLAPT_SCENARIO_INACTIVE = -1;
    public static final byte LLAPT_SCENARIO_UNUSED = -2;
    public byte a;
    public byte b;
    public int c;
    public int d;
    public byte[] e;
    public byte[] f;

    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LlAptBasicInfo createFromParcel(Parcel parcel) {
            return new LlAptBasicInfo(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LlAptBasicInfo[] newArray(int i) {
            return new LlAptBasicInfo[i];
        }
    }

    public /* synthetic */ LlAptBasicInfo(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static LlAptBasicInfo builder(byte[] bArr) {
        if (bArr.length < 4) {
            return null;
        }
        byte b = bArr[0];
        byte b2 = bArr[1];
        int i = bArr[2] & 255;
        int i2 = bArr[3] & 255;
        byte[] bArr2 = new byte[i2];
        byte[] bArr3 = new byte[i2];
        if (i2 > 0) {
            System.arraycopy(bArr, 4, bArr2, 0, i2);
            int i3 = i2 + 4;
            if (i3 + i2 <= bArr.length) {
                System.arraycopy(bArr, i3, bArr3, 0, i2);
            } else {
                Arrays.fill(bArr3, (byte) 1);
            }
        }
        return new LlAptBasicInfo(b, b2, i, i2, bArr2, bArr3);
    }

    public final void a() {
        byte[] bArr = this.e;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        int i = 0;
        int i2 = -1;
        int i3 = -1;
        for (byte b : bArr) {
            if (b != -1) {
                if (b == -2) {
                    i++;
                } else {
                    if (i2 < 0) {
                        i2 = i;
                    }
                    i3 = i;
                    i++;
                }
            }
        }
        int i4 = this.c;
        if (i4 < i2 || i4 > i3) {
            this.c = i2;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActiveGroupIndex() {
        return this.c;
    }

    public byte getActiveScenario(int i) {
        byte[] bArr = this.e;
        if (bArr != null && i >= 0 && i <= bArr.length) {
            int i2 = 0;
            for (byte b : bArr) {
                if (b != -1) {
                    if (i2 == i) {
                        return b;
                    }
                    i2++;
                }
            }
        }
        return (byte) -1;
    }

    public int getGroupNum() {
        return this.d;
    }

    public byte[] getGroupPermission() {
        return this.f;
    }

    public byte[] getGroupScenario() {
        return this.e;
    }

    public byte getScenario(int i) {
        byte[] bArr = this.e;
        if (bArr != null && i >= 0 && i <= bArr.length) {
            return bArr[i];
        }
        return (byte) -1;
    }

    public byte getStatus() {
        return this.b;
    }

    public boolean isScenarioSupported() {
        byte[] bArr = this.e;
        return bArr != null && bArr.length > 0;
    }

    public void setActiveGroupIndex(int i) {
        if (((byte) (i & 255)) != -1) {
            this.c = i;
            a();
            return;
        }
        byte[] bArr = this.e;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        a();
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("type=" + ((int) this.a));
        sb.append(", status=" + ((int) this.b));
        sb.append(", activeGroupIndex=" + this.c);
        sb.append(", groupNum=" + this.d);
        sb.append(", scenario=" + DataConverter.bytes2Hex(this.e));
        sb.append(", permission=" + DataConverter.bytes2Hex(this.f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a);
        parcel.writeByte(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeByteArray(this.e);
        parcel.writeByteArray(this.f);
    }

    public LlAptBasicInfo() {
    }

    public LlAptBasicInfo(byte b, byte b2, int i, int i2, byte[] bArr, byte[] bArr2) {
        this.a = b;
        this.b = b2;
        this.d = i2;
        this.e = bArr;
        this.f = bArr2;
        setActiveGroupIndex(i);
    }

    public LlAptBasicInfo(Parcel parcel) {
        this.a = parcel.readByte();
        this.b = parcel.readByte();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.createByteArray();
        this.f = parcel.createByteArray();
    }
}
