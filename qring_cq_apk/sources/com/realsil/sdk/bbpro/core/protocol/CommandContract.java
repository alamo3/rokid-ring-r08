package com.realsil.sdk.bbpro.core.protocol;

/* JADX INFO: loaded from: classes4.dex */
public final class CommandContract {
    public static final int CMD_ACK = 0;
    public static final int CMD_DSP_GET_PARAM = 515;
    public static final int CMD_GET_CFG_SETTINGS = 23;
    public static final int CMD_GET_LANGUAGE = 21;
    public static final int CMD_GET_LE_ADDR = 261;
    public static final int CMD_GET_PACKAGE_ID = 783;
    public static final int CMD_GET_STATUS = 24;
    public static final int CMD_INFO_REQ = 12;
    public static final int CMD_LE_GET_ADDR = 261;
    public static final int CMD_MMI = 4;
    public static final int CMD_SET_CONFIGURATION = 18;
    public static final int CMD_SET_LANGUAGE = 22;
    public static final int CMD_TONE_GEN = 8;
    public static final int HEADER_LENGTH = 4;
    public static final byte PARAM_TYPE_CAPABILITY = 1;
    public static final byte PARAM_TYPE_CMD_SET_VERSION = 0;

    public static byte[] buildPacket(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255)};
    }

    public static byte[] builderCmdMmiPacket(byte b) {
        return new byte[]{4, 0, 0, b};
    }

    public static byte[] reqCmdInfo(byte b) {
        return new byte[]{12, 0, b};
    }

    public static byte[] buildPacket(int i, byte b) {
        return new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), b};
    }

    @Deprecated
    public static byte[] buildPacket(int i, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (i & 255);
        bArr2[1] = (byte) ((i >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return bArr2;
    }
}
