package com.realsil.customer.audioconnect.localplayback;

import android.text.TextUtils;
import com.realsil.customer.core.logger.ZLogger;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class LocalPlaybackConfiguration {
    public static volatile LocalPlaybackConfiguration b;
    public String a;

    public static LocalPlaybackConfiguration getInstance() {
        if (b == null) {
            synchronized (LocalPlaybackConfiguration.class) {
                try {
                    if (b == null) {
                        b = new LocalPlaybackConfiguration();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public String getCacheDirPath() {
        return this.a;
    }

    public void setCacheDirPath(String str) {
        if (TextUtils.isEmpty(str)) {
            ZLogger.e("set cache dir failed, input parameter can not be null");
            return;
        }
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            ZLogger.e("set cache dir failed, can not create dir in your specified position");
            return;
        }
        this.a = str;
        ZLogger.i("set cache dir: " + str);
    }
}
