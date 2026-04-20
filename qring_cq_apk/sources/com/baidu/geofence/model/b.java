package com.baidu.geofence.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
class b implements Parcelable.Creator<DistrictItem> {
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DistrictItem createFromParcel(Parcel parcel) {
        return new DistrictItem(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DistrictItem[] newArray(int i) {
        return new DistrictItem[0];
    }
}
