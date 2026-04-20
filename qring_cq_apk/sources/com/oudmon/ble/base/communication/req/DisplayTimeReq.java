package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayTimeReq extends MixtureReq {
    public static DisplayTimeReq getDeleteInstance() {
        return new DisplayTimeReq() { // from class: com.oudmon.ble.base.communication.req.DisplayTimeReq.4
            {
                this.b = new byte[]{3};
            }
        };
    }

    public static DisplayTimeReq getReadInstance() {
        return new DisplayTimeReq() { // from class: com.oudmon.ble.base.communication.req.DisplayTimeReq.1
            {
                this.b = new byte[]{1};
            }
        };
    }

    public static DisplayTimeReq getWriteInstance(int i, int i2, int i3, int i4, int i5) {
        return new DisplayTimeReq(i, i2, i3, i4, i5) { // from class: com.oudmon.ble.base.communication.req.DisplayTimeReq.2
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
                this.b = new byte[]{2, (byte) i, (byte) i2, (byte) i3, 0, (byte) i4, (byte) i5};
            }
        };
    }

    public static DisplayTimeReq getWriteInstanceNew(int i, int i2, int i3, int i4, int i5, boolean z) {
        return new DisplayTimeReq(i, i2, i3, i4, i5, z) { // from class: com.oudmon.ble.base.communication.req.DisplayTimeReq.3
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int g;
            public final /* synthetic */ boolean h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = i;
                this.d = i2;
                this.e = i3;
                this.f = i4;
                this.g = i5;
                this.h = z;
                this.b = new byte[]{2, (byte) i, (byte) i2, (byte) i3, 0, (byte) i4, (byte) i5, 5, 30, 5, (byte) (z ? 2 : 1)};
            }
        };
    }

    private DisplayTimeReq() {
        super((byte) 31);
    }
}
