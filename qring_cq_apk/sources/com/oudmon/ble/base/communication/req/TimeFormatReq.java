package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class TimeFormatReq extends MixtureReq {
    public static TimeFormatReq getReadInstance() {
        return new TimeFormatReq();
    }

    public static TimeFormatReq getWriteInstance(boolean z, byte b) {
        return new TimeFormatReq(z, b);
    }

    private TimeFormatReq() {
        super((byte) 10);
        this.b = new byte[]{1};
    }

    public static TimeFormatReq getWriteInstance(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return new TimeFormatReq(z, i, i2, i3, i4, i5, i6, i7, i8, i9) { // from class: com.oudmon.ble.base.communication.req.TimeFormatReq.1
            public final /* synthetic */ boolean c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int g;
            public final /* synthetic */ int h;
            public final /* synthetic */ int i;
            public final /* synthetic */ int j;
            public final /* synthetic */ int k;
            public final /* synthetic */ int l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.c = z;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = i5;
                this.i = i6;
                this.j = i7;
                this.k = i8;
                this.l = i9;
                this.b = new byte[]{2, (byte) (!z ? 1 : 0), (byte) i, (byte) i2, (byte) i3, (byte) i4, (byte) i5, (byte) i6, (byte) i7, (byte) i8, (byte) i9};
            }
        };
    }

    private TimeFormatReq(boolean z, byte b) {
        super((byte) 10);
        this.b = new byte[]{2, (byte) (!z ? 1 : 0), b};
    }
}
