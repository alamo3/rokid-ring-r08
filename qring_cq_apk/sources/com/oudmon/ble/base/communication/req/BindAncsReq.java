package com.oudmon.ble.base.communication.req;

import android.os.Build;
import com.elvishew.xlog.XLog;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class BindAncsReq extends BaseReqCmd {
    public byte[] b;

    public BindAncsReq() {
        super((byte) 4);
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("手机厂商: ");
            sb.append(Build.BRAND);
            sb.append("手机型号: ");
            String str = Build.MODEL;
            sb.append(str);
            sb.append("SDK版本: ");
            int i = Build.VERSION.SDK_INT;
            sb.append(i);
            sb.append("系统版本: ");
            sb.append(Build.VERSION.RELEASE);
            XLog.i(sb.toString());
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            bytes = bytes.length >= 14 ? Arrays.copyOf(bytes, 13) : bytes;
            byte b = 10;
            if (i != 29) {
                if (i == 28) {
                    b = 9;
                } else if (i == 27 || i == 26) {
                    b = 8;
                }
            }
            byte[] bArr = new byte[bytes.length + 2];
            this.b = bArr;
            bArr[0] = 2;
            bArr[1] = b;
            System.arraycopy(bytes, 0, bArr, 2, bytes.length);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        byte[] bArr = this.b;
        return bArr == null ? new byte[]{2} : bArr;
    }
}
