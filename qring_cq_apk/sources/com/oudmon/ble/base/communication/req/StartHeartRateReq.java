package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class StartHeartRateReq extends BaseReqCmd {
    public byte b;
    public byte c;

    private StartHeartRateReq(byte b, byte b2) {
        super(Mmi.AU_MMI_OUTPUT_INDICATION_3);
        this.b = b;
        this.c = b2;
    }

    public static StartHeartRateReq getEcgReqStartAndStop(boolean z) {
        return z ? new StartHeartRateReq((byte) 16, (byte) 1) : new StartHeartRateReq((byte) 16, (byte) 4);
    }

    public static StartHeartRateReq getRealtimeHeartRate(byte b) {
        return new StartHeartRateReq((byte) 6, b);
    }

    public static StartHeartRateReq getSimpleReq(byte b) {
        return new StartHeartRateReq(b, b < 3 ? (byte) 0 : BLEDataFormatUtils.decimalToBCD(25));
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{this.b, this.c};
    }
}
