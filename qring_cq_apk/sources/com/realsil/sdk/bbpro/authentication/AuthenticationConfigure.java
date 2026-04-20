package com.realsil.sdk.bbpro.authentication;

import androidx.annotation.NonNull;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class AuthenticationConfigure {
    public byte[] authenticationKey;
    public boolean forceExchangeEnabled;

    public static class Builder {
        public byte[] a = new byte[126];
        public boolean b = false;

        public Builder authenticationKey(byte[] bArr) {
            this.a = bArr;
            return this;
        }

        public AuthenticationConfigure build() {
            return new AuthenticationConfigure(this.a, this.b);
        }

        public Builder forceExchange(boolean z) {
            this.b = z;
            return this;
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AuthenticationConfigure {");
        sb.append("forceExchange=" + this.forceExchangeEnabled);
        byte[] bArr = this.authenticationKey;
        if (bArr != null) {
            sb.append(String.format(Locale.US, "\n\tauthenticationKey=(%d)%s", Integer.valueOf(bArr.length), DataConverter.bytes2Hex(this.authenticationKey)));
        }
        sb.append("\n}");
        return sb.toString();
    }

    public AuthenticationConfigure(byte[] bArr, boolean z) {
        this.authenticationKey = bArr;
        this.forceExchangeEnabled = z;
    }
}
