package net.sourceforge.pinyin4j;

import java.io.BufferedInputStream;

/* JADX INFO: loaded from: classes5.dex */
class ResourceHelper {
    public static BufferedInputStream getResourceInputStream(String str) {
        return new BufferedInputStream(ResourceHelper.class.getResourceAsStream(str));
    }
}
