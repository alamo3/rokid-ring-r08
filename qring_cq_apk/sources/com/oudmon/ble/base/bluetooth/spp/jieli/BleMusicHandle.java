package com.oudmon.ble.base.bluetooth.spp.jieli;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.OnGattEventCallback;
import com.oudmon.ble.base.bluetooth.queue.BleDataBean;
import com.oudmon.ble.base.bluetooth.queue.BleThreadManager;
import com.oudmon.ble.base.bluetooth.spp.SerialListener;
import com.oudmon.ble.base.bluetooth.spp.SerialSocket;
import com.oudmon.ble.base.communication.CompressUtils;
import com.oudmon.ble.base.communication.JPackageManager;
import com.oudmon.ble.base.communication.file.ICallback;
import com.oudmon.ble.base.communication.file.IEbookCallback;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class BleMusicHandle {
    public static int w = 3;
    public static BleMusicHandle x;
    public SerialListener d;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public int p;
    public byte[] s;
    public boolean t;
    public ArrayList a = new ArrayList();
    public CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public int c = 0;
    public SerialListener e = new SerialListener() { // from class: com.oudmon.ble.base.bluetooth.spp.jieli.BleMusicHandle.1
        @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
        public void onSerialConnect() {
            if (BleMusicHandle.this.d != null) {
                BleMusicHandle.this.d.onSerialConnect();
            }
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
        public void onSerialConnectError(Exception exc) {
            if (BleMusicHandle.this.d != null) {
                BleMusicHandle.this.d.onSerialConnectError(exc);
            }
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
        public void onSerialIoError(Exception exc) {
            if (BleMusicHandle.this.d != null) {
                BleMusicHandle.this.d.onSerialIoError(exc);
            }
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
        public void onSerialRead(ArrayDeque<byte[]> arrayDeque) {
        }

        @Override // com.oudmon.ble.base.bluetooth.spp.SerialListener
        public void onSerialRead(byte[] bArr) {
            if (bArr != null) {
                XLog.i(ByteUtil.byteArrayToString(bArr));
                byte b = bArr[0];
                if ((b & 255) == 188 && bArr[1] == 49) {
                    XLog.i("初始化完成，开始向手环发送实际文件");
                    BleMusicHandle.this.cmdSendPacket();
                    return;
                }
                if ((b & 255) == 188 && bArr[1] == 50) {
                    if (!BleMusicHandle.this.readNextBigPocket()) {
                        XLog.i("向手环发送数据完毕, 包序: " + ((int) BleMusicHandle.this.j));
                        BleMusicHandle.this.cmdCheck();
                        return;
                    }
                    float f = Float.parseFloat(new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US)).format((((BleMusicHandle.this.j * 1024) * 1.0f) * 100.0f) / BleMusicHandle.this.m));
                    XLog.i("向手环发送数据进度: " + f + ", 包序: " + ((int) BleMusicHandle.this.j) + "总包:" + BleMusicHandle.this.m);
                    BleMusicHandle.this.f.onProgress(Math.min(f, 100.0f));
                    return;
                }
                if ((b & 255) == 188 && bArr[1] == 51) {
                    XLog.i("===============回调 onComplete");
                    BleMusicHandle.this.g = new byte[0];
                    BleMusicHandle.this.f.onComplete();
                    return;
                }
                if ((b & 255) != 188 || bArr[1] != -128) {
                    if ((b & 255) == 188 && bArr[1] == -127) {
                        BleMusicHandle.this.f.onDeleteSuccess(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)));
                        return;
                    }
                    return;
                }
                int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 7, 8));
                if (ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 8, 9)) == 0) {
                    BleMusicHandle.this.a = new ArrayList();
                }
                XLog.i(Integer.valueOf(iBytesToInt));
                if (iBytesToInt <= 0) {
                    BleMusicHandle.this.f.onFileNames(BleMusicHandle.this.a);
                } else {
                    BleMusicHandle.this.parseEbookData(bArr, 11, ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 10, 11)), iBytesToInt, 0);
                }
            }
        }
    };
    public IEbookCallback f = new IEbookCallback() { // from class: com.oudmon.ble.base.bluetooth.spp.jieli.BleMusicHandle.2
        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onActionResult(int i) {
            Iterator it = BleMusicHandle.this.b.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onActionResult(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onComplete() {
            Iterator it = BleMusicHandle.this.b.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onComplete();
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onDeleteSuccess(int i) {
            Iterator it = BleMusicHandle.this.b.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onDeleteSuccess(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onFileNames(ArrayList<String> arrayList) {
            Iterator it = BleMusicHandle.this.b.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onFileNames(arrayList);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onProgress(float f) {
            Iterator it = BleMusicHandle.this.b.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onProgress(f);
            }
        }
    };
    public short j = 0;
    public short k = 0;
    public short l = 0;
    public int m = 1;
    public int n = 1;
    public int o = 1;
    public int q = 0;
    public int r = 0;
    public OnGattEventCallback u = new OnGattEventCallback() { // from class: com.oudmon.ble.base.bluetooth.spp.jieli.BleMusicHandle.3
        @Override // com.oudmon.ble.base.bluetooth.OnGattEventCallback
        public void onReceivedData(String str, byte[] bArr) {
            if (bArr != null) {
                byte b = bArr[0];
                if ((b & 255) == 188 && bArr[1] == 49) {
                    XLog.i("初始化完成，开始向手环发送实际文件");
                    BleMusicHandle.this.cmdSendPacket();
                    return;
                }
                if ((b & 255) == 188 && bArr[1] == 50) {
                    int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7));
                    if (iBytesToInt != 0) {
                        BleMusicHandle.this.f.onDeleteSuccess(iBytesToInt);
                        return;
                    }
                    if (!BleMusicHandle.this.readNextBigPocket()) {
                        XLog.i("向手环发送数据完毕, 包序: " + ((int) BleMusicHandle.this.j));
                        BleMusicHandle.this.cmdCheck();
                        return;
                    }
                    float f = Float.parseFloat(new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US)).format((((BleMusicHandle.this.j * 1024) * 1.0f) * 100.0f) / BleMusicHandle.this.m));
                    XLog.i("向手环发送数据进度: " + f + ", 包序: " + ((int) BleMusicHandle.this.j) + "总包:" + BleMusicHandle.this.m);
                    BleMusicHandle.this.f.onProgress(Math.min(f, 100.0f));
                    return;
                }
                if ((b & 255) == 188 && bArr[1] == 51) {
                    XLog.i("===============回调 onComplete");
                    BleMusicHandle.this.g = new byte[0];
                    BleMusicHandle.this.f.onComplete();
                    return;
                }
                if ((b & 255) == 188 && bArr[1] == -128) {
                    BleMusicHandle.this.q = DataTransferUtils.bytesToShort(bArr, 2);
                    BleMusicHandle.this.r = bArr.length - 6;
                    BleMusicHandle bleMusicHandle = BleMusicHandle.this;
                    bleMusicHandle.s = new byte[bleMusicHandle.q];
                    System.arraycopy(bArr, 6, BleMusicHandle.this.s, 0, BleMusicHandle.this.r);
                    BleMusicHandle bleMusicHandle2 = BleMusicHandle.this;
                    bleMusicHandle2.t = bleMusicHandle2.r < BleMusicHandle.this.q;
                    XLog.i("文件：-> 1mTotalCount: " + BleMusicHandle.this.q + ", mReceivedCount: " + BleMusicHandle.this.r + ", mReceiving: " + BleMusicHandle.this.t);
                    if (BleMusicHandle.this.t) {
                        return;
                    }
                    XLog.i("文件：->2->" + DataTransferUtils.getHexString(BleMusicHandle.this.s));
                    int iBytesToInt2 = ByteUtil.bytesToInt(Arrays.copyOfRange(BleMusicHandle.this.s, 1, 2));
                    if (ByteUtil.bytesToInt(Arrays.copyOfRange(BleMusicHandle.this.s, 2, 3)) == 0) {
                        BleMusicHandle.this.a = new ArrayList();
                    }
                    XLog.i(Integer.valueOf(iBytesToInt2));
                    if (iBytesToInt2 <= 0) {
                        BleMusicHandle.this.f.onFileNames(BleMusicHandle.this.a);
                        return;
                    }
                    int iBytesToInt3 = ByteUtil.bytesToInt(Arrays.copyOfRange(BleMusicHandle.this.s, 4, 5));
                    BleMusicHandle bleMusicHandle3 = BleMusicHandle.this;
                    bleMusicHandle3.parseEbookData(bleMusicHandle3.s, 5, iBytesToInt3, iBytesToInt2, 0);
                    return;
                }
                if (!BleMusicHandle.this.t) {
                    if ((bArr[0] & 255) == 188 && bArr[1] == -127) {
                        BleMusicHandle.this.f.onDeleteSuccess(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)));
                        return;
                    }
                    return;
                }
                System.arraycopy(bArr, 0, BleMusicHandle.this.s, BleMusicHandle.this.r, bArr.length);
                BleMusicHandle.access$1112(BleMusicHandle.this, bArr.length);
                BleMusicHandle bleMusicHandle4 = BleMusicHandle.this;
                bleMusicHandle4.t = bleMusicHandle4.r < BleMusicHandle.this.q;
                XLog.i("文件：->3 mTotalCount: " + BleMusicHandle.this.q + ", mReceivedCount: " + BleMusicHandle.this.r + ", mReceiving: " + BleMusicHandle.this.t);
                if (BleMusicHandle.this.t) {
                    return;
                }
                XLog.i("文件：->4 ->" + DataTransferUtils.getHexString(BleMusicHandle.this.s));
                int iBytesToInt4 = ByteUtil.bytesToInt(Arrays.copyOfRange(BleMusicHandle.this.s, 1, 2));
                if (ByteUtil.bytesToInt(Arrays.copyOfRange(BleMusicHandle.this.s, 2, 3)) == 0) {
                    BleMusicHandle.this.a = new ArrayList();
                }
                XLog.i(Integer.valueOf(iBytesToInt4));
                if (iBytesToInt4 <= 0) {
                    BleMusicHandle.this.f.onFileNames(BleMusicHandle.this.a);
                    return;
                }
                int iBytesToInt5 = ByteUtil.bytesToInt(Arrays.copyOfRange(BleMusicHandle.this.s, 4, 5));
                BleMusicHandle bleMusicHandle5 = BleMusicHandle.this;
                bleMusicHandle5.parseEbookData(bleMusicHandle5.s, 5, iBytesToInt5, iBytesToInt4, 0);
            }
        }
    };
    public boolean v = false;

    private BleMusicHandle() {
        this.p = 244;
        this.p = JPackageManager.getInstance().getLength();
        XLog.i("create FileHandle.. mPackageLength: " + this.p);
    }

    public static /* synthetic */ int access$1112(BleMusicHandle bleMusicHandle, int i) {
        int i2 = bleMusicHandle.r + i;
        bleMusicHandle.r = i2;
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

    /* JADX WARN: Removed duplicated region for block: B:29:0x0052 A[Catch: Exception -> 0x001e, LOOP:0: B:29:0x0052->B:72:0x0052, LOOP_START, TryCatch #0 {Exception -> 0x001e, blocks: (B:3:0x0005, B:5:0x001a, B:9:0x0021, B:12:0x0029, B:27:0x004d, B:29:0x0052, B:42:0x006e, B:50:0x007f, B:53:0x0087, B:57:0x0090, B:17:0x0033, B:22:0x003e, B:24:0x0044), top: B:61:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String charset(java.lang.String r9) {
        /*
            java.lang.String r0 = "GBK"
            r1 = 3
            byte[] r2 = new byte[r1]
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Exception -> L1e
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L1e
            r4.<init>(r9)     // Catch: java.lang.Exception -> L1e
            r3.<init>(r4)     // Catch: java.lang.Exception -> L1e
            r9 = 0
            r3.mark(r9)     // Catch: java.lang.Exception -> L1e
            int r1 = r3.read(r2, r9, r1)     // Catch: java.lang.Exception -> L1e
            r4 = -1
            if (r1 != r4) goto L21
            r3.close()     // Catch: java.lang.Exception -> L1e
            return r0
        L1e:
            r9 = move-exception
            goto L94
        L21:
            r1 = r2[r9]     // Catch: java.lang.Exception -> L1e
            java.lang.String r5 = "UTF-8"
            r6 = -2
            r7 = 1
            if (r1 != r4) goto L31
            r8 = r2[r7]     // Catch: java.lang.Exception -> L1e
            if (r8 != r6) goto L31
            java.lang.String r0 = "UTF-16LE"
        L2f:
            r9 = r7
            goto L4d
        L31:
            if (r1 != r6) goto L3a
            r6 = r2[r7]     // Catch: java.lang.Exception -> L1e
            if (r6 != r4) goto L3a
            java.lang.String r0 = "UTF-16BE"
            goto L2f
        L3a:
            r6 = -17
            if (r1 != r6) goto L4d
            r1 = r2[r7]     // Catch: java.lang.Exception -> L1e
            r6 = -69
            if (r1 != r6) goto L4d
            r1 = 2
            r1 = r2[r1]     // Catch: java.lang.Exception -> L1e
            r2 = -65
            if (r1 != r2) goto L4d
            r0 = r5
            goto L2f
        L4d:
            r3.reset()     // Catch: java.lang.Exception -> L1e
            if (r9 != 0) goto L90
        L52:
            int r9 = r3.read()     // Catch: java.lang.Exception -> L1e
            if (r9 == r4) goto L90
            r1 = 240(0xf0, float:3.36E-43)
            if (r9 < r1) goto L5d
            goto L90
        L5d:
            r1 = 191(0xbf, float:2.68E-43)
            r2 = 128(0x80, float:1.8E-43)
            if (r2 > r9) goto L66
            if (r9 > r1) goto L66
            goto L90
        L66:
            r6 = 192(0xc0, float:2.69E-43)
            if (r6 > r9) goto L77
            r6 = 223(0xdf, float:3.12E-43)
            if (r9 > r6) goto L77
            int r9 = r3.read()     // Catch: java.lang.Exception -> L1e
            if (r2 > r9) goto L90
            if (r9 > r1) goto L90
            goto L52
        L77:
            r6 = 224(0xe0, float:3.14E-43)
            if (r6 > r9) goto L52
            r6 = 239(0xef, float:3.35E-43)
            if (r9 > r6) goto L52
            int r9 = r3.read()     // Catch: java.lang.Exception -> L1e
            if (r2 > r9) goto L90
            if (r9 > r1) goto L90
            int r9 = r3.read()     // Catch: java.lang.Exception -> L1e
            if (r2 > r9) goto L90
            if (r9 > r1) goto L90
            r0 = r5
        L90:
            r3.close()     // Catch: java.lang.Exception -> L1e
            goto L97
        L94:
            r9.printStackTrace()
        L97:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oudmon.ble.base.bluetooth.spp.jieli.BleMusicHandle.charset(java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cmdCheck() {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(51, null), this.p));
    }

    public static BleMusicHandle getInstance() {
        if (x == null) {
            synchronized (BleMusicHandle.class) {
                try {
                    if (x == null) {
                        x = new BleMusicHandle();
                    }
                } finally {
                }
            }
        }
        return x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseEbookData(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = i4 + 1;
        int i6 = i2 + i;
        try {
            this.a.add(unicodeByteToStr(Arrays.copyOfRange(bArr, i, i6)));
            if (i5 < i3) {
                parseEbookData(bArr, i6 + 1, bArr[i6], i3, i5);
            } else {
                this.f.onFileNames(this.a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean readNextBigPocket() {
        try {
            short s = this.j;
            int i = s * 1024;
            int i2 = this.m;
            if (i >= i2) {
                XLog.i("文件发送完毕");
                return false;
            }
            if (this.g.length > 0) {
                int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, i2 - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
                byte[] bArr = new byte[iMin];
                System.arraycopy(this.g, this.j * EqConstants.CodeIndex.REALTIME_EQ_2, bArr, 0, iMin);
                byte[] bArrCompress = CompressUtils.compress(bArr);
                byte[] bArr2 = new byte[bArrCompress.length + 2];
                System.arraycopy(DataTransferUtils.shortToBytes((short) (this.j + 1)), 0, bArr2, 0, 2);
                System.arraycopy(bArrCompress, 0, bArr2, 2, bArrCompress.length);
                sendPocketToBle(addHeader(50, bArr2));
                this.j = (short) (this.j + 1);
                return true;
            }
            short s2 = this.k;
            int i3 = s2 * 1024;
            int i4 = this.n;
            if (i3 < i4) {
                int iMin2 = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, i4 - (s2 * EqConstants.CodeIndex.REALTIME_EQ_2));
                byte[] bArr3 = new byte[iMin2];
                System.arraycopy(this.h, this.k * EqConstants.CodeIndex.REALTIME_EQ_2, bArr3, 0, iMin2);
                byte[] bArrCompress2 = CompressUtils.compress(bArr3);
                byte[] bArr4 = new byte[bArrCompress2.length + 2];
                System.arraycopy(DataTransferUtils.shortToBytes((short) (this.k + 1)), 0, bArr4, 0, 2);
                System.arraycopy(bArrCompress2, 0, bArr4, 2, bArrCompress2.length);
                sendPocketToBle(addHeader(50, bArr4));
                short s3 = (short) (this.k + 1);
                this.k = s3;
                this.j = (short) (s3 + this.l);
                return true;
            }
            int iMin3 = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, this.o - (this.l * EqConstants.CodeIndex.REALTIME_EQ_2));
            byte[] bArr5 = new byte[iMin3];
            System.arraycopy(this.i, this.l * EqConstants.CodeIndex.REALTIME_EQ_2, bArr5, 0, iMin3);
            byte[] bArrCompress3 = CompressUtils.compress(bArr5);
            byte[] bArr6 = new byte[bArrCompress3.length + 2];
            System.arraycopy(DataTransferUtils.shortToBytes((short) (this.k + this.l + 1)), 0, bArr6, 0, 2);
            System.arraycopy(bArrCompress3, 0, bArr6, 2, bArrCompress3.length);
            sendPocketToBle(addHeader(50, bArr6));
            short s4 = (short) (this.l + 1);
            this.l = s4;
            this.j = (short) (this.k + s4);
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

    private void sendPocketToBle(byte[] bArr) {
        resetPackageLength();
        BleThreadManager.getInstance().addData(new BleDataBean(bArr, this.p));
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
            byte[] bytes = str.getBytes(Charset.forName("unicode"));
            if (!ByteUtil.byteArrayToString(bytes).startsWith("fffe")) {
                int i = 0;
                while (i < bytes.length) {
                    int i2 = i + 2;
                    int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bytes, i, i2));
                    bytes[i] = (byte) ByteUtil.hiword(iBytesToInt);
                    bytes[i + 1] = (byte) ByteUtil.loword(iBytesToInt);
                    i = i2;
                }
            }
            XLog.i(ByteUtil.byteArrayToString(bytes));
            byte[] bArr = new byte[bytes.length + 10];
            bArr[0] = (byte) this.c;
            System.arraycopy(DataTransferUtils.intToBytes(this.m), 0, bArr, 1, 4);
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
        if (this.g == null) {
            return;
        }
        XLog.i("cmdSendPacket.. 开始发送数据，数据长度: " + this.m);
        readNextBigPocket();
    }

    public void deleteMusic(int i, String str) {
        try {
            byte[] bytes = str.getBytes(Charset.forName("unicode"));
            if (!ByteUtil.byteArrayToString(bytes).startsWith("fffe")) {
                int i2 = 0;
                while (i2 < bytes.length) {
                    int i3 = i2 + 2;
                    int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bytes, i2, i3));
                    bytes[i2] = (byte) ByteUtil.hiword(iBytesToInt);
                    bytes[i2 + 1] = (byte) ByteUtil.loword(iBytesToInt);
                    i2 = i3;
                }
            }
            BleThreadManager.getInstance().addData(new BleDataBean(addHeader(GattError.GATT_INTERNAL_ERROR, ByteUtil.concat(new byte[]{1, (byte) i, (byte) bytes.length}, bytes)), this.p));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void endAndRelease() {
    }

    public boolean executeFilePrepare(String str) {
        if (this.c == w) {
            if (!new File(str).exists()) {
                XLog.i("准备发送的文件不存在！");
                return false;
            }
            try {
                this.k = (short) 0;
                this.l = (short) 0;
                this.j = (short) 0;
                RandomAccessFile randomAccessFile = null;
                try {
                    try {
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
                        try {
                            byte[] bArr = new byte[(int) randomAccessFile2.length()];
                            this.g = bArr;
                            this.m = bArr.length;
                            XLog.e("准备发送的文件.. dataSize = " + this.g.length + ", readSize = " + randomAccessFile2.read(bArr, 0, bArr.length));
                            try {
                                randomAccessFile2.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            return true;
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
                            return this.m > 0;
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
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    public int getCurrFileType() {
        return this.c;
    }

    public void initRegister() {
        registerMusicBleCallback();
        SerialSocket.getInstance().setListener(this.e);
    }

    public void registerCallback(IEbookCallback iEbookCallback) {
        try {
            this.b.remove(iEbookCallback);
            this.b.add(iEbookCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void registerMusicBleCallback() {
        BleOperateManager.getInstance().setCallback(this.u);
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

    public void setOutSerialListener(SerialListener serialListener) {
        this.d = serialListener;
    }

    public void start(int i) {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(128, new byte[]{1, (byte) i}), this.p));
    }

    public List<List<byte[]>> subListBySegment(List<byte[]> list, int i) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        if (size <= 0 || i <= 0) {
            arrayList.add(list);
        } else {
            int i2 = size / i;
            int i3 = 0;
            while (i3 < i) {
                arrayList.add(i3 == i + (-1) ? list.subList(i2 * i3, size) : list.subList(i2 * i3, (i3 + 1) * i2));
                i3++;
            }
        }
        return arrayList;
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
