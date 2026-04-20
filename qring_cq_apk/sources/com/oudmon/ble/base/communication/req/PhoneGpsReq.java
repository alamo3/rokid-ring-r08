package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class PhoneGpsReq extends MixtureReq {
    public static PhoneGpsReq getGpsStatus(byte b) {
        return new PhoneGpsReq(b) { // from class: com.oudmon.ble.base.communication.req.PhoneGpsReq.1
            public final /* synthetic */ byte c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = b;
                this.b = new byte[]{b, 0};
            }
        };
    }

    public static PhoneGpsReq setPhoneDataReq(int i, int i2) {
        return new PhoneGpsReq(i, i2) { // from class: com.oudmon.ble.base.communication.req.PhoneGpsReq.2
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = i;
                this.d = i2;
                byte[] bArrIntToByte = ByteUtil.intToByte(i, 4);
                this.b = ByteUtil.concat(ByteUtil.concat(new byte[]{5, 0}, bArrIntToByte), ByteUtil.intToByte(i2, 4));
            }
        };
    }

    private PhoneGpsReq() {
        super(Mmi.AU_MMI_RWS_SWITCH_CHANNEL);
    }
}
