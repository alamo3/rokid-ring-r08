package com.realsil.sdk.bbpro.profile;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;

/* JADX INFO: loaded from: classes4.dex */
public final class GetStatusReq extends AppReq {
    public byte a;

    public static class Builder {
        public byte a;

        public Builder(byte b) {
            this.a = b;
        }

        public GetStatusReq build() {
            return new GetStatusReq(this.a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), new byte[]{this.a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 24;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 25;
    }

    @NonNull
    public String toString() {
        return String.format("GetStatusReq(0x%04X) {", Integer.valueOf(getCommandId())) + String.format("\n\tindex=0x%02X", Byte.valueOf(this.a)) + "\n}";
    }

    public GetStatusReq(byte b) {
        this.a = b;
    }
}
