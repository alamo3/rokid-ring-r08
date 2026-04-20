package com.oudmon.ble.base.communication.rsp;

import android.util.Log;
import com.oudmon.ble.base.communication.entity.BpDataEntity;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class BpDataRsp extends BaseRspCmd {
    public int c = 0;
    public BpDataEntity d;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        Log.i("Jxr35", "acceptData.. data: " + DataTransferUtils.getHexString(bArr));
        byte b = bArr[0];
        if (b == 0) {
            this.c = 0;
            this.d = new BpDataEntity(bArr[1] + Mmi.AU_MMI_ANC_ON_OFF, bArr[2], bArr[3], bArr[4]);
            byte b2 = bArr[4];
            for (int i = 0; i < 6; i++) {
                byte b3 = bArr[i + 5];
                for (int i2 = 0; i2 < 8; i2++) {
                    if ((((byte) (b3 >>> i2)) & 1) == 1) {
                        this.d.addBpIndex(((i * 8) + i2) * b2);
                    }
                }
            }
        } else if (b == 1) {
            BpDataEntity bpDataEntity = this.d;
            if (bpDataEntity == null) {
                return true;
            }
            bpDataEntity.addRealValue(this.c * 13, Arrays.copyOfRange(bArr, 1, bArr.length));
            this.c++;
            Log.i("Jxr35", "acceptData: size=" + this.d.getBpValues().size() + " cur offset=" + (this.c * 13));
            if (this.c * 13 >= this.d.getBpValues().size()) {
                Log.i("Jxr35", "acceptData: 成功");
                return false;
            }
        } else if ((b & 255) == 255) {
            return false;
        }
        return true;
    }

    public BpDataEntity getBpDataEntity() {
        return this.d;
    }
}
