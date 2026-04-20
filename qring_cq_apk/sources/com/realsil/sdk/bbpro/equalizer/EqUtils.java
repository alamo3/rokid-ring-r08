package com.realsil.sdk.bbpro.equalizer;

import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class EqUtils {
    public static ArrayList<EqIndex> getSupportedIndexs(int i) {
        ArrayList<EqIndex> arrayList = new ArrayList<>();
        if ((i & 1) == 1) {
            arrayList.add(new EqIndex(0, 1, "EQ_OFF", false, (byte) 3, null));
        }
        if ((i & 2) == 2) {
            arrayList.add(new EqIndex(0, 2, "CUSTOMER_EQ_1", false, (byte) 3, null));
        }
        if ((i & 4) == 4) {
            arrayList.add(new EqIndex(0, 4, "CUSTOMER_EQ_2", false, (byte) 3, null));
        }
        if ((i & 8) == 8) {
            arrayList.add(new EqIndex(0, 8, "CUSTOMER_EQ_3", false, (byte) 3, null));
        }
        if ((i & 16) == 16) {
            arrayList.add(new EqIndex(0, 16, "BUILD_IN_EQ_1", false, (byte) 3, null));
        }
        if ((i & 32) == 32) {
            arrayList.add(new EqIndex(0, 32, "BUILD_IN_EQ_2", false, (byte) 3, null));
        }
        if ((i & 64) == 64) {
            arrayList.add(new EqIndex(0, 64, "BUILD_IN_EQ_3", false, (byte) 3, null));
        }
        if ((i & 128) == 128) {
            arrayList.add(new EqIndex(0, 128, "BUILD_IN_EQ_4", false, (byte) 3, null));
        }
        if ((i & 256) == 256) {
            arrayList.add(new EqIndex(0, 256, "BUILD_IN_EQ_5", false, (byte) 3, null));
        }
        if ((i & 512) == 512) {
            arrayList.add(new EqIndex(0, 512, "REALTIME_EQ_1", true, (byte) 3, null));
        }
        if ((i & EqConstants.CodeIndex.REALTIME_EQ_2) == 1024) {
            arrayList.add(new EqIndex(0, EqConstants.CodeIndex.REALTIME_EQ_2, "REALTIME_EQ_2", true, (byte) 3, null));
        }
        if ((i & EqConstants.CodeIndex.GAMING_MODE_EQ) == 2048) {
            arrayList.add(new EqIndex(1, EqConstants.CodeIndex.GAMING_MODE_EQ, "GAMING_MODE_EQ", true, (byte) 3, null));
        }
        return arrayList;
    }

    public static boolean isEditable(int i) {
        return (i & 512) == 512 || (i & EqConstants.CodeIndex.REALTIME_EQ_2) == 1024 || (i & EqConstants.CodeIndex.GAMING_MODE_EQ) == 2048;
    }

    public static double wrapperFs(byte b) {
        if (b == 1) {
            return 16000.0d;
        }
        if (b == 2) {
            return 32000.0d;
        }
        if (b != 4) {
            return b != 6 ? 44100.0d : 96000.0d;
        }
        return 48000.0d;
    }
}
