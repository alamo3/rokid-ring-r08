package com.oudmon.ble.base.communication;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.queue.BleDataBean;
import com.oudmon.ble.base.bluetooth.queue.BleThreadManager;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.bigData.AlarmNewEntity;
import com.oudmon.ble.base.communication.bigData.CustomWatchFaceEntity;
import com.oudmon.ble.base.communication.bigData.bean.BaseBean;
import com.oudmon.ble.base.communication.bigData.bean.ClassicBluetooth;
import com.oudmon.ble.base.communication.bigData.bean.ContactBean;
import com.oudmon.ble.base.communication.bigData.bean.ECardEntity;
import com.oudmon.ble.base.communication.bigData.bean.IntervalBloodOxygenEntity;
import com.oudmon.ble.base.communication.bigData.bean.IntervalHeartRateEntity;
import com.oudmon.ble.base.communication.bigData.bean.IntervalTemperatureEntity;
import com.oudmon.ble.base.communication.bigData.bean.ManualBloodOxygen;
import com.oudmon.ble.base.communication.bigData.bean.ManualHeartRate;
import com.oudmon.ble.base.communication.bigData.resp.IIntervalHeartRateCallback;
import com.oudmon.ble.base.communication.bigData.resp.IIntervalTemperatureCallback;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataBaseResponse;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataClassicBluetoothResponse;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualBloodOxygenResponse;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualHeartRateResponse;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataQrCodeResponse;
import com.oudmon.ble.base.communication.rsp.SleepNewProtoResp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.ble.base.request.EnableNotifyRequest;
import com.oudmon.ble.base.request.WriteRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.oudmon.qc_utils.date.DateUtil;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class LargeDataHandler {
    public static final UUID d = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7");
    public static final UUID e = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7");
    public static final UUID f = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7");
    public static LargeDataHandler g;
    public EnableNotifyRequest b = new EnableNotifyRequest(d, e, new EnableNotifyRequest.ListenerCallback() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.1
        @Override // com.oudmon.ble.base.request.EnableNotifyRequest.ListenerCallback
        public void enable(boolean z) {
            if (z) {
                return;
            }
            XLog.i("enable:" + z);
            LargeDataHandler.this.initEnable();
        }
    });
    public ConcurrentHashMap c = new ConcurrentHashMap();
    public int a = JPackageManager.getInstance().getLength();

    /* JADX INFO: renamed from: com.oudmon.ble.base.communication.LargeDataHandler$12, reason: invalid class name */
    public class AnonymousClass12 implements ILargeDataResponse {
        public final /* synthetic */ IIntervalTemperatureCallback a;
        public final /* synthetic */ int b;

        public AnonymousClass12(IIntervalTemperatureCallback iIntervalTemperatureCallback, int i) {
            this.a = iIntervalTemperatureCallback;
            this.b = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$parseData$0(List list, IntervalTemperatureEntity intervalTemperatureEntity, IIntervalTemperatureCallback iIntervalTemperatureCallback, IntervalTemperatureEntity intervalTemperatureEntity2) {
            list.addAll(intervalTemperatureEntity2.getArray());
            intervalTemperatureEntity.setArray(list);
            iIntervalTemperatureCallback.readIntervalData(intervalTemperatureEntity);
        }

        @Override // com.oudmon.ble.base.communication.ILargeDataResponse
        public void parseData(int i, byte[] bArr) {
            if (i == 119) {
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    try {
                        XLog.tag("TemperatureInterval").i("LargeDataHandlerdata[" + i2 + "]=" + ByteUtil.byteToInt(bArr[i2]));
                    } catch (Exception e) {
                        e.printStackTrace();
                        IntervalTemperatureEntity intervalTemperatureEntity = new IntervalTemperatureEntity();
                        intervalTemperatureEntity.setArray(new ArrayList());
                        intervalTemperatureEntity.setDayIndex(this.b);
                        this.a.readIntervalData(intervalTemperatureEntity);
                        return;
                    }
                }
                final IntervalTemperatureEntity intervalTemperatureEntity2 = new IntervalTemperatureEntity();
                intervalTemperatureEntity2.setDayIndex(ByteUtil.byteToInt(bArr[6]));
                intervalTemperatureEntity2.setInterval(ByteUtil.byteToInt(bArr[7]));
                int iByteToInt = ByteUtil.byteToInt(bArr[8]);
                XLog.tag("TemperatureInterval").i("LargeDataHandlerpacket=" + iByteToInt);
                int iByteToInt2 = ByteUtil.byteToInt(bArr[9]);
                XLog.tag("TemperatureInterval").i("LargeDataHandlerpacketIndex=" + iByteToInt2);
                final ArrayList arrayList = new ArrayList(LargeDataHandler.this.getIntervalTemperature(bArr));
                if (this.a != null) {
                    if (iByteToInt == 0) {
                        XLog.tag("TemperatureInterval").i("LargeDataHandlernull syncIntervalHeartRateWithCallback" + iByteToInt2);
                        intervalTemperatureEntity2.setArray(arrayList);
                        this.a.readIntervalData(intervalTemperatureEntity2);
                        return;
                    }
                    int i3 = iByteToInt - 1;
                    if (i3 == iByteToInt2) {
                        XLog.tag("TemperatureInterval").i("LargeDataHandlerend syncIntervalHeartRateWithCallback" + iByteToInt2);
                        intervalTemperatureEntity2.setArray(arrayList);
                        this.a.readIntervalData(intervalTemperatureEntity2);
                        return;
                    }
                    if (i3 > iByteToInt2) {
                        XLog.tag("TemperatureInterval").i("LargeDataHandlercontinue syncIntervalHeartRateWithCallback" + iByteToInt2);
                        final IIntervalTemperatureCallback iIntervalTemperatureCallback = this.a;
                        LargeDataHandler.this.syncIntervalTemperatureWithCallback(this.b, iByteToInt2 + 1, new IIntervalTemperatureCallback() { // from class: com.oudmon.ble.base.communication.a
                            @Override // com.oudmon.ble.base.communication.bigData.resp.IIntervalTemperatureCallback
                            public final void readIntervalData(IntervalTemperatureEntity intervalTemperatureEntity3) {
                                LargeDataHandler.AnonymousClass12.lambda$parseData$0(arrayList, intervalTemperatureEntity2, iIntervalTemperatureCallback, intervalTemperatureEntity3);
                            }
                        });
                    }
                }
            }
        }
    }

    private LargeDataHandler() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] addHeader(int i, byte[] bArr) {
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

    public static LargeDataHandler getInstance() {
        if (g == null) {
            synchronized (LargeDataHandler.class) {
                try {
                    if (g == null) {
                        g = new LargeDataHandler();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public List<Integer> getIntervalOxygen(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (byte b : Arrays.copyOfRange(bArr, 10, bArr.length)) {
            arrayList.add(Integer.valueOf(ByteUtil.byteToInt(b)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Float> getIntervalTemperature(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 10, bArr.length);
        for (int i = 0; i < bArrCopyOfRange.length; i += 2) {
            int i2 = (bArrCopyOfRange[i] & 255) | ((bArrCopyOfRange[i + 1] & 255) << 8);
            log("data[" + i + "]rawValue=" + i2);
            log("data[" + i + "]temperature=" + i2);
            arrayList.add(Float.valueOf(((float) i2) / 100.0f));
        }
        return arrayList;
    }

    private WriteRequest getWriteRequest(byte[] bArr) {
        XLog.i("getWriteRequest: data=" + DataTransferUtils.getHexString(bArr));
        WriteRequest noRspInstance = WriteRequest.getNoRspInstance(d, f);
        noRspInstance.setValue(bArr);
        return noRspInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseDaySleep(int i, byte[] bArr, int i2, int i3, int i4, ILargeDataSleepResponse iLargeDataSleepResponse) {
        try {
            SleepNewProtoResp sleepNewProtoResp = new SleepNewProtoResp();
            sleepNewProtoResp.setLunchBreak(false);
            DateUtil dateUtil = new DateUtil();
            dateUtil.addDay(-i);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i2, i2 + i3);
            int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArrCopyOfRange, 2, 4));
            sleepNewProtoResp.setEt((int) (dateUtil.getZeroTime() + ((long) (ByteUtil.bytesToInt(Arrays.copyOfRange(bArrCopyOfRange, 4, 6)) * 60))));
            if (iBytesToInt >= 1080) {
                dateUtil.addDay(-1);
            }
            sleepNewProtoResp.setSt((int) (dateUtil.getZeroTime() + ((long) (iBytesToInt * 60))));
            ArrayList arrayList = new ArrayList();
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrCopyOfRange, 6, bArrCopyOfRange.length);
            for (int i5 = 0; i5 < bArrCopyOfRange2.length; i5++) {
                if (i5 % 2 == 1) {
                    SleepNewProtoResp.DetailBean detailBean = new SleepNewProtoResp.DetailBean();
                    detailBean.setT(bArrCopyOfRange2[i5 - 1]);
                    byte b = bArrCopyOfRange2[i5];
                    if (b < 0) {
                        detailBean.setD(ByteUtil.byteToInt(b));
                    } else {
                        detailBean.setD(b);
                    }
                    arrayList.add(detailBean);
                }
            }
            sleepNewProtoResp.setList(arrayList);
            if (iLargeDataSleepResponse != null) {
                iLargeDataSleepResponse.sleepData(sleepNewProtoResp);
            }
            if (bArrCopyOfRange.length + i2 < i4) {
                try {
                    parseDaySleep(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, bArrCopyOfRange.length + i2, bArrCopyOfRange.length + i2 + 1)), bArr, i2 + bArrCopyOfRange.length, 2 + ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, bArrCopyOfRange.length + i2 + 1, bArrCopyOfRange.length + i2 + 2)), i4, iLargeDataSleepResponse);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseDaySleepLunch(int i, byte[] bArr, int i2, int i3, int i4, ILargeDataSleepResponse iLargeDataSleepResponse) {
        int i5;
        DateUtil dateUtil;
        int i6;
        int i7;
        try {
            SleepNewProtoResp sleepNewProtoResp = new SleepNewProtoResp();
            sleepNewProtoResp.setLunchBreak(true);
            DateUtil dateUtil2 = new DateUtil();
            dateUtil2.addDay(-i);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i2, i2 + i3);
            int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArrCopyOfRange, 2, 4));
            sleepNewProtoResp.setLunchEt((int) (dateUtil2.getZeroTime() + ((long) (ByteUtil.bytesToInt(Arrays.copyOfRange(bArrCopyOfRange, 4, 6)) * 60))));
            sleepNewProtoResp.setLunchSt((int) (dateUtil2.getZeroTime() + ((long) (iBytesToInt * 60))));
            ArrayList arrayList = new ArrayList();
            SleepNewProtoResp.LunchSleepBean lunchSleepBean = null;
            int i8 = 6;
            while (true) {
                if (i8 >= bArrCopyOfRange.length) {
                    break;
                }
                if (bArrCopyOfRange[i8] != 0) {
                    if (lunchSleepBean == null) {
                        lunchSleepBean = new SleepNewProtoResp.LunchSleepBean();
                    }
                    i6 = i8 + 1;
                    if (lunchSleepBean.getStartTime() == 0) {
                        dateUtil = dateUtil2;
                        lunchSleepBean.setStartTime((int) (((long) (iBytesToInt * 60)) + dateUtil2.getZeroTime()));
                    } else {
                        dateUtil = dateUtil2;
                    }
                    int iByteToInt = iBytesToInt + ByteUtil.byteToInt(bArrCopyOfRange[i6]);
                    if (i6 == bArrCopyOfRange.length - 1) {
                        i7 = iByteToInt;
                        lunchSleepBean.setEndTime((int) (dateUtil.getZeroTime() + ((long) (iByteToInt * 60))));
                        arrayList.add(lunchSleepBean);
                    } else {
                        i7 = iByteToInt;
                    }
                    XLog.i("小睡数据：" + ((int) bArrCopyOfRange[0]) + "索引：" + i6 + ",时长：" + ByteUtil.byteToInt(bArrCopyOfRange[i6]) + "，原始：" + ((int) bArrCopyOfRange[i6]));
                    iBytesToInt = i7;
                } else {
                    dateUtil = dateUtil2;
                    if (lunchSleepBean != null) {
                        lunchSleepBean.setEndTime((int) (dateUtil.getZeroTime() + ((long) (iBytesToInt * 60))));
                        arrayList.add(lunchSleepBean);
                    }
                    i6 = i8 + 1;
                    iBytesToInt += ByteUtil.byteToInt(bArrCopyOfRange[i6]);
                    SleepNewProtoResp.LunchSleepBean lunchSleepBean2 = new SleepNewProtoResp.LunchSleepBean();
                    lunchSleepBean2.setStartTime((int) (dateUtil.getZeroTime() + ((long) (iBytesToInt * 60))));
                    lunchSleepBean = lunchSleepBean2;
                }
                i8 = i6 + 1;
                dateUtil2 = dateUtil;
            }
            sleepNewProtoResp.setLunchList(arrayList);
            List<SleepNewProtoResp.DetailBean> arrayList2 = new ArrayList<>();
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrCopyOfRange, 6, bArrCopyOfRange.length);
            for (i5 = 0; i5 < bArrCopyOfRange2.length; i5++) {
                if (i5 % 2 == 1) {
                    SleepNewProtoResp.DetailBean detailBean = new SleepNewProtoResp.DetailBean();
                    detailBean.setT(bArrCopyOfRange2[i5 - 1]);
                    byte b = bArrCopyOfRange2[i5];
                    if (b < 0) {
                        detailBean.setD(ByteUtil.byteToInt(b));
                    } else {
                        detailBean.setD(b);
                    }
                    arrayList2.add(detailBean);
                }
            }
            sleepNewProtoResp.setList(arrayList2);
            if (iLargeDataSleepResponse != null) {
                iLargeDataSleepResponse.sleepData(sleepNewProtoResp);
            }
            if (bArrCopyOfRange.length + i2 < i4) {
                try {
                    parseDaySleepLunch(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, bArrCopyOfRange.length + i2, bArrCopyOfRange.length + i2 + 1)), bArr, i2 + bArrCopyOfRange.length, 2 + ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, bArrCopyOfRange.length + i2 + 1, bArrCopyOfRange.length + i2 + 2)), i4, iLargeDataSleepResponse);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void syncIntervalBloodOxygen(int i, ILargeDataResponse iLargeDataResponse) {
        syncIntervalBloodOxygenReal(i, 0, iLargeDataResponse);
    }

    private void syncIntervalBloodOxygenReal(int i, int i2, ILargeDataResponse iLargeDataResponse) {
        this.c.put(95, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(95, new byte[]{(byte) i, (byte) i2}), this.a));
    }

    private void syncIntervalHeartRate(int i, ILargeDataResponse iLargeDataResponse) {
        syncIntervalBloodOxygenReal(i, 0, iLargeDataResponse);
    }

    private void syncIntervalHeartRateReal(int i, int i2, ILargeDataResponse iLargeDataResponse) {
        this.c.put(117, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(117, new byte[]{(byte) i, (byte) i2}), this.a));
    }

    private void syncIntervalTemperatureReal(int i, int i2, ILargeDataResponse iLargeDataResponse) {
        this.c.put(119, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(119, new byte[]{(byte) i, (byte) i2}), this.a));
    }

    public String bytesToMac(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String upperCase = Integer.toHexString(b & 255).toUpperCase();
            if (upperCase.length() == 1) {
                upperCase = "0" + upperCase;
            }
            sb.append(upperCase);
            sb.append(":");
        }
        return sb.substring(0, sb.length() - 1);
    }

    public void cleanMap() {
        this.c.clear();
    }

    public void deviceRequestLocation(final ILargeDataResponse iLargeDataResponse) {
        this.c.put(32, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.7
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i, byte[] bArr) {
                ILargeDataResponse iLargeDataResponse2;
                if (i == 32 && ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)) == 1 && (iLargeDataResponse2 = iLargeDataResponse) != null) {
                    iLargeDataResponse2.parseData(32, bArr);
                }
            }
        });
    }

    public void disEnable() {
        this.b.setEnable(false);
        BleOperateManager.getInstance().execute(this.b);
    }

    public ConcurrentHashMap<Integer, ILargeDataResponse> getRespMap() {
        return this.c;
    }

    public String getWholeText(String str, int i) {
        if (str == null) {
            return str;
        }
        try {
            if (str.getBytes("utf-8").length <= i) {
                return str;
            }
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = 0;
                    break;
                }
                char c = charArray[i2];
                i3 = (c < 0 || c > 127) ? (c < 128 || c > 2047) ? i3 + 3 : i3 + 2 : i3 + 1;
                if (i3 > i) {
                    break;
                }
                i2++;
            }
            return String.valueOf(charArray, 0, i2);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public void gpsNavigationRunning(int i, int i2, String str) {
        byte[] bytes = str.getBytes(Charset.forName("unicode"));
        if (!ByteUtil.byteArrayToString(bytes).startsWith("fffe")) {
            int i3 = 0;
            while (i3 < bytes.length) {
                int i4 = i3 + 2;
                int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bytes, i3, i4));
                bytes[i3] = (byte) ByteUtil.hiword(iBytesToInt);
                bytes[i3 + 1] = (byte) ByteUtil.loword(iBytesToInt);
                i3 = i4;
            }
        }
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(72, ByteUtil.concat(new byte[]{1, (byte) (bytes.length + 2), (byte) i, (byte) i2}, bytes)), JPackageManager.getInstance().getLength()));
    }

    public void gpsNavigationStatus(int i) {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(72, new byte[]{(byte) i, 0}), JPackageManager.getInstance().getLength()));
    }

    public void initEnable() {
        this.b.setEnable(true);
        BleOperateManager.getInstance().execute(this.b);
    }

    public void packageLength() {
        this.a = JPackageManager.getInstance().getLength();
    }

    public void readAlarm(ILargeDataResponse iLargeDataResponse) {
        this.c.put(44, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(44, new byte[]{1}), this.a));
    }

    public void readCustomWatch(ILargeDataResponse iLargeDataResponse) {
        this.c.put(58, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(58, new byte[]{1}), JPackageManager.getInstance().getLength()));
    }

    public void readEmergencyContact(int i, ILargeDataResponse iLargeDataResponse) {
        this.c.put(118, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(118, new byte[]{(byte) i, 1}), JPackageManager.getInstance().getLength()));
    }

    public void readQrCode(final int i, final ILargeDataQrCodeResponse iLargeDataQrCodeResponse) {
        this.c.put(47, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.11
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i2, byte[] bArr) {
                if (i2 == 47) {
                    try {
                        XLog.i(ByteUtil.byteArrayToString(bArr));
                        int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7));
                        if (iBytesToInt == 1) {
                            ECardEntity eCardEntity = new ECardEntity();
                            eCardEntity.setType(i);
                            eCardEntity.setDeviceError(2);
                            eCardEntity.setReadOrWrite(iBytesToInt);
                            eCardEntity.setUrl(new String(Arrays.copyOfRange(bArr, 9, bArr[8] + 9), StandardCharsets.UTF_8));
                            ILargeDataQrCodeResponse iLargeDataQrCodeResponse2 = iLargeDataQrCodeResponse;
                            if (iLargeDataQrCodeResponse2 != null) {
                                iLargeDataQrCodeResponse2.qrCode(eCardEntity);
                            }
                        } else if (iBytesToInt == 2) {
                            int iBytesToInt2 = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 7, 8));
                            if (iBytesToInt2 == 255) {
                                if (iLargeDataQrCodeResponse != null) {
                                    ECardEntity eCardEntity2 = new ECardEntity();
                                    eCardEntity2.setReadOrWrite(iBytesToInt);
                                    if (ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 8, 9)) == 0) {
                                        eCardEntity2.setType(255);
                                        eCardEntity2.setSupport(true);
                                        eCardEntity2.setDeviceError(2);
                                        eCardEntity2.setReadOrWrite(iBytesToInt);
                                        iLargeDataQrCodeResponse.qrCode(eCardEntity2);
                                    } else {
                                        eCardEntity2.setType(255);
                                        eCardEntity2.setSupport(false);
                                        eCardEntity2.setDeviceError(2);
                                        eCardEntity2.setReadOrWrite(iBytesToInt);
                                        iLargeDataQrCodeResponse.qrCode(eCardEntity2);
                                    }
                                }
                            } else if (ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 8, 9)) == 1) {
                                if (iLargeDataQrCodeResponse != null) {
                                    ECardEntity eCardEntity3 = new ECardEntity();
                                    eCardEntity3.setType(iBytesToInt2);
                                    eCardEntity3.setDeviceError(1);
                                    eCardEntity3.setReadOrWrite(iBytesToInt);
                                    iLargeDataQrCodeResponse.qrCode(eCardEntity3);
                                }
                            } else if (iLargeDataQrCodeResponse != null) {
                                ECardEntity eCardEntity4 = new ECardEntity();
                                eCardEntity4.setType(iBytesToInt2);
                                eCardEntity4.setReadOrWrite(iBytesToInt);
                                eCardEntity4.setDeviceError(0);
                                iLargeDataQrCodeResponse.qrCode(eCardEntity4);
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
        if (i != 255) {
            BleThreadManager.getInstance().addData(new BleDataBean(addHeader(47, new byte[]{1, (byte) i}), this.a));
        }
    }

    public void setDeviceNickName(String str) {
        if (str.isEmpty()) {
            BleThreadManager.getInstance().addData(new BleDataBean(addHeader(74, new byte[]{1, 1, 0}), JPackageManager.getInstance().getLength()));
            return;
        }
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
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(74, ByteUtil.concat(new byte[]{1, 1, 0}, bytes)), JPackageManager.getInstance().getLength()));
    }

    public void syncBloodOxygen(int i, ILargeDataResponse iLargeDataResponse) {
        this.c.put(42, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(42, new byte[]{(byte) i}), JPackageManager.getInstance().getLength()));
    }

    public void syncBloodSugar(int i, ILargeDataResponse iLargeDataResponse) {
        this.c.put(71, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(71, new byte[]{(byte) i}), JPackageManager.getInstance().getLength()));
    }

    public void syncClassicBluetooth(final ILargeDataClassicBluetoothResponse iLargeDataClassicBluetoothResponse) {
        this.c.put(46, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.6
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i, byte[] bArr) {
                if (i == 46) {
                    ClassicBluetooth classicBluetooth = new ClassicBluetooth();
                    classicBluetooth.setDeviceMac(LargeDataHandler.this.bytesToMac(Arrays.copyOfRange(bArr, 6, 12)));
                    classicBluetooth.setDeviceName(new String(Arrays.copyOfRange(bArr, 13, bArr[12] + 13), StandardCharsets.UTF_8));
                    ILargeDataClassicBluetoothResponse iLargeDataClassicBluetoothResponse2 = iLargeDataClassicBluetoothResponse;
                    if (iLargeDataClassicBluetoothResponse2 != null) {
                        iLargeDataClassicBluetoothResponse2.classicBluetooth(classicBluetooth);
                    }
                }
            }
        });
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(46, new byte[1]), this.a));
    }

    public void syncContact(byte[] bArr) {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(45, bArr), JPackageManager.getInstance().getLength()));
    }

    public void syncContactMore(List<ContactBean> list, final ILargeDataBaseResponse iLargeDataBaseResponse) {
        int size = list.size();
        byte[] bArrConcat = new byte[0];
        final LinkedList linkedList = new LinkedList();
        for (int i = 0; i < list.size(); i++) {
            ContactBean contactBean = list.get(i);
            String contactName = contactBean.getContactName();
            if (contactName.getBytes().length > 32) {
                contactName = getWholeText(contactName, 32);
            }
            byte[] bytes = contactName.getBytes();
            byte[] bArrConcat2 = ByteUtil.concat(bArrConcat, ByteUtil.concat(ByteUtil.intToByte((byte) bytes.length, 1), bytes));
            String phoneNumber = contactBean.getPhoneNumber();
            if (phoneNumber.getBytes().length > 18) {
                phoneNumber = getWholeText(phoneNumber, 18);
            }
            byte[] bytes2 = phoneNumber.getBytes();
            bArrConcat = ByteUtil.concat(bArrConcat2, ByteUtil.concat(ByteUtil.intToByte(bytes2.length, 1), bytes2));
            if (bArrConcat.length > 950) {
                linkedList.add(bArrConcat);
                bArrConcat = new byte[0];
            }
        }
        linkedList.add(bArrConcat);
        final int size2 = linkedList.size();
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(41, new byte[]{(byte) (size2 + 1), 0, (byte) ByteUtil.loword(size), (byte) ByteUtil.hiword(size)}), JPackageManager.getInstance().getLength()));
        final int[] iArr = {0};
        this.c.put(41, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.2
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i2, byte[] bArr) {
                if (i2 == 41 && ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)) == 0) {
                    if (linkedList.size() == 0) {
                        XLog.i("下发完了联系人");
                        iLargeDataBaseResponse.resp(new BaseBean(0));
                        return;
                    }
                    int[] iArr2 = iArr;
                    int i3 = iArr2[0] + 1;
                    iArr2[0] = i3;
                    byte[] bArrAddHeader = LargeDataHandler.this.addHeader(41, ByteUtil.concat(new byte[]{(byte) (size2 + 1), (byte) i3}, (byte[]) linkedList.removeFirst()));
                    for (int length = 0; length < bArrAddHeader.length; length += JPackageManager.getInstance().getLength()) {
                        int iMin = Math.min(JPackageManager.getInstance().getLength(), bArrAddHeader.length - length);
                        byte[] bArr2 = new byte[iMin];
                        System.arraycopy(bArrAddHeader, length, bArr2, 0, iMin);
                        BleThreadManager.getInstance().addData(new BleDataBean(bArr2, JPackageManager.getInstance().getLength()));
                    }
                }
            }
        });
    }

    public void syncIntervalBloodOxygenWithCallback(int i, IIntervalBloodOxygenCallback iIntervalBloodOxygenCallback) {
        syncIntervalBloodOxygenWithCallback(i, 0, iIntervalBloodOxygenCallback);
    }

    public void syncIntervalHeartRateWithCallback(int i, IIntervalHeartRateCallback iIntervalHeartRateCallback) {
        syncIntervalHeartRateWithCallback(i, 0, iIntervalHeartRateCallback);
    }

    public void syncIntervalTemperatureWithCallback(int i, IIntervalTemperatureCallback iIntervalTemperatureCallback) {
        syncIntervalTemperatureWithCallback(i, 0, iIntervalTemperatureCallback);
    }

    public void syncManualBloodOxygenList(int i, final ILargeDataManualBloodOxygenResponse iLargeDataManualBloodOxygenResponse) {
        this.c.put(73, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.10
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i2, byte[] bArr) {
                if (i2 == 73) {
                    ManualBloodOxygen manualBloodOxygen = new ManualBloodOxygen();
                    manualBloodOxygen.setIndex(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)));
                    ArrayList arrayList = new ArrayList();
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 7, bArr.length);
                    for (int i3 = 0; i3 < bArrCopyOfRange.length / 3; i3++) {
                        ManualBloodOxygen.DetailBean detailBean = new ManualBloodOxygen.DetailBean();
                        int i4 = i3 * 3;
                        int i5 = i4 + 2;
                        detailBean.setM(ByteUtil.bytesToInt(Arrays.copyOfRange(bArrCopyOfRange, i4, i5)));
                        detailBean.setV(ByteUtil.bytesToInt(Arrays.copyOfRange(bArrCopyOfRange, i5, i4 + 3)));
                        arrayList.add(detailBean);
                    }
                    manualBloodOxygen.setData(arrayList);
                    ILargeDataManualBloodOxygenResponse iLargeDataManualBloodOxygenResponse2 = iLargeDataManualBloodOxygenResponse;
                    if (iLargeDataManualBloodOxygenResponse2 != null) {
                        iLargeDataManualBloodOxygenResponse2.manualBloodOxygen(manualBloodOxygen);
                    }
                }
            }
        });
    }

    public void syncManualHeartRateList(int i, final ILargeDataManualHeartRateResponse iLargeDataManualHeartRateResponse) {
        this.c.put(40, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.5
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i2, byte[] bArr) {
                if (i2 == 40) {
                    ManualHeartRate manualHeartRate = new ManualHeartRate();
                    manualHeartRate.setIndex(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)));
                    ArrayList arrayList = new ArrayList();
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 7, bArr.length);
                    for (int i3 = 0; i3 < bArrCopyOfRange.length / 3; i3++) {
                        ManualHeartRate.DetailBean detailBean = new ManualHeartRate.DetailBean();
                        int i4 = i3 * 3;
                        int i5 = i4 + 2;
                        detailBean.setM(ByteUtil.bytesToInt(Arrays.copyOfRange(bArrCopyOfRange, i4, i5)));
                        detailBean.setV(ByteUtil.bytesToInt(Arrays.copyOfRange(bArrCopyOfRange, i5, i4 + 3)));
                        arrayList.add(detailBean);
                    }
                    manualHeartRate.setData(arrayList);
                    ILargeDataManualHeartRateResponse iLargeDataManualHeartRateResponse2 = iLargeDataManualHeartRateResponse;
                    if (iLargeDataManualHeartRateResponse2 != null) {
                        iLargeDataManualHeartRateResponse2.manualHeart(manualHeartRate);
                    }
                }
            }
        });
        byte[] bArr = new byte[1];
        if (i != 0) {
            bArr[0] = -1;
        }
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(40, bArr), this.a));
    }

    public void syncSleepList(int i, final ILargeDataSleepResponse iLargeDataSleepResponse, final ILargeDataSleepResponse iLargeDataSleepResponse2) {
        this.c.put(39, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.3
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i2, byte[] bArr) {
                if (i2 == 39) {
                    if (ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)) > 0) {
                        int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 2, 4));
                        LargeDataHandler.this.parseDaySleep(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 7, 8)), bArr, 7, ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 8, 9)) + 2, iBytesToInt, iLargeDataSleepResponse);
                        return;
                    }
                    ILargeDataSleepResponse iLargeDataSleepResponse3 = iLargeDataSleepResponse;
                    if (iLargeDataSleepResponse3 != null) {
                        iLargeDataSleepResponse3.sleepData(null);
                    }
                }
            }
        });
        this.c.put(62, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.4
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i2, byte[] bArr) {
                if (i2 == 62) {
                    if (ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)) > 0) {
                        int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 2, 4));
                        LargeDataHandler.this.parseDaySleepLunch(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 7, 8)), bArr, 7, ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 8, 9)) + 2, iBytesToInt, iLargeDataSleepResponse2);
                        return;
                    }
                    ILargeDataSleepResponse iLargeDataSleepResponse3 = iLargeDataSleepResponse2;
                    if (iLargeDataSleepResponse3 != null) {
                        iLargeDataSleepResponse3.sleepData(null);
                    }
                }
            }
        });
        byte[] bArr = new byte[2];
        if (i == 0) {
            bArr[0] = 0;
        } else {
            bArr[0] = -1;
        }
        bArr[1] = 1;
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(39, bArr), this.a));
    }

    public void writeAlarm(AlarmNewEntity alarmNewEntity) {
        try {
            byte[] bArrConcat = {2, (byte) alarmNewEntity.getTotal()};
            for (AlarmNewEntity.AlarmBean alarmBean : alarmNewEntity.getData()) {
                bArrConcat = ByteUtil.concat(bArrConcat, ByteUtil.concat(new byte[]{(byte) alarmBean.getAlarmLength(), (byte) alarmBean.getRepeatAndEnable(), (byte) ByteUtil.loword(alarmBean.getMin()), (byte) ByteUtil.hiword(alarmBean.getMin())}, alarmBean.getContent().getBytes(Key.STRING_CHARSET_NAME)));
            }
            BleThreadManager.getInstance().addData(new BleDataBean(addHeader(44, bArrConcat), this.a));
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
    }

    public void writeCustomWatch(CustomWatchFaceEntity customWatchFaceEntity) {
        byte[] bArrConcat = {2};
        for (int i = 0; i < customWatchFaceEntity.getData().size(); i++) {
            CustomWatchFaceEntity.CustomElement customElement = customWatchFaceEntity.getData().get(i);
            bArrConcat = ByteUtil.concat(bArrConcat, new byte[]{(byte) customElement.getType(), (byte) ByteUtil.loword(customElement.getX()), (byte) ByteUtil.hiword(customElement.getX()), (byte) ByteUtil.loword(customElement.getY()), (byte) ByteUtil.hiword(customElement.getY()), (byte) customElement.getR(), (byte) customElement.getG(), (byte) customElement.getB()});
        }
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(58, bArrConcat), this.a));
    }

    public void writeEmergencyContact(byte[] bArr, ILargeDataResponse iLargeDataResponse) {
        this.c.put(118, iLargeDataResponse);
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(118, bArr), JPackageManager.getInstance().getLength()));
    }

    public void writeLocation(double d2, double d3, String str) {
        int i = (int) d3;
        double d4 = (d3 - ((double) i)) * 60.0d;
        int i2 = (int) d4;
        int i3 = (int) d2;
        double d5 = (d2 - ((double) i3)) * 60.0d;
        int i4 = (int) d5;
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(32, ByteUtil.concat(new byte[]{2, (byte) ByteUtil.loword(i), (byte) ByteUtil.hiword(i), (byte) Math.abs(i2), (byte) ((int) ((float) Math.abs((d4 - ((double) i2)) * 60.0d))), (byte) (((r12 - r13) * 10000.0f) / 100.0f), (byte) ByteUtil.loword(i3), (byte) ByteUtil.hiword(i3), (byte) Math.abs(i4), (byte) ((int) ((float) Math.abs((d5 - ((double) i4)) * 60.0d))), (byte) (((r10 - r11) * 10000.0f) / 100.0f)}, str.getBytes(StandardCharsets.UTF_8))), this.a));
    }

    public void writeQrCode(ECardEntity eCardEntity) {
        byte type = (byte) eCardEntity.getType();
        String url = eCardEntity.getUrl();
        Charset charset = StandardCharsets.UTF_8;
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(47, ByteUtil.concat(new byte[]{2, type, (byte) url.getBytes(charset).length}, eCardEntity.getUrl().getBytes(charset))), this.a));
    }

    public void writeQrCodeWithType() {
        BleThreadManager.getInstance().addData(new BleDataBean(addHeader(47, ByteUtil.concat(new byte[]{2, -1, 0}, "".getBytes(StandardCharsets.UTF_8))), this.a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncIntervalBloodOxygenWithCallback(final int i, int i2, final IIntervalBloodOxygenCallback iIntervalBloodOxygenCallback) {
        getInstance().syncIntervalBloodOxygenReal(i, i2, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.8
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i3, byte[] bArr) {
                if (i3 == 95) {
                    final IntervalBloodOxygenEntity intervalBloodOxygenEntity = new IntervalBloodOxygenEntity();
                    intervalBloodOxygenEntity.setDayIndex(ByteUtil.byteToInt(bArr[6]));
                    intervalBloodOxygenEntity.setInterval(ByteUtil.byteToInt(bArr[7]));
                    int iByteToInt = ByteUtil.byteToInt(bArr[8]);
                    LargeDataHandler.this.log("packet=" + iByteToInt);
                    int iByteToInt2 = ByteUtil.byteToInt(bArr[9]);
                    LargeDataHandler.this.log("packetIndex=" + iByteToInt2);
                    final ArrayList arrayList = new ArrayList(LargeDataHandler.this.getIntervalOxygen(bArr));
                    if (iIntervalBloodOxygenCallback != null) {
                        if (iByteToInt == 0) {
                            LargeDataHandler.this.log("null syncIntervalBloodOxygenWithCallback" + iByteToInt2);
                            intervalBloodOxygenEntity.setArray(arrayList);
                            iIntervalBloodOxygenCallback.readIntervalBloodOxygen(intervalBloodOxygenEntity);
                            return;
                        }
                        int i4 = iByteToInt - 1;
                        if (i4 == iByteToInt2) {
                            LargeDataHandler.this.log("end syncIntervalBloodOxygenWithCallback" + iByteToInt2);
                            intervalBloodOxygenEntity.setArray(arrayList);
                            iIntervalBloodOxygenCallback.readIntervalBloodOxygen(intervalBloodOxygenEntity);
                            return;
                        }
                        if (i4 > iByteToInt2) {
                            LargeDataHandler.this.log("continue syncIntervalBloodOxygenWithCallback" + iByteToInt2);
                            LargeDataHandler.this.syncIntervalBloodOxygenWithCallback(i, iByteToInt2 + 1, new IIntervalBloodOxygenCallback() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.8.1
                                @Override // com.oudmon.ble.base.communication.IIntervalBloodOxygenCallback
                                public void readIntervalBloodOxygen(IntervalBloodOxygenEntity intervalBloodOxygenEntity2) {
                                    arrayList.addAll(intervalBloodOxygenEntity2.getArray());
                                    intervalBloodOxygenEntity.setArray(arrayList);
                                    iIntervalBloodOxygenCallback.readIntervalBloodOxygen(intervalBloodOxygenEntity);
                                }
                            });
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncIntervalHeartRateWithCallback(final int i, int i2, final IIntervalHeartRateCallback iIntervalHeartRateCallback) {
        getInstance().syncIntervalHeartRateReal(i, i2, new ILargeDataResponse() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.9
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public void parseData(int i3, byte[] bArr) {
                if (i3 == 117) {
                    for (int i4 = 0; i4 < bArr.length; i4++) {
                        try {
                            LargeDataHandler.this.log("data[" + i4 + "]=" + ByteUtil.byteToInt(bArr[i4]));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            IntervalHeartRateEntity intervalHeartRateEntity = new IntervalHeartRateEntity();
                            intervalHeartRateEntity.setArray(new ArrayList());
                            intervalHeartRateEntity.setDayIndex(i);
                            iIntervalHeartRateCallback.readIntervalHeartRate(intervalHeartRateEntity);
                            return;
                        }
                    }
                    final IntervalHeartRateEntity intervalHeartRateEntity2 = new IntervalHeartRateEntity();
                    intervalHeartRateEntity2.setDayIndex(ByteUtil.byteToInt(bArr[6]));
                    intervalHeartRateEntity2.setInterval(ByteUtil.byteToInt(bArr[7]));
                    int iByteToInt = ByteUtil.byteToInt(bArr[8]);
                    LargeDataHandler.this.log("packet=" + iByteToInt);
                    int iByteToInt2 = ByteUtil.byteToInt(bArr[9]);
                    LargeDataHandler.this.log("packetIndex=" + iByteToInt2);
                    final ArrayList arrayList = new ArrayList(LargeDataHandler.this.getIntervalOxygen(bArr));
                    if (iIntervalHeartRateCallback != null) {
                        if (iByteToInt == 0) {
                            LargeDataHandler.this.log("null syncIntervalHeartRateWithCallback" + iByteToInt2);
                            intervalHeartRateEntity2.setArray(arrayList);
                            iIntervalHeartRateCallback.readIntervalHeartRate(intervalHeartRateEntity2);
                            return;
                        }
                        int i5 = iByteToInt - 1;
                        if (i5 == iByteToInt2) {
                            LargeDataHandler.this.log("end syncIntervalHeartRateWithCallback" + iByteToInt2);
                            intervalHeartRateEntity2.setArray(arrayList);
                            iIntervalHeartRateCallback.readIntervalHeartRate(intervalHeartRateEntity2);
                            return;
                        }
                        if (i5 > iByteToInt2) {
                            LargeDataHandler.this.log("continue syncIntervalHeartRateWithCallback" + iByteToInt2);
                            LargeDataHandler.this.syncIntervalHeartRateWithCallback(i, iByteToInt2 + 1, new IIntervalHeartRateCallback() { // from class: com.oudmon.ble.base.communication.LargeDataHandler.9.1
                                @Override // com.oudmon.ble.base.communication.bigData.resp.IIntervalHeartRateCallback
                                public void readIntervalHeartRate(IntervalHeartRateEntity intervalHeartRateEntity3) {
                                    arrayList.addAll(intervalHeartRateEntity3.getArray());
                                    intervalHeartRateEntity2.setArray(arrayList);
                                    iIntervalHeartRateCallback.readIntervalHeartRate(intervalHeartRateEntity2);
                                }
                            });
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncIntervalTemperatureWithCallback(int i, int i2, IIntervalTemperatureCallback iIntervalTemperatureCallback) {
        getInstance().syncIntervalTemperatureReal(i, i2, new AnonymousClass12(iIntervalTemperatureCallback, i));
    }
}
