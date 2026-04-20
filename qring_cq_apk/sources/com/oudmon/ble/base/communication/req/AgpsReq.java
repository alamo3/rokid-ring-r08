package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class AgpsReq extends MixtureReq {
    public static AgpsReq getReadInstance() {
        return new AgpsReq() { // from class: com.oudmon.ble.base.communication.req.AgpsReq.1
            {
                this.b = new byte[]{1};
            }
        };
    }

    public static AgpsReq getWriteInstance(boolean z) {
        return new AgpsReq(z) { // from class: com.oudmon.ble.base.communication.req.AgpsReq.2
            public final /* synthetic */ boolean c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = z;
                this.b = new byte[]{2, z ? (byte) 1 : (byte) 0};
            }
        };
    }

    private AgpsReq() {
        super((byte) 48);
    }
}
