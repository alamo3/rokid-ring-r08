package com.oudmon.ble.base.communication.file;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.OnGattEventCallback;
import com.oudmon.ble.base.bluetooth.queue.BleDataBean;
import com.oudmon.ble.base.bluetooth.queue.BleThreadManager;
import com.oudmon.ble.base.communication.JPackageManager;
import com.oudmon.ble.base.communication.entity.RecordEntity;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.ble.base.request.EnableNotifyRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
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
public class RecordHandle {
    public static final UUID q = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7");
    public static final UUID r = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7");
    public static final UUID s = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7");
    public static RecordHandle t;
    public boolean g;
    public byte[] h;
    public String i;
    public boolean l;
    public byte[] m;
    public ArrayList a = new ArrayList();
    public EnableNotifyRequest b = new EnableNotifyRequest(q, r, new EnableNotifyRequest.ListenerCallback() { // from class: com.oudmon.ble.base.communication.file.RecordHandle.1
        @Override // com.oudmon.ble.base.request.EnableNotifyRequest.ListenerCallback
        public void enable(boolean z) {
        }
    });
    public CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int j = 0;
    public int k = 0;
    public IRecordCallback n = new IRecordCallback() { // from class: com.oudmon.ble.base.communication.file.RecordHandle.2
        @Override // com.oudmon.ble.base.communication.file.IRecordCallback
        public void onActionResult(int i) {
            Iterator it = RecordHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IRecordCallback) it.next()).onActionResult(i);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IRecordCallback
        public void onComplete() {
            Iterator it = RecordHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IRecordCallback) it.next()).onComplete();
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IRecordCallback
        public void onFileNames(ArrayList<RecordEntity> arrayList) {
            Iterator it = RecordHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IRecordCallback) it.next()).onFileNames(arrayList);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IRecordCallback
        public void onProgress(float f) {
            Iterator it = RecordHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IRecordCallback) it.next()).onProgress(f);
            }
        }

        @Override // com.oudmon.ble.base.communication.file.IRecordCallback
        public void onReceiver(byte[] bArr) {
            Iterator it = RecordHandle.this.c.iterator();
            while (it.hasNext()) {
                ((IRecordCallback) it.next()).onReceiver(bArr);
            }
        }
    };
    public OnGattEventCallback p = new OnGattEventCallback() { // from class: com.oudmon.ble.base.communication.file.RecordHandle.3
        @Override // com.oudmon.ble.base.bluetooth.OnGattEventCallback
        public void onReceivedData(String str, byte[] bArr) {
            if (bArr != null) {
                if ((bArr[0] & 255) == 188 && bArr[1] == -126) {
                    RecordHandle.this.f = DataTransferUtils.bytesToShort(bArr, 2);
                    RecordHandle.this.e = bArr.length - 6;
                    RecordHandle recordHandle = RecordHandle.this;
                    recordHandle.g = recordHandle.e < RecordHandle.this.f;
                    RecordHandle recordHandle2 = RecordHandle.this;
                    recordHandle2.h = new byte[recordHandle2.f];
                    System.arraycopy(bArr, 6, RecordHandle.this.h, 0, RecordHandle.this.e);
                    if (RecordHandle.this.g) {
                        return;
                    }
                    RecordHandle recordHandle3 = RecordHandle.this;
                    recordHandle3.parseRecord(recordHandle3.h);
                    return;
                }
                if (RecordHandle.this.g) {
                    System.arraycopy(bArr, 0, RecordHandle.this.h, RecordHandle.this.e, bArr.length);
                    RecordHandle.access$212(RecordHandle.this, bArr.length);
                    RecordHandle recordHandle4 = RecordHandle.this;
                    recordHandle4.g = recordHandle4.e < RecordHandle.this.f;
                    if (RecordHandle.this.g) {
                        return;
                    }
                    RecordHandle recordHandle5 = RecordHandle.this;
                    recordHandle5.parseRecord(recordHandle5.h);
                    return;
                }
                if ((bArr[0] & 255) == 188 && bArr[1] == -128) {
                    RecordHandle.this.k = DataTransferUtils.bytesToShort(bArr, 2);
                    RecordHandle.this.j = bArr.length - 6;
                    RecordHandle recordHandle6 = RecordHandle.this;
                    recordHandle6.l = recordHandle6.j < RecordHandle.this.k;
                    RecordHandle recordHandle7 = RecordHandle.this;
                    recordHandle7.m = new byte[recordHandle7.k];
                    System.arraycopy(bArr, 6, RecordHandle.this.m, 0, RecordHandle.this.j);
                    if (RecordHandle.this.l) {
                        return;
                    }
                    int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(RecordHandle.this.m, 1, 2));
                    if (ByteUtil.bytesToInt(Arrays.copyOfRange(RecordHandle.this.m, 2, 3)) == 0) {
                        RecordHandle.this.a = new ArrayList();
                    }
                    if (iBytesToInt <= 0) {
                        RecordHandle.this.n.onFileNames(RecordHandle.this.a);
                        return;
                    }
                    int iBytesToInt2 = ByteUtil.bytesToInt(Arrays.copyOfRange(RecordHandle.this.m, 8, 9));
                    RecordHandle recordHandle8 = RecordHandle.this;
                    recordHandle8.parseRecordData(recordHandle8.m, 4, 9, iBytesToInt2, iBytesToInt, 0);
                    return;
                }
                if (RecordHandle.this.l) {
                    System.arraycopy(bArr, 0, RecordHandle.this.m, RecordHandle.this.j, bArr.length);
                    RecordHandle.access$712(RecordHandle.this, bArr.length);
                    RecordHandle recordHandle9 = RecordHandle.this;
                    recordHandle9.l = recordHandle9.j < RecordHandle.this.k;
                    if (RecordHandle.this.l) {
                        return;
                    }
                    XLog.i(ByteUtil.byteArrayToString(RecordHandle.this.m));
                    int iBytesToInt3 = ByteUtil.bytesToInt(Arrays.copyOfRange(RecordHandle.this.m, 1, 2));
                    if (ByteUtil.bytesToInt(Arrays.copyOfRange(RecordHandle.this.m, 2, 3)) == 0) {
                        RecordHandle.this.a = new ArrayList();
                    }
                    if (iBytesToInt3 <= 0) {
                        RecordHandle.this.n.onFileNames(RecordHandle.this.a);
                        return;
                    }
                    int iBytesToInt4 = ByteUtil.bytesToInt(Arrays.copyOfRange(RecordHandle.this.m, 8, 9));
                    RecordHandle recordHandle10 = RecordHandle.this;
                    recordHandle10.parseRecordData(recordHandle10.m, 4, 9, iBytesToInt4, iBytesToInt3, 0);
                }
            }
        }
    };
    public int o = JPackageManager.getInstance().getLength();

    private RecordHandle() {
        XLog.i("create FileHandle.. mPackageLength: " + this.o);
    }

    public static /* synthetic */ int access$212(RecordHandle recordHandle, int i) {
        int i2 = recordHandle.e + i;
        recordHandle.e = i2;
        return i2;
    }

    public static /* synthetic */ int access$712(RecordHandle recordHandle, int i) {
        int i2 = recordHandle.j + i;
        recordHandle.j = i2;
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
        throw new UnsupportedOperationException("Method not decompiled: com.oudmon.ble.base.communication.file.RecordHandle.charset(java.lang.String):java.lang.String");
    }

    private void cmdCheck() {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(51, null), this.o));
    }

    public static RecordHandle getInstance() {
        if (t == null) {
            synchronized (RecordHandle.class) {
                try {
                    if (t == null) {
                        t = new RecordHandle();
                    }
                } finally {
                }
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseRecord(byte[] bArr) {
        int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 0, 4));
        int iBytesToInt2 = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 4, 8));
        XLog.i(iBytesToInt + "---" + iBytesToInt2);
        try {
            this.n.onProgress(Math.min(Float.parseFloat(new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US)).format(((iBytesToInt2 * 1.0f) * 100.0f) / iBytesToInt)), 100.0f));
            if (iBytesToInt2 < iBytesToInt) {
                this.n.onReceiver(Arrays.copyOfRange(bArr, 8, bArr.length));
                readRecordFile(iBytesToInt2 + 1, this.i);
            } else {
                this.n.onComplete();
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseRecordData(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        int i6 = i5 + 1;
        try {
            int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, i, i + 4));
            int i7 = i2 + i3;
            String strUnicodeByteToStr = unicodeByteToStr(Arrays.copyOfRange(bArr, i2, i7));
            RecordEntity recordEntity = new RecordEntity();
            recordEntity.setFileName(strUnicodeByteToStr);
            recordEntity.setLength(iBytesToInt);
            this.a.add(recordEntity);
            if (i6 < i4) {
                int i8 = i2 + 4 + i3;
                parseRecordData(bArr, i7, i8 + 1, bArr[i8], i4, i6);
            } else {
                this.n.onFileNames(this.a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void resetPackageLength() {
        this.o = JPackageManager.getInstance().getLength();
        XLog.i("resetPackageLength.. mPackageLength: " + this.o);
    }

    public void clearCallback() {
        try {
            this.c.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        BleOperateManager.getInstance().setCallback(this.p);
    }

    public void readRecordFile(int i, String str) {
        resetPackageLength();
        this.i = str;
        byte[] bArrIntToByte = ByteUtil.intToByte(i, 4);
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
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(GattError.GATT_WRONG_STATE, ByteUtil.concat(new byte[]{bArrIntToByte[0], bArrIntToByte[1], bArrIntToByte[2], bArrIntToByte[3], (byte) bytes.length}, bytes)), this.o));
    }

    public void registerCallback(IRecordCallback iRecordCallback) {
        try {
            this.c.remove(iRecordCallback);
            this.c.add(iRecordCallback);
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
        BleOperateManager.getInstance().setCallback(this.p);
    }

    public void start(int i) {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(128, new byte[]{3, (byte) i}), this.o));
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
