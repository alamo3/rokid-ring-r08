package com.oudmon.ble.base.communication;

import android.util.Log;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.OnGattEventCallback;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.ble.base.request.WriteRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class DfuHandle {
    public static final UUID h = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7");
    public static final UUID i = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7");
    public static final UUID j = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7");
    public static DfuHandle k;
    public byte[] a;
    public IOpResult b;
    public OnGattEventCallback d = new OnGattEventCallback() { // from class: com.oudmon.ble.base.communication.DfuHandle.1
        @Override // com.oudmon.ble.base.bluetooth.OnGattEventCallback
        public void onReceivedData(String str, byte[] bArr) {
            if (bArr != null && DfuHandle.this.checkTheData(bArr)) {
                if (bArr[6] == 0 && bArr[1] == 3) {
                    if (DfuHandle.this.readNextBigPocket()) {
                        DfuHandle.this.b.onProgress((DfuHandle.this.g * 102400) / DfuHandle.this.a.length);
                        return;
                    }
                    DfuHandle.this.b.onProgress(100);
                }
                if (DfuHandle.this.b != null) {
                    DfuHandle.this.b.onActionResult(bArr[1], bArr[6]);
                }
            }
        }
    };
    public short e = 0;
    public short f = 0;
    public short g = 0;
    public int c = JPackageManager.getInstance().getLength();

    public interface IOpResult {
        void onActionResult(int i, int i2);

        void onProgress(int i);
    }

    private byte[] addHeader(int i2, byte[] bArr) {
        byte[] bArr2 = new byte[(bArr == null ? 0 : bArr.length) + 6];
        bArr2[0] = -68;
        bArr2[1] = (byte) i2;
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkTheData(byte[] bArr) {
        Log.i("DfuHandle", "checkTheData: data=" + DataTransferUtils.getHexString(bArr));
        if (bArr.length < 6) {
            Log.e("DfuHandle", "checkTheData: 协议长度有问题");
        } else if ((bArr[0] & 255) == 188 && DataTransferUtils.bytesToShort(bArr, 2) == bArr.length - 6) {
            if ((DataTransferUtils.bytesToShort(bArr, 4) & 65535) == CRC16.calcCrc16(Arrays.copyOfRange(bArr, 6, bArr.length))) {
                return true;
            }
            Log.e("DfuHandle", "checkTheData: CRC 校验失败");
        } else {
            Log.e("DfuHandle", "checkTheData: 数据长度不一致");
        }
        return false;
    }

    public static DfuHandle getInstance() {
        if (k == null) {
            synchronized (DfuHandle.class) {
                try {
                    if (k == null) {
                        k = new DfuHandle();
                    }
                } finally {
                }
            }
        }
        return k;
    }

    private WriteRequest getWriteRequest(byte[] bArr) {
        WriteRequest noRspInstance = WriteRequest.getNoRspInstance(h, j);
        noRspInstance.setValue(bArr);
        return noRspInstance;
    }

    private void openNotify() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean readNextBigPocket() {
        setDeviceOperateManagerCallback();
        short s = this.g;
        int i2 = s * 1024;
        byte[] bArr = this.a;
        if (i2 >= bArr.length) {
            Log.i("DfuHandle", "升级包发送完毕");
            return false;
        }
        int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, bArr.length - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
        byte[] bArr2 = new byte[iMin + 2];
        System.arraycopy(DataTransferUtils.shortToBytes((short) (this.g + 1)), 0, bArr2, 0, 2);
        System.arraycopy(this.a, this.g * EqConstants.CodeIndex.REALTIME_EQ_2, bArr2, 2, iMin);
        sendPocketToBle(addHeader(3, bArr2));
        this.g = (short) (this.g + 1);
        return true;
    }

    private void sendPocketToBle(byte[] bArr) {
        Log.i("DfuHandle", "sendPocketToBle: bigPocket=" + DataTransferUtils.getHexString(bArr));
        setDeviceOperateManagerCallback();
        for (int i2 = 0; this.c * i2 < bArr.length; i2++) {
            BleOperateManager bleOperateManager = BleOperateManager.getInstance();
            int i3 = this.c;
            bleOperateManager.execute(getWriteRequest(Arrays.copyOfRange(bArr, i2 * i3, (i2 * i3) + Math.min(i3, bArr.length - (i2 * i3)))));
        }
    }

    public void check() {
        setDeviceOperateManagerCallback();
        BleOperateManager.getInstance().execute(getWriteRequest(addHeader(4, null)));
    }

    public boolean checkFile(String str) throws Throwable {
        Log.i("OTA升级调试--", "选择升级文件：" + str);
        if (!new File(str).exists()) {
            Log.i("OTA升级调试--", "文件不存在！");
            return false;
        }
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                try {
                    this.e = (short) 0;
                    this.f = (short) 0;
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
                    try {
                        if (randomAccessFile2.length() > 12288000) {
                            Log.i("OTA升级调试--", "文件大小溢出！");
                            try {
                                randomAccessFile2.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            return false;
                        }
                        byte[] bArr = new byte[(int) randomAccessFile2.length()];
                        this.a = bArr;
                        Log.i("OTA升级调试--", "start cal check sum.. dataSize=" + this.a.length + "  readSize=" + randomAccessFile2.read(bArr, 0, bArr.length));
                        this.e = (short) 0;
                        int i2 = 0;
                        while (true) {
                            byte[] bArr2 = this.a;
                            if (i2 >= bArr2.length) {
                                this.e = this.e;
                                this.f = (short) CRC16.calcCrc16(bArr2);
                                Log.i("OTA升级调试--", "dfuFileChecksum: " + ((int) this.e) + ", dfuFileCrc16: " + ((int) this.f));
                                try {
                                    randomAccessFile2.close();
                                    return true;
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                    return true;
                                }
                            }
                            this.e = (short) (this.e + (bArr2[i2] & 255));
                            i2++;
                        }
                    } catch (FileNotFoundException e3) {
                        e = e3;
                        randomAccessFile = randomAccessFile2;
                        e.printStackTrace();
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return false;
                    } catch (IOException e4) {
                        e = e4;
                        randomAccessFile = randomAccessFile2;
                        e.printStackTrace();
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e6) {
                    e = e6;
                } catch (IOException e7) {
                    e = e7;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        }
    }

    public void endAndRelease() {
        this.b = null;
        BleOperateManager.getInstance().execute(getWriteRequest(addHeader(5, null)));
        BleOperateManager.getInstance().setCallback(null);
    }

    public void init() {
        setDeviceOperateManagerCallback();
        byte[] bArr = new byte[9];
        bArr[0] = 1;
        System.arraycopy(DataTransferUtils.intToBytes(this.a.length), 0, bArr, 1, 4);
        System.arraycopy(DataTransferUtils.shortToBytes(this.f), 0, bArr, 5, 2);
        System.arraycopy(DataTransferUtils.shortToBytes(this.e), 0, bArr, 7, 2);
        BleOperateManager.getInstance().execute(getWriteRequest(addHeader(2, bArr)));
    }

    public void initCallback() {
        this.c = JPackageManager.getInstance().getLength();
        BleOperateManager.getInstance().setCallback(this.d);
    }

    public void sendPacket() {
        this.g = (short) 0;
        readNextBigPocket();
    }

    public void setDeviceOperateManagerCallback() {
        BleOperateManager.getInstance().setCallback(this.d);
    }

    public void start(IOpResult iOpResult) {
        openNotify();
        this.b = iOpResult;
        setDeviceOperateManagerCallback();
        BleOperateManager.getInstance().execute(getWriteRequest(addHeader(1, null)));
    }
}
