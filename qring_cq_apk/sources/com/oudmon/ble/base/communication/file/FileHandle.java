package com.oudmon.ble.base.communication.file;

import com.bumptech.glide.load.Key;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.OnGattEventCallback;
import com.oudmon.ble.base.bluetooth.queue.BleDataBean;
import com.oudmon.ble.base.bluetooth.queue.BleThreadManager;
import com.oudmon.ble.base.communication.CompressUtils;
import com.oudmon.ble.base.communication.JPackageManager;
import com.oudmon.ble.base.communication.dfu_temperature.TemperatureEntity;
import com.oudmon.ble.base.communication.dfu_temperature.TemperatureOnceEntity;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.ble.base.request.EnableNotifyRequest;
import com.oudmon.ble.base.request.WriteRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class FileHandle {
    public static final UUID t = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7");
    public static final UUID u = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7");
    public static final UUID v = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7");
    public static FileHandle w;
    public int e;
    public byte[] g;
    public byte[] h;
    public boolean m;
    public boolean q;
    public EnableNotifyRequest a = new EnableNotifyRequest(t, u, new EnableNotifyRequest.ListenerCallback() { // from class: com.oudmon.ble.base.communication.file.FileHandle.1
        @Override // com.oudmon.ble.base.request.EnableNotifyRequest.ListenerCallback
        public void enable(boolean z) {
        }
    });
    public CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public int c = 0;
    public String d = "00000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000";
    public ICallback f = new ICallback() { // from class: com.oudmon.ble.base.communication.file.FileHandle.2
        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onActionResult(int i, int i2) {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onActionResult(i, i2);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onComplete() {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onComplete();
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onDeletePlate() {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onDeletePlate();
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onDeletePlateError(int i) {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onDeletePlateError(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onFileNames(ArrayList<String> arrayList) {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onFileNames(arrayList);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onProgress(int i) {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onProgress(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onRequestAGPS() {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onRequestAGPS();
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onUpdatePlate(List<PlateEntity> list) {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onUpdatePlate(list);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onUpdatePlateError(int i) {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onUpdatePlateError(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onUpdateTemperature(TemperatureEntity temperatureEntity) {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onUpdateTemperature(temperatureEntity);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.ICallback
        public void onUpdateTemperatureList(List<TemperatureOnceEntity> list) {
            Iterator it = FileHandle.this.b.iterator();
            while (it.hasNext()) {
                ((ICallback) it.next()).onUpdateTemperatureList(list);
            }
        }
    };
    public short i = 0;
    public boolean j = true;
    public boolean k = true;
    public boolean l = true;
    public int n = 0;
    public int o = 0;
    public List r = new ArrayList();
    public OnGattEventCallback s = new OnGattEventCallback() { // from class: com.oudmon.ble.base.communication.file.FileHandle.3
        @Override // com.oudmon.ble.base.bluetooth.OnGattEventCallback
        public void onReceivedData(String str, byte[] bArr) {
            if (bArr != null) {
                if ((bArr[0] & 255) == 188 && bArr[1] == 53) {
                    FileHandle.this.n = DataTransferUtils.bytesToShort(bArr, 2);
                    if (FileHandle.this.n == 0) {
                        return;
                    }
                    FileHandle.this.o = bArr.length - 6;
                    FileHandle fileHandle = FileHandle.this;
                    fileHandle.g = new byte[fileHandle.n];
                    System.arraycopy(bArr, 6, FileHandle.this.g, 0, FileHandle.this.o);
                    FileHandle fileHandle2 = FileHandle.this;
                    fileHandle2.j = fileHandle2.o >= FileHandle.this.n;
                    XLog.i("onReceivedData.. mTotalCount: " + FileHandle.this.n + ", mReceivedCount: " + FileHandle.this.o + ", mPlateReceivedFinished: " + FileHandle.this.j);
                    if (FileHandle.this.j) {
                        XLog.i("onReceiver All Temperature data: " + DataTransferUtils.getHexString(FileHandle.this.g));
                        if (FileHandle.this.g.length <= 2) {
                            FileHandle.this.f.onUpdatePlate(new ArrayList());
                            return;
                        } else {
                            XLog.i(DataHelper.parsePlate(FileHandle.this.g));
                            FileHandle.this.f.onUpdatePlate(DataHelper.parsePlate(FileHandle.this.g));
                            return;
                        }
                    }
                    return;
                }
                if (!FileHandle.this.j) {
                    try {
                        System.arraycopy(bArr, 0, FileHandle.this.g, FileHandle.this.o, bArr.length);
                        FileHandle.access$212(FileHandle.this, bArr.length);
                        FileHandle fileHandle3 = FileHandle.this;
                        fileHandle3.j = fileHandle3.o >= FileHandle.this.n;
                        if (FileHandle.this.j) {
                            if (FileHandle.this.g.length > 2) {
                                FileHandle.this.f.onUpdatePlate(DataHelper.parsePlate(FileHandle.this.g));
                            } else {
                                FileHandle.this.f.onUpdatePlate(new ArrayList());
                            }
                        }
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                byte b = bArr[0];
                if ((b & 255) == 188 && bArr[1] == 84) {
                    if (bArr[2] == 0) {
                        FileHandle.this.f.onRequestAGPS();
                        return;
                    }
                    if (!FileHandle.this.sendNextBigPocket()) {
                        XLog.i("向手环发送数据完毕, 包序: " + ((int) FileHandle.this.i));
                        FileHandle.this.cmdCheck();
                        return;
                    }
                    XLog.i("向手环发送数据进度: " + ((FileHandle.this.i * 102400) / FileHandle.this.h.length) + ", 包序: " + ((int) FileHandle.this.i));
                    return;
                }
                if ((b & 255) == 188 && bArr[1] == 37) {
                    FileHandle.this.n = DataTransferUtils.bytesToShort(bArr, 2);
                    if (FileHandle.this.n == 0) {
                        return;
                    }
                    FileHandle.this.o = bArr.length - 6;
                    FileHandle fileHandle4 = FileHandle.this;
                    fileHandle4.g = new byte[fileHandle4.n];
                    System.arraycopy(bArr, 6, FileHandle.this.g, 0, FileHandle.this.o);
                    FileHandle fileHandle5 = FileHandle.this;
                    fileHandle5.k = fileHandle5.o >= FileHandle.this.n;
                    XLog.i("onReceivedData.. mTotalCount: " + FileHandle.this.n + ", mReceivedCount: " + FileHandle.this.o + ", mTemperatureReceivedFinished: " + FileHandle.this.k);
                    if (FileHandle.this.k) {
                        XLog.i("onReceiver All Temperature data: " + DataTransferUtils.getHexString(FileHandle.this.g));
                        if (FileHandle.this.g.length > 2) {
                            FileHandle.this.f.onUpdateTemperature(DataHelper.parseTemperature(FileHandle.this.g));
                            return;
                        } else {
                            FileHandle.this.f.onUpdateTemperature(null);
                            return;
                        }
                    }
                    return;
                }
                if (!FileHandle.this.k) {
                    System.arraycopy(bArr, 0, FileHandle.this.g, FileHandle.this.o, bArr.length);
                    FileHandle.access$212(FileHandle.this, bArr.length);
                    FileHandle fileHandle6 = FileHandle.this;
                    fileHandle6.k = fileHandle6.o >= FileHandle.this.n;
                    XLog.i("onReceivedData.. mTotalCount: " + FileHandle.this.n + ", mReceivedCount: " + FileHandle.this.o + ", mTemperatureReceivedFinished: " + FileHandle.this.k);
                    if (FileHandle.this.k) {
                        XLog.i("onReceiver All Temperature data: " + DataTransferUtils.getHexString(FileHandle.this.g));
                        if (FileHandle.this.g.length > 2) {
                            XLog.i("mCallback: " + FileHandle.this.f + ", class: " + FileHandle.this.f.getClass());
                            FileHandle.this.f.onUpdateTemperature(DataHelper.parseTemperature(FileHandle.this.g));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((bArr[0] & 255) == 188 && bArr[1] == 38) {
                    FileHandle.this.n = DataTransferUtils.bytesToShort(bArr, 2);
                    if (FileHandle.this.n == 0) {
                        return;
                    }
                    FileHandle.this.o = bArr.length - 6;
                    FileHandle fileHandle7 = FileHandle.this;
                    fileHandle7.g = new byte[fileHandle7.n];
                    System.arraycopy(bArr, 6, FileHandle.this.g, 0, FileHandle.this.o);
                    FileHandle fileHandle8 = FileHandle.this;
                    fileHandle8.l = fileHandle8.o >= FileHandle.this.n;
                    XLog.i("onReceivedData.. mTotalCount: " + FileHandle.this.n + ", mReceivedCount: " + FileHandle.this.o + ", mTemperatureOnceReceivedFinished: " + FileHandle.this.l);
                    if (FileHandle.this.l) {
                        XLog.i("onReceiver All Temperature once data: " + DataTransferUtils.getHexString(FileHandle.this.g));
                        if (FileHandle.this.g.length <= 2) {
                            FileHandle.this.f.onUpdateTemperatureList(null);
                            return;
                        }
                        XLog.i("mCallback: " + FileHandle.this.f + ", class: " + FileHandle.this.f.getClass());
                        FileHandle.this.f.onUpdateTemperatureList(DataHelper.parseTemperatureOnce(FileHandle.this.g));
                        return;
                    }
                    return;
                }
                if (!FileHandle.this.l) {
                    System.arraycopy(bArr, 0, FileHandle.this.g, FileHandle.this.o, bArr.length);
                    FileHandle.access$212(FileHandle.this, bArr.length);
                    FileHandle fileHandle9 = FileHandle.this;
                    fileHandle9.l = fileHandle9.o >= FileHandle.this.n;
                    XLog.i("onReceivedData.. mTotalCount: " + FileHandle.this.n + ", mReceivedCount: " + FileHandle.this.o + ", mTemperatureOnceReceivedFinished: " + FileHandle.this.l);
                    if (FileHandle.this.l) {
                        XLog.i("onReceiver All Temperature once data: " + DataTransferUtils.getHexString(FileHandle.this.g));
                        if (FileHandle.this.g.length > 2) {
                            XLog.i("mCallback: " + FileHandle.this.f + ", class: " + FileHandle.this.f.getClass());
                            FileHandle.this.f.onUpdateTemperatureList(DataHelper.parseTemperatureOnce(FileHandle.this.g));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((bArr[0] & 255) == 188 && bArr[1] == 48) {
                    FileHandle.this.n = DataTransferUtils.bytesToShort(bArr, 2);
                    FileHandle.this.o = bArr.length - 6;
                    FileHandle fileHandle10 = FileHandle.this;
                    fileHandle10.g = new byte[fileHandle10.n];
                    System.arraycopy(bArr, 6, FileHandle.this.g, 0, FileHandle.this.o);
                    FileHandle fileHandle11 = FileHandle.this;
                    fileHandle11.m = fileHandle11.o < FileHandle.this.n;
                    XLog.i("文件：-> 1mTotalCount: " + FileHandle.this.n + ", mReceivedCount: " + FileHandle.this.o + ", mReceiving: " + FileHandle.this.m);
                    if (FileHandle.this.m) {
                        return;
                    }
                    XLog.i("文件：->2->" + DataTransferUtils.getHexString(FileHandle.this.g));
                    FileHandle fileHandle12 = FileHandle.this;
                    fileHandle12.parseFileInfo(fileHandle12.g);
                    FileHandle.this.f.onFileNames((ArrayList) FileHandle.this.r);
                    return;
                }
                if (FileHandle.this.m) {
                    System.arraycopy(bArr, 0, FileHandle.this.g, FileHandle.this.o, bArr.length);
                    FileHandle.access$212(FileHandle.this, bArr.length);
                    FileHandle fileHandle13 = FileHandle.this;
                    fileHandle13.m = fileHandle13.o < FileHandle.this.n;
                    XLog.i("文件：->3 mTotalCount: " + FileHandle.this.n + ", mReceivedCount: " + FileHandle.this.o + ", mReceiving: " + FileHandle.this.m);
                    if (FileHandle.this.m) {
                        return;
                    }
                    XLog.i("文件：->4 ->" + DataTransferUtils.getHexString(FileHandle.this.g));
                    FileHandle fileHandle14 = FileHandle.this;
                    fileHandle14.parseFileInfo(fileHandle14.g);
                    FileHandle.this.f.onFileNames((ArrayList) FileHandle.this.r);
                    return;
                }
                byte b2 = bArr[0];
                if ((b2 & 255) == 188 && bArr[1] == 49) {
                    XLog.i("初始化完成，开始向手环发送实际文件");
                    FileHandle.this.cmdSendPacket();
                    return;
                }
                if ((b2 & 255) == 188 && bArr[1] == 50) {
                    if (!FileHandle.this.readNextBigPocket()) {
                        XLog.i("向手环发送数据完毕, 包序: " + ((int) FileHandle.this.i));
                        FileHandle.this.cmdCheck();
                        return;
                    }
                    int length = (FileHandle.this.i * 102400) / FileHandle.this.h.length;
                    XLog.i("向手环发送数据进度: " + length + ", 包序: " + ((int) FileHandle.this.i));
                    FileHandle.this.f.onProgress(Math.min(length, 100));
                    return;
                }
                if ((b2 & 255) == 188 && bArr[1] == 51) {
                    XLog.i("===============回调 onComplete");
                    FileHandle.this.f.onComplete();
                    return;
                }
                if ((b2 & 255) == 188 && bArr[1] == 54) {
                    XLog.i("初始化完成，开始向手环发送实际文件");
                    if (bArr.length <= 6 || bArr[6] <= 0) {
                        FileHandle.this.executeFileSend(55);
                        return;
                    } else {
                        FileHandle.this.f.onUpdatePlateError(bArr[6]);
                        return;
                    }
                }
                if ((b2 & 255) == 188 && bArr[1] == 55) {
                    if (!FileHandle.this.executeNextSend(55)) {
                        XLog.i("向手环发送数据完毕, 包序: " + ((int) FileHandle.this.i));
                        FileHandle.this.executeFileFinished(56);
                        return;
                    }
                    int length2 = (FileHandle.this.i * 102400) / FileHandle.this.h.length;
                    XLog.i("向手环发送数据进度: " + length2 + ", 包序: " + ((int) FileHandle.this.i));
                    FileHandle.this.f.onProgress(Math.min(length2, 100));
                    return;
                }
                if ((b2 & 255) == 188 && bArr[1] == 56) {
                    if (bArr[6] > 0) {
                        FileHandle.this.f.onUpdatePlateError(666);
                        return;
                    } else {
                        FileHandle.this.f.onComplete();
                        return;
                    }
                }
                if ((b2 & 255) == 188 && bArr[1] == 57) {
                    if (bArr.length <= 6 || bArr[6] <= 0) {
                        FileHandle.this.f.onDeletePlate();
                    } else {
                        FileHandle.this.f.onDeletePlateError(bArr[6]);
                    }
                }
            }
        }
    };
    public int p = JPackageManager.getInstance().getLength();

    private FileHandle() {
        XLog.i("create FileHandle.. mPackageLength: " + this.p);
    }

    public static /* synthetic */ int access$212(FileHandle fileHandle, int i) {
        int i2 = fileHandle.o + i;
        fileHandle.o = i2;
        return i2;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void cmdCheck() {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(51, null), this.p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeFileFinished(int i) {
        setDeviceOperateManagerCallback();
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(i, null), this.p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeFileSend(int i) {
        setDeviceOperateManagerCallback();
        this.i = (short) 0;
        XLog.i("executeFileSend.. 开始发送数据，数据长度: " + this.h.length);
        executeNextSend(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean executeNextSend(int i) {
        try {
            setDeviceOperateManagerCallback();
            short s = this.i;
            int i2 = s * 1024;
            byte[] bArr = this.h;
            if (i2 >= bArr.length) {
                XLog.i("文件发送完毕");
                return false;
            }
            int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, bArr.length - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
            byte[] bArr2 = new byte[iMin];
            System.arraycopy(this.h, this.i * EqConstants.CodeIndex.REALTIME_EQ_2, bArr2, 0, iMin);
            byte[] bArrCompress = CompressUtils.compress(bArr2);
            byte[] bArr3 = new byte[bArrCompress.length + 2];
            System.arraycopy(DataTransferUtils.shortToBytes((short) (this.i + 1)), 0, bArr3, 0, 2);
            System.arraycopy(bArrCompress, 0, bArr3, 2, bArrCompress.length);
            sendPocketToBle(addHeader(i, bArr3));
            this.i = (short) (this.i + 1);
            if (this.d.equalsIgnoreCase(ByteUtil.byteArrayToString(bArr2)) && i == 55) {
                int i3 = this.e + 1;
                this.e = i3;
                if (i3 > 30) {
                    XLog.i("表盘下发异常，全为0的数据");
                    return false;
                }
            } else {
                this.e = 0;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            XLog.i("文件发送异常: " + e.getMessage());
            return false;
        }
    }

    public static byte[] fileToByteStr(String str) {
        byte[] bArr = null;
        try {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                FileInputStream fileInputStream = new FileInputStream(str);
                bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                return bArr;
            }
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return bArr;
        }
    }

    public static FileHandle getInstance() {
        if (w == null) {
            synchronized (FileHandle.class) {
                try {
                    if (w == null) {
                        w = new FileHandle();
                    }
                } finally {
                }
            }
        }
        return w;
    }

    public static String getMD5Three(String str) {
        BigInteger bigInteger;
        byte[] bArr;
        MessageDigest messageDigest;
        FileInputStream fileInputStream;
        try {
            bArr = new byte[8192];
            messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(new File(str));
        } catch (IOException e) {
            e.printStackTrace();
            bigInteger = null;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            bigInteger = null;
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                break;
            }
            messageDigest.update(bArr, 0, i);
            return bigInteger.toString(16);
        }
        fileInputStream.close();
        bigInteger = new BigInteger(1, messageDigest.digest());
        return bigInteger.toString(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseFileInfo(byte[] bArr) {
        this.r.clear();
        try {
            if (bArr[0] > 0) {
                int i = 0;
                while (i < bArr.length - 1) {
                    int i2 = bArr[i + 1];
                    byte[] bArr2 = new byte[i2];
                    System.arraycopy(bArr, i + 2, bArr2, 0, i2);
                    i += i2 + 1;
                    String str = new String(bArr2);
                    this.r.add(str);
                    XLog.i("fileLength: " + i2 + ", fileName: " + str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean readNextBigPocket() {
        try {
            setDeviceOperateManagerCallback();
            short s = this.i;
            int i = s * 1024;
            byte[] bArr = this.h;
            if (i >= bArr.length) {
                XLog.i("文件发送完毕");
                return false;
            }
            int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, bArr.length - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
            byte[] bArr2 = new byte[iMin];
            System.arraycopy(this.h, this.i * EqConstants.CodeIndex.REALTIME_EQ_2, bArr2, 0, iMin);
            byte[] bArrCompress = CompressUtils.compress(bArr2);
            byte[] bArr3 = new byte[bArrCompress.length + 2];
            System.arraycopy(DataTransferUtils.shortToBytes((short) (this.i + 1)), 0, bArr3, 0, 2);
            System.arraycopy(bArrCompress, 0, bArr3, 2, bArrCompress.length);
            sendPocketToBle(addHeader(50, bArr3));
            this.i = (short) (this.i + 1);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            XLog.i("文件发送异常: " + e.getMessage());
            return false;
        }
    }

    private void resetPackageLength() {
        this.p = JPackageManager.getInstance().getLength();
        XLog.i("resetPackageLength.. mPackageLength: " + this.p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendNextBigPocket() {
        try {
            setDeviceOperateManagerCallback();
            short s = this.i;
            int i = s * 1024;
            byte[] bArr = this.h;
            if (i >= bArr.length) {
                XLog.i("文件发送完毕");
                return false;
            }
            int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, bArr.length - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
            byte[] bArr2 = new byte[iMin];
            System.arraycopy(this.h, this.i * EqConstants.CodeIndex.REALTIME_EQ_2, bArr2, 0, iMin);
            byte[] bArrCompress = CompressUtils.compress(bArr2);
            byte[] bArr3 = new byte[bArrCompress.length + 2];
            System.arraycopy(DataTransferUtils.shortToBytes((short) (this.i + 1)), 0, bArr3, 0, 2);
            System.arraycopy(bArrCompress, 0, bArr3, 2, bArrCompress.length);
            sendPocketToBle(addHeader(50, bArr3));
            this.i = (short) (this.i + 1);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            XLog.i("文件发送异常: " + e.getMessage());
            return false;
        }
    }

    private void sendPocketToBle(byte[] bArr) {
        setDeviceOperateManagerCallback();
        resetPackageLength();
        BleThreadManager.getInstance().addData(new BleDataBean(bArr, this.p));
    }

    public boolean checkData(byte[] bArr) {
        XLog.i("checkData... dataSize: " + bArr.length);
        this.h = bArr;
        return true;
    }

    public boolean checkFile(String str) {
        XLog.i("准备发送的文件路径：" + str);
        if (!new File(str).exists()) {
            XLog.i("准备发送的文件不存在！");
            return false;
        }
        try {
            this.h = fileToByteStr(str);
            XLog.i("准备发送的文件.. dataSize=" + this.h.length + "  readSize=" + this.h.length);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void clearCallback() {
        try {
            this.b.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cmdFileInit(String str) {
        try {
            setDeviceOperateManagerCallback();
            byte[] bytes = str.getBytes(Key.STRING_CHARSET_NAME);
            byte[] bArr = new byte[bytes.length + 10];
            bArr[0] = 1;
            System.arraycopy(DataTransferUtils.intToBytes(this.h.length), 0, bArr, 1, 4);
            bArr[9] = (byte) bytes.length;
            System.arraycopy(bytes, 0, bArr, 10, bytes.length);
            sendPocketToBle(addHeader(49, bArr));
            XLog.i("cmdFileInit.. 完成");
        } catch (Exception e) {
            XLog.i("cmdFileInit.. Exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void cmdSendPacket() {
        setDeviceOperateManagerCallback();
        this.i = (short) 0;
        if (this.h == null) {
            return;
        }
        XLog.i("cmdSendPacket.. 开始发送数据，数据长度: " + this.h.length);
        readNextBigPocket();
    }

    public void endAndRelease() {
        this.a.setEnable(false);
        BleOperateManager.getInstance().execute(this.a);
        BleOperateManager.getInstance().setCallback(null);
    }

    public void executeFileDelete(String str) {
        setDeviceOperateManagerCallback();
        XLog.i("executeFileDelete.. name: " + str);
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        XLog.i("executeFileDelete.. fileNames: " + DataTransferUtils.getHexString(bytes));
        byte[] bArr = new byte[bytes.length + 1];
        bArr[0] = 1;
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        XLog.i("executeFileDelete.. data: " + DataTransferUtils.getHexString(bArr));
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(57, bArr), this.p));
    }

    public void executeFileInit(String str, int i) {
        try {
            setDeviceOperateManagerCallback();
            XLog.i("executeFileInit.. 开始");
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            byte[] bArr = new byte[bytes.length + 10];
            bArr[0] = 1;
            System.arraycopy(DataTransferUtils.intToBytes(this.h.length), 0, bArr, 1, 4);
            bArr[9] = (byte) bytes.length;
            System.arraycopy(bytes, 0, bArr, 10, bytes.length);
            sendPocketToBle(addHeader(i, bArr));
            XLog.i("executeFileInit.. 完成");
        } catch (Exception e) {
            XLog.i("executeFileInit.. Exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public boolean executeFilePrepare(String str) throws Throwable {
        this.e = 0;
        if (!new File(str).exists()) {
            XLog.i("准备发送的文件不存在！");
            return false;
        }
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
                try {
                    byte[] bArr = new byte[(int) randomAccessFile2.length()];
                    this.h = bArr;
                    XLog.e("准备发送的文件.. dataSize = " + this.h.length + ", readSize = " + randomAccessFile2.read(bArr, 0, bArr.length));
                    try {
                        randomAccessFile2.close();
                        return true;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return true;
                    }
                } catch (Exception e2) {
                    e = e2;
                    randomAccessFile = randomAccessFile2;
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public void executeMusicSend(boolean z, int i, int i2, String str) {
        XLog.i("executeMusicSend.. playing: " + z + ", progress: " + i + ", volume: " + i2 + ", name: " + str);
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        StringBuilder sb = new StringBuilder();
        sb.append("executeMusicSend.. nameBytes: ");
        sb.append(DataTransferUtils.getHexString(bytes));
        XLog.i(sb.toString());
        byte[] bArr = new byte[bytes.length + 3];
        bArr[0] = (byte) (!z ? 1 : 0);
        bArr[1] = (byte) i;
        bArr[2] = (byte) i2;
        System.arraycopy(bytes, 0, bArr, 3, bytes.length);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(6, bArr), this.p));
    }

    public int getCurrFileType() {
        return this.c;
    }

    public WriteRequest getWriteRequest(byte[] bArr) {
        XLog.i("getWriteRequest: data=" + DataTransferUtils.getHexString(bArr));
        WriteRequest noRspInstance = WriteRequest.getNoRspInstance(t, v);
        noRspInstance.setValue(bArr);
        return noRspInstance;
    }

    public void initRegister() {
        BleOperateManager.getInstance().setCallback(this.s);
    }

    public boolean isSkinOrBodyTemperature() {
        return this.q;
    }

    public void registerCallback(ICallback iCallback) {
        try {
            this.b.remove(iCallback);
            this.b.add(iCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeCallback(ICallback iCallback) {
        try {
            this.b.remove(iCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setCurrFileType(int i) {
        this.c = i;
    }

    public void setDeviceOperateManagerCallback() {
        BleOperateManager.getInstance().setCallback(this.s);
    }

    public void setSkinOrBodyTemperature(boolean z) {
        this.q = z;
    }

    public void start() {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(48, null), this.p));
    }

    public void startGpsOnline() {
        this.i = (short) 0;
        sendNextBigPocket();
    }

    public void startObtainPlate() {
        XLog.i("startObtainPlate... ");
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(53, null), this.p));
    }

    public void startObtainTemperatureOnce(int i) {
        XLog.i("startObtainOnce... ");
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(38, new byte[]{(byte) i}), this.p));
    }

    public void startObtainTemperatureSeries(int i) {
        XLog.i("startObtainSeries... ");
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(37, new byte[]{(byte) i}), this.p));
    }

    @Deprecated
    public void testSend() {
        XLog.i("testSend... ");
        BleOperateManager.getInstance().execute(getWriteRequest(addHeader(84, null)));
    }
}
