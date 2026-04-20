package com.realsil.sdk.bbpro.vendor;

import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.authentication.AuthenticationState;
import com.realsil.sdk.bbpro.internal.ModelClientCallback;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.model.KeyMmiSettings;
import com.realsil.sdk.bbpro.multilink.MultiLinkInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class VendorModelCallback extends ModelClientCallback {
    public void onAuthenticationStateChanged(@NonNull AuthenticationState authenticationState) {
    }

    public void onCreateConnectionResponse(byte b) {
    }

    public void onDeviceInfoChanged(int i, @NonNull DeviceInfo deviceInfo) {
    }

    public void onDisconnectResponse(byte b) {
    }

    public void onKeyMapSettingsReported(List<KeyMmiSettings> list) {
    }

    public void onKeyeventReported(int i) {
    }

    public void onListeningModeCycleReported(int i) {
    }

    public void onMultiLinkInfoChanged(@NonNull MultiLinkInfo multiLinkInfo) {
        onMultilinkInfoChanged(multiLinkInfo);
    }

    @Deprecated
    public void onMultilinkInfoChanged(@NonNull MultiLinkInfo multiLinkInfo) {
    }

    public void onPlayRingtongResponse(byte b) {
    }

    public void onPlayRingtongResult(byte b) {
    }

    public void onProfileConnected(byte b, byte[] bArr) {
    }

    public void onProfileDisconnected(byte b, byte[] bArr) {
    }

    public void onRwsKeyMapSettingsReported(List<KeyMmiSettings> list) {
    }
}
