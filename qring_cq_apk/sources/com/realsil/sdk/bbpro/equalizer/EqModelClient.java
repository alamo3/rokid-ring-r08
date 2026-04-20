package com.realsil.sdk.bbpro.equalizer;

import android.content.Context;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.DspConfig;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.protocol.CommandContract;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.CommandFactory;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.equalizer.GetEqEntryIndexReq;
import com.realsil.sdk.bbpro.equalizer.GetEqIndexParameterReq;
import com.realsil.sdk.bbpro.equalizer.GetEqInfoReq;
import com.realsil.sdk.bbpro.equalizer.ResetEqDataReq;
import com.realsil.sdk.bbpro.equalizer.SetEqEntryIndexReq;
import com.realsil.sdk.bbpro.equalizer.SetEqIndexParameterReq;
import com.realsil.sdk.bbpro.equalizer.a;
import com.realsil.sdk.bbpro.equalizer.b;
import com.realsil.sdk.bbpro.equalizer.f;
import com.realsil.sdk.bbpro.internal.ModelClient;
import com.realsil.sdk.bbpro.internal.UserTask;
import com.realsil.sdk.bbpro.j.d;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.profile.MmiReq;
import com.realsil.sdk.bbpro.vendor.VendorModelClient;
import com.realsil.sdk.core.bluetooth.connection.le.GattConnParams;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class EqModelClient extends com.realsil.sdk.bbpro.equalizer.e {
    public static volatile EqModelClient m;

    public class a extends UserTask {
        public a(int i, UUID uuid) {
            super(i, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            ZLogger.v(ModelClient.DBG, "queryEqEntryNumber ...");
            startSubTask(false);
            if (EqModelClient.this.queryEqEntryNumber().code != 0) {
                stopSubTask();
                ZLogger.w("queryEqEntryNumber failed");
                return;
            }
            waitTaskComplete();
            ZLogger.v(ModelClient.DBG, String.format(Locale.US, "getMicEqEntryIndex(eqMode=%d) ...", 0));
            startSubTask(false);
            if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(1, 0).build()).code != 0) {
                stopSubTask();
                ZLogger.w("getMicEqEntryIndex failed");
            } else {
                waitTaskComplete();
                EqModelClient eqModelClient = EqModelClient.this;
                eqModelClient.b((byte) 0, 0, eqModelClient.getEqInfo());
                EqModelClient.this.removeTask(this);
            }
        }
    }

    public class b extends UserTask {
        public b(int i, UUID uuid) {
            super(i, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            ZLogger.v(ModelClient.DBG, "queryEqBasicInfo ...");
            startSubTask(false);
            if (EqModelClient.this.sendAppReq(new f.b().a()).code != 0) {
                stopSubTask();
                ZLogger.w("queryEqBasicInfo failed");
            } else {
                waitTaskComplete();
                EqModelClient eqModelClient = EqModelClient.this;
                eqModelClient.b((byte) 0, 0, eqModelClient.getEqInfo());
                EqModelClient.this.removeTask(this);
            }
        }
    }

    public class c extends UserTask {
        public c(int i, UUID uuid) {
            super(i, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                ZLogger.v(ModelClient.DBG, "queryGamingModeState ...");
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    ZLogger.w("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            } else {
                ZLogger.v(ModelClient.DBG, "gaming mode not supported");
            }
            ZLogger.v(ModelClient.DBG, "queryEqEntryNumber and  ...");
            startSubTask(false);
            if (EqModelClient.this.getAudioEqSettingIndex().code != 0) {
                stopSubTask();
                ZLogger.w("queryEqEntryNumber failed");
                return;
            }
            waitTaskComplete();
            int i = (EqModelClient.this.isGamingModeEqFeatureSupported() && EqModelClient.this.isGamingModeEnabled()) ? 1 : 0;
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, i, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    public class d extends UserTask {
        public d(int i, UUID uuid) {
            super(i, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                ZLogger.v(ModelClient.DBG, "queryGamingModeState ...");
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    ZLogger.w("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            } else {
                ZLogger.v(ModelClient.DBG, "gaming mode not supported");
            }
            ZLogger.v(ModelClient.DBG, "queryEqState ...");
            startSubTask(false);
            if (EqModelClient.this.queryEqState().code != 0) {
                stopSubTask();
                ZLogger.w("queryEqState failed");
                return;
            }
            waitTaskComplete();
            ZLogger.v(ModelClient.DBG, "queryEqEntryNumber ...");
            startSubTask(false);
            if (EqModelClient.this.queryEqEntryNumber().code != 0) {
                stopSubTask();
                ZLogger.w("queryEqEntryNumber failed");
                return;
            }
            waitTaskComplete();
            boolean z = ModelClient.DBG;
            Locale locale = Locale.US;
            ZLogger.v(z, String.format(locale, "getEqEntryIndex(eqMode=%d) ...", 0));
            startSubTask(false);
            if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 0).build()).code != 0) {
                stopSubTask();
                ZLogger.w("getEqEntryIndex failed");
                return;
            }
            waitTaskComplete();
            ZLogger.v(ModelClient.DBG, String.format(locale, "getEqEntryIndex(eqMode=%d) ...", 1));
            startSubTask(false);
            if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 1).build()).code != 0) {
                stopSubTask();
                ZLogger.w("getEqEntryIndex failed");
                return;
            }
            waitTaskComplete();
            int i = (EqModelClient.this.isGamingModeEqFeatureSupported() && EqModelClient.this.isGamingModeEnabled()) ? 1 : 0;
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, i, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    public class e extends UserTask {
        public e(int i, UUID uuid) {
            super(i, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                ZLogger.v(ModelClient.DBG, "queryGamingModeState ...");
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    ZLogger.w("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            }
            ZLogger.v(ModelClient.DBG, "queryEqEntryNumber ...");
            startSubTask(false);
            if (EqModelClient.this.queryEqEntryNumber().code != 0) {
                stopSubTask();
                ZLogger.w("queryEqEntryNumber failed");
                return;
            }
            waitTaskComplete();
            boolean z = ModelClient.DBG;
            Locale locale = Locale.US;
            ZLogger.v(z, String.format(locale, "getSpkEqEntryIndex(eqMode=%d) ...", 0));
            startSubTask(false);
            if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 0).build()).code != 0) {
                stopSubTask();
                ZLogger.w("getEqEntryIndex failed");
                return;
            }
            waitTaskComplete();
            if (EqModelClient.this.isGamingModeEqFeatureSupported()) {
                ZLogger.v(ModelClient.DBG, String.format(locale, "getSpkEqEntryIndex(eqMode=%d) ...", 1));
                startSubTask(false);
                if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 1).build()).code != 0) {
                    stopSubTask();
                    ZLogger.w("getEqEntryIndex failed");
                    return;
                }
                waitTaskComplete();
            }
            if (EqModelClient.this.isAncEqSupported()) {
                ZLogger.v(ModelClient.DBG, String.format(locale, "getSpkEqEntryIndex(eqMode=%d) ...", 2));
                startSubTask(false);
                if (EqModelClient.this.getEqEntryIndex(new GetEqEntryIndexReq.Builder(0, 2).build()).code != 0) {
                    stopSubTask();
                    ZLogger.w("getEqEntryIndex failed");
                    return;
                }
                waitTaskComplete();
            }
            int iA = EqModelClient.this.a();
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, iA, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    public class f extends UserTask {
        public f(int i, UUID uuid) {
            super(i, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                ZLogger.v(ModelClient.DBG, "queryGamingModeState ...");
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    ZLogger.w("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            }
            ZLogger.v(ModelClient.DBG, "queryEqBasicInfo ...");
            startSubTask(false);
            if (EqModelClient.this.sendAppReq(new f.b().a()).code != 0) {
                stopSubTask();
                ZLogger.w("queryEqBasicInfo failed");
                return;
            }
            waitTaskComplete();
            int iA = EqModelClient.this.a();
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, iA, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    public class g extends UserTask {
        public g(int i, UUID uuid) {
            super(i, uuid);
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            if (EqModelClient.this.isGamingModeSupported()) {
                ZLogger.v(ModelClient.DBG, "queryGamingModeState ...");
                startSubTask(false);
                if (EqModelClient.this.getGamingModeState().code != 0) {
                    stopSubTask();
                    ZLogger.w("queryGamingModeState failed");
                    return;
                }
                waitTaskComplete();
            }
            if (EqModelClient.this.isGamingModeEqFeatureSupported()) {
                ZLogger.v(ModelClient.DBG, String.format(Locale.US, "querySpkEqBasicInfo(eqMode=%d, state, number, active index) ...", 1));
                startSubTask(false);
                if (EqModelClient.this.sendVendorCommand(new f.b().a(1).a().encode()).code != 0) {
                    stopSubTask();
                    ZLogger.w("queryEqBasicInfo failed");
                    return;
                }
                waitTaskComplete();
            }
            if (EqModelClient.this.isAncEqSupported()) {
                ZLogger.v(ModelClient.DBG, String.format(Locale.US, "querySpkEqBasicInfo(eqMode=%d, state, number, active index) ...", 2));
                startSubTask(false);
                if (EqModelClient.this.sendVendorCommand(new f.b().a(2).a().encode()).code != 0) {
                    stopSubTask();
                    ZLogger.w("queryEqBasicInfo failed");
                    return;
                }
                waitTaskComplete();
            }
            ZLogger.v(ModelClient.DBG, String.format(Locale.US, "querySpkEqBasicInfo(eqMode=%d, state, number, active index) ...", 0));
            startSubTask(false);
            if (EqModelClient.this.sendVendorCommand(new f.b().a(0).a().encode()).code != 0) {
                stopSubTask();
                ZLogger.w("queryEqBasicInfo failed");
                return;
            }
            waitTaskComplete();
            int iA = EqModelClient.this.a();
            EqModelClient eqModelClient = EqModelClient.this;
            eqModelClient.a((byte) 0, iA, eqModelClient.getEqInfo());
            EqModelClient.this.removeTask(this);
        }
    }

    public class h extends UserTask {
        public final /* synthetic */ SetEqIndexParameterReq k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, UUID uuid, SetEqIndexParameterReq setEqIndexParameterReq) {
            super(i, uuid);
            this.k = setEqIndexParameterReq;
        }

        @Override // com.realsil.sdk.bbpro.internal.UserTask, java.lang.Runnable
        public void run() {
            super.run();
            startSubTask(true);
            if (ModelClient.VDBG) {
                ZLogger.v(this.k.toString());
            }
            int eqSpecVersion = EqModelClient.this.getEqSpecVersion();
            List<byte[]> listEncode = this.k.encode(EqModelClient.this.getChannelType(), eqSpecVersion);
            if (listEncode != null && !listEncode.isEmpty()) {
                BeeError beeError = new BeeError(0);
                Iterator<byte[]> it = listEncode.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    beeError = EqModelClient.this.sendVendorData(it.next());
                    if (beeError.code != 0) {
                        ZLogger.w("setEqIndexParameter failed");
                        break;
                    }
                }
                if (beeError.code != 0) {
                    stopSubTask();
                    EqModelClient.this.a((byte) 5, this.k.getEqType(), this.k.getEqMode(), this.k.getEqIndex());
                } else {
                    waitTaskComplete();
                    EqModelClient.this.a(getTaskStatus(), this.k.getEqType(), this.k.getEqMode(), this.k.getEqIndex());
                }
            }
            EqModelClient.this.removeTask(this);
        }
    }

    public EqModelClient(Context context, String str) {
        super(context, str);
    }

    @Deprecated
    public static EqModelClient getInstance() {
        if (m == null) {
            ZLogger.w("please call setup(Context, BeeProManager) first");
        }
        return m;
    }

    @Deprecated
    public static void initialize(Context context) {
        if (m == null) {
            synchronized (EqModelClient.class) {
                try {
                    if (m == null) {
                        m = new EqModelClient(context.getApplicationContext(), "");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final BeeError b() {
        return execute(new c(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    public final BeeError c() {
        return execute(new d(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ byte[] calculateEq(double d2, double d3, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return super.calculateEq(d2, d3, i, dArr, dArr2, dArr3, iArr);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ List calculateEqWrapper(double d2, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return super.calculateEqWrapper(d2, i, dArr, dArr2, dArr3, iArr);
    }

    public BeeError clearDspAudioEQ() {
        return sendVendorCommand(CommandFactory.fromCommandId(518));
    }

    public final BeeError d() {
        return execute(new e(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ AudioEq decodeAudioEq(byte b2, @NonNull byte[] bArr) {
        return super.decodeAudioEq(b2, bArr);
    }

    public BeeError disableEq() {
        return sendAppReq(new a.b().a());
    }

    public final BeeError e() {
        return execute(new f(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    public BeeError enableEq() {
        return sendAppReq(new b.C0362b().a());
    }

    public final BeeError f() {
        return execute(new g(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_BASIC_INFO));
    }

    public BeeError getAudioEqSettingIndex() {
        return sendVendorCommand(CommandFactory.fromCommandId(519));
    }

    public BeeError getDspAudioEQ() {
        return sendVendorCommand(CommandFactory.fromCommandId(GattConnParams.GATT_MAX_MTU_SIZE));
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ DspConfig getDspConfig() {
        return super.getDspConfig();
    }

    public BeeError getDspParams() {
        return sendVendorCommand(CommandFactory.fromCommandId(CommandContract.CMD_DSP_GET_PARAM));
    }

    public BeeError getEqEntryIndex(@NonNull GetEqEntryIndexReq getEqEntryIndexReq) {
        return sendVendorCommand(getEqEntryIndexReq.encode(getEqSpecVersion()));
    }

    @Deprecated
    public BeeError getEqIndexParameter(byte b2) {
        return getEqIndexParameter(new GetEqIndexParameterReq.Builder(0, 0, b2).build());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ EqInfo getEqInfo() {
        return super.getEqInfo();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ int getEqMechanism() {
        return super.getEqMechanism();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ int getEqSpecVersion() {
        return super.getEqSpecVersion();
    }

    public BeeError getGamingModeState() {
        return sendAppReq(new d.b().a());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isAncEnabled() {
        return super.isAncEnabled();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isAncEqSupported() {
        return super.isAncEqSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isEqEnabled() {
        return super.isEqEnabled();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isEqIndexFeatureSupported() {
        return super.isEqIndexFeatureSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    @Deprecated
    public /* bridge */ /* synthetic */ boolean isEqOnOffSupported() {
        return super.isEqOnOffSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isGamingModeEnabled() {
        return super.isGamingModeEnabled();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isGamingModeEqFeatureSupported() {
        return super.isGamingModeEqFeatureSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ boolean isGamingModeSupported() {
        return super.isGamingModeSupported();
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ boolean processAckPacket(AckPacket ackPacket) {
        return super.processAckPacket(ackPacket);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ void processDeviceInfoChanged(DeviceInfo deviceInfo, int i) {
        super.processDeviceInfoChanged(deviceInfo, i);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e, com.realsil.sdk.bbpro.internal.ModelClient
    public /* bridge */ /* synthetic */ boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        return super.processEventPacket(transportLayerPacket);
    }

    @Deprecated
    public BeeError queryBasicInfo() {
        return queryBasicInfo(0);
    }

    public BeeError queryEqEntryNumber() {
        this.l |= this.k;
        return sendAppReq(new GetEqInfoReq.Builder((byte) 1).build());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ BeeError queryEqState() {
        return super.queryEqState();
    }

    public BeeError queryMicBasicInfo() {
        return getVendorDeviceInfo() == null ? new BeeError(16) : getEqSpecVersion() >= 512 ? queryMicBasicInfoV20() : queryMicBasicInfoV0();
    }

    public BeeError queryMicBasicInfoV0() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        return vendorDeviceInfo == null ? new BeeError(16) : !vendorDeviceInfo.isAptEqSupported() ? new BeeError(49) : execute(new a(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_MIC_BASIC_INFO));
    }

    public BeeError queryMicBasicInfoV20() {
        DeviceInfo vendorDeviceInfo = getVendorDeviceInfo();
        return vendorDeviceInfo == null ? new BeeError(16) : !vendorDeviceInfo.isAptEqSupported() ? new BeeError(49) : execute(new b(0, com.realsil.sdk.bbpro.equalizer.e.UUID_EQ_QUERY_MIC_BASIC_INFO));
    }

    public BeeError querySpkBasicInfo() {
        if (getVendorDeviceInfo() == null) {
            return new BeeError(16);
        }
        int eqSpecVersion = getEqSpecVersion();
        return (eqSpecVersion == 1 || eqSpecVersion == 2 || eqSpecVersion == 3) ? c() : (eqSpecVersion == 4 || eqSpecVersion == 256 || eqSpecVersion == 257 || eqSpecVersion == 258) ? d() : eqSpecVersion == 5 ? f() : eqSpecVersion >= 512 ? e() : b();
    }

    public BeeError resetEqIndex(int i, int i2, int i3) {
        int eqSpecVersion = getEqSpecVersion();
        if (eqSpecVersion >= 512) {
            return sendAppReq(new ResetEqDataReq.Builder(i, i2, i3).build());
        }
        if (i != 1 && eqSpecVersion < 4) {
            return new BeeError(49);
        }
        return setEqEntryIndex(new SetEqEntryIndexReq.Builder(i, i2, i3).build());
    }

    public BeeError setEqEntryIndex(@NonNull SetEqEntryIndexReq setEqEntryIndexReq) {
        return sendVendorData(setEqEntryIndexReq.encode(getEqSpecVersion()));
    }

    public BeeError setEqIndexParameter(@NonNull SetEqIndexParameterReq setEqIndexParameterReq) {
        return execute(new h(0, com.realsil.sdk.bbpro.equalizer.e.UUID_SET_EQ_INDEX_PARAMETER, setEqIndexParameterReq));
    }

    public BeeError setLowLatencyLevel(int i) {
        VendorModelClient vendorClient = getConnectionManager().getVendorClient();
        return vendorClient == null ? new BeeError(16) : vendorClient.setLowLatencyLevel(i);
    }

    public BeeError toggleGamingMode() {
        return sendAppReq(new MmiReq.Builder(Mmi.AU_MMI_GAMING_MODE_SWITCH).build());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ EqWrapper wrapperAudioEq(AudioEq audioEq) {
        return super.wrapperAudioEq(audioEq);
    }

    public final int a() {
        if (isGamingModeEqFeatureSupported() && isGamingModeEnabled()) {
            return 1;
        }
        return (isAncEqSupported() && isAncEnabled()) ? 2 : 0;
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ byte[] calculateEq(AudioEq audioEq) {
        return super.calculateEq(audioEq);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ List calculateEqWrapper(AudioEq audioEq) {
        return super.calculateEqWrapper(audioEq);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ AudioEq decodeAudioEq(byte b2, byte[] bArr, int i) {
        return super.decodeAudioEq(b2, bArr, i);
    }

    public BeeError queryBasicInfo(int i) {
        return i == 0 ? querySpkBasicInfo() : i == 1 ? queryMicBasicInfo() : new BeeError(48);
    }

    @Deprecated
    public BeeError setEqIndexParameter(int i, int i2, byte b2, byte[] bArr) {
        return setEqIndexParameter(new SetEqIndexParameterReq.Builder(0, i2, b2).mode(i).eqData(bArr).build());
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ List calculateEqWrapper(byte[] bArr, double d2, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        return super.calculateEqWrapper(bArr, d2, i, dArr, dArr2, dArr3, iArr);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    @Deprecated
    public /* bridge */ /* synthetic */ AudioEq decodeAudioEq(@NonNull byte[] bArr) {
        return super.decodeAudioEq(bArr);
    }

    @Override // com.realsil.sdk.bbpro.equalizer.e
    public /* bridge */ /* synthetic */ List calculateEqWrapper(byte[] bArr, double d2, int i, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr, boolean z) {
        return super.calculateEqWrapper(bArr, d2, i, dArr, dArr2, dArr3, iArr, z);
    }

    @Deprecated
    public BeeError getEqIndexParameter(int i, byte b2) {
        return getEqIndexParameter(new GetEqIndexParameterReq.Builder(0, i, b2).build());
    }

    public BeeError getEqIndexParameter(@NonNull GetEqIndexParameterReq getEqIndexParameterReq) {
        return sendVendorCommand(getEqIndexParameterReq.encode(getEqSpecVersion()));
    }
}
