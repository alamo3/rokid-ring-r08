package com.oudmon.ble.base.communication;

import android.util.Log;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.util.Arrays;
import org.jvcompress.lzo.MiniLZO;
import org.jvcompress.util.MInt;

/* JADX INFO: loaded from: classes4.dex */
public class CompressUtils {
    public static byte[] compress(byte[] bArr) {
        try {
            byte[] bArr2 = new byte[bArr.length + (bArr.length / 16) + 67];
            int[] iArr = new int[ArrayPool.STANDARD_BUFFER_SIZE_BYTES];
            MInt mInt = new MInt();
            MiniLZO.lzo1x_1_compress(bArr, bArr.length, bArr2, mInt, iArr);
            return Arrays.copyOfRange(bArr2, 0, mInt.a);
        } catch (Exception e) {
            e.printStackTrace();
            Log.i("Jxr35", "compress.. FileNotFoundException");
            return new byte[0];
        }
    }
}
