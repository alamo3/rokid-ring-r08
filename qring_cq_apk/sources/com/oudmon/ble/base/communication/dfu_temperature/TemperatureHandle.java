package com.oudmon.ble.base.communication.dfu_temperature;

import android.util.Log;
import com.oudmon.ble.base.bluetooth.IBleListener;
import com.oudmon.ble.base.communication.CompressUtils;
import com.oudmon.ble.base.communication.JPackageManager;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.ble.base.request.WriteRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class TemperatureHandle {
    public static final UUID j = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7");
    public static final UUID k = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7");
    public static final UUID l = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7");
    public IBleListener a;
    public HandlerCallback b;
    public byte[] c;
    public short d = 0;
    public int e = 0;
    public int f = 0;
    public List h = new ArrayList();
    public TemperatureEntity i = new TemperatureEntity();
    public int g = JPackageManager.getInstance().getLength();

    public interface HandlerCallback {
        void onActionResult(int i, int i2);

        void onComplete();

        void onNext(TemperatureEntity temperatureEntity);

        void onProgress(int i);
    }

    public TemperatureHandle(IBleListener iBleListener) {
        this.a = iBleListener;
    }

    private byte[] addHeader(int i, byte[] bArr) {
        byte[] bArr2 = new byte[(bArr == null ? 0 : bArr.length) + 6];
        bArr2[0] = -68;
        bArr2[1] = (byte) i;
        if (bArr == null || bArr.length <= 0) {
            bArr2[4] = -1;
            bArr2[5] = -1;
        } else {
            System.arraycopy(DataTransferUtils.shortToBytes((short) bArr.length), 0, bArr2, 2, 2);
            System.arraycopy(DataTransferUtils.shortToBytes((short) CRC16.calcCrc16(bArr)), 0, bArr2, 4, 2);
            System.arraycopy(bArr, 0, bArr2, 6, bArr.length);
        }
        return bArr2;
    }

    private void cmdCheck() {
        this.a.execute(getWriteRequest(addHeader(51, null)));
    }

    private WriteRequest getWriteRequest(byte[] bArr) {
        WriteRequest noRspInstance = WriteRequest.getNoRspInstance(j, l);
        noRspInstance.setValue(bArr);
        return noRspInstance;
    }

    private void parseReceivedData(byte[] bArr) {
        try {
            Log.i("TemperatureHandle", "===========================ParseReceivedData开始============================");
            this.i.clear();
            TemperatureEntity temperatureEntity = this.i;
            temperatureEntity.a = bArr[0];
            int i = 1;
            int i2 = bArr[1];
            temperatureEntity.b = i2;
            if (i2 != 0) {
                i = 1440 / i2;
            }
            temperatureEntity.c = new float[i];
            int i3 = 0;
            for (int i4 = 2; i4 < bArr.length; i4++) {
                byte b = bArr[i4];
                int i5 = b & 255;
                if (i5 > 128) {
                    int i6 = i5 - 128;
                    int i7 = 0;
                    while (i7 < i6) {
                        this.i.c[i3] = 0.0f;
                        i7++;
                        i3++;
                    }
                } else {
                    this.i.c[i3] = ((b * 1.0f) / 10.0f) + 32.0f;
                    i3++;
                }
            }
            Log.i("TemperatureHandle", "mTempEntity: " + this.i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.i("TemperatureHandle", "===========================ParseReceivedData结束============================");
    }

    private boolean readNextBigPocket() {
        try {
            short s = this.d;
            int i = s * 1024;
            byte[] bArr = this.c;
            if (i >= bArr.length) {
                Log.i("TemperatureHandle", "文件发送完毕");
                return false;
            }
            int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, bArr.length - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
            byte[] bArr2 = new byte[iMin];
            System.arraycopy(this.c, this.d * EqConstants.CodeIndex.REALTIME_EQ_2, bArr2, 0, iMin);
            byte[] bArrCompress = CompressUtils.compress(bArr2);
            byte[] bArr3 = new byte[bArrCompress.length + 2];
            System.arraycopy(DataTransferUtils.shortToBytes((short) (this.d + 1)), 0, bArr3, 0, 2);
            System.arraycopy(bArrCompress, 0, bArr3, 2, bArrCompress.length);
            sendPocketToBle(addHeader(50, bArr3));
            this.d = (short) (this.d + 1);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Log.i("TemperatureHandle", "文件发送异常: " + e.getMessage());
            return false;
        }
    }

    private boolean sendNextBigPocket() {
        try {
            short s = this.d;
            int i = s * 1024;
            byte[] bArr = this.c;
            if (i >= bArr.length) {
                Log.i("TemperatureHandle", "文件发送完毕");
                return false;
            }
            int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, bArr.length - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
            byte[] bArr2 = new byte[iMin];
            System.arraycopy(this.c, this.d * EqConstants.CodeIndex.REALTIME_EQ_2, bArr2, 0, iMin);
            byte[] bArrCompress = CompressUtils.compress(bArr2);
            byte[] bArr3 = new byte[bArrCompress.length + 2];
            System.arraycopy(DataTransferUtils.shortToBytes((short) (this.d + 1)), 0, bArr3, 0, 2);
            System.arraycopy(bArrCompress, 0, bArr3, 2, bArrCompress.length);
            sendPocketToBle(addHeader(50, bArr3));
            this.d = (short) (this.d + 1);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Log.i("TemperatureHandle", "文件发送异常: " + e.getMessage());
            return false;
        }
    }

    private void sendPocketToBle(byte[] bArr) {
        Log.i("TemperatureHandle", "sendPocketToBle: bigPocket=" + DataTransferUtils.getHexString(bArr));
        int i = 0;
        while (true) {
            int i2 = this.g;
            if (i * i2 >= bArr.length) {
                return;
            }
            this.a.execute(getWriteRequest(Arrays.copyOfRange(bArr, i * i2, (i * i2) + Math.min(i2, bArr.length - (i * i2)))));
            i++;
        }
    }

    public void cmdSendPacket() {
        this.d = (short) 0;
        readNextBigPocket();
    }

    public void endAndRelease() {
    }

    public void init(HandlerCallback handlerCallback) {
        this.b = handlerCallback;
    }

    public void startObtainSeries(int i) {
        Log.i("TemperatureHandle", "startObtainSeries... ");
        this.a.execute(getWriteRequest(addHeader(37, new byte[]{(byte) i})));
    }

    @Deprecated
    public void testSend() {
        Log.i("TemperatureHandle", "testSend... ");
        this.a.execute(getWriteRequest(addHeader(84, null)));
    }
}
