package com.oudmon.ble.base.bluetooth.queue;

import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.ble.base.request.WriteRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class BleConsumer extends Thread {
    public static final UUID b = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7");
    public static final UUID c = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7");
    public static final UUID d = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7");
    public BlockingQueue a;

    public BleConsumer(String str, BlockingQueue<BleDataBean> blockingQueue) {
        this.a = blockingQueue;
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

    public WriteRequest getWriteRequest(byte[] bArr) {
        WriteRequest noRspInstance = WriteRequest.getNoRspInstance(b, d);
        noRspInstance.setValue(bArr);
        return noRspInstance;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            try {
                BleDataBean bleDataBean = (BleDataBean) this.a.take();
                int subLength = bleDataBean.getSubLength();
                int i = 0;
                while (true) {
                    int i2 = i * subLength;
                    if (i2 < bleDataBean.getData().length) {
                        BleOperateManager.getInstance().execute(getWriteRequest(Arrays.copyOfRange(bleDataBean.getData(), i2, Math.min(subLength, bleDataBean.getData().length - i2) + i2)));
                        i++;
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
                return;
            }
        }
    }
}
