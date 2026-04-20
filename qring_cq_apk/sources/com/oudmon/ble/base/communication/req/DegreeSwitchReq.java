package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class DegreeSwitchReq extends MixtureReq {
    public static DegreeSwitchReq getReadInstance() {
        return new DegreeSwitchReq() { // from class: com.oudmon.ble.base.communication.req.DegreeSwitchReq.1
            {
                this.b = new byte[]{1};
            }
        };
    }

    public static DegreeSwitchReq getWriteInstance(boolean z, boolean z2) {
        return new DegreeSwitchReq(z, z2) { // from class: com.oudmon.ble.base.communication.req.DegreeSwitchReq.2
            public final /* synthetic */ boolean c;
            public final /* synthetic */ boolean d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = z;
                this.d = z2;
                this.b = new byte[]{2, (byte) (z ? 1 : 2), (byte) (z2 ? 1 : 2)};
            }
        };
    }

    private DegreeSwitchReq() {
        super((byte) 25);
    }
}
