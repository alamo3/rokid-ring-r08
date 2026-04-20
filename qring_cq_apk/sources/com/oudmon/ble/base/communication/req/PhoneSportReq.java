package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class PhoneSportReq extends MixtureReq {
    public static PhoneSportReq getSportStatus(byte b, byte b2) {
        return new PhoneSportReq(b, b2) { // from class: com.oudmon.ble.base.communication.req.PhoneSportReq.1
            public final /* synthetic */ byte c;
            public final /* synthetic */ byte d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = b;
                this.d = b2;
                this.b = new byte[]{b, b2};
            }
        };
    }

    private PhoneSportReq() {
        super(Mmi.AU_MMI_RWS_POWER_OFF);
    }
}
