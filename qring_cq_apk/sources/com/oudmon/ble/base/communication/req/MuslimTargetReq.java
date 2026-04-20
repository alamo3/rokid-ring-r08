package com.oudmon.ble.base.communication.req;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class MuslimTargetReq extends MixtureReq {
    public MuslimTargetReq() {
        super(Mmi.AU_MMI_RWS_SAVE_CFG);
        this.b = new byte[]{1, 1};
    }

    public MuslimTargetReq(int i) {
        super(Mmi.AU_MMI_RWS_SAVE_CFG);
        byte[] bArr = {2, 1};
        byte[] bArrConcat = ByteUtil.concat(bArr, ByteUtil.intToByte(i, 4));
        XLog.i(ByteUtil.byteArrayToString(ByteUtil.concat(bArr, bArrConcat)));
        this.b = bArrConcat;
    }

    public MuslimTargetReq(int i, boolean z) {
        super(Mmi.AU_MMI_RWS_SAVE_CFG);
        this.b = ByteUtil.concat(ByteUtil.concat(new byte[]{2, 1}, ByteUtil.intToByte(i, 4)), z ? new byte[]{1} : new byte[]{2});
    }

    public MuslimTargetReq(boolean z, int i, int i2) {
        super(Mmi.AU_MMI_RWS_SAVE_CFG);
        if (z) {
            this.b = new byte[]{1, 2};
        } else {
            this.b = ByteUtil.concat(ByteUtil.concat(new byte[]{2, 2}, ByteUtil.intToByte(i2, 1)), ByteUtil.intToByte(i, 4));
        }
    }

    public MuslimTargetReq(boolean z, int i, int i2, boolean z2) {
        super(Mmi.AU_MMI_RWS_SAVE_CFG);
        if (z) {
            this.b = new byte[]{1, 3};
        } else {
            this.b = ByteUtil.concat(ByteUtil.concat(ByteUtil.concat(new byte[]{2, 3}, new byte[]{z2 ? (byte) 1 : (byte) 2}), new byte[]{(byte) i2}), ByteUtil.intToByte(i, 2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MuslimTargetReq(boolean z, int i, int i2, ArrayList<Integer> arrayList) {
        super(Mmi.AU_MMI_RWS_SAVE_CFG);
        if (z) {
            this.b = new byte[]{1, 4};
            return;
        }
        byte[] bArrConcat = ByteUtil.concat(new byte[]{2, 4}, new byte[]{ByteUtil.int2byte(i), ByteUtil.int2byte(i2)});
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            for (byte b : ByteUtil.intToByte(arrayList.get(i3).intValue(), 2)) {
                arrayList2.add(Byte.valueOf(b));
            }
        }
        byte[] bArr = new byte[arrayList2.size()];
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            bArr[i4] = ((Byte) arrayList2.get(i4)).byteValue();
        }
        this.b = ByteUtil.concat(bArrConcat, bArr);
    }

    public MuslimTargetReq(boolean z, ArrayList<Integer> arrayList) {
        super(Mmi.AU_MMI_RWS_SAVE_CFG);
        if (z) {
            this.b = new byte[]{1, 5};
            return;
        }
        byte[] bArr = {2, 5};
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            for (byte b : ByteUtil.intToByte(arrayList.get(i).intValue(), 2)) {
                arrayList2.add(Byte.valueOf(b));
            }
        }
        byte[] bArr2 = new byte[arrayList2.size()];
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            bArr2[i2] = ((Byte) arrayList2.get(i2)).byteValue();
        }
        this.b = ByteUtil.concat(bArr, bArr2);
    }
}
