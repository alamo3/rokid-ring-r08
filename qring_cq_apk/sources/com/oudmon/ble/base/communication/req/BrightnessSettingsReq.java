package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class BrightnessSettingsReq extends MixtureReq {
    public static BrightnessSettingsReq getReadInstance() {
        return new BrightnessSettingsReq() { // from class: com.oudmon.ble.base.communication.req.BrightnessSettingsReq.1
            {
                this.b = new byte[]{1};
            }
        };
    }

    public static BrightnessSettingsReq getWriteInstance(int i) {
        return new BrightnessSettingsReq(i) { // from class: com.oudmon.ble.base.communication.req.BrightnessSettingsReq.2
            public final /* synthetic */ int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = i;
                this.b = new byte[]{2, (byte) i};
            }
        };
    }

    private BrightnessSettingsReq() {
        super((byte) 27);
    }
}
