package com.liulishuo.okdownload.core.breakpoint;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class KeyToIdMap {
    public final HashMap a;
    public final SparseArray b;

    public KeyToIdMap() {
        this(new HashMap(), new SparseArray());
    }

    public void add(@NonNull DownloadTask downloadTask, int i) {
        String strGenerateKey = generateKey(downloadTask);
        this.a.put(strGenerateKey, Integer.valueOf(i));
        this.b.put(i, strGenerateKey);
    }

    public String generateKey(@NonNull DownloadTask downloadTask) {
        return downloadTask.getUrl() + downloadTask.getUri() + downloadTask.getFilename();
    }

    @Nullable
    public Integer get(@NonNull DownloadTask downloadTask) {
        Integer num = (Integer) this.a.get(generateKey(downloadTask));
        if (num != null) {
            return num;
        }
        return null;
    }

    public void remove(int i) {
        String str = (String) this.b.get(i);
        if (str != null) {
            this.a.remove(str);
            this.b.remove(i);
        }
    }

    public KeyToIdMap(@NonNull HashMap<String, Integer> map, @NonNull SparseArray<String> sparseArray) {
        this.a = map;
        this.b = sparseArray;
    }
}
