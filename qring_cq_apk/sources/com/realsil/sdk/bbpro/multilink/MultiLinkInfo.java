package com.realsil.sdk.bbpro.multilink;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class MultiLinkInfo implements Parcelable {
    public static final Parcelable.Creator<MultiLinkInfo> CREATOR = new a();
    public int a;

    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MultiLinkInfo createFromParcel(Parcel parcel) {
            return new MultiLinkInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MultiLinkInfo[] newArray(int i) {
            return new MultiLinkInfo[i];
        }
    }

    public MultiLinkInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getConnNum() {
        return this.a;
    }

    public void setConnNum(int i) {
        this.a = i;
    }

    @NonNull
    public String toString() {
        return "MultiLinkInfo {" + String.format(Locale.US, "\n\tconnNum=%d", Integer.valueOf(this.a)) + "\n}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }

    public MultiLinkInfo(Parcel parcel) {
        this.a = parcel.readInt();
    }
}
