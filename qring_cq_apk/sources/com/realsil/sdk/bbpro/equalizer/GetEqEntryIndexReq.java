package com.realsil.sdk.bbpro.equalizer;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.CommandFactory;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class GetEqEntryIndexReq {
    public int a;
    public int b;

    public static class Builder {
        public int a;
        public int b;

        public Builder(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public GetEqEntryIndexReq build() {
            return new GetEqEntryIndexReq(this.a, this.b);
        }
    }

    public Command encode(int i) {
        int i2 = this.a;
        if (i2 == 0) {
            return i >= 4 ? CommandFactory.fromCommandIdWithParameters(518, new byte[]{(byte) this.b}) : this.b == 1 ? CommandFactory.fromCommandId(3587) : CommandFactory.fromCommandId(518);
        }
        if (i2 == 1) {
            return CommandFactory.fromCommandId(524);
        }
        return null;
    }

    public int getEqMode() {
        return this.b;
    }

    public int getEqType() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return "GetEqEntryIndexReq {" + String.format(Locale.US, "\neqType=%d,eqMode=%d", Integer.valueOf(this.a), Integer.valueOf(this.b)) + "\n}";
    }

    public GetEqEntryIndexReq(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
