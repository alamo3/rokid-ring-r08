package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.realsil.sdk.bbpro.equalizer.EqConstants;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
final class Platform {
    public static final ThreadLocal a = new ThreadLocal<char[]>() { // from class: com.google.common.escape.Platform.1
        @Override // java.lang.ThreadLocal
        public char[] initialValue() {
            return new char[EqConstants.CodeIndex.REALTIME_EQ_2];
        }
    };

    private Platform() {
    }

    public static char[] charBufferFromThreadLocal() {
        return (char[]) a.get();
    }
}
