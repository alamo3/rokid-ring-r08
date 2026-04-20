package com.baidu.geofence.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
class a implements Parcelable.Creator<DPoint> {
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DPoint createFromParcel(Parcel parcel) {
        return new DPoint(parcel, (a) null);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DPoint[] newArray(int i) {
        return new DPoint[i];
    }
}
