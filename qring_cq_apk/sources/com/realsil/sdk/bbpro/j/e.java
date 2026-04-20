package com.realsil.sdk.bbpro.j;

import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends AppReq {
    public int g;
    public int h;

    public static class b {
        public int a;
        public int b;

        public b a(int i) {
            this.a = i;
            return this;
        }

        public b b(int i) {
            this.b = i;
            return this;
        }

        public e a() {
            return new e(this.a, this.b);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        int i = this.g;
        int i2 = this.h;
        return new Command.Builder().writeType(2).packet(getCommandId(), new byte[]{0, (byte) ((i >> 8) & 255), (byte) (i & 255), (byte) ((i2 >> 8) & 255), (byte) (i2 & 255)}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 12;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 17;
    }

    public String toString() {
        return String.format("SyncCmdSetVersionReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tcmdSetVersion=0x%04X, eqSpecVersion=0x%04X", Integer.valueOf(this.g), Integer.valueOf(this.h)) + "\n}";
    }

    public e(int i, int i2) {
        this.g = i;
        this.h = i2;
    }
}
