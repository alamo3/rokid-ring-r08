package com.realsil.sdk.bbpro.l;

import com.realsil.sdk.bbpro.core.transportlayer.EventPacket;
import com.realsil.sdk.bbpro.vp.VpLanguage;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends EventPacket {
    public byte b;
    public byte c;

    public byte a() {
        return this.b;
    }

    public byte b() {
        return this.c;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.EventPacket
    public boolean parse(byte[] bArr) {
        if (!super.parse(bArr)) {
            return false;
        }
        int i = this.paramsLen;
        if (i > 0) {
            this.b = this.mEventParams[0];
        }
        if (i > 1) {
            this.c = this.mEventParams[1];
        }
        return true;
    }

    @Override // com.realsil.sdk.bbpro.core.transportlayer.EventPacket
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("currentLanguage=" + ((int) this.b));
        sb.append(",supportedLanguage=" + ((int) this.c));
        return sb.toString();
    }

    public static b a(byte[] bArr) {
        b bVar = new b();
        if (bVar.parse(bArr)) {
            return bVar;
        }
        return null;
    }

    public VpLanguage a(int i) {
        VpLanguage vpLanguage = new VpLanguage();
        vpLanguage.updatePromptLanguage(i, this);
        return vpLanguage;
    }
}
