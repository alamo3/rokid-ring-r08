package com.oudmon.ble.base.communication.rsp;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceSupportFunctionRsp extends BaseRspCmd {
    public boolean A;
    public boolean B;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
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
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public boolean K = false;
    public boolean L = false;
    public boolean N = false;
    public boolean O = false;
    public boolean P = false;
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;
    public boolean T = false;
    public boolean U = false;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[1];
        this.c = (b & 1) != 0;
        this.d = (b & 2) != 0;
        this.e = (b & 4) != 0;
        this.f = (b & 8) != 0;
        this.H = (b & 64) != 0;
        this.g = (b & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
        byte b2 = bArr[2];
        this.h = (b2 & 1) != 0;
        this.i = (b2 & 2) != 0;
        this.j = (b2 & 4) != 0;
        this.k = (b2 & 8) != 0;
        this.l = (b2 & 16) != 0;
        this.m = (b2 & 32) != 0;
        this.n = (b2 & 64) != 0;
        byte b3 = bArr[3];
        this.y = (b3 & 1) != 0;
        this.w = (b3 & 4) != 0;
        this.x = (b3 & 8) != 0;
        this.z = (b3 & 16) != 0;
        this.A = (b3 & 32) != 0;
        this.I = (b3 & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
        byte b4 = bArr[4];
        this.B = (b4 & 8) != 0;
        this.D = (b4 & 16) != 0;
        this.E = (b4 & 32) != 0;
        this.F = (b4 & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
        byte b5 = bArr[5];
        this.C = b5 != 0;
        if (b5 != 0) {
            this.d = (b5 & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
            this.o = (b5 & 1) != 0;
            this.p = (b5 & 2) != 0;
            this.q = (b5 & 4) != 0;
            this.r = (b5 & 8) != 0;
            this.s = (b5 & 16) != 0;
            this.t = (b5 & 32) != 0;
            this.u = (b5 & 64) != 0;
            this.v = (b5 & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
        }
        byte b6 = bArr[6];
        if (b6 != 0) {
            this.M = (b6 & 8) != 0;
            this.G = (b6 & 16) != 0;
            this.J = (b6 & 32) != 0;
            this.K = (b6 & 64) != 0;
            this.L = (b6 & Mmi.AU_MMI_GAMING_MODE_SWITCH) != 0;
        }
        byte b7 = bArr[7];
        if (b7 != 0) {
            this.O = (b7 & 1) != 0;
            this.P = (b7 & 2) != 0;
            this.Q = (b7 & 4) != 0;
            this.R = (b7 & 8) != 0;
            this.S = (b7 & 16) != 0;
            this.N = (b7 & 32) != 0;
            this.T = (b7 & 64) != 0;
        }
        byte b8 = bArr[9];
        if (b8 != 0) {
            this.U = (b8 & 2) != 0;
        }
        return false;
    }
}
