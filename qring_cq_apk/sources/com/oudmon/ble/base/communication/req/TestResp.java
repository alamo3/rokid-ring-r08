package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.rsp.MixtureRsp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class TestResp extends MixtureRsp {
    public StringBuilder d = new StringBuilder();

    public String getData() {
        return this.d.toString();
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        StringBuilder sb = this.d;
        sb.delete(0, sb.length());
        int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 0, 2));
        int iBytesToInt2 = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 2, 4));
        int iBytesToInt3 = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 4, 6));
        int iBytesToInt4 = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 8));
        int iBytesToInt5 = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 8, 10));
        int iBytesToInt6 = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 10, 12));
        StringBuilder sb2 = this.d;
        sb2.append(iBytesToInt);
        sb2.append(",");
        StringBuilder sb3 = this.d;
        sb3.append(iBytesToInt2);
        sb3.append(",");
        StringBuilder sb4 = this.d;
        sb4.append(iBytesToInt3);
        sb4.append(",");
        StringBuilder sb5 = this.d;
        sb5.append(iBytesToInt4);
        sb5.append(",");
        StringBuilder sb6 = this.d;
        sb6.append(iBytesToInt5);
        sb6.append(",");
        StringBuilder sb7 = this.d;
        sb7.append(iBytesToInt6);
        sb7.append("\n");
    }
}
