package com.realsil.sdk.bbpro.equalizer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.realsil.sdk.bbpro.internal.ModelClientCallback;
import com.realsil.sdk.bbpro.model.DspParams;

/* JADX INFO: loaded from: classes4.dex */
public abstract class EqModelCallback extends ModelClientCallback {
    public void onAudioEqBasicInfoReport(byte b, int i, @NonNull EqInfo eqInfo) {
    }

    public void onAudioEqEntryIndexReport(byte b, @NonNull EqEntryIndex eqEntryIndex) {
    }

    public void onAudioEqEntryNumberReport(byte b, int i, int i2) {
    }

    public void onAudioEqIndexParamsReport(byte b, @Nullable EqIndex eqIndex) {
    }

    public void onAudioEqIndexReport(byte b, int i, int i2) {
    }

    public void onAudioEqStateReport(byte b, byte b2) {
    }

    public void onClearAudioEqResponse(byte b) {
    }

    @Deprecated
    public void onDisableAudioEqResponse(byte b) {
    }

    public void onDspAudioEqReport(byte b, byte b2, byte[] bArr) {
    }

    public void onDspParamsChanged(DspParams dspParams) {
    }

    public void onDspStatusChanged(byte b) {
    }

    @Deprecated
    public void onEnableAudioEqResponse(byte b) {
    }

    public void onGamingModeStatusChanged(boolean z) {
    }

    public void onMicAudioEqBasicInfoReport(byte b, int i, @NonNull EqInfo eqInfo) {
    }

    public void onResetAudioEqIndexResponse(byte b) {
    }

    public void onSetAudioEqIndexParamsResponse(byte b, int i, int i2, int i3) {
    }

    public void onSetAudioEqIndexResponse(byte b, int i) {
    }

    public void onDspAudioEqReport(byte b, AudioEq audioEq) {
    }
}
