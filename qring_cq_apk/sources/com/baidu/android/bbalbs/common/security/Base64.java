package com.baidu.android.bbalbs.common.security;

import com.realsil.sdk.bbpro.params.Mmi;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Base64 {
    public static final byte[] a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 81, 82, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_MIC_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_LED2_SWITCH, 110, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 112, Mmi.AU_MMI_RWS_LINKBACK, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RWS_DISCONNECT, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_BUNDLE_PAIRING, Mmi.AU_MMI_RWS_RESET_TO_DEFAULT, Mmi.AU_MMI_RWS_POWER_OFF, Mmi.AU_MMI_RWS_TO_SPK1_EXIT_SNIFF, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 43, 47};

    private Base64() {
    }

    public static byte[] decode(byte[] bArr) {
        return decode(bArr, bArr.length);
    }

    public static String encode(byte[] bArr, String str) throws UnsupportedEncodingException {
        int length = (bArr.length * 4) / 3;
        byte[] bArr2 = new byte[length + (length / 76) + 3];
        int length2 = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length2; i3 += 3) {
            byte[] bArr3 = a;
            bArr2[i] = bArr3[(bArr[i3] & 255) >> 2];
            int i4 = i3 + 1;
            bArr2[i + 1] = bArr3[((bArr[i3] & 3) << 4) | ((bArr[i4] & 255) >> 4)];
            int i5 = i3 + 2;
            bArr2[i + 2] = bArr3[((bArr[i4] & 15) << 2) | ((bArr[i5] & 255) >> 6)];
            int i6 = i + 4;
            bArr2[i + 3] = bArr3[bArr[i5] & 63];
            if ((i6 - i2) % 76 != 0 || i6 == 0) {
                i = i6;
            } else {
                i += 5;
                bArr2[i6] = 10;
                i2++;
            }
        }
        int length3 = bArr.length % 3;
        if (length3 == 1) {
            byte[] bArr4 = a;
            bArr2[i] = bArr4[(bArr[length2] & 255) >> 2];
            bArr2[i + 1] = bArr4[(bArr[length2] & 3) << 4];
            int i7 = i + 3;
            bArr2[i + 2] = Mmi.AU_MMI_DEV_SPK_MUTE;
            i += 4;
            bArr2[i7] = Mmi.AU_MMI_DEV_SPK_MUTE;
        } else if (length3 == 2) {
            byte[] bArr5 = a;
            bArr2[i] = bArr5[(bArr[length2] & 255) >> 2];
            int i8 = (bArr[length2] & 3) << 4;
            int i9 = length2 + 1;
            bArr2[i + 1] = bArr5[((bArr[i9] & 255) >> 4) | i8];
            int i10 = i + 3;
            bArr2[i + 2] = bArr5[(bArr[i9] & 15) << 2];
            i += 4;
            bArr2[i10] = Mmi.AU_MMI_DEV_SPK_MUTE;
        }
        return new String(bArr2, 0, i, str);
    }

    public static byte[] decode(byte[] bArr, int i) {
        byte b;
        int i2;
        int i3 = (i / 4) * 3;
        if (i3 == 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[i3];
        int i4 = i;
        int i5 = 0;
        while (true) {
            byte b2 = bArr[i4 - 1];
            b = 10;
            if (b2 != 10 && b2 != 13 && b2 != 32 && b2 != 9) {
                if (b2 != 61) {
                    break;
                }
                i5++;
            }
            i4--;
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i6 < i4) {
            byte b3 = bArr[i6];
            if (b3 != b && b3 != 13 && b3 != 32 && b3 != 9) {
                if (b3 >= 65 && b3 <= 90) {
                    i2 = b3 - 65;
                } else if (b3 >= 97 && b3 <= 122) {
                    i2 = b3 - 71;
                } else if (b3 >= 48 && b3 <= 57) {
                    i2 = b3 + 4;
                } else if (b3 == 43) {
                    i2 = 62;
                } else {
                    if (b3 != 47) {
                        return null;
                    }
                    i2 = 63;
                }
                i7 = ((byte) i2) | (i7 << 6);
                if (i9 % 4 == 3) {
                    bArr2[i8] = (byte) ((16711680 & i7) >> 16);
                    int i10 = i8 + 2;
                    bArr2[i8 + 1] = (byte) ((65280 & i7) >> 8);
                    i8 += 3;
                    bArr2[i10] = (byte) (i7 & 255);
                }
                i9++;
            }
            i6++;
            b = 10;
        }
        if (i5 > 0) {
            int i11 = i7 << (i5 * 6);
            int i12 = i8 + 1;
            bArr2[i8] = (byte) ((i11 & 16711680) >> 16);
            if (i5 == 1) {
                i8 += 2;
                bArr2[i12] = (byte) ((i11 & 65280) >> 8);
            } else {
                i8 = i12;
            }
        }
        byte[] bArr3 = new byte[i8];
        System.arraycopy(bArr2, 0, bArr3, 0, i8);
        return bArr3;
    }
}
