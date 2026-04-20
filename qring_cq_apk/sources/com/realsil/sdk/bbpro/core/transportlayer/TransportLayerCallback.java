package com.realsil.sdk.bbpro.core.transportlayer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TransportLayerCallback {
    public void onAckReceive(AckPacket ackPacket) {
    }

    @Deprecated
    public void onConnectionStateChanged(String str, boolean z, int i) {
    }

    public void onDataReceive(TransportLayerPacket transportLayerPacket) {
    }

    public void onError(int i) {
    }

    public void onConnectionStateChanged(String str, int i) {
        onConnectionStateChanged(str, true, i);
    }
}
