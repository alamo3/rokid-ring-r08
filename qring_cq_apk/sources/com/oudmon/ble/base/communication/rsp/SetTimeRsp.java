package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class SetTimeRsp extends BaseRspCmd {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0] == 1;
        this.d = bArr[1] == 1;
        this.e = bArr[2] == 1;
        byte b = bArr[3];
        this.f = (b & 1) != 0;
        this.g = (b & 2) != 0;
        this.h = (b & 4) != 0;
        this.i = (b & 8) != 0;
        this.j = (b & 16) != 0;
        this.k = (b & 32) != 0;
        this.v = (b & 64) == 0;
        this.w = (b & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
        this.y = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 4, 6));
        this.z = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 8));
        byte b2 = bArr[10];
        this.K = (b2 & 32) != 0;
        this.J = (b2 & 64) != 0;
        this.L = (b2 & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
        this.l = bArr[8] == 1;
        this.m = bArr[9];
        this.n = (b2 & 1) != 0;
        this.A = (b2 & 2) != 0;
        this.B = (b2 & 4) != 0;
        this.C = (b2 & 8) != 0;
        this.D = (b2 & 16) != 0;
        byte b3 = bArr[11];
        this.o = (b3 & 1) != 0;
        this.p = (b3 & 2) != 0;
        this.q = (b3 & 4) != 0;
        this.s = (b3 & 16) != 0;
        this.t = (b3 & 32) != 0;
        this.u = (b3 & 64) != 0;
        this.x = (b3 & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
        byte b4 = bArr[12];
        if (b4 == 0) {
            this.r = 20;
        } else {
            this.r = b4 * 10;
        }
        byte b5 = bArr[13];
        this.F = (b5 & 2) != 0;
        this.E = (b5 & 4) != 0;
        this.G = (b5 & 8) != 0;
        this.H = (b5 & 16) != 0;
        this.I = (b5 & 32) != 0;
        this.M = (b5 & 1) != 0;
        return false;
    }
}
