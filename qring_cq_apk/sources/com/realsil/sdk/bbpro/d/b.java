package com.realsil.sdk.bbpro.d;

import com.realsil.sdk.bbpro.core.transportlayer.EventPacket;

/* JADX INFO: loaded from: classes4.dex */
public class b extends EventPacket {
    public short b;
    public short c;

    public static b a(byte[] bArr) {
        b bVar = new b();
        if (bVar.parse(bArr)) {
            return bVar;
        }
        return null;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.EventPacket
    public boolean parse(byte[] bArr) {
        if (!super.parse(bArr)) {
            return false;
        }
        int i = this.paramsLen;
        if (i > 1) {
            byte[] bArr2 = this.mEventParams;
            this.b = (short) ((bArr2[0] & 255) | ((bArr2[1] << 8) & 65280));
        }
        if (i > 1) {
            byte[] bArr3 = this.mEventParams;
            this.c = (short) (((bArr3[3] << 8) & 65280) | (bArr3[2] & 255));
        }
        return true;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.EventPacket
    public String toString() {
        return String.format("currentIndex=0x%04X, supportedIndex=0x%04X ", Short.valueOf(this.b), Short.valueOf(this.c));
    }
}
