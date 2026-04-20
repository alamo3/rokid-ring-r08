package com.oudmon.ble.base.bluetooth.spp;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes4.dex */
public interface SerialListener {
    void onSerialConnect();

    void onSerialConnectError(Exception exc);

    void onSerialIoError(Exception exc);

    void onSerialRead(ArrayDeque<byte[]> arrayDeque);

    void onSerialRead(byte[] bArr);
}
