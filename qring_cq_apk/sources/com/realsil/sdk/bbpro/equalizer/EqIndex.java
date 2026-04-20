package com.realsil.sdk.bbpro.equalizer;

import androidx.annotation.NonNull;
import com.realsil.sdk.core.logger.ZLogger;
import com.realsil.sdk.core.utility.DataConverter;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class EqIndex {
    public static final int INVALID_INDEX = 255;
    public static final boolean VDBG = false;

    @Deprecated
    public AudioEq audioEq;
    public AudioEq compensationAudioEq;
    public byte[] compensationEqInfo;
    public int eqBud;
    public byte[] eqData;

    @Deprecated
    public byte[] eqInfo;
    public int eqType;
    public int index;
    public int mode;
    public boolean modified;
    public String nickName;
    public byte sampleRate;
    public AudioEq uiAudioEq;
    public byte[] uiEqInfo;

    public EqIndex(int i, String str, boolean z, byte b, byte[] bArr) {
        this.eqBud = 2;
        this.eqType = 0;
        this.index = i;
        this.nickName = str;
        this.modified = z;
        this.sampleRate = b;
        this.eqData = bArr;
    }

    public static EqIndex a(byte[] bArr) {
        int i;
        if (bArr == null || bArr.length < 3) {
            ZLogger.v("invalid packet");
            return null;
        }
        byte b = bArr[0];
        int i2 = bArr[1] & 255;
        byte b2 = bArr[2];
        if (bArr.length < i2 + 2 || i2 - 1 <= 0) {
            ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2)));
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 3, bArr2, 0, i);
        return new EqIndex(b, String.format(Locale.US, "EQ %d", Byte.valueOf(b)), true, b2, bArr2);
    }

    public static EqIndex b(byte[] bArr) {
        int i;
        if (bArr == null || bArr.length < 6) {
            ZLogger.v("invalid packet");
            return null;
        }
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        int i2 = ((bArr[4] << 8) | (bArr[3] & 255)) & 65535;
        byte b4 = bArr[5];
        if (bArr.length < i2 + 5 || i2 - 1 <= 0) {
            ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0X%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i2)));
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 6, bArr2, 0, i);
        return new EqIndex(b, String.format(Locale.US, "EQ %d", Byte.valueOf(b)), true, b4, bArr2);
    }

    public static EqIndex c(byte[] bArr) {
        int i;
        if (bArr == null || bArr.length < 7) {
            ZLogger.v("invalid packet");
            return null;
        }
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        byte b4 = bArr[3];
        String strA = a(0, b2, b);
        int i2 = ((bArr[5] << 8) | (bArr[4] & 255)) & 65535;
        byte b5 = bArr[6];
        if (bArr.length < i2 + 6 || i2 - 1 <= 0) {
            ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0X%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i2)));
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 7, bArr2, 0, i);
        return new EqIndex(b2, b, strA, true, b5, bArr2);
    }

    public static EqIndex d(byte[] bArr) {
        int i;
        AudioEq audioEq;
        if (bArr == null || bArr.length < 7) {
            ZLogger.v("invalid packet");
            return null;
        }
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        byte b4 = bArr[3];
        String strA = a(0, b2, b);
        int i2 = ((bArr[5] << 8) | (bArr[4] & 255)) & 65535;
        byte b5 = bArr[6];
        if (bArr.length < i2 + 6 || i2 - 1 <= 0) {
            ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0X%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i2)));
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 7, bArr2, 0, i);
        EqParameterInfo eqParameterInfo = EqParameterInfo.parse(bArr2);
        if (eqParameterInfo != null) {
            ZLogger.v(eqParameterInfo.toString());
            audioEq = new AudioEq(eqParameterInfo.stageNum, eqParameterInfo.globalGain, eqParameterInfo.samplingFreqIndex, eqParameterInfo.accuracy, eqParameterInfo.freq, eqParameterInfo.q, eqParameterInfo.gains, eqParameterInfo.biquadType, null);
        } else {
            ZLogger.d(String.format(Locale.US, "invalid EqParameterInfo, packet.length=%d, eqDataLen=0X%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i2)));
            audioEq = new AudioEq();
        }
        return new EqIndex(0, b2, b, strA, true, b5, null, bArr2, audioEq);
    }

    public static EqIndex e(byte[] bArr) {
        int i;
        AudioEq audioEq;
        if (bArr == null || bArr.length < 8) {
            ZLogger.v("invalid packet");
            return null;
        }
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        byte b4 = bArr[3];
        String strA = a(0, b2, b);
        int i2 = ((bArr[5] << 8) | (bArr[4] & 255)) & 65535;
        byte b5 = bArr[6];
        if (bArr.length < i2 + 6 || i2 - 1 <= 0) {
            ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i2)));
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 7, bArr2, 0, i);
        EqParameterInfo v11 = EqParameterInfo.parseV11(bArr2);
        if (v11 != null) {
            audioEq = new AudioEq(v11.stageNum, v11.globalGain, v11.samplingFreqIndex, v11.accuracy, v11.freq, v11.q, v11.gains, v11.biquadType, null);
        } else {
            ZLogger.d("invalid EqParameterInfo");
            audioEq = new AudioEq();
        }
        return new EqIndex(0, b2, b, strA, true, b5, null, bArr2, audioEq);
    }

    public static EqIndex f(byte[] bArr) {
        int i;
        AudioEq audioEq;
        if (bArr == null || bArr.length < 8) {
            ZLogger.v("invalid packet");
            return null;
        }
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        byte b4 = bArr[3];
        byte b5 = bArr[4];
        String strA = a(b2, b3, b);
        int i2 = ((bArr[6] << 8) | (bArr[5] & 255)) & 65535;
        byte b6 = bArr[7];
        if (bArr.length < i2 + 6 || i2 - 1 <= 0) {
            ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i2)));
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 8, bArr2, 0, i);
        EqParameterInfo v11 = EqParameterInfo.parseV11(bArr2);
        if (v11 != null) {
            audioEq = new AudioEq(v11.stageNum, v11.globalGain, v11.samplingFreqIndex, v11.accuracy, v11.freq, v11.q, v11.gains, v11.biquadType, null);
        } else {
            ZLogger.v("invalid EqParameterInfo");
            audioEq = new AudioEq();
        }
        return new EqIndex(b2, b3, b, strA, true, b6, null, bArr2, audioEq);
    }

    public static EqIndex g(byte[] bArr) {
        int i;
        byte[] bArr2;
        AudioEq audioEq;
        if (bArr == null || bArr.length < 8) {
            ZLogger.v("invalid packet");
            return null;
        }
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        byte b4 = bArr[3];
        byte b5 = bArr[4];
        byte b6 = bArr[5];
        String strA = a(b3, b4, b);
        int i2 = ((bArr[7] << 8) | (bArr[6] & 255)) & 65535;
        byte b7 = bArr[8];
        if (bArr.length < i2 + 6 || i2 - 1 <= 0) {
            ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i2)));
            return null;
        }
        byte[] bArr3 = new byte[i];
        System.arraycopy(bArr, 9, bArr3, 0, i);
        EqParameterInfo v11 = EqParameterInfo.parseV11(bArr3);
        if (v11 != null) {
            bArr2 = bArr3;
            audioEq = new AudioEq(v11.stageNum, v11.globalGain, v11.samplingFreqIndex, v11.accuracy, v11.freq, v11.q, v11.gains, v11.biquadType, null);
        } else {
            bArr2 = bArr3;
            ZLogger.d(String.format(Locale.US, "invalid EqParameterInfo, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i2)));
            audioEq = new AudioEq();
        }
        return new EqIndex(b2, b3, b4, b, strA, true, b7, null, bArr2, audioEq);
    }

    public static EqIndex h(byte[] bArr) {
        AudioEq audioEq;
        if (bArr == null || bArr.length < 8) {
            ZLogger.v("invalid packet");
            return null;
        }
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        byte b4 = bArr[3];
        byte b5 = bArr[4];
        byte b6 = bArr[5];
        String strA = a(b3, b4, b);
        int i = ((bArr[7] << 8) | (bArr[6] & 255)) & 65535;
        if (bArr.length < i + 6 || i <= 0) {
            ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i)));
            return null;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 8, bArr2, 0, i);
        EqParameterInfo v30 = EqParameterInfo.parseV30(bArr2);
        if (v30 != null) {
            audioEq = new AudioEq(v30.stageNum, v30.globalGain, v30.samplingFreqIndex, v30.accuracy, v30.freq, v30.q, v30.gains, v30.biquadType, null);
        } else {
            ZLogger.d(String.format(Locale.US, "invalid EqParameterInfo, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i)));
            audioEq = new AudioEq();
        }
        return new EqIndex(b2, b3, b4, b, strA, true, (byte) 3, null, bArr2, audioEq);
    }

    public static EqIndex i(byte[] bArr) {
        byte b;
        String str;
        byte[] bArr2;
        int i;
        int i2;
        byte[] bArr3;
        AudioEq audioEq;
        byte[] bArr4;
        AudioEq audioEq2;
        AudioEq audioEq3;
        byte[] bArr5;
        int i3;
        AudioEq audioEq4;
        if (bArr != null) {
            int i4 = 8;
            if (bArr.length >= 8) {
                byte b2 = bArr[0];
                byte b3 = bArr[1];
                byte b4 = bArr[2];
                byte b5 = bArr[3];
                byte b6 = bArr[4];
                byte b7 = bArr[5];
                String strA = a(b4, b5, b2);
                int i5 = ((bArr[7] << 8) | (bArr[6] & 255)) & 65535;
                if (bArr.length < i5 + 6 || i5 <= 0) {
                    ZLogger.d(String.format(Locale.US, "invalid eqData, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i5)));
                    return null;
                }
                byte[] bArr6 = new byte[0];
                byte[] bArr7 = new byte[0];
                if (i5 >= 2) {
                    byte b8 = bArr[8];
                    int i6 = bArr[9];
                    byte[] bArr8 = new byte[i6];
                    int i7 = i5 - (i6 + 2);
                    int i8 = 10;
                    if (b8 == 1) {
                        System.arraycopy(bArr, 10, bArr8, 0, i6);
                        EqParameterInfo v30 = EqParameterInfo.parseV30(bArr8);
                        if (v30 != null) {
                            b = b4;
                            bArr2 = bArr7;
                            bArr5 = bArr8;
                            i3 = i7;
                            str = strA;
                            audioEq4 = new AudioEq(v30.stageNum, v30.globalGain, v30.samplingFreqIndex, v30.accuracy, v30.freq, v30.q, v30.gains, v30.biquadType, null);
                        } else {
                            b = b4;
                            str = strA;
                            bArr2 = bArr7;
                            bArr5 = bArr8;
                            i3 = i7;
                            ZLogger.v(String.format(Locale.US, "invalid ui EqParameterInfo, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i5)));
                            audioEq4 = new AudioEq();
                        }
                        i8 = 10;
                    } else {
                        b = b4;
                        str = strA;
                        bArr2 = bArr7;
                        bArr5 = bArr8;
                        i3 = i7;
                        audioEq4 = null;
                    }
                    i4 = i8 + i6;
                    audioEq = audioEq4;
                    bArr3 = bArr5;
                    i2 = i3;
                    i = 2;
                } else {
                    b = b4;
                    str = strA;
                    bArr2 = bArr7;
                    i = 2;
                    i2 = i5;
                    bArr3 = bArr6;
                    audioEq = null;
                }
                if (i2 >= i) {
                    int i9 = i4 + 1;
                    byte b9 = bArr[i4];
                    int i10 = i4 + i;
                    int i11 = bArr[i9];
                    byte[] bArr9 = new byte[i11];
                    if (b9 == i) {
                        System.arraycopy(bArr, i10, bArr9, 0, i11);
                        EqParameterInfo v302 = EqParameterInfo.parseV30(bArr9);
                        if (v302 != null) {
                            audioEq3 = new AudioEq(v302.stageNum, v302.globalGain, v302.samplingFreqIndex, v302.accuracy, v302.freq, v302.q, v302.gains, v302.biquadType, null);
                        } else {
                            ZLogger.v(String.format(Locale.US, "invalid compensation EqParameterInfo, packet.length=%d, eqDataLen=0x%04x(%d)", Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i5)));
                            audioEq3 = new AudioEq();
                        }
                    } else {
                        audioEq3 = null;
                    }
                    audioEq2 = audioEq3;
                    bArr4 = bArr9;
                } else {
                    bArr4 = bArr2;
                    audioEq2 = null;
                }
                return new EqIndex(b3, b == true ? 1 : 0, b5, b2, str, true, (byte) 3, null, bArr3, audioEq, bArr4, audioEq2);
            }
        }
        ZLogger.v("invalid packet");
        return null;
    }

    public static EqIndex parse(int i, byte[] bArr) {
        return (i == 2 || i == 3) ? b(bArr) : (i == 4 || i == 5) ? c(bArr) : i == 256 ? d(bArr) : i == 257 ? e(bArr) : i == 258 ? f(bArr) : (i == 512 || i == 513) ? g(bArr) : i == 768 ? h(bArr) : i >= 769 ? i(bArr) : a(bArr);
    }

    public boolean equals(Object obj) {
        if (obj instanceof EqIndex) {
            EqIndex eqIndex = (EqIndex) obj;
            if (this.eqType == eqIndex.eqType && this.mode == eqIndex.mode && this.index == eqIndex.index) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("EqIndex {");
        Locale locale = Locale.US;
        sb.append(String.format(locale, "\nbud=%d,type=%d, mode=%d, index=%d, nickname=%s, sampleRate=0x%02X", Integer.valueOf(this.eqBud), Integer.valueOf(this.eqType), Integer.valueOf(this.mode), Integer.valueOf(this.index), this.nickName, Byte.valueOf(this.sampleRate)));
        byte[] bArr = this.eqData;
        if (bArr != null) {
            sb.append(String.format(locale, "\neqData=(%d)%s", Integer.valueOf(bArr.length), DataConverter.bytes2Hex(this.eqData)));
        }
        byte[] bArr2 = this.uiEqInfo;
        if (bArr2 != null) {
            sb.append(String.format(locale, "\nuiEqInfo=(%d)%s", Integer.valueOf(bArr2.length), DataConverter.bytes2Hex(this.uiEqInfo)));
            if (this.uiAudioEq != null) {
                sb.append("\n\t" + this.uiAudioEq.toString());
            }
        }
        byte[] bArr3 = this.compensationEqInfo;
        if (bArr3 != null) {
            sb.append(String.format(locale, "\ncompensationEqInfo=(%d)%s", Integer.valueOf(bArr3.length), DataConverter.bytes2Hex(this.compensationEqInfo)));
            if (this.compensationAudioEq != null) {
                sb.append("\n\t" + this.compensationAudioEq.toString());
            }
        }
        sb.append("\n}");
        return sb.toString();
    }

    public EqIndex(int i, int i2, String str, boolean z, byte b, byte[] bArr) {
        this.eqBud = 2;
        this.eqType = 0;
        this.mode = i;
        this.index = i2;
        this.nickName = str;
        this.modified = z;
        this.sampleRate = b;
        this.eqData = bArr;
    }

    public static String a(int i, int i2, int i3) {
        if (i != 0) {
            return String.format(Locale.US, "APT EQ %d", Integer.valueOf(i3));
        }
        if (i2 == 1) {
            return String.format(Locale.US, "Gaming EQ %d", Integer.valueOf(i3));
        }
        if (i2 == 2) {
            return String.format(Locale.US, "ANC EQ %d", Integer.valueOf(i3));
        }
        if (i2 == 4) {
            return String.format(Locale.US, "Voice EQ %d", Integer.valueOf(i3));
        }
        return String.format(Locale.US, "Normal EQ %d", Integer.valueOf(i3));
    }

    public EqIndex(int i, int i2, int i3, String str, boolean z, byte b, byte[] bArr, byte[] bArr2, AudioEq audioEq) {
        this(2, i, i2, i3, str, z, b, bArr, bArr2, audioEq);
    }

    public EqIndex(int i, int i2, int i3, int i4, String str, boolean z, byte b, byte[] bArr, byte[] bArr2, AudioEq audioEq) {
        this.eqBud = i;
        this.eqType = i2;
        this.mode = i3;
        this.index = i4;
        this.nickName = str;
        this.modified = z;
        this.sampleRate = b;
        this.eqData = bArr;
        this.eqInfo = bArr2;
        this.audioEq = audioEq;
        this.uiEqInfo = bArr2;
        this.uiAudioEq = audioEq;
    }

    public EqIndex(int i, int i2, int i3, int i4, String str, boolean z, byte b, byte[] bArr, byte[] bArr2, AudioEq audioEq, byte[] bArr3, AudioEq audioEq2) {
        this.eqBud = i;
        this.eqType = i2;
        this.mode = i3;
        this.index = i4;
        this.nickName = str;
        this.modified = z;
        this.sampleRate = b;
        this.eqData = bArr;
        this.eqInfo = bArr2;
        this.audioEq = audioEq;
        this.uiEqInfo = bArr2;
        this.uiAudioEq = audioEq;
        this.compensationEqInfo = bArr3;
        this.compensationAudioEq = audioEq2;
    }
}
