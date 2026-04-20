package com.realsil.sdk.bbpro.equalizer;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.profile.AppReq;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class GetEqInfoReq extends AppReq {
    public static final byte QUERY_TYPE_EQ_ENTRY_NUMBER = 1;
    public static final byte QUERY_TYPE_EQ_STATE = 0;
    public byte a;

    public static class Builder {
        public byte a;

        public Builder(byte b) {
            this.a = b;
        }

        public GetEqInfoReq build() {
            return new GetEqInfoReq(this.a);
        }
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public Command encode() {
        return new Command.Builder().writeType(2).packet(getCommandId(), new byte[]{this.a}).eventId(getEventId()).build();
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getCommandId() {
        return 512;
    }

    @Override // com.realsil.sdk.bbpro.profile.AppReq
    public int getEventId() {
        return 512;
    }

    public byte getQueryType() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return "GetEqInfoReq {" + String.format(Locale.US, "\nqueryType=%d", Byte.valueOf(this.a)) + "\n}";
    }

    public GetEqInfoReq(byte b) {
        this.a = b;
    }
}
