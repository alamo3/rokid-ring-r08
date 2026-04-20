package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class SugarLipidsSettingReq extends MixtureReq {
    private SugarLipidsSettingReq(byte b) {
        super(Mmi.AU_MMI_DISCONNECT_AV_LINK);
        this.b = new byte[]{b, 1};
    }

    public static SugarLipidsSettingReq getReadInstance(byte b) {
        return new SugarLipidsSettingReq(b);
    }

    public static SugarLipidsSettingReq getWriteInstance(byte b, boolean z, int i) {
        return new SugarLipidsSettingReq(b, z, i);
    }

    private SugarLipidsSettingReq(byte b, boolean z, int i) {
        super(Mmi.AU_MMI_DISCONNECT_AV_LINK);
        this.b = new byte[]{b, 2, z ? (byte) 1 : (byte) 0, (byte) ByteUtil.loword(i), (byte) ByteUtil.hiword(i)};
    }
}
