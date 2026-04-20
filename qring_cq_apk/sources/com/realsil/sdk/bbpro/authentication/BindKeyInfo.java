package com.realsil.sdk.bbpro.authentication;

import androidx.annotation.NonNull;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class BindKeyInfo {
    public static final byte STATUS_DEVICE_KEY_EXIST = 1;
    public static final byte STATUS_DEVICE_KEY_FORCE_EXCHANGE = 2;
    public static final byte STATUS_DEVICE_KEY_NOT_FOUND = 0;
    public byte deviceKeyStatus;
    public byte[] peerPublicKey;
    public byte[] privateKey;
    public byte[] publicKey;
    public byte[] shareKey;

    public BindKeyInfo(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.deviceKeyStatus = (byte) 0;
        this.privateKey = bArr;
        this.publicKey = bArr2;
        this.shareKey = bArr3;
        this.peerPublicKey = bArr4;
        if (bArr == null || bArr.length != 24 || bArr2 == null || bArr2.length != 48 || bArr4 == null || bArr4.length != 48) {
            this.deviceKeyStatus = (byte) 0;
        } else {
            this.deviceKeyStatus = (byte) 1;
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BindKeyInfo {");
        sb.append(String.format("\n\tdeviceKeyStatus=0x%04X", Byte.valueOf(this.deviceKeyStatus)));
        byte[] bArr = this.privateKey;
        if (bArr != null) {
            sb.append(String.format(Locale.US, "\n\tprivateKey=(%d)%s", Integer.valueOf(bArr.length), DataConverter.bytes2Hex(this.privateKey)));
        }
        byte[] bArr2 = this.publicKey;
        if (bArr2 != null) {
            sb.append(String.format(Locale.US, "\n\tpublicKey=(%d)%s", Integer.valueOf(bArr2.length), DataConverter.bytes2Hex(this.publicKey)));
        }
        byte[] bArr3 = this.shareKey;
        if (bArr3 != null) {
            sb.append(String.format(Locale.US, "\n\tshareKey=(%d)%s", Integer.valueOf(bArr3.length), DataConverter.bytes2Hex(this.shareKey)));
        }
        byte[] bArr4 = this.peerPublicKey;
        if (bArr4 != null) {
            sb.append(String.format(Locale.US, "\n\tpeerPublicKey=(%d)%s", Integer.valueOf(bArr4.length), DataConverter.bytes2Hex(this.peerPublicKey)));
        }
        return sb.toString();
    }
}
