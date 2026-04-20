package com.oudmon.ble.base.communication.req;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public class MusicSwitchReq extends BaseReqCmd {
    public byte[] b;

    public static MusicSwitchReq getNewWriteInstance(boolean z, int i, int i2, String str) {
        return new MusicSwitchReq(str, z, i, i2) { // from class: com.oudmon.ble.base.communication.req.MusicSwitchReq.3
            public final /* synthetic */ String c;
            public final /* synthetic */ boolean d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = str;
                this.d = z;
                this.e = i;
                this.f = i2;
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                byte[] bArr = new byte[bytes.length + 3];
                bArr[0] = (byte) (!z ? 1 : 0);
                bArr[1] = (byte) i;
                bArr[2] = (byte) i2;
                System.arraycopy(bytes, 0, bArr, 3, bytes.length);
                this.b = bArr;
            }
        };
    }

    public static MusicSwitchReq getReadInstance() {
        return new MusicSwitchReq() { // from class: com.oudmon.ble.base.communication.req.MusicSwitchReq.1
            {
                this.b = new byte[]{1};
            }
        };
    }

    public static MusicSwitchReq getWriteInstance(boolean z) {
        return new MusicSwitchReq(z) { // from class: com.oudmon.ble.base.communication.req.MusicSwitchReq.2
            public final /* synthetic */ boolean c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = z;
                this.b = new byte[]{2, (byte) (z ? 1 : 2)};
            }
        };
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.b;
    }

    private MusicSwitchReq() {
        super((byte) 28);
    }
}
