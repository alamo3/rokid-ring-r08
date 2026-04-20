package com.realsil.sdk.bbpro;

import com.realsil.sdk.bbpro.core.peripheral.Peripheral;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.model.DeviceInfo;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BumblebeeCallback {
    @Deprecated
    public void onAckReceived(int i, byte b) {
    }

    public void onConnectionStateChanged(Peripheral peripheral, int i) {
    }

    public void onDataReceived(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
    }

    public void onDeviceInfoChanged(DeviceInfo deviceInfo, int i) {
    }

    @Deprecated
    public void onEventReported(int i, byte[] bArr) {
    }

    public void onStateChanged(int i) {
    }

    public void onAckReceived(Peripheral peripheral, AckPacket ackPacket) {
    }
}
