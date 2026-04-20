package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.anc.AncScenarioGroupInfo;
import com.realsil.sdk.bbpro.apt.AptVolumeInfo;
import com.realsil.sdk.bbpro.apt.AptVolumeStatus;
import com.realsil.sdk.bbpro.d.d;
import com.realsil.sdk.bbpro.hearing.a;
import com.realsil.sdk.bbpro.j.b;
import com.realsil.sdk.bbpro.j.c;
import com.realsil.sdk.bbpro.llapt.LlAptBasicInfo;
import com.realsil.sdk.bbpro.llapt.LlAptBrightnessInfo;
import com.realsil.sdk.bbpro.llapt.LlAptBrightnessStatus;
import com.realsil.sdk.bbpro.llapt.LlAptScenarioGroupInfo;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.vp.VpLanguage;
import com.realsil.sdk.bbpro.vp.VpVolumeInfo;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new Parcelable.Creator<DeviceInfo>() { // from class: com.realsil.sdk.bbpro.model.DeviceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceInfo createFromParcel(Parcel parcel) {
            return new DeviceInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceInfo[] newArray(int i) {
            return new DeviceInfo[i];
        }
    };
    public static final int INDICATOR_ADDR_LE = 4;
    public static final int INDICATOR_ANC_GROUP = 16;
    public static final int INDICATOR_ANC_SCENARIO_CHOOSE_INFO = 57;
    public static final int INDICATOR_ANC_STATE = 17;

    @Deprecated
    public static final int INDICATOR_APT_GAIN = 33;
    public static final int INDICATOR_APT_NR_STATUS = 32;
    public static final int INDICATOR_APT_POWER_ON_DELAY_TIME = 34;
    public static final int INDICATOR_APT_STATUS = 25;
    public static final int INDICATOR_APT_VOLUME_INFO = 33;

    @Deprecated
    public static final int INDICATOR_APT_VOLUME_STATUS = 33;
    public static final int INDICATOR_BATTERY_STATUS = 8;
    public static final int INDICATOR_BUD_INFO = 39;
    public static final int INDICATOR_CHARGING_CASE_INFO = 66;
    public static final int INDICATOR_CMD_SET_VERSION = 12;
    public static final int INDICATOR_COMPANY_MODEL_ID = 59;
    public static final int INDICATOR_DEVICE_ID = 60;
    public static final int INDICATOR_DSP_CAPABILITY = 13;
    public static final int INDICATOR_EAR_DETECTION_STATUS = 55;
    public static final int INDICATOR_FIND_ME = 23;
    public static final int INDICATOR_FW_VERSION = 63;
    public static final int INDICATOR_GAMING_MODE = 21;
    public static final int INDICATOR_IC_NAME = 58;
    public static final int INDICATOR_LANGUAGE = 67;
    public static final int INDICATOR_LISTENING_MODE_BASIC_INFO = 40;
    public static final int INDICATOR_LISTENING_MODE_CYCLE = 41;
    public static final int INDICATOR_LISTENING_MODE_STATUS = 48;
    public static final int INDICATOR_LLAPT_BASIC_INFO = 49;
    public static final int INDICATOR_LLAPT_BRIGHTNESS_INFO = 51;
    public static final int INDICATOR_LLAPT_BRIGHTNESS_STATUS = 52;
    public static final int INDICATOR_LLAPT_SCENARIO_CHOOSE_INFO = 53;

    @Deprecated
    public static final int INDICATOR_LLAPT_STATE = 50;
    public static final int INDICATOR_LOCK_BUTTON_STATUS = 38;
    public static final int INDICATOR_LOW_LATENCY_LEVEL = 22;
    public static final int INDICATOR_MOTOR_MODE_PARAMETERS = 19;
    public static final int INDICATOR_MOTOR_STATUS = 18;
    public static final int INDICATOR_NA = 0;
    public static final int INDICATOR_NAME_BREDR = 2;
    public static final int INDICATOR_NAME_LE = 3;
    public static final int INDICATOR_PACKAGE_ID = 11;

    @Deprecated
    public static final int INDICATOR_RWS = 39;
    public static final int INDICATOR_RWS_BUD_SIDE = 10;
    public static final int INDICATOR_RWS_CHANNEL = 6;
    public static final int INDICATOR_RWS_DEFAULT_CHANNEL = 7;
    public static final int INDICATOR_RWS_DEFAULT_ROLE = 9;
    public static final int INDICATOR_SINGLE_DEVICE_ID = 61;
    public static final int INDICATOR_SINGLE_DEVICE_ID_LCH = 61;
    public static final int INDICATOR_SINGLE_DEVICE_ID_RCH = 62;
    public static final int INDICATOR_SPATIAL_AUDIO_MODE = 64;
    public static final int INDICATOR_SPECIAL_ANC_GROUP = 65;
    public static final int INDICATOR_SPP_OTA_DEVICE_INFO = 14;

    @Deprecated
    public static final int INDICATOR_STATUS_AUDIO_PASS_THROUGH_STATUS = 25;

    @Deprecated
    public static final int INDICATOR_STATUS_BATTERY_STATUS = 8;

    @Deprecated
    public static final int INDICATOR_STATUS_GAMING_MODE = 21;

    @Deprecated
    public static final int INDICATOR_STATUS_RWS_CHANNEL = 6;
    public static final int INDICATOR_STATUS_RWS_STATE = 5;
    public static final int INDICATOR_SUPPORTED_CALL_STATE = 37;
    public static final int INDICATOR_SUPPORTED_CLICK_TYPE = 36;
    public static final int INDICATOR_SUPPORTED_MMI_LIST = 35;
    public static final int INDICATOR_VIBRATION_STATUS = 20;
    public static final int INDICATOR_VOLUME = 54;
    public static final int INDICATOR_VP_RINGTONE_STATUS = 56;
    public byte A;
    public MotoInfo B;
    public byte C;
    public AptVolumeInfo D;
    public boolean E;
    public int F;
    public byte G;
    public AncGroup H;
    public AncGroup I;
    public AncScenarioGroupInfo J;
    public byte K;
    public byte L;
    public LlAptBasicInfo M;
    public LlAptScenarioGroupInfo N;
    public LlAptBrightnessInfo O;
    public int P;
    public int Q;
    public byte R;
    public VpVolumeInfo S;
    public VpLanguage T;
    public boolean U;
    public ImageVersionInfo V;
    public byte W;
    public String X;
    public byte a;
    public byte b;
    public int c;
    public int d;
    public String e;
    public String f;
    public String g;
    public String h;
    public int i;
    public int j;
    public String k;
    public String l;
    public String m;
    public DeviceStatusInfo0 n;
    public DeviceStatusInfo o;
    public DspCapability p;
    public byte[] q;
    public byte[] r;
    public byte[] s;
    public List t;
    public List u;
    public byte v;
    public byte w;
    public int x;
    public int y;
    public GamingModeInfo z;

    public DeviceInfo() {
        this.c = 0;
        this.d = 0;
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = 0;
        this.j = 0;
        this.k = "";
        this.l = "";
        this.m = "";
        this.v = (byte) 0;
        this.w = (byte) 0;
        this.A = (byte) 0;
        this.K = (byte) 0;
        this.P = 0;
        this.Q = 0;
        this.R = (byte) 0;
        this.X = "";
        this.z = new GamingModeInfo();
        this.B = new MotoInfo();
        this.M = new LlAptBasicInfo();
    }

    public final boolean a() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isListeningModeCycleSupported();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AncGroup getAncGroup() {
        return this.H;
    }

    public AncScenarioGroupInfo getAncScenarioChooseInfo() {
        return this.J;
    }

    public byte getAncStatus() {
        return this.G;
    }

    public int getAptFeatureType() {
        return this.P;
    }

    public int getAptPowerOnDelayTime() {
        return this.F;
    }

    public byte getAptStatus() {
        return this.K;
    }

    public AptVolumeInfo getAptVolumeInfo() {
        return this.D;
    }

    public int getAptVolumeVersion() {
        if (this.p == null) {
            return 0;
        }
        if (isDspAptSupported() && this.P == 0) {
            if (this.p.isDisableAptVolumeOnNormalApt()) {
                return 0;
            }
            int i = this.c;
            if (i >= 262) {
                return 3;
            }
            if (i >= 260) {
                return 2;
            }
            return (i < 258 && i >= 1) ? 1 : 0;
        }
        if (!isLlAptSupported() || this.P != 1 || this.p.isDisableAptVolumeOnLlApt()) {
            return 0;
        }
        int i2 = this.c;
        if (i2 >= 262) {
            return 3;
        }
        if (i2 >= 260) {
            return 2;
        }
        return 0;
    }

    public byte getAudioPassthroughStatus() {
        return this.K;
    }

    public String getBrEdrName() {
        return this.e;
    }

    public String getChargingCaseAddress() {
        return this.X;
    }

    public byte getChipId() {
        return this.a;
    }

    public int getCmdSetVersion() {
        return this.c;
    }

    public int getCompanyId() {
        return this.i;
    }

    public int getCurVolumeLevel() {
        return this.x;
    }

    @Deprecated
    public int getCurrentLatencyLevel() {
        return this.z.getCurrentLatencyLevel();
    }

    public String getDeviceId() {
        return this.k;
    }

    public DeviceStatusInfo getDeviceStatusInfo() {
        if (this.o == null) {
            this.o = new DeviceStatusInfo();
        }
        return this.o;
    }

    public DeviceStatusInfo0 getDeviceStatusInfo0() {
        if (this.n == null) {
            this.n = new DeviceStatusInfo0();
        }
        return this.n;
    }

    public DspCapability getDspCapability() {
        return this.p;
    }

    public int getEqSpecVersion() {
        return this.d;
    }

    public GamingModeInfo getGamingModeInfo() {
        return this.z;
    }

    public String getIcName() {
        return this.h;
    }

    public List<KeyMmiSettings> getKeyMmiSettings() {
        return this.t;
    }

    @Deprecated
    public int getLatencyValue() {
        return this.z.getLatencyValue();
    }

    public String getLchSingleDeviceId() {
        return this.l;
    }

    public String getLeAddr() {
        return this.g;
    }

    public String getLeName() {
        return this.f;
    }

    public int getListeningModeCycle() {
        return this.Q;
    }

    public byte getListeningModeState() {
        if (isListeningModeReportSupported()) {
            return this.R;
        }
        if (isDspAptSupported() && isDspAptEnabled()) {
            return (byte) 1;
        }
        if (isLlAptSupported() && isLlAptEnabled()) {
            return (byte) 3;
        }
        return (isAncSupported() && isAncEnabledOld()) ? (byte) 2 : (byte) 0;
    }

    public LlAptBrightnessInfo getLlAptBrightnessInfo() {
        return this.O;
    }

    public LlAptBasicInfo getLlaptBasicInfo() {
        return this.M;
    }

    public LlAptScenarioGroupInfo getLlaptScenarioChooseInfo() {
        return this.N;
    }

    public byte getLockButtonStatus() {
        return this.C;
    }

    @Deprecated
    public int getMaxLatencyLevel() {
        return this.z.getMaxLatencyLevel();
    }

    public int getMaxVolumeLevel() {
        return this.y;
    }

    public int getModelId() {
        return this.j;
    }

    public MotoInfo getMotoInfo() {
        return this.B;
    }

    public byte getPackageId() {
        return this.b;
    }

    public ImageVersionInfo getPrimaryUiOtaVersion() {
        return this.V;
    }

    public String getRchSingleDeviceId() {
        return this.m;
    }

    public List<KeyMmiSettings> getRwsKeyMmiSettings() {
        return this.u;
    }

    public byte getSpatialAudioMode() {
        return this.W;
    }

    public AncGroup getSpecialAncGroup() {
        return this.I;
    }

    public byte[] getSupportedCallStatus() {
        byte[] bArr = this.s;
        return bArr == null ? new byte[0] : bArr;
    }

    public byte[] getSupportedClickType() {
        byte[] bArr = this.r;
        return bArr == null ? new byte[0] : bArr;
    }

    public byte[] getSupportedListeningModeCycle() {
        byte[] bArr = new byte[6];
        bArr[0] = 0;
        bArr[1] = 1;
        bArr[2] = 2;
        int i = 3;
        if (this.c >= 263) {
            bArr[3] = 3;
            i = 4;
        }
        if (isDspAptSupported() && isAncAndDspAptListeningModeSupported()) {
            bArr[i] = 4;
            i++;
        }
        if (a()) {
            bArr[i] = 5;
            i++;
        }
        return Arrays.copyOfRange(bArr, 0, i);
    }

    public byte[] getSupportedListeningModes() {
        int i;
        byte[] bArr = new byte[5];
        if (isDspAptSupported()) {
            i = 1;
            bArr[0] = 1;
            if (isAncAndDspAptListeningModeSupported()) {
                bArr[1] = 4;
                i = 2;
            }
        } else {
            i = 0;
        }
        if (isLlAptSupported()) {
            bArr[i] = 3;
            i++;
        }
        if (isAncSupported()) {
            bArr[i] = 2;
            i++;
        }
        if (i > 0) {
            bArr[i] = 0;
            i++;
        }
        return Arrays.copyOfRange(bArr, 0, i);
    }

    public byte[] getSupportedMmi() {
        byte[] bArr = this.q;
        return bArr == null ? new byte[0] : bArr;
    }

    public byte[] getToggleableListeningModes() {
        int i;
        byte[] bArr = new byte[5];
        if (isDspAptSupported() && this.P == 0) {
            bArr[0] = 1;
            if (isAncAndDspAptListeningModeSupported()) {
                bArr[1] = 4;
                i = 2;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        if (isLlAptSupported() && this.P == 1) {
            bArr[i] = 3;
            i++;
        }
        if (isAncSupported()) {
            bArr[i] = 2;
            i++;
        }
        if (i > 0) {
            bArr[i] = 0;
            i++;
        }
        return Arrays.copyOfRange(bArr, 0, i);
    }

    public VpLanguage getVpLanguage() {
        if (this.T == null) {
            this.T = new VpLanguage();
        }
        return this.T;
    }

    public VpVolumeInfo getVpVolumeInfo() {
        if (this.S == null) {
            this.S = VpVolumeInfo.DEFAULT;
        }
        return this.S;
    }

    public boolean isAiForSmartWearSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isAiForSmartWearSupported();
        }
        return false;
    }

    public boolean isAncAndDspAptListeningModeSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncAndDspAptListeningModeSupported();
    }

    public boolean isAncApplyBurnSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncApplyBurnSupported();
    }

    public boolean isAncEnabled() {
        byte listeningModeState = getListeningModeState();
        return listeningModeState == 2 || listeningModeState == 4;
    }

    public boolean isAncEnabledOld() {
        return this.G == 1;
    }

    public boolean isAncEqConfigureSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncEqConfigureSupported();
    }

    public boolean isAncEqSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncEqSupported();
    }

    public boolean isAncScenarioGroupSettingsSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncScenarioGroupSettingsSupported();
    }

    public boolean isAncScenarioSupported() {
        AncGroup ancGroup;
        DspCapability dspCapability = this.p;
        if (dspCapability == null || !dspCapability.isAncSupported() || (ancGroup = this.H) == null) {
            return false;
        }
        return ancGroup.isAncScenarioSupported();
    }

    public boolean isAncSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncSupported();
    }

    public boolean isAptEnabled() {
        int i = this.P;
        return i == 0 ? this.K == 1 : i == 1 && this.L == 1;
    }

    public boolean isAptEqBudSettingsSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptEqBudSettingsSupported();
    }

    public boolean isAptEqSupported() {
        DspCapability dspCapability = this.p;
        return dspCapability != null && dspCapability.isDspAptSupported() && this.p.isAptEqSupported();
    }

    public boolean isAptNrEnabled() {
        return this.E;
    }

    public boolean isAptNrSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptNrSupported();
    }

    public boolean isAptPowerOnDelayTimeSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptPowerOnDelayTimeSupported();
    }

    public boolean isAptSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDspAptSupported() || this.p.isLlAptSupported();
    }

    public boolean isAptTypeToggleSupported() {
        DspCapability dspCapability = this.p;
        return dspCapability != null && dspCapability.isLlAptSupported() && this.p.isDspAptSupported();
    }

    public boolean isAptVoiceEqSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptVoiceEqSupported();
    }

    public boolean isAptVolumeForceSyncSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isAptVolumeForceSyncSupported();
    }

    public boolean isAptVolumeGainSaveFlashSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAptVolumeGainSaveFlashSupported();
    }

    public boolean isAptVolumeIndividualAdjustSupported() {
        if (this.p == null) {
            return false;
        }
        return !r0.isAptVolumeForceSyncSupported();
    }

    @Deprecated
    public boolean isAptVolumeRwsSyncSupported() {
        return isAptVolumeRwsSyncToggleSupported();
    }

    public boolean isAptVolumeRwsSyncToggleSupported() {
        AptVolumeInfo aptVolumeInfo;
        DspCapability dspCapability = this.p;
        if (dspCapability == null || dspCapability.isAptVolumeForceSyncSupported() || (aptVolumeInfo = this.D) == null) {
            return false;
        }
        return aptVolumeInfo.isRwsSyncSupported();
    }

    public boolean isBudInfoReqSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isBudInfoReqSupported();
    }

    public boolean isChargingCaseSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isChargingCaseSupported();
        }
        return false;
    }

    public boolean isChargingCaseWallpaperSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isChargingCaseWallpaperSupported();
        }
        return false;
    }

    public boolean isDeviceBondInfoSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDeviceBondInfoSupported();
    }

    public boolean isDeviceIdSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isDeviceIdSupported();
        }
        return false;
    }

    public boolean isDsp3BinScenarioToggleSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isDsp3BinScenarioToggleSupported();
        }
        return false;
    }

    public boolean isDspAptEnabled() {
        return this.K == 1;
    }

    public boolean isDspAptSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDspAptSupported();
    }

    public boolean isDumpFtlSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDumpFtlSupported();
    }

    public boolean isDumpLogFromFlashSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDumpLogFromFlashSupported();
    }

    public boolean isDurianMasterSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDurianMasterSupported();
    }

    public boolean isDurianSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isDurianSupported();
    }

    public boolean isEarDetectionOn() {
        return this.A == 1;
    }

    public boolean isEarDetectionSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isEarDetectionSupported();
    }

    public boolean isEqInCompatible() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null || !dspCapability.isEqSupported() || this.d <= d.a()) {
            return false;
        }
        ZLogger.v("app protocol is too old, not support eq at present");
        return true;
    }

    public boolean isEqPersistenceSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isEqPersistenceSupported();
    }

    public boolean isEqSettingsEnabled() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isEqSupported();
    }

    public boolean isEqSupported() {
        if (isDurianSupported() && !isDurianMasterSupported()) {
            return false;
        }
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isEqSupported();
    }

    public boolean isFlashDumpCoreSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isFlashDumpCoreSupported();
        }
        return false;
    }

    @Deprecated
    public boolean isGamingModeEnabled() {
        return this.z.isGamingModeEnabled();
    }

    public boolean isGamingModeEqSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isGamingModeEqSupported();
        }
        return false;
    }

    public boolean isGamingModeSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isGamingModeSupported();
        }
        return false;
    }

    public boolean isHASupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isHASupported();
    }

    public boolean isIcBindingSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isIcBindingSupported();
        }
        return false;
    }

    public boolean isKeyMapSupported() {
        DspCapability dspCapability = this.p;
        return dspCapability != null ? dspCapability.isKeyMapSupported() : this.c == 1;
    }

    public boolean isKeyMappingResetByBudSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isKeyMappingResetByBudSupported();
        }
        return false;
    }

    public boolean isKeyMappingResetSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isKeyMappingResetSupported();
        }
        return false;
    }

    public boolean isLanguageSupported() {
        if (isDurianSupported() && !isDurianMasterSupported()) {
            return false;
        }
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isLanguageSupported();
    }

    public boolean isLeNameSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isLeNameSupported();
    }

    public boolean isLeftBudFindMeEnabled() {
        return this.v == 1;
    }

    public boolean isLegacyNameSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isBrEdrNameSupported();
    }

    public boolean isListeningModeCycleSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isListeningModeCycleSupported();
    }

    public boolean isListeningModeReportSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isListeningModeReportSupported();
    }

    public boolean isListeningModeToggleSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isAncSupported() || this.p.isDspAptSupported() || this.p.isLlAptSupported();
    }

    public boolean isLlAptEnabled() {
        return this.L == 1;
    }

    public boolean isLlAptSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isLlAptSupported();
    }

    public boolean isLlAptVolumeHeSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isLlAptVolumeHeSupported();
    }

    @Deprecated
    public boolean isLlaptScenarioEnableSettingsSupported() {
        return isLlaptScenarioGroupSettingsSupported();
    }

    public boolean isLlaptScenarioGroupSettingsSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isLlaptScenarioGroupSettingsSupported();
    }

    public boolean isLocalPlaybackSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isLocalPlaybackSupported();
    }

    public boolean isLockButtonSupported() {
        DspCapability dspCapability = this.p;
        return dspCapability == null ? this.c == 1 : dspCapability.isLockButtonSupported();
    }

    public boolean isMcuLogSwitchSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isMcuLogSwitchSupported();
    }

    public boolean isMultiLinkSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isMultiLinkSupported();
    }

    public boolean isNormalModeEqAllowed() {
        if ((b.a(this.a, this.b) || b.a(this.a)) && isAncEqSupported()) {
            return !isAncEnabled();
        }
        return true;
    }

    public boolean isOtaSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isOtaSupported();
    }

    public boolean isReportDspSampleRateSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isReportDspSampleRateSupported();
        }
        return false;
    }

    public boolean isRightBudFindMeEnabled() {
        return this.w == 1;
    }

    public boolean isRssiMonitorAndDumpSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isRssiMonitorAndDumpSupported();
        }
        return false;
    }

    public boolean isRws() {
        return wrapperRwsInfo().isRws;
    }

    public boolean isRwsChannelFeatureSupported() {
        if (isDurianSupported() && !isDurianMasterSupported()) {
            return false;
        }
        DspCapability dspCapability = this.p;
        return dspCapability == null ? isRws() : dspCapability.isRwsChannelSupported();
    }

    public boolean isRwsEngaged() {
        return wrapperRwsInfo().isRwsEngaged();
    }

    public boolean isRwsKeyMappingSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isRwsKeymapConfigureSupported();
        }
        return false;
    }

    public boolean isSpatialAudioSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSpatialAudioSupported();
    }

    public boolean isSpecialAncScenarioSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSpecialAncScenarioSupported();
    }

    public boolean isSpecialRhaModeSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isSpecialRhaModeSupported();
        }
        return false;
    }

    public boolean isSpkEqCompensationStatePersistenceSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null && this.d >= 769) {
            return dspCapability.isSpkEqCompensationSupported();
        }
        return false;
    }

    public boolean isSpkEqCompensationSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSpkEqCompensationSupported();
    }

    public boolean isSpkEqSeparateBudSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSpkEqSeparateBudSupported();
    }

    public boolean isSpkVoiceEqSupported() {
        DspCapability dspCapability;
        if ((!isDurianSupported() || isDurianMasterSupported()) && (dspCapability = this.p) != null) {
            return dspCapability.isSpkVoiceEqSupported();
        }
        return false;
    }

    public boolean isSppCaptureV2Supported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isSppCaptureV2Supported();
    }

    public boolean isSppOtaSupported() {
        return this.U;
    }

    public boolean isTtsSupported() {
        if (isDurianSupported() && !isDurianMasterSupported()) {
            return false;
        }
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return true;
        }
        return dspCapability.isTtsSupported();
    }

    public boolean isUiOtaVersionSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isUiOtaVersionSupported();
    }

    @Deprecated
    public boolean isVoiceEqSupported() {
        return isSpkVoiceEqSupported();
    }

    public boolean isVpRingtoneSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability == null) {
            return false;
        }
        return dspCapability.isVpRingtoneSupported();
    }

    public boolean isVpRwsSyncSupported() {
        if (wrapperRwsInfo().isRws) {
            return getVpVolumeInfo().rwsSyncSupported;
        }
        return false;
    }

    public boolean isWifiGallerySupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isWifiGallerySupported();
        }
        return false;
    }

    public boolean isWifiOtaSupported() {
        DspCapability dspCapability = this.p;
        if (dspCapability != null) {
            return dspCapability.isWifiOtaSupported();
        }
        return false;
    }

    public void setAncGroup(AncGroup ancGroup) {
        this.H = ancGroup;
        if (isListeningModeReportSupported() || ancGroup == null) {
            return;
        }
        this.G = ancGroup.getStatus();
    }

    public void setAncScenarioChooseInfo(AncScenarioGroupInfo ancScenarioGroupInfo) {
        this.J = ancScenarioGroupInfo;
    }

    public void setAncStatus(byte b) {
        this.G = b;
    }

    public void setAptFeatureType(int i) {
        this.P = i;
    }

    public void setAptNrEnabled(boolean z) {
        this.E = z;
    }

    public void setAptPowerOnDelayTime(int i) {
        this.F = i;
    }

    public void setAptStatus(byte b) {
        this.K = b;
    }

    public void setAptVolumeInfo(AptVolumeInfo aptVolumeInfo) {
        this.D = aptVolumeInfo;
    }

    public void setAptVolumeStatus(AptVolumeStatus aptVolumeStatus) {
        AptVolumeInfo aptVolumeInfo = this.D;
        if (aptVolumeInfo != null) {
            aptVolumeInfo.updateAptVolumeStatus(aptVolumeStatus);
        }
    }

    public void setAptVolumeSyncEnabled(boolean z) {
        AptVolumeInfo aptVolumeInfo = this.D;
        if (aptVolumeInfo != null) {
            aptVolumeInfo.setRwsSyncEnabled(z);
        }
    }

    public void setBatteryStatus(int i, int i2) {
        getDeviceStatusInfo0().setPrimaryBatStatus(i);
        getDeviceStatusInfo0().setSecondaryBatStatus(i2);
    }

    public void setBrEdrName(String str) {
        this.e = str;
    }

    public void setChargingCaseAddress(String str) {
        this.X = str;
    }

    public void setChipId(byte b) {
        this.a = b;
    }

    public void setCmdSetInfo(c cVar) {
        this.c = cVar.a();
        this.d = cVar.b();
        if (this.c == 0) {
            setDspCapability(null);
        }
    }

    public void setCompanyId(int i) {
        this.i = i;
    }

    public void setDeviceId(String str) {
        this.k = str;
    }

    public void setDeviceStatusInfo(DeviceStatusInfo deviceStatusInfo) {
        this.o = deviceStatusInfo;
    }

    public void setDspCapability(DspCapability dspCapability) {
        this.p = dspCapability;
        if (dspCapability == null) {
            this.P = 0;
            return;
        }
        ZLogger.v(dspCapability.toString());
        if (dspCapability.isDspAptSupported()) {
            this.P = 0;
        } else if (dspCapability.isLlAptSupported()) {
            this.P = 1;
        } else {
            this.P = 255;
        }
    }

    public void setEarDetectionStatus(byte b) {
        this.A = b;
    }

    public void setFindMeStatus(byte b, byte b2) {
        this.v = b;
        this.w = b2;
    }

    public void setGamingModeEnabled(boolean z) {
        this.z.setGamingModeEnabled(z);
    }

    public void setIcName(String str) {
        this.h = str;
    }

    public void setKeyMmiSettings(List<KeyMmiSettings> list) {
        this.t = list;
    }

    public void setLchSingleDeviceId(String str) {
        this.l = str;
    }

    public void setLeAddr(String str) {
        this.g = str;
    }

    public void setLeName(String str) {
        this.f = str;
    }

    public void setListeningModeCycle(int i) {
        this.Q = i;
    }

    public void setLlAptBrighenessStatus(LlAptBrightnessStatus llAptBrightnessStatus) {
        LlAptBrightnessInfo llAptBrightnessInfo = this.O;
        if (llAptBrightnessInfo != null) {
            llAptBrightnessInfo.updateLlAptBrighenessStatus(llAptBrightnessStatus);
        }
    }

    public void setLlAptBrightnessInfo(LlAptBrightnessInfo llAptBrightnessInfo) {
        this.O = llAptBrightnessInfo;
    }

    public void setLlAptStatus(byte b) {
        this.L = b;
    }

    public void setLlaptBasicInfo(LlAptBasicInfo llAptBasicInfo) {
        this.M = llAptBasicInfo;
        if (llAptBasicInfo != null) {
            this.L = llAptBasicInfo.getStatus();
        }
    }

    public void setLlaptScenarioChooseInfo(LlAptScenarioGroupInfo llAptScenarioGroupInfo) {
        this.N = llAptScenarioGroupInfo;
    }

    public void setLockButtonStatus(byte b) {
        this.C = b;
    }

    public void setModelId(int i) {
        this.j = i;
    }

    public void setMotorFeature(byte b) {
        this.B.setMotorFeature(b);
    }

    public boolean setMotorStatus(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        this.B.setMotorStatus(bArr[0]);
        return true;
    }

    public void setPackageId(byte b) {
        this.b = b;
    }

    public void setPrimaryUiOtaVersion(ImageVersionInfo imageVersionInfo) {
        this.V = imageVersionInfo;
    }

    public void setRchSingleDeviceId(String str) {
        this.m = str;
    }

    public void setRwsBudSide(byte b) {
        getDeviceStatusInfo0().setRwsBudSide(b);
    }

    public void setRwsChannel(byte b) {
        getDeviceStatusInfo0().setRwsPrimaryChannel((byte) ((b & Mmi.AU_MMI_START_ROLESWAP) >> 4));
        getDeviceStatusInfo0().setSecondaryRwsChannel((byte) (b & 15));
    }

    public void setRwsDefaultChannel(byte b, byte b2) {
        getDeviceStatusInfo0().setRwsDefaultChannel(b, b2);
    }

    public void setRwsDefaultRole(byte b) {
        getDeviceStatusInfo0().setRwsDefaultRole(b);
    }

    public void setRwsKeyMmiSettings(List<KeyMmiSettings> list) {
        this.u = list;
    }

    public void setRwsState(byte b) {
        getDeviceStatusInfo0().setRwsState(b);
    }

    public void setSpatialAudioMode(byte b) {
        this.W = b;
    }

    public void setSpecialAncGroup(AncGroup ancGroup) {
        this.I = ancGroup;
    }

    public void setSppOtaSupported(boolean z) {
        this.U = z;
    }

    public void setSupportedCallStatus(byte[] bArr) {
        this.s = bArr;
    }

    public void setSupportedClickType(byte[] bArr) {
        this.r = bArr;
    }

    public void setSupportedMmi(byte[] bArr) {
        this.q = bArr;
    }

    public boolean setVibrationStatus(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        this.B.setVibrationStatus(bArr[0]);
        return true;
    }

    public void setVolumeLevelInfo(int i, int i2) {
        this.x = i;
        this.y = i2;
    }

    public void setVpLanguage(VpLanguage vpLanguage) {
        this.T = vpLanguage;
    }

    public void setVpVolumeInfo(VpVolumeInfo vpVolumeInfo) {
        this.S = vpVolumeInfo;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DeviceInfo{");
        sb.append(String.format("\n\tCI%04XPI%04XCSV%04XESV%04X", Byte.valueOf(this.a), Byte.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d)));
        sb.append(String.format("\n\tLE=%s(%s), BR/EDR=%s", this.f, this.g, this.e));
        Locale locale = Locale.US;
        sb.append(String.format(locale, "\n\tlisteningMode: state=%d", Byte.valueOf(getListeningModeState())));
        if (isListeningModeCycleSupported()) {
            sb.append(String.format(locale, ", cycle=%d", Integer.valueOf(this.Q)));
        }
        if (isAncSupported()) {
            Boolean boolValueOf = Boolean.valueOf(isAncEnabledOld());
            AncGroup ancGroup = this.H;
            sb.append(String.format(locale, "\n\tANC: enabled=%b, group=%s", boolValueOf, ancGroup != null ? ancGroup.toString() : ""));
        }
        if (isAptSupported()) {
            sb.append(String.format(locale, "\n\tAPT: enabled=%b, NR=%b,type=0x%02X,toggleType=%b", Boolean.valueOf(isAptEnabled()), Boolean.valueOf(this.E), Integer.valueOf(this.P), Boolean.valueOf(isAptTypeToggleSupported())));
            if (this.P == 1) {
                LlAptBasicInfo llAptBasicInfo = this.M;
                sb.append(String.format(locale, "\n\t\tllaptBasicInfo=%s", llAptBasicInfo != null ? llAptBasicInfo.toString() : ""));
            }
        }
        if (isSpatialAudioSupported()) {
            sb.append(String.format("\n\tspatialAudioMode=0x%02X", Byte.valueOf(this.W)));
        }
        sb.append(String.format("\n\tfindMe: L=%b, R=%b", Boolean.valueOf(isLeftBudFindMeEnabled()), Boolean.valueOf(isRightBudFindMeEnabled())));
        sb.append(String.format(locale, "\n\tvolume=%d/%d", Integer.valueOf(this.x), Integer.valueOf(this.y)));
        sb.append(String.format("\n\tearDetectionStatus=0x%02X", Byte.valueOf(this.A)));
        sb.append(String.format("\n\tmLockButtonStatus=0x%02X", Byte.valueOf(this.C)));
        sb.append(String.format("\n\tsppOtaSupported= %b", Boolean.valueOf(this.U)));
        RwsInfo rwsInfoWrapperRwsInfo = wrapperRwsInfo();
        if (rwsInfoWrapperRwsInfo != null) {
            sb.append(String.format("\n\trwsInfo= %s", rwsInfoWrapperRwsInfo.toString()));
        }
        if (isChargingCaseSupported()) {
            sb.append(String.format("\n\tchargingCaseAddress= %s", this.X));
        }
        if (isGamingModeEqSupported()) {
            sb.append(String.format("\n\t%s", this.z.toString()));
        }
        sb.append("\n}");
        return sb.toString();
    }

    public void updateListeningModeStatus(a aVar) {
        byte b = aVar.a;
        this.R = b;
        if (b == 3) {
            this.K = (byte) 0;
            this.G = (byte) 0;
            this.L = (byte) 1;
            LlAptBasicInfo llAptBasicInfo = this.M;
            if (llAptBasicInfo != null) {
                llAptBasicInfo.setActiveGroupIndex(aVar.b);
            }
            setAptFeatureType(1);
            return;
        }
        if (b == 1) {
            this.K = (byte) 1;
            this.G = (byte) 0;
            this.L = (byte) 0;
            setAptFeatureType(0);
            return;
        }
        if (b == 2) {
            this.K = (byte) 0;
            this.G = (byte) 1;
            AncGroup ancGroup = this.H;
            if (ancGroup != null) {
                ancGroup.setActiveGroupIndex(aVar.b);
            }
            this.L = (byte) 0;
            return;
        }
        if (b != 4) {
            this.K = (byte) 0;
            this.G = (byte) 0;
            this.L = (byte) 0;
            return;
        }
        this.K = (byte) 1;
        this.G = (byte) 1;
        AncGroup ancGroup2 = this.I;
        if (ancGroup2 != null) {
            ancGroup2.setActiveGroupIndex(aVar.b);
        }
        this.L = (byte) 0;
        setAptFeatureType(0);
    }

    public void updateLowLatencyInfo(@NonNull com.realsil.sdk.bbpro.e.a aVar) {
        this.z.updateLowLatencyInfo(aVar);
    }

    public void updateLowLatencyLevelReport(@NonNull com.realsil.sdk.bbpro.e.b bVar) {
        this.z.updateLowLatencyLevelReport(bVar);
    }

    public boolean updateMotoParameters(byte[] bArr) {
        return this.B.updateParameters(bArr);
    }

    public RwsInfo wrapperRwsInfo() {
        return isBudInfoReqSupported() ? getDeviceStatusInfo().toRwsInfo() : getDeviceStatusInfo0().toRwsInfo(this.a, this.b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeByte(this.a);
        parcel.writeByte(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeParcelable(this.n, i);
        parcel.writeParcelable(this.o, i);
        parcel.writeParcelable(this.p, i);
        parcel.writeByteArray(this.q);
        parcel.writeByteArray(this.r);
        parcel.writeByteArray(this.s);
        parcel.writeTypedList(this.t);
        parcel.writeTypedList(this.u);
        parcel.writeByte(this.v);
        parcel.writeByte(this.w);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeParcelable(this.z, i);
        parcel.writeByte(this.A);
        parcel.writeParcelable(this.B, i);
        parcel.writeByte(this.C);
        parcel.writeParcelable(this.D, i);
        parcel.writeByte(this.E ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.F);
        parcel.writeByte(this.G);
        parcel.writeParcelable(this.H, i);
        parcel.writeParcelable(this.J, i);
        parcel.writeByte(this.K);
        parcel.writeByte(this.L);
        parcel.writeParcelable(this.M, i);
        parcel.writeParcelable(this.N, i);
        parcel.writeParcelable(this.O, i);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q);
        parcel.writeByte(this.R);
        parcel.writeParcelable(this.S, i);
        parcel.writeParcelable(this.T, i);
        parcel.writeByte(this.U ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.V, i);
        parcel.writeByte(this.W);
        parcel.writeString(this.X);
    }

    public DeviceInfo(Parcel parcel) {
        this.c = 0;
        this.d = 0;
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = 0;
        this.j = 0;
        this.k = "";
        this.l = "";
        this.m = "";
        this.v = (byte) 0;
        this.w = (byte) 0;
        this.A = (byte) 0;
        this.K = (byte) 0;
        this.P = 0;
        this.Q = 0;
        this.R = (byte) 0;
        this.X = "";
        this.a = parcel.readByte();
        this.b = parcel.readByte();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readString();
        this.n = (DeviceStatusInfo0) parcel.readParcelable(DeviceStatusInfo0.class.getClassLoader());
        this.o = (DeviceStatusInfo) parcel.readParcelable(DeviceStatusInfo.class.getClassLoader());
        this.p = (DspCapability) parcel.readParcelable(DspCapability.class.getClassLoader());
        this.q = parcel.createByteArray();
        this.r = parcel.createByteArray();
        this.s = parcel.createByteArray();
        Parcelable.Creator<KeyMmiSettings> creator = KeyMmiSettings.CREATOR;
        this.t = parcel.createTypedArrayList(creator);
        this.u = parcel.createTypedArrayList(creator);
        this.v = parcel.readByte();
        this.w = parcel.readByte();
        this.x = parcel.readInt();
        this.y = parcel.readInt();
        this.z = (GamingModeInfo) parcel.readParcelable(GamingModeInfo.class.getClassLoader());
        this.A = parcel.readByte();
        this.B = (MotoInfo) parcel.readParcelable(MotoInfo.class.getClassLoader());
        this.C = parcel.readByte();
        this.D = (AptVolumeInfo) parcel.readParcelable(AptVolumeInfo.class.getClassLoader());
        this.E = parcel.readByte() != 0;
        this.F = parcel.readInt();
        this.G = parcel.readByte();
        this.H = (AncGroup) parcel.readParcelable(AncGroup.class.getClassLoader());
        this.J = (AncScenarioGroupInfo) parcel.readParcelable(AncScenarioGroupInfo.class.getClassLoader());
        this.K = parcel.readByte();
        this.L = parcel.readByte();
        this.M = (LlAptBasicInfo) parcel.readParcelable(LlAptBasicInfo.class.getClassLoader());
        this.N = (LlAptScenarioGroupInfo) parcel.readParcelable(LlAptScenarioGroupInfo.class.getClassLoader());
        this.O = (LlAptBrightnessInfo) parcel.readParcelable(LlAptBrightnessInfo.class.getClassLoader());
        this.P = parcel.readInt();
        this.Q = parcel.readInt();
        this.R = parcel.readByte();
        this.S = (VpVolumeInfo) parcel.readParcelable(VpVolumeInfo.class.getClassLoader());
        this.T = (VpLanguage) parcel.readParcelable(VpLanguage.class.getClassLoader());
        this.U = parcel.readByte() != 0;
        this.V = (ImageVersionInfo) parcel.readParcelable(ImageVersionInfo.class.getClassLoader());
        this.W = parcel.readByte();
        this.X = parcel.readString();
    }
}
