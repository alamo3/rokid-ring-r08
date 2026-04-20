package com.realsil.sdk.bbpro.core.transportlayer;

import com.realsil.sdk.core.logger.ZLogger;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultDataParser implements DataParser {
    @Override // com.realsil.sdk.bbpro.core.transportlayer.DataParser
    public DataRarserResult decodeRxData(byte[] bArr, boolean z) {
        DataRarserResult dataRarserResult = new DataRarserResult();
        int length = bArr.length;
        ZLogger.v(String.format(Locale.US, "decodeRxData,totalLength=%d, containsCache=%b", Integer.valueOf(length), Boolean.valueOf(z)));
        int packetLength = 0;
        do {
            int i = length - packetLength;
            if (i <= 0) {
                break;
            }
            try {
                byte[] bArr2 = new byte[i];
                System.arraycopy(bArr, packetLength, bArr2, 0, i);
                TransportLayerPacket transportLayerPacketBuilderPacket = TransportLayerPacket.builderPacket(bArr2);
                if (transportLayerPacketBuilderPacket == null) {
                    break;
                }
                dataRarserResult.transportLayerPacketList.add(transportLayerPacketBuilderPacket);
                packetLength += transportLayerPacketBuilderPacket.getPacketLength();
            } catch (Exception e) {
                ZLogger.w(e.toString());
            }
        } while (packetLength < length);
        int i2 = length - packetLength;
        if (i2 <= 0) {
            dataRarserResult.cacheBuffer = new byte[0];
        } else if (!z || i2 <= 2024) {
            byte[] bArr3 = new byte[i2];
            dataRarserResult.cacheBuffer = bArr3;
            System.arraycopy(bArr, packetLength, bArr3, 0, i2);
        } else {
            ZLogger.v("auto clean cache:" + i2);
            dataRarserResult.cacheBuffer = new byte[0];
        }
        return dataRarserResult;
    }
}
