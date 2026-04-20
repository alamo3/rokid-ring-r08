package com.baidu.geofence;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
class e implements Parcelable.Creator<PoiItem> {
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PoiItem createFromParcel(Parcel parcel) {
        return new PoiItem(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PoiItem[] newArray(int i) {
        return new PoiItem[0];
    }
}
