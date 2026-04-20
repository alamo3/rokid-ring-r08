package com.oudmon.ble.base.communication.rsp;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MuslimTargetRsp extends BaseRspCmd {
    public int d;
    public int e;
    public int f;
    public int c = 0;
    public List g = new ArrayList();
    public boolean h = false;
    public boolean i = false;
    public boolean j = false;
    public int k = 0;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        XLog.i(ByteUtil.byteArrayToString(bArr));
        try {
            byte b = bArr[1];
            if (b == 2) {
                byte b2 = bArr[2];
                this.h = (b2 & 1) != 0;
                this.i = (b2 & 2) != 0;
                this.j = (b2 & 4) != 0;
                this.k = ByteUtil.bytesToInt(new byte[]{bArr[3], bArr[4], bArr[5], bArr[6]});
            } else if (b != 3) {
                if (b == 4) {
                    this.e = bArr[2];
                    this.f = bArr[3];
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[4], bArr[5]})));
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[6], bArr[7]})));
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[8], bArr[9]})));
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[10], bArr[11]})));
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[12], bArr[13]})));
                } else if (b == 5) {
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[2], bArr[3]})));
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[4], bArr[5]})));
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[6], bArr[7]})));
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[8], bArr[9]})));
                    this.g.add(Integer.valueOf(ByteUtil.bytesToInt(new byte[]{bArr[10], bArr[11]})));
                } else {
                    this.c = ByteUtil.bytesToInt(new byte[]{bArr[2], bArr[3], bArr[4], bArr[5]});
                    this.d = bArr[6];
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getCustomerPriseCount() {
        return this.e;
    }

    public int getCustomerPriseIndex() {
        return this.f;
    }

    public List<Integer> getCustomerPriseList() {
        return this.g;
    }

    public int getMuslimTarget() {
        return this.c;
    }

    public int getMuslimTargetEnable() {
        return this.d;
    }

    public int getnTargetNum() {
        return this.k;
    }

    public boolean isHundredIsOpen() {
        return this.i;
    }

    public int isMuslimTargetEnable() {
        return this.d;
    }

    public boolean isThreeIsOpen() {
        return this.h;
    }

    public boolean isnIsOpen() {
        return this.j;
    }

    public void setCustomerPriseCount(int i) {
        this.e = i;
    }

    public void setCustomerPriseIndex(int i) {
        this.f = i;
    }

    public void setCustomerPriseList(List<Integer> list) {
        this.g = list;
    }

    public void setHundredIsOpen(boolean z) {
        this.i = z;
    }

    public void setMuslimTarget(int i) {
        this.c = i;
    }

    public void setMuslimTargetEnable(int i) {
        this.d = i;
    }

    public void setThreeIsOpen(boolean z) {
        this.h = z;
    }

    public void setnIsOpen(boolean z) {
        this.j = z;
    }

    public void setnTargetNum(int i) {
        this.k = i;
    }
}
