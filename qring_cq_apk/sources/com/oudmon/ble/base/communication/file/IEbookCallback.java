package com.oudmon.ble.base.communication.file;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public interface IEbookCallback {
    void onActionResult(int i);

    void onComplete();

    void onDeleteSuccess(int i);

    void onFileNames(ArrayList<String> arrayList);

    void onProgress(float f);
}
