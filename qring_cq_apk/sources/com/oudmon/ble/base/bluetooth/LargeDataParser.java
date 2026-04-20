package com.oudmon.ble.base.bluetooth;

import com.oudmon.ble.base.communication.ILargeDataResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class LargeDataParser {
    public static LargeDataParser d = null;
    public static String e = "de5bf729-d711-4e47-af26-65e3012a5dc7";
    public byte[] a;
    public int b = 0;
    public boolean c = true;

    private LargeDataParser() {
    }

    public static LargeDataParser getInstance() {
        if (d == null) {
            synchronized (LargeDataParser.class) {
                try {
                    if (d == null) {
                        d = new LargeDataParser();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public void parseBigLargeData(String str, byte[] bArr) {
        if (e.equals(str)) {
            if (bArr.length < 6 || (bArr[0] & 255) != 188 || !this.c) {
                byte[] bArrConcat = ByteUtil.concat(this.a, bArr);
                this.a = bArrConcat;
                if (bArrConcat.length - 6 != this.b) {
                    this.c = false;
                    return;
                }
                this.c = true;
                parseData(bArrConcat);
                this.a = new byte[0];
                return;
            }
            int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 2, 4));
            this.b = iBytesToInt;
            if (bArr.length - 6 < iBytesToInt) {
                this.c = false;
                this.a = Arrays.copyOfRange(bArr, 0, bArr.length);
                return;
            }
            this.c = true;
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length);
            this.a = bArrCopyOfRange;
            parseData(bArrCopyOfRange);
            this.a = new byte[0];
        }
    }

    public void parseData(byte[] bArr) {
        ILargeDataResponse iLargeDataResponse;
        byte b = bArr[1];
        if ((bArr[0] & 255) != 188 || (iLargeDataResponse = LargeDataHandler.getInstance().getRespMap().get(Integer.valueOf(b))) == null) {
            return;
        }
        iLargeDataResponse.parseData(b, bArr);
    }
}
