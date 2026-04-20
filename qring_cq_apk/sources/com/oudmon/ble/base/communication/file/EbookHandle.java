package com.oudmon.ble.base.communication.file;

import android.app.Application;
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
import com.oudmon.qc_utils.date.DateUtil;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class EbookHandle {
    public static EbookHandle D;
    public byte[] h;
    public byte[] i;
    public byte[] j;
    public byte[] t;
    public boolean u;
    public static final UUID x = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7");
    public static final UUID y = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7");
    public static final UUID z = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7");
    public static int A = 4;
    public static int B = 5;
    public static int C = 6;
    public ArrayList a = new ArrayList();
    public EnableNotifyRequest b = new EnableNotifyRequest(x, y, new EnableNotifyRequest.ListenerCallback() { // from class: com.oudmon.ble.base.communication.file.EbookHandle.1
        @Override // com.oudmon.ble.base.request.EnableNotifyRequest.ListenerCallback
        public void enable(boolean z2) {
        }
    });
    public CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public int d = 0;
    public String e = "";
    public String f = "";
    public IEbookCallback g = new IEbookCallback() { // from class: com.oudmon.ble.base.communication.file.EbookHandle.2
        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onActionResult(int i) {
            Iterator it = EbookHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onActionResult(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onComplete() {
            Iterator it = EbookHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onComplete();
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onDeleteSuccess(int i) {
            Iterator it = EbookHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onDeleteSuccess(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onFileNames(ArrayList<String> arrayList) {
            Iterator it = EbookHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onFileNames(arrayList);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IEbookCallback
        public void onProgress(float f) {
            Iterator it = EbookHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IEbookCallback) it.next()).onProgress(f);
            }
        }
    };
    public short k = 0;
    public short l = 0;
    public short m = 0;
    public int n = 1;
    public int o = 1;
    public int p = 1;
    public int r = 0;
    public int s = 0;
    public OnGattEventCallback v = new OnGattEventCallback() { // from class: com.oudmon.ble.base.communication.file.EbookHandle.3
        @Override // com.oudmon.ble.base.bluetooth.OnGattEventCallback
        public void onReceivedData(String str, byte[] bArr) {
            if (bArr != null) {
                byte b = bArr[0];
                if ((b & 255) == 188 && bArr[1] == 49) {
                    XLog.i("初始化完成，开始向手环发送实际文件");
                    if (bArr[6] > 0) {
                        EbookHandle.this.g.onActionResult(bArr[6]);
                        return;
                    } else {
                        EbookHandle.this.cmdSendPacket();
                        return;
                    }
                }
                if ((b & 255) == 188 && bArr[1] == 50) {
                    if (!EbookHandle.this.readNextBigPocket()) {
                        XLog.i("向手环发送数据完毕, 包序: " + ((int) EbookHandle.this.k));
                        EbookHandle.this.cmdCheck();
                        return;
                    }
                    float f = Float.parseFloat(new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US)).format((((EbookHandle.this.k * 1024) * 1.0f) * 100.0f) / EbookHandle.this.n));
                    XLog.i("向手环发送数据进度: " + f + ", 包序: " + ((int) EbookHandle.this.k) + "总包:" + EbookHandle.this.n);
                    EbookHandle.this.g.onProgress(Math.min(f, 100.0f));
                    return;
                }
                if ((b & 255) == 188 && bArr[1] == 51) {
                    XLog.i("===============回调 onComplete");
                    EbookHandle.this.h = new byte[0];
                    if (bArr[6] > 0) {
                        EbookHandle.this.g.onActionResult(bArr[6]);
                        return;
                    } else {
                        EbookHandle.this.g.onComplete();
                        return;
                    }
                }
                if ((b & 255) == 188 && bArr[1] == -128) {
                    EbookHandle.this.r = DataTransferUtils.bytesToShort(bArr, 2);
                    EbookHandle.this.s = bArr.length - 6;
                    EbookHandle ebookHandle = EbookHandle.this;
                    ebookHandle.t = new byte[ebookHandle.r];
                    System.arraycopy(bArr, 6, EbookHandle.this.t, 0, EbookHandle.this.s);
                    EbookHandle ebookHandle2 = EbookHandle.this;
                    ebookHandle2.u = ebookHandle2.s < EbookHandle.this.r;
                    XLog.i("文件：-> 1mTotalCount: " + EbookHandle.this.r + ", mReceivedCount: " + EbookHandle.this.s + ", mReceiving: " + EbookHandle.this.u);
                    if (EbookHandle.this.u) {
                        return;
                    }
                    XLog.i("文件：->2->" + DataTransferUtils.getHexString(EbookHandle.this.t));
                    int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(EbookHandle.this.t, 1, 2));
                    if (ByteUtil.bytesToInt(Arrays.copyOfRange(EbookHandle.this.t, 2, 3)) == 0) {
                        EbookHandle.this.a = new ArrayList();
                    }
                    XLog.i(Integer.valueOf(iBytesToInt));
                    if (iBytesToInt <= 0) {
                        EbookHandle.this.g.onFileNames(EbookHandle.this.a);
                        return;
                    }
                    int iBytesToInt2 = ByteUtil.bytesToInt(Arrays.copyOfRange(EbookHandle.this.t, 4, 5));
                    EbookHandle ebookHandle3 = EbookHandle.this;
                    ebookHandle3.parseEbookData(ebookHandle3.t, 5, iBytesToInt2, iBytesToInt, 0);
                    return;
                }
                if (!EbookHandle.this.u) {
                    if ((bArr[0] & 255) == 188 && bArr[1] == -127) {
                        EbookHandle.this.g.onDeleteSuccess(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)));
                        return;
                    }
                    return;
                }
                System.arraycopy(bArr, 0, EbookHandle.this.t, EbookHandle.this.s, bArr.length);
                EbookHandle.access$812(EbookHandle.this, bArr.length);
                EbookHandle ebookHandle4 = EbookHandle.this;
                ebookHandle4.u = ebookHandle4.s < EbookHandle.this.r;
                XLog.i("文件：->3 mTotalCount: " + EbookHandle.this.r + ", mReceivedCount: " + EbookHandle.this.s + ", mReceiving: " + EbookHandle.this.u);
                if (EbookHandle.this.u) {
                    return;
                }
                XLog.i("文件：->4 ->" + DataTransferUtils.getHexString(EbookHandle.this.t));
                int iBytesToInt3 = ByteUtil.bytesToInt(Arrays.copyOfRange(EbookHandle.this.t, 1, 2));
                if (ByteUtil.bytesToInt(Arrays.copyOfRange(EbookHandle.this.t, 2, 3)) == 0) {
                    EbookHandle.this.a = new ArrayList();
                }
                XLog.i(Integer.valueOf(iBytesToInt3));
                if (iBytesToInt3 <= 0) {
                    EbookHandle.this.g.onFileNames(EbookHandle.this.a);
                    return;
                }
                int iBytesToInt4 = ByteUtil.bytesToInt(Arrays.copyOfRange(EbookHandle.this.t, 4, 5));
                EbookHandle ebookHandle5 = EbookHandle.this;
                ebookHandle5.parseEbookData(ebookHandle5.t, 5, iBytesToInt4, iBytesToInt3, 0);
            }
        }
    };
    public boolean w = false;
    public int q = JPackageManager.getInstance().getLength();

    private EbookHandle() {
        XLog.i("create FileHandle.. mPackageLength: " + this.q);
    }

    public static /* synthetic */ int access$812(EbookHandle ebookHandle, int i) {
        int i2 = ebookHandle.s + i;
        ebookHandle.s = i2;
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
        throw new UnsupportedOperationException("Method not decompiled: com.oudmon.ble.base.communication.file.EbookHandle.charset(java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cmdCheck() {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(51, null), this.q));
    }

    public static EbookHandle getInstance() {
        if (D == null) {
            synchronized (EbookHandle.class) {
                try {
                    if (D == null) {
                        D = new EbookHandle();
                    }
                } finally {
                }
            }
        }
        return D;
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
                this.g.onFileNames(this.a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean readNextBigPocket() {
        try {
            setDeviceOperateManagerCallback();
            short s = this.k;
            int i = s * 1024;
            int i2 = this.n;
            if (i >= i2) {
                XLog.i("文件发送完毕");
                return false;
            }
            if (this.h.length > 0) {
                int iMin = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, i2 - (s * EqConstants.CodeIndex.REALTIME_EQ_2));
                byte[] bArr = new byte[iMin];
                System.arraycopy(this.h, this.k * EqConstants.CodeIndex.REALTIME_EQ_2, bArr, 0, iMin);
                byte[] bArrCompress = CompressUtils.compress(bArr);
                byte[] bArr2 = new byte[bArrCompress.length + 2];
                System.arraycopy(DataTransferUtils.shortToBytes((short) (this.k + 1)), 0, bArr2, 0, 2);
                System.arraycopy(bArrCompress, 0, bArr2, 2, bArrCompress.length);
                sendPocketToBle(addHeader(50, bArr2));
                this.k = (short) (this.k + 1);
                return true;
            }
            short s2 = this.l;
            int i3 = s2 * 1024;
            int i4 = this.o;
            if (i3 < i4) {
                int iMin2 = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, i4 - (s2 * EqConstants.CodeIndex.REALTIME_EQ_2));
                byte[] bArr3 = new byte[iMin2];
                System.arraycopy(this.i, this.l * EqConstants.CodeIndex.REALTIME_EQ_2, bArr3, 0, iMin2);
                byte[] bArrCompress2 = CompressUtils.compress(bArr3);
                byte[] bArr4 = new byte[bArrCompress2.length + 2];
                System.arraycopy(DataTransferUtils.shortToBytes((short) (this.l + 1)), 0, bArr4, 0, 2);
                System.arraycopy(bArrCompress2, 0, bArr4, 2, bArrCompress2.length);
                sendPocketToBle(addHeader(50, bArr4));
                short s3 = (short) (this.l + 1);
                this.l = s3;
                this.k = (short) (s3 + this.m);
                return true;
            }
            int iMin3 = Math.min(EqConstants.CodeIndex.REALTIME_EQ_2, this.p - (this.m * EqConstants.CodeIndex.REALTIME_EQ_2));
            byte[] bArr5 = new byte[iMin3];
            System.arraycopy(this.j, this.m * EqConstants.CodeIndex.REALTIME_EQ_2, bArr5, 0, iMin3);
            byte[] bArrCompress3 = CompressUtils.compress(bArr5);
            byte[] bArr6 = new byte[bArrCompress3.length + 2];
            System.arraycopy(DataTransferUtils.shortToBytes((short) (this.l + this.m + 1)), 0, bArr6, 0, 2);
            System.arraycopy(bArrCompress3, 0, bArr6, 2, bArrCompress3.length);
            sendPocketToBle(addHeader(50, bArr6));
            short s4 = (short) (this.m + 1);
            this.m = s4;
            this.k = (short) (this.l + s4);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            XLog.i("文件发送异常: " + e.getMessage());
            return false;
        }
    }

    private void resetPackageLength() {
        this.q = JPackageManager.getInstance().getLength();
        XLog.i("resetPackageLength.. mPackageLength: " + this.q);
    }

    private void sendPocketToBle(byte[] bArr) {
        setDeviceOperateManagerCallback();
        resetPackageLength();
        BleThreadManager.getInstance().addData(new BleDataBean(bArr, this.q));
    }

    public void clearCallback() {
        try {
            this.c.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cmdFileInit(String str) {
        try {
            setDeviceOperateManagerCallback();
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
            bArr[0] = (byte) this.d;
            System.arraycopy(DataTransferUtils.intToBytes(this.n), 0, bArr, 1, 4);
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
        if (this.h == null) {
            return;
        }
        XLog.i("cmdSendPacket.. 开始发送数据，数据长度: " + this.n);
        readNextBigPocket();
    }

    public void deleteEbook(int i, String str) {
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
            BleThreadManager.getInstance().addData(new BleDataBean(addHeader(GattError.GATT_INTERNAL_ERROR, ByteUtil.concat(new byte[]{2, (byte) i, (byte) bytes.length}, bytes)), this.q));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void endAndRelease() {
        this.b.setEnable(false);
        BleOperateManager.getInstance().execute(this.b);
        BleOperateManager.getInstance().setCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x021f -> B:101:0x022e). Please report as a decompilation issue!!! */
    public boolean executeFilePrepare(String str) throws Throwable {
        BufferedReader bufferedReader;
        int i = this.d;
        ?? r2 = 0;
        randomAccessFile = null;
        RandomAccessFile randomAccessFile = null;
        BufferedReader bufferedReader2 = null;
        r2 = 0;
        if (i == A || i == C) {
            File file = new File(str);
            if (!file.exists()) {
                XLog.i("准备发送的文件不存在！");
                return false;
            }
            String strCharset = charset(str);
            XLog.i(strCharset);
            StringBuffer stringBuffer = new StringBuffer();
            try {
            } catch (IOException e) {
                e.printStackTrace();
                r2 = r2;
            }
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str), strCharset));
                } catch (IOException e2) {
                    e = e2;
                }
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        stringBuffer.append(line);
                        stringBuffer.append("\n");
                    } catch (IOException e3) {
                        e = e3;
                        bufferedReader2 = bufferedReader;
                        e.printStackTrace();
                        r2 = bufferedReader2;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                            r2 = bufferedReader2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r2 = bufferedReader;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                    return false;
                }
                bufferedReader.close();
                String string = stringBuffer.toString();
                this.l = (short) 0;
                this.m = (short) 0;
                this.k = (short) 0;
                ?? r22 = "fffe";
                if (file.length() > 10485760) {
                    this.h = new byte[0];
                    XLog.i(Integer.valueOf(string.length()));
                    int i2 = 2;
                    int length = string.length() / 2;
                    String strSubstring = string.substring(0, length);
                    String strSubstring2 = string.substring(length);
                    this.i = strSubstring.getBytes(Charset.forName("unicode"));
                    byte[] bytes = strSubstring2.getBytes(Charset.forName("unicode"));
                    this.j = bytes;
                    byte[] bArr = this.i;
                    this.o = bArr.length;
                    this.p = bytes.length;
                    if (!ByteUtil.byteArraySubToString(bArr).startsWith("fffe")) {
                        int i3 = 0;
                        while (i3 < this.o) {
                            int i4 = i3 + 2;
                            int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(this.i, i3, i4));
                            this.i[i3] = (byte) ByteUtil.hiword(iBytesToInt);
                            this.i[i3 + 1] = (byte) ByteUtil.loword(iBytesToInt);
                            i3 = i4;
                        }
                    }
                    if (!ByteUtil.byteArraySubToString(this.j).startsWith("fffe")) {
                        while (i2 < this.p) {
                            int i5 = i2 + 2;
                            int iBytesToInt2 = ByteUtil.bytesToInt(Arrays.copyOfRange(this.j, i2, i5));
                            this.j[i2 - 2] = (byte) ByteUtil.hiword(iBytesToInt2);
                            this.j[i2 - 1] = (byte) ByteUtil.loword(iBytesToInt2);
                            i2 = i5;
                        }
                    }
                    int i6 = 1024 - (this.o % EqConstants.CodeIndex.REALTIME_EQ_2);
                    byte[] bArr2 = new byte[i6];
                    System.arraycopy(this.j, 0, bArr2, 0, i6);
                    r22 = this.j;
                    byte[] bArr3 = new byte[r22.length - i6];
                    System.arraycopy(r22, 0, bArr3, 0, r22.length - i6);
                    byte[] bArrConcat = ByteUtil.concat(this.i, bArr2);
                    this.i = bArrConcat;
                    this.o = bArrConcat.length;
                    this.j = bArr3;
                    this.p = bArr3.length;
                    XLog.i(this.o + "----" + this.p);
                    this.n = this.o + this.p;
                } else {
                    byte[] bytes2 = string.getBytes(Charset.forName("unicode"));
                    this.h = bytes2;
                    this.n = bytes2.length;
                    if (!ByteUtil.byteArraySubToString(bytes2).startsWith("fffe")) {
                        int i7 = 0;
                        r22 = r22;
                        while (i7 < this.n) {
                            int i8 = i7 + 2;
                            int iBytesToInt3 = ByteUtil.bytesToInt(Arrays.copyOfRange(this.h, i7, i8));
                            this.h[i7] = (byte) ByteUtil.hiword(iBytesToInt3);
                            this.h[i7 + 1] = (byte) ByteUtil.loword(iBytesToInt3);
                            i7 = i8;
                            r22 = i8;
                        }
                    }
                }
                if (this.n <= 0) {
                    bufferedReader.close();
                    r2 = r22;
                    return false;
                }
                try {
                    bufferedReader.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i != B) {
                return false;
            }
            if (!new File(str).exists()) {
                XLog.i("准备发送的文件不存在！");
                return false;
            }
            try {
                try {
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
                    try {
                        byte[] bArr4 = new byte[(int) randomAccessFile2.length()];
                        this.h = bArr4;
                        this.n = bArr4.length;
                        this.k = (short) 0;
                        XLog.e("准备发送的文件.. dataSize = " + this.h.length + ", readSize = " + randomAccessFile2.read(bArr4, 0, bArr4.length));
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                        return true;
                    } catch (Exception e7) {
                        e = e7;
                        randomAccessFile = randomAccessFile2;
                        e.printStackTrace();
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile = randomAccessFile2;
                        if (randomAccessFile != null) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e10) {
                e = e10;
            }
        }
    }

    public boolean executeFilePrepareAlbum(byte[] bArr) {
        try {
            this.h = bArr;
            this.n = bArr.length;
            this.k = (short) 0;
            XLog.e("准备发送的文件.. dataSize = " + this.h.length + ", readSize = " + this.n);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getCurrFileType() {
        return this.d;
    }

    public void initPath(Application application) {
        this.e = application.getExternalFilesDir("") + "/log/" + new DateUtil().getY_M_D() + "1_log.txt";
        this.f = application.getExternalFilesDir("") + "/log/" + new DateUtil().getY_M_D() + "2_log.txt";
    }

    public void initRegister() {
        BleOperateManager.getInstance().setCallback(this.v);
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
        BleOperateManager.getInstance().setCallback(this.v);
    }

    public void start(int i) {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(128, new byte[]{2, (byte) i}), this.q));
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
