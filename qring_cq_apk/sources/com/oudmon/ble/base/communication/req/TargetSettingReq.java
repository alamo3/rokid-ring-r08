package com.oudmon.ble.base.communication.req;

import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class TargetSettingReq extends MixtureReq {
    public static TargetSettingReq getReadInstance() {
        return new TargetSettingReq() { // from class: com.oudmon.ble.base.communication.req.TargetSettingReq.1
            {
                this.b = new byte[]{1};
            }
        };
    }

    public static TargetSettingReq getWriteInstance(int i, int i2, int i3) {
        return new TargetSettingReq(i, i2, i3) { // from class: com.oudmon.ble.base.communication.req.TargetSettingReq.2
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = i;
                this.d = i2;
                this.e = i3;
                byte[] bArr = new byte[10];
                this.b = bArr;
                bArr[0] = 2;
                System.arraycopy(DataTransferUtils.intToBytes(i), 0, this.b, 1, 3);
                System.arraycopy(DataTransferUtils.intToBytes(i2), 0, this.b, 4, 3);
                System.arraycopy(DataTransferUtils.intToBytes(i3), 0, this.b, 7, 3);
            }
        };
    }

    private TargetSettingReq() {
        super(Mmi.AU_MMI_HF_VENDOR_CMD_2);
    }

    public static TargetSettingReq getWriteInstance(int i, int i2, int i3, int i4, int i5) {
        return new TargetSettingReq(i, i2, i3, i4, i5) { // from class: com.oudmon.ble.base.communication.req.TargetSettingReq.3
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = i;
                this.d = i2;
                this.e = i3;
                this.f = i4;
                this.g = i5;
                byte[] bArr = new byte[14];
                this.b = bArr;
                bArr[0] = 2;
                System.arraycopy(DataTransferUtils.intToBytes(i), 0, this.b, 1, 3);
                System.arraycopy(DataTransferUtils.intToBytes(i2), 0, this.b, 4, 3);
                System.arraycopy(DataTransferUtils.intToBytes(i3), 0, this.b, 7, 3);
                System.arraycopy(DataTransferUtils.shortToBytes((short) i4), 0, this.b, 10, 2);
                System.arraycopy(DataTransferUtils.shortToBytes((short) i5), 0, this.b, 12, 2);
            }
        };
    }
}
