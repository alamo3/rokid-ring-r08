package com.oudmon.ble.base.communication.file;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.OnGattEventCallback;
import com.oudmon.ble.base.bluetooth.queue.BleDataBean;
import com.oudmon.ble.base.bluetooth.queue.BleThreadManager;
import com.oudmon.ble.base.communication.CompressUtils;
import com.oudmon.ble.base.communication.JPackageManager;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.ble.base.request.EnableNotifyRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class AvatarHandle {
    public static final UUID l = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7");
    public static final UUID m = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7");
    public static final UUID n = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7");
    public static AvatarHandle o;
    public byte[] f;
    public ArrayList a = new ArrayList();
    public EnableNotifyRequest b = new EnableNotifyRequest(l, m, new EnableNotifyRequest.ListenerCallback() { // from class: com.oudmon.ble.base.communication.file.AvatarHandle.1
        @Override // com.oudmon.ble.base.request.EnableNotifyRequest.ListenerCallback
        public void enable(boolean z) {
        }
    });
    public CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public int d = 0;
    public IEbookCallback e = new IEbookCallback() { // from class: com.oudmon.ble.base.communication.file.AvatarHandle.2
        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onActionResult(int i) {
            Iterator it = AvatarHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onActionResult(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onComplete() {
            Iterator it = AvatarHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onComplete();
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onDeleteSuccess(int i) {
            Iterator it = AvatarHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onDeleteSuccess(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onFileNames(ArrayList<String> arrayList) {
            Iterator it = AvatarHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onFileNames(arrayList);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onProgress(float f) {
            Iterator it = AvatarHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onProgress(f);
            }
        }
    };
    public short g = 0;
    public int h = 1;
    public int i = 1;
    public OnGattEventCallback k = new OnGattEventCallback() { // from class: com.oudmon.ble.base.communication.file.AvatarHandle.3
        @Override // com.oudmon.ble.base.bluetooth.OnGattEventCallback
        public void onReceivedData(String str, byte[] bArr) {
            if (bArr != null) {
                XLog.i(ByteUtil.byteArrayToString(bArr));
                if ((bArr[0] & 255) == 188 && bArr[1] == 74) {
                    if (!AvatarHandle.this.readNextBigPocket()) {
                        AvatarHandle.this.e.onComplete();
                        XLog.i("向手环发送数据完毕, 包序: " + ((int) AvatarHandle.this.g));
                        return;
                    }
                    float f = Float.parseFloat(new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US)).format((((AvatarHandle.this.g * 1024) * 1.0f) * 100.0f) / AvatarHandle.this.i));
                    XLog.i("向手环发送数据进度: " + f + ", 包序: " + ((int) AvatarHandle.this.g) + "总包:" + AvatarHandle.this.i);
                    AvatarHandle.this.e.onProgress(Math.min(f, 100.0f));
                }
            }
        }
    };
    public int j = JPackageManager.getInstance().getLength();

    private AvatarHandle() {
        XLog.i("create FileHandle.. mPackageLength: " + this.j);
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

    public static AvatarHandle getInstance() {
        if (o == null) {
            synchronized (AvatarHandle.class) {
                try {
                    if (o == null) {
                        o = new AvatarHandle();
                    }
                } finally {
                }
            }
        }
        return o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean readNextBigPocket() {
        try {
            setDeviceOperateManagerCallback();
            short s = this.g;
            int i = s * 1024;
            int i2 = this.i;
            if (i >= i2) {
                XLog.i("文件发送完毕");
            } else if (this.f.length > 0) {
                int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, i2 - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
                byte[] bArr = new byte[iMin];
                System.arraycopy(this.f, this.g * EqConstants.CodeIndex.REALTIME_EQ_2, bArr, 0, iMin);
                byte[] bArrCompress = CompressUtils.compress(bArr);
                byte[] bArr2 = new byte[bArrCompress.length + 3];
                System.arraycopy(new byte[]{(byte) this.h, (byte) (this.g + 1), 1}, 0, bArr2, 0, 3);
                System.arraycopy(bArrCompress, 0, bArr2, 3, bArrCompress.length);
                sendPocketToBle(addHeader(74, bArr2));
                this.g = (short) (this.g + 1);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            XLog.i("文件发送异常: " + e.getMessage());
            return false;
        }
    }

    private void resetPackageLength() {
        this.j = JPackageManager.getInstance().getLength();
        XLog.i("resetPackageLength.. mPackageLength: " + this.j);
    }

    private void sendPocketToBle(byte[] bArr) {
        setDeviceOperateManagerCallback();
        resetPackageLength();
        BleThreadManager.getInstance().addData(new BleDataBean(bArr, this.j));
    }

    public boolean checkData(byte[] bArr) {
        this.f = bArr;
        this.i = bArr.length;
        int length = bArr.length;
        int i = length / EqConstants.CodeIndex.REALTIME_EQ_2;
        this.h = i;
        if (length % EqConstants.CodeIndex.REALTIME_EQ_2 != 0) {
            this.h = i + 1;
        }
        setDeviceOperateManagerCallback();
        XLog.i("总包数: " + this.h);
        return true;
    }

    public void clearCallback() {
        try {
            this.c.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cmdSendPacket() {
        setDeviceOperateManagerCallback();
        this.g = (short) 0;
        if (this.f == null) {
            return;
        }
        XLog.i("cmdSendPacket.. 开始发送数据，数据长度: " + this.i);
        readNextBigPocket();
    }

    public void endAndRelease() {
        this.b.setEnable(false);
        BleOperateManager.getInstance().execute(this.b);
        BleOperateManager.getInstance().setCallback(null);
    }

    public int getCurrFileType() {
        return this.d;
    }

    public void initRegister() {
        BleOperateManager.getInstance().setCallback(this.k);
    }

    public void registerCallback(IEbookCallback iEbookCallback) {
        try {
            this.c.remove(iEbookCallback);
            this.c.add(iEbookCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeCallback(ICallback iCallback) {
        try {
            this.c.remove(iCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setCurrFileType(int i) {
        this.d = i;
    }

    public void setDeviceOperateManagerCallback() {
        BleOperateManager.getInstance().setCallback(this.k);
    }

    public String unicodeByteToStr(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < bArr.length) {
            int i2 = i + 2;
            sb.append((char) ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, i, i2)));
            i = i2;
        }
        return sb.toString();
    }
}
