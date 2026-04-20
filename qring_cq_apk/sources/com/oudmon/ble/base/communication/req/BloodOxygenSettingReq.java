package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class BloodOxygenSettingReq extends MixtureReq {
    private BloodOxygenSettingReq() {
        super((byte) 44);
        this.b = new byte[]{1};
    }

    public static BloodOxygenSettingReq getReadInstance() {
        return new BloodOxygenSettingReq();
    }

    public static BloodOxygenSettingReq getWriteInstance(boolean z) {
        return new BloodOxygenSettingReq(z);
    }

    public static BloodOxygenSettingReq getWriteInstance(boolean z, byte b) {
        return new BloodOxygenSettingReq(z, b);
    }

    private BloodOxygenSettingReq(boolean z) {
        super((byte) 44);
        this.b = new byte[]{2, z ? (byte) 1 : (byte) 0};
    }

    private BloodOxygenSettingReq(boolean z, byte b) {
        super((byte) 44);
        this.b = new byte[]{2, z ? (byte) 1 : (byte) 0, b};
    }
}
