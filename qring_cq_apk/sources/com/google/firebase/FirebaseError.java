package com.google.firebase;

import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class FirebaseError {
    public int a;

    public FirebaseError(int i) {
        this.a = i;
    }

    public int getErrorCode() {
        return this.a;
    }
}
