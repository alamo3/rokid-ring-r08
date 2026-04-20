package com.realsil.sdk.bbpro.equalizer;

import android.content.Context;
import com.realsil.sdk.bbpro.DspConfig;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.protocol.CommandContract;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.equalizer.GetEqInfoReq;
import com.realsil.sdk.bbpro.internal.BaseConnectionManager;
import com.realsil.sdk.bbpro.internal.ModelClient;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.model.DspParams;
import com.realsil.sdk.core.bluetooth.compat.BluetoothUuidCompat;
import com.realsil.sdk.core.bluetooth.connection.le.GattConnParams;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends ModelClient {
    public static final int FS_441K = 44100;
    public static final int FS_48K = 48000;
    public static final int FS_96K = 96000;
    public static final UUID UUID_EQ_QUERY_BASIC_INFO = BluetoothUuidCompat.fromShortValue(769);
    public static final UUID UUID_EQ_QUERY_MIC_BASIC_INFO = BluetoothUuidCompat.fromShortValue(770);
    public static final UUID UUID_SET_EQ_INDEX_PARAMETER = BluetoothUuidCompat.fromShortValue(771);
    public DspConfig e;
    public EqInfo f;
    public byte g;
    public byte[] h;
    public int i;
    public int j;
    public int k;
    public int l;

    public e(Context context, String str) {
        super(context, str);
        this.g = (byte) 0;
        this.i = 0;
        this.j = 1;
        this.k = 2;
        this.l = 0;
        getDspConfig();
    }

    public final int a(double d) {
        int i = (int) d;
        if (i < -12) {
            i = -12;
        }
        if (i > 12) {
            return 12;
        }
        return i;
    }

    public final boolean b(AckPacket ackPacket) {
        int toAckId = ackPacket.getToAckId();
        byte status = ackPacket.getStatus();
        if (toAckId != 523) {
            if (toAckId == 524) {
                if (status != 0) {
                    updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, status);
                    a(status, new EqEntryIndex(1, 0, 0, 3));
                }
                return true;
            }
            if (toAckId == 528) {
                if (status != 0) {
                    if (ModelClient.VDBG) {
                        ZLogger.v(String.format("queryEqBasicInfo failed: 0x%02X", Byte.valueOf(status)));
                    }
                    updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                }
                return true;
            }
            if (toAckId == 532) {
                a(status);
                return true;
            }
            if (toAckId != 3587) {
                switch (toAckId) {
                    case 512:
                        if (status != 0) {
                            int i = this.l;
                            int i2 = this.j;
                            if ((i & i2) == i2) {
                                updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                                a(status, this.g);
                            }
                            int i3 = this.l;
                            int i4 = this.k;
                            if ((i3 & i4) == i4) {
                                updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                                updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, status);
                                a(status, 0, 0);
                            }
                        }
                        this.l = this.i;
                        return true;
                    case BaseConnectionManager.STATE_DATA_SYNC_PROCESSING /* 513 */:
                        if (ModelClient.VDBG) {
                            ZLogger.v(String.format("onEnableAudioEqResponse: 0x%02X", Byte.valueOf(status)));
                        }
                        if (status == 0) {
                            if (ModelClient.VDBG) {
                                ZLogger.v("automate to query eq state after enable eq");
                            }
                            queryEqState();
                        } else {
                            a(status, this.g);
                        }
                        return true;
                    case 514:
                        if (ModelClient.VDBG) {
                            ZLogger.v(String.format("onDisableAudioEqResponse: 0x%02X", Byte.valueOf(status)));
                        }
                        if (status == 0) {
                            if (ModelClient.VDBG) {
                                ZLogger.v("automate to query eq state after disable eq");
                            }
                            queryEqState();
                        } else {
                            a(status, this.g);
                        }
                        return true;
                    case CommandContract.CMD_DSP_GET_PARAM /* 515 */:
                        updateUserTasks(UUID_SET_EQ_INDEX_PARAMETER, status);
                        return true;
                    case 516:
                        if (status != 0) {
                            a(status, (EqIndex) null);
                        }
                        return true;
                    case GattConnParams.GATT_MAX_MTU_SIZE /* 517 */:
                        a(status, 0);
                        return true;
                    case 518:
                        if (status != 0) {
                            if (ModelClient.VDBG) {
                                ZLogger.v(String.format("onGetAudioEqIndexResponse: 0x%02X", Byte.valueOf(status)));
                            }
                            updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                            a(status, new EqEntryIndex(0, 0, 0, 3));
                        }
                        return true;
                    default:
                        return false;
                }
            }
            if (getEqSpecVersion() <= 3) {
                if (status != 0) {
                    updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, status);
                    a(status, new EqEntryIndex(0, 1, 0, 3));
                }
                return true;
            }
        }
        a(status, 1);
        return true;
    }

    public byte[] calculateEq(AudioEq audioEq) {
        return calculateEq(EqUtils.wrapperFs(audioEq.getSampleRate()), audioEq.getGlobalGain(), audioEq.getStageNum(), audioEq.getGains(), audioEq.getFreq(), audioEq.getQ(), audioEq.getBiquadType());
    }

    public List calculateEqWrapper(AudioEq audioEq) {
        return calculateEqWrapper(audioEq.getGlobalGain(), audioEq.getStageNum(), audioEq.getGains(), audioEq.getFreq(), audioEq.getQ(), audioEq.getBiquadType());
    }

    public AudioEq decodeAudioEq(byte[] bArr) {
        return decodeAudioEq((byte) 3, bArr, bArr.length);
    }

    public DspConfig getDspConfig() {
        if (this.e == null) {
            this.e = new DspConfig();
        }
        return this.e;
    }

    public EqInfo getEqInfo() {
        if (this.f == null) {
            this.f = new EqInfo();
        }
        return this.f;
    }

    public int getEqMechanism() {
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion >= 4) {
            return 2;
        }
        return eqSpecVersion >= 1 ? 1 : 0;
    }

    public int getEqSpecVersion() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return 0;
        }
        return vendorDeviceInfo.getEqSpecVersion();
    }

    public boolean isAncEnabled() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.isAncEnabled();
    }

    public boolean isAncEqSupported() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.isAncEqConfigureSupported();
    }

    public boolean isEqEnabled() {
        return this.g == 1;
    }

    public boolean isEqIndexFeatureSupported() {
        return true;
    }

    public boolean isEqOnOffSupported() {
        return getEqSpecVersion() < 4;
    }

    public boolean isGamingModeEnabled() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.getGamingModeInfo().isGamingModeEnabled();
    }

    public boolean isGamingModeEqFeatureSupported() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.isGamingModeEqSupported();
    }

    public boolean isGamingModeSupported() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        if (vendorDeviceInfo == null) {
            return false;
        }
        return vendorDeviceInfo.isGamingModeSupported();
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public boolean processAckPacket(AckPacket ackPacket) {
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion != 0 && eqSpecVersion >= 1) {
            return b(ackPacket);
        }
        return a(ackPacket);
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public void processDeviceInfoChanged(DeviceInfo deviceInfo, int i) {
        super.processDeviceInfoChanged(deviceInfo, i);
        if (i == 21) {
            boolean z = getEqInfo().gamingModeEnabled != deviceInfo.getGamingModeInfo().isGamingModeEnabled();
            getEqInfo().setGamingModeEnabled(deviceInfo.getGamingModeInfo().isGamingModeEnabled());
            updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
            if (z) {
                a(deviceInfo.isGamingModeEnabled());
            }
        }
    }

    @Override // com.realsil.sdk.bbpro.internal.ModelClient
    public boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion != 0 && eqSpecVersion >= 1) {
            return b(transportLayerPacket);
        }
        return a(transportLayerPacket);
    }

    public BeeError queryEqState() {
        this.l |= this.j;
        return sendAppReq(new GetEqInfoReq.Builder((byte) 0).build());
    }

    public EqWrapper wrapperAudioEq(AudioEq audioEq) {
        List<EqWrapper> listCalculateEqWrapper = calculateEqWrapper(audioEq.getGlobalGain(), audioEq.getStageNum(), audioEq.getGains(), audioEq.getFreq(), audioEq.getQ(), audioEq.getBiquadType());
        if (listCalculateEqWrapper != null && listCalculateEqWrapper.size() > 0) {
            for (EqWrapper eqWrapper : listCalculateEqWrapper) {
                if (eqWrapper.sampleRate == audioEq.getSampleRate()) {
                    return eqWrapper;
                }
            }
        }
        return null;
    }

    public final boolean a(AckPacket ackPacket) {
        int toAckId = ackPacket.getToAckId();
        byte status = ackPacket.getStatus();
        switch (toAckId) {
            case 516:
                updateUserTasks(UUID_SET_EQ_INDEX_PARAMETER, status);
                return true;
            case GattConnParams.GATT_MAX_MTU_SIZE /* 517 */:
                if (status != 0) {
                    if (ModelClient.VDBG) {
                        ZLogger.v(String.format("onGetAudioEqResponse: 0x%02X", Byte.valueOf(status)));
                    }
                    a(status, (byte) 0, (byte[]) null);
                }
                return true;
            case 518:
                if (ModelClient.VDBG) {
                    ZLogger.v(String.format("onClearAudioEqResponse: 0x%02X", Byte.valueOf(status)));
                }
                List<MCB> list = this.mCallbacks;
                if (list != 0 && list.size() > 0) {
                    Iterator it = this.mCallbacks.iterator();
                    while (it.hasNext()) {
                        ((EqModelCallback) it.next()).onClearAudioEqResponse(status);
                    }
                } else if (ModelClient.VDBG) {
                    ZLogger.v("no callback registered");
                }
                return true;
            case 519:
                if (status != 0) {
                    List<MCB> list2 = this.mCallbacks;
                    if (list2 == 0 || list2.size() <= 0) {
                        ZLogger.v(ModelClient.TDBG, "no callback registered");
                    } else {
                        if (ModelClient.VDBG) {
                            ZLogger.v("not support eq index for old framework, just use realtime eq as default");
                        }
                        Iterator it2 = this.mCallbacks.iterator();
                        while (it2.hasNext()) {
                            ((EqModelCallback) it2.next()).onAudioEqIndexReport((byte) 0, 512, 512);
                        }
                    }
                }
                return true;
            case 520:
                a(status, 0);
                return true;
            default:
                return false;
        }
    }

    public List calculateEqWrapper(double d, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return calculateEqWrapper(new byte[]{3, 4, 6}, d, i, dArr, dArr2, dArr3, iArr, false);
    }

    public AudioEq decodeAudioEq(byte b, byte[] bArr) {
        return decodeAudioEq(b, bArr, bArr.length);
    }

    public byte[] calculateEq(double d, double d2, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return getDspConfig().calculateEqNative(d, d2, i, dArr, dArr2, dArr3, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.realsil.sdk.bbpro.equalizer.AudioEq decodeAudioEq(byte r16, byte[] r17, int r18) {
        /*
            r15 = this;
            r0 = r16
            r11 = r17
            r1 = r18
            r12 = 0
            if (r11 == 0) goto Lc
            int r2 = r11.length
            if (r2 >= r1) goto Lf
        Lc:
            r14 = r15
            goto L96
        Lf:
            r2 = 6
            r3 = 3
            r4 = 4
            if (r0 != r3) goto L15
            goto L21
        L15:
            if (r0 != r4) goto L1b
            r5 = 48000(0xbb80, float:6.7262E-41)
            goto L24
        L1b:
            if (r0 != r2) goto L21
            r5 = 96000(0x17700, float:1.34525E-40)
            goto L24
        L21:
            r5 = 44100(0xac44, float:6.1797E-41)
        L24:
            int r6 = r1 + 8
            byte[] r6 = new byte[r6]
            r7 = 0
            r6[r7] = r7
            r8 = 1
            r6[r8] = r7
            int r8 = r1 + 4
            r9 = r8 & 255(0xff, float:3.57E-43)
            byte r9 = (byte) r9
            r10 = 2
            r6[r10] = r9
            r9 = 8
            int r8 = r8 >> r9
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r6[r3] = r8
            r6[r4] = r7
            r3 = 5
            r6[r3] = r7
            r6[r2] = r7
            r2 = 7
            r6[r2] = r7
            if (r1 <= 0) goto L4d
            java.lang.System.arraycopy(r11, r7, r6, r9, r1)
        L4d:
            com.realsil.sdk.bbpro.DspConfig r1 = r15.getDspConfig()     // Catch: java.lang.Exception -> L68
            com.realsil.sdk.bbpro.DspConfig$SigProcEQ_T r1 = r1.parseEq(r6, r5)     // Catch: java.lang.Exception -> L68
        L55:
            int r2 = r1.StageNum     // Catch: java.lang.Exception -> L68
            if (r7 >= r2) goto L6e
            double[] r2 = r1.Q     // Catch: java.lang.Exception -> L68
            r3 = r2[r7]     // Catch: java.lang.Exception -> L68
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L6b
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r2[r7] = r3     // Catch: java.lang.Exception -> L68
            goto L6b
        L68:
            r0 = move-exception
            r14 = r15
            goto L8e
        L6b:
            int r7 = r7 + 1
            goto L55
        L6e:
            com.realsil.sdk.bbpro.equalizer.AudioEq r13 = new com.realsil.sdk.bbpro.equalizer.AudioEq     // Catch: java.lang.Exception -> L68
            int r2 = r1.StageNum     // Catch: java.lang.Exception -> L68
            double r3 = r1.GlobalGain     // Catch: java.lang.Exception -> L68
            r14 = r15
            int r3 = r15.a(r3)     // Catch: java.lang.Exception -> L8d
            double r3 = (double) r3     // Catch: java.lang.Exception -> L8d
            int r6 = r1.Accuracy     // Catch: java.lang.Exception -> L8d
            double[] r7 = r1.Freq     // Catch: java.lang.Exception -> L8d
            double[] r8 = r1.Q     // Catch: java.lang.Exception -> L8d
            double[] r9 = r1.Gain     // Catch: java.lang.Exception -> L8d
            int[] r10 = r1.BiquadType     // Catch: java.lang.Exception -> L8d
            r1 = r13
            r5 = r16
            r11 = r17
            r1.<init>(r2, r3, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L8d
            return r13
        L8d:
            r0 = move-exception
        L8e:
            java.lang.String r0 = r0.toString()
            com.realsil.sdk.core.logger.ZLogger.w(r0)
            return r12
        L96:
            boolean r1 = com.realsil.sdk.bbpro.internal.ModelClient.DBG
            java.util.Locale r2 = java.util.Locale.US
            java.lang.Byte r0 = java.lang.Byte.valueOf(r16)
            java.lang.String r3 = com.realsil.sdk.core.utility.DataConverter.bytes2Hex(r17)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3}
            java.lang.String r3 = "invalid eqSampleRate=0x%02x, eqData=%s"
            java.lang.String r0 = java.lang.String.format(r2, r3, r0)
            com.realsil.sdk.core.logger.ZLogger.w(r1, r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.bbpro.equalizer.e.decodeAudioEq(byte, byte[], int):com.realsil.sdk.bbpro.equalizer.AudioEq");
    }

    public List calculateEqWrapper(byte[] bArr, double d, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return calculateEqWrapper(bArr, d, i, dArr, dArr2, dArr3, iArr, false);
    }

    public List calculateEqWrapper(byte[] bArr, double d, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr, boolean z) {
        byte[] bArrCalculateEq;
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            double dWrapperFs = EqUtils.wrapperFs(b);
            if (z) {
                double[] dArrCorrectGains = getDspConfig().correctGains(dWrapperFs, i, dArr, dArr2, dArr3);
                ZLogger.v(ModelClient.DBG, "correctGains=" + Arrays.toString(dArrCorrectGains));
                bArrCalculateEq = calculateEq(dWrapperFs, d, i, dArrCorrectGains, dArr2, dArr3, iArr);
            } else {
                bArrCalculateEq = calculateEq(dWrapperFs, d, i, dArr, dArr2, dArr3, iArr);
            }
            if (bArrCalculateEq != null && bArrCalculateEq.length > 0) {
                int length = bArrCalculateEq.length - 12;
                if (length <= 0) {
                    ZLogger.v("invalid eqDataLength: " + length);
                    return arrayList;
                }
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArrCalculateEq, 12, bArr2, 0, length);
                arrayList.add(new EqWrapper(b, bArr2));
            }
        }
        return arrayList;
    }

    public final boolean a(TransportLayerPacket transportLayerPacket) {
        int opcode = transportLayerPacket.getOpcode();
        byte[] parameters = transportLayerPacket.getParameters();
        byte[] payload = transportLayerPacket.getPayload();
        switch (opcode) {
            case BaseConnectionManager.STATE_DATA_SYNC_PROCESSING /* 513 */:
                if (parameters != null && parameters.length > 0) {
                    List<MCB> list = this.mCallbacks;
                    if (list != 0 && !list.isEmpty()) {
                        Iterator it = this.mCallbacks.iterator();
                        while (it.hasNext()) {
                            ((EqModelCallback) it.next()).onDspStatusChanged(parameters[0]);
                        }
                    } else if (ModelClient.TDBG) {
                        ZLogger.v("no callback registered");
                    }
                }
                return true;
            case 514:
            default:
                return false;
            case CommandContract.CMD_DSP_GET_PARAM /* 515 */:
                if (parameters != null && parameters.length > 18) {
                    DspParams dspParams = new DspParams(parameters);
                    List<MCB> list2 = this.mCallbacks;
                    if (list2 != 0 && !list2.isEmpty()) {
                        Iterator it2 = this.mCallbacks.iterator();
                        while (it2.hasNext()) {
                            ((EqModelCallback) it2.next()).onDspParamsChanged(dspParams);
                        }
                    } else if (ModelClient.TDBG) {
                        ZLogger.v("no callback registered");
                    }
                }
                return true;
            case 516:
                a(parameters);
                return true;
            case GattConnParams.GATT_MAX_MTU_SIZE /* 517 */:
                com.realsil.sdk.bbpro.d.b bVarA = com.realsil.sdk.bbpro.d.b.a(payload);
                if (bVarA != null) {
                    ZLogger.v(ModelClient.DBG, bVarA.toString());
                    List<MCB> list3 = this.mCallbacks;
                    if (list3 != 0 && !list3.isEmpty()) {
                        Iterator it3 = this.mCallbacks.iterator();
                        while (it3.hasNext()) {
                            ((EqModelCallback) it3.next()).onAudioEqIndexReport((byte) 0, bVarA.b, bVarA.c);
                        }
                    } else if (ModelClient.TDBG) {
                        ZLogger.v("no callback registered");
                    }
                }
                return true;
        }
    }

    public final boolean b(TransportLayerPacket transportLayerPacket) {
        EqWrapper eqWrapperWrapperAudioEq;
        transportLayerPacket.getPayload();
        int opcode = transportLayerPacket.getOpcode();
        byte[] parameters = transportLayerPacket.getParameters();
        if (opcode != 518) {
            if (opcode != 520) {
                if (opcode != 3585) {
                    switch (opcode) {
                        case 512:
                            if (parameters != null && parameters.length >= 1) {
                                byte b = parameters[0];
                                if (b == 0) {
                                    if (parameters.length >= 2) {
                                        this.g = parameters[1];
                                        getEqInfo().setEqEnabled(parameters[1] == 1);
                                        ZLogger.v(getEqInfo().toString());
                                        updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                                    }
                                    a((byte) 0, this.g);
                                } else if (b == 1) {
                                    getEqInfo().updateEqConfigure1(parameters);
                                    updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                                    updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, (byte) 0);
                                    a((byte) 0, getEqInfo().normalModeEntryNumber, getEqInfo().gamingModeEntryNumber);
                                } else {
                                    ZLogger.v(ModelClient.VDBG, String.format(Locale.US, "Unknown query type: 0x%02X", Byte.valueOf(b)));
                                }
                            }
                            return true;
                        case BaseConnectionManager.STATE_DATA_SYNC_PROCESSING /* 513 */:
                            int eqSpecVersion = getEqSpecVersion();
                            EqIndex eqIndex = EqIndex.parse(eqSpecVersion, parameters);
                            if (eqIndex != null) {
                                if (eqSpecVersion == 2 || eqSpecVersion == 3 || eqSpecVersion == 4 || eqSpecVersion == 5) {
                                    eqIndex.uiAudioEq = decodeAudioEq(eqIndex.sampleRate, eqIndex.eqData);
                                } else if ((eqSpecVersion == 256 || eqSpecVersion == 257 || eqSpecVersion >= 258) && (eqWrapperWrapperAudioEq = wrapperAudioEq(eqIndex.uiAudioEq)) != null) {
                                    eqIndex.eqData = eqWrapperWrapperAudioEq.eqData;
                                }
                            }
                            a((byte) 0, eqIndex);
                            return true;
                        case 514:
                            d dVarB = d.b(parameters);
                            if (dVarB != null) {
                                getEqInfo().setEqActiveIndex(dVarB.a, dVarB.b, dVarB.c);
                                ZLogger.v(getEqInfo().toString());
                                updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                                a((byte) 0, dVarB.a());
                            }
                            return true;
                        default:
                            return false;
                    }
                }
                if (getEqSpecVersion() <= 3) {
                    ZLogger.v(ModelClient.VDBG, "process EVENT_GAMING_MODE_EQ_INDEX");
                    if (parameters != null && parameters.length >= 1) {
                        getEqInfo().setEqActiveIndex(0, 1, parameters[0]);
                        updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                        a((byte) 0, new EqEntryIndex(0, 1, parameters[0], 2));
                    }
                    return true;
                }
            }
            c cVarA = c.a(getEqSpecVersion(), parameters);
            if (cVarA != null) {
                getEqInfo().setEqBasicInfo(getEqSpecVersion(), cVarA);
                updateUserTasks(UUID_EQ_QUERY_BASIC_INFO, (byte) 0);
                updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, (byte) 0);
            }
            return true;
        }
        d dVarA = d.a(parameters);
        if (dVarA != null) {
            getEqInfo().setEqActiveIndex(dVarA.a, dVarA.b, dVarA.c);
            updateUserTasks(UUID_EQ_QUERY_MIC_BASIC_INFO, (byte) 0);
            a((byte) 0, dVarA.a());
        }
        return true;
    }

    public final void a(byte[] bArr) {
        com.realsil.sdk.bbpro.d.a aVarA = com.realsil.sdk.bbpro.d.a.a(bArr);
        if (aVarA == null) {
            this.h = null;
            return;
        }
        byte b = aVarA.b();
        if (b == -1) {
            this.h = null;
            a((byte) 0, aVarA.a(), aVarA.c());
        } else {
            if (b == 1) {
                this.h = aVarA.c();
                return;
            }
            if (b == 2) {
                this.h = aVarA.c(this.h);
            } else {
                if (b != 3) {
                    return;
                }
                a((byte) 0, aVarA.a(), aVarA.c(this.h));
                this.h = null;
            }
        }
    }

    public final void a(byte b, byte b2) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            ZLogger.v(ModelClient.DBG, String.format("dispatchAudioEqStateChanged: 0x%02X, state=0x%02X", Byte.valueOf(b), Byte.valueOf(b2)));
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqStateReport(b, b2);
            }
            return;
        }
        if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public final void a(boolean z) {
        ZLogger.v(ModelClient.VDBG, String.format("dispatchGamingModeStateChanged:%b", Boolean.valueOf(z)));
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onGamingModeStatusChanged(z);
            }
        } else if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public final void a(byte b, int i, int i2) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqEntryNumberReport((byte) 0, i, i2);
            }
        } else if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public void a(byte b, int i, EqInfo eqInfo) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                ZLogger.v(String.format(Locale.US, "dispatchAudioEqBasicInfoReport: 0x%02X, mode=%d, eqInfo=%s", Byte.valueOf(b), Integer.valueOf(i), eqInfo.toString()));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqBasicInfoReport(b, i, eqInfo);
            }
            return;
        }
        if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public void a(byte b, int i) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                ZLogger.v(String.format(Locale.US, "dispatchSetAudioEqIndexResponse: 0x%02X, eqType=%02X", Byte.valueOf(b), Integer.valueOf(i)));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onSetAudioEqIndexResponse(b, i);
            }
            return;
        }
        if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public void b(byte b, int i, EqInfo eqInfo) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                ZLogger.v(String.format(Locale.US, "dispatchMicAudioEqBasicInfoReport: 0x%02X, mode=%d, eqInfo=%s", Byte.valueOf(b), Integer.valueOf(i), eqInfo.toString()));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onMicAudioEqBasicInfoReport(b, i, eqInfo);
            }
            return;
        }
        if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public void a(byte b) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                ZLogger.v(String.format(Locale.US, "dispatchResetAudioEqIndexResponse: 0x%02X", Byte.valueOf(b)));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onResetAudioEqIndexResponse(b);
            }
            return;
        }
        if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public void a(byte b, EqEntryIndex eqEntryIndex) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                ZLogger.v(String.format(Locale.US, "dispatchAudioEqEntryIndexChanged: 0x%02X, %s", Byte.valueOf(b), eqEntryIndex.toString()));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqEntryIndexReport(b, eqEntryIndex);
            }
            return;
        }
        if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public void a(byte b, EqIndex eqIndex) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                ZLogger.v(String.format("dispatchAudioEqIndexParamsReport: 0x%02X, %s", Byte.valueOf(b), eqIndex != null ? eqIndex.toString() : ""));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onAudioEqIndexParamsReport(b, eqIndex);
            }
            return;
        }
        if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public void a(byte b, int i, int i2, int i3) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            if (ModelClient.VDBG) {
                ZLogger.v(String.format(Locale.US, "dispatchSetAudioEqIndexParamsResponse: 0x%02X, eqType=%d,eqMode=%d,eqIndex=%d", Byte.valueOf(b), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onSetAudioEqIndexParamsResponse(b, i, i2, i3);
            }
            return;
        }
        if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }

    public final void a(byte b, byte b2, byte[] bArr) {
        List<MCB> list = this.mCallbacks;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                ((EqModelCallback) it.next()).onDspAudioEqReport(b, b2, bArr);
            }
        } else if (ModelClient.TDBG) {
            ZLogger.v("no callback registered");
        }
    }
}
