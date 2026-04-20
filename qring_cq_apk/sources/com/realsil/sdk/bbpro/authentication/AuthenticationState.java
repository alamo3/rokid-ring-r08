package com.realsil.sdk.bbpro.authentication;

import androidx.annotation.NonNull;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class AuthenticationState {
    public byte[] authenticationKey;
    public boolean deviceVerified;

    public AuthenticationState(boolean z, byte[] bArr) {
        this.deviceVerified = z;
        this.authenticationKey = bArr;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AuthenticationState {");
        sb.append(String.format("\n\tdeviceVerified=%b", Boolean.valueOf(this.deviceVerified)));
        byte[] bArr = this.authenticationKey;
        if (bArr != null) {
            sb.append(String.format(Locale.US, "\n\tauthenticationKey=(%d)%s", Integer.valueOf(bArr.length), DataConverter.bytes2Hex(this.authenticationKey)));
        }
        return sb.toString();
    }
}
