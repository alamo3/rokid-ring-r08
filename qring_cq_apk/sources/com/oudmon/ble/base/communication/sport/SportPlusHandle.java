package com.oudmon.ble.base.communication.sport;

import android.util.Log;
import android.util.SparseIntArray;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.OnGattEventCallback;
import com.oudmon.ble.base.communication.Constants;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.ble.base.communication.utils.CRC16;
import com.oudmon.ble.base.request.WriteRequest;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.oudmon.qc_utils.date.DateUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SportPlusHandle {
    public IOpResult a;
    public byte[] i;
    public byte[] j;
    public int b = 0;
    public List c = new ArrayList();
    public List d = new ArrayList();
    public int e = 0;
    public int f = 0;
    public boolean g = false;
    public boolean h = false;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public SparseIntArray o = new SparseIntArray();
    public OnGattEventCallback p = new OnGattEventCallback() { // from class: com.oudmon.ble.base.communication.sport.SportPlusHandle.1
        @Override // com.oudmon.ble.base.bluetooth.OnGattEventCallback
        public void onReceivedData(String str, byte[] bArr) {
            if (bArr != null) {
                try {
                    if ((bArr[0] & 255) == 188 && bArr[1] == 66) {
                        SportPlusHandle.this.e = DataTransferUtils.bytesToShort(bArr, 2);
                        SportPlusHandle.this.f = bArr.length - 6;
                        SportPlusHandle sportPlusHandle = SportPlusHandle.this;
                        sportPlusHandle.i = new byte[sportPlusHandle.e];
                        System.arraycopy(bArr, 6, SportPlusHandle.this.i, 0, SportPlusHandle.this.f);
                        SportPlusHandle sportPlusHandle2 = SportPlusHandle.this;
                        sportPlusHandle2.g = sportPlusHandle2.f < SportPlusHandle.this.e;
                        if (!SportPlusHandle.this.g) {
                            XLog.i("onReceiver All Summary data: " + DataTransferUtils.getHexString(SportPlusHandle.this.i));
                            SportPlusHandle sportPlusHandle3 = SportPlusHandle.this;
                            sportPlusHandle3.parseSummary(sportPlusHandle3.i);
                            SportPlusHandle.this.a.onSummary(1, SportPlusHandle.this.c);
                            SportPlusHandle.this.executeRequest();
                        }
                    } else if (SportPlusHandle.this.g) {
                        System.arraycopy(bArr, 0, SportPlusHandle.this.i, SportPlusHandle.this.f, bArr.length);
                        SportPlusHandle.access$112(SportPlusHandle.this, bArr.length);
                        SportPlusHandle sportPlusHandle4 = SportPlusHandle.this;
                        sportPlusHandle4.g = sportPlusHandle4.f < SportPlusHandle.this.e;
                        XLog.i("onReceivedData.. mTotalCount: " + SportPlusHandle.this.e + ", mReceivedCount: " + SportPlusHandle.this.f + ", mSummaryReceiving: " + SportPlusHandle.this.g);
                        if (!SportPlusHandle.this.g) {
                            XLog.i("onReceiver All Summary data: " + DataTransferUtils.getHexString(SportPlusHandle.this.i));
                            SportPlusHandle sportPlusHandle5 = SportPlusHandle.this;
                            sportPlusHandle5.parseSummary(sportPlusHandle5.i);
                            SportPlusHandle.this.a.onSummary(1, SportPlusHandle.this.c);
                            SportPlusHandle.this.executeRequest();
                        }
                    } else {
                        byte b = bArr[0];
                        if ((b & 255) == 188 && bArr[1] == 68) {
                            byte[] bArr2 = new byte[DataTransferUtils.bytesToShort(bArr, 2)];
                            System.arraycopy(bArr, 6, bArr2, 0, bArr.length - 6);
                            SportPlusHandle.this.parseRequest(bArr2);
                        } else if ((b & 255) == 188 && bArr[1] == 69) {
                            SportPlusHandle.this.e = DataTransferUtils.bytesToShort(bArr, 2);
                            SportPlusHandle.this.f = bArr.length - 6;
                            SportPlusHandle sportPlusHandle6 = SportPlusHandle.this;
                            sportPlusHandle6.j = new byte[sportPlusHandle6.e];
                            System.arraycopy(bArr, 6, SportPlusHandle.this.j, 0, SportPlusHandle.this.f);
                            SportPlusHandle sportPlusHandle7 = SportPlusHandle.this;
                            sportPlusHandle7.h = sportPlusHandle7.f < SportPlusHandle.this.e;
                            XLog.i("onReceivedData.. mTotalCount: " + SportPlusHandle.this.e + ", mReceivedCount: " + SportPlusHandle.this.f + ", mDetailsReceiving: " + SportPlusHandle.this.h);
                            if (!SportPlusHandle.this.h) {
                                SportPlusHandle sportPlusHandle8 = SportPlusHandle.this;
                                sportPlusHandle8.parseDetails(sportPlusHandle8.j);
                            }
                        } else if (SportPlusHandle.this.h) {
                            System.arraycopy(bArr, 0, SportPlusHandle.this.j, SportPlusHandle.this.f, bArr.length);
                            SportPlusHandle.access$112(SportPlusHandle.this, bArr.length);
                            SportPlusHandle sportPlusHandle9 = SportPlusHandle.this;
                            sportPlusHandle9.h = sportPlusHandle9.f < SportPlusHandle.this.e;
                            XLog.i("onReceivedData.. mTotalCount: " + SportPlusHandle.this.e + ", mReceivedCount: " + SportPlusHandle.this.f + ", mDetailsReceiving: " + SportPlusHandle.this.h);
                            if (!SportPlusHandle.this.h) {
                                SportPlusHandle sportPlusHandle10 = SportPlusHandle.this;
                                sportPlusHandle10.parseDetails(sportPlusHandle10.j);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    };
    public long q = 0;

    public interface IOpResult {
        void onSummary(int i, List<SportPlusEntity> list);
    }

    public static /* synthetic */ int access$112(SportPlusHandle sportPlusHandle, int i) {
        int i2 = sportPlusHandle.f + i;
        sportPlusHandle.f = i2;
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
    public void executeRequest() {
        Log.i("Jxr35", "executeRequest.. mSportIndex: " + this.b + ", totalSize: " + this.c.size());
        if (this.b < this.c.size()) {
            SportPlusEntity sportPlusEntity = (SportPlusEntity) this.c.get(this.b);
            XLog.i(new DateUtil(sportPlusEntity.b, true).getY_M_D_H_M_S() + "----" + DataTransferUtils.getHexString(DataTransferUtils.intToBytes(sportPlusEntity.b)));
            cmdRequest(sportPlusEntity.a, sportPlusEntity.b);
            return;
        }
        XLog.i("获取所有详细数据结束 mSportEntities: " + this.c);
        this.a.onSummary(2, this.c);
        Log.i("Jxr35", "==================================onDetails cost time: " + (System.currentTimeMillis() - this.q));
    }

    private WriteRequest getWriteRequest(byte[] bArr) {
        WriteRequest noRspInstance = WriteRequest.getNoRspInstance(Constants.i, Constants.k);
        noRspInstance.setValue(bArr);
        return noRspInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseDetails(byte[] bArr) {
        try {
            int iByte2Int = DataTransferUtils.byte2Int(bArr, 0);
            XLog.i("parseDetails.. packageId: " + iByte2Int + ", mPackageCount: " + this.k);
            int i = 2;
            while (i < bArr.length) {
                int i2 = this.n;
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                SportLocation sportLocation = new SportLocation();
                int i3 = 0;
                for (int i4 = 0; i4 < this.o.size(); i4++) {
                    int iKeyAt = this.o.keyAt(i4);
                    int i5 = this.o.get(iKeyAt);
                    if (iKeyAt != 15 && iKeyAt != 16 && iKeyAt == 17) {
                        sportLocation.a = bArr2[i3] & 255;
                    }
                    i3 += i5;
                }
                this.d.add(sportLocation);
                i += this.n;
            }
            if (iByte2Int >= this.k) {
                this.o.clear();
                ((SportPlusEntity) this.c.get(this.b)).q.addAll(this.d);
                this.b++;
                executeRequest();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseRequest(byte[] bArr) {
        this.n = 0;
        this.d.clear();
        if (bArr[0] != 0) {
            this.b++;
            executeRequest();
            return;
        }
        this.k = DataTransferUtils.byte2Int(bArr, 1);
        this.m = bArr[3];
        XLog.i("parseRequest.. mPackageCount: " + this.k + ", mSampleSecond: " + this.m);
        if (bArr.length == 4 || this.k == 0) {
            this.o.clear();
            ((SportPlusEntity) this.c.get(this.b)).q.clear();
            this.b++;
            executeRequest();
            return;
        }
        for (int i = 4; i < bArr.length; i += 2) {
            this.o.put(bArr[i + 1], bArr[i]);
            this.n += bArr[i];
        }
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            int iKeyAt = this.o.keyAt(i2);
            Log.i("Jxr35", "parseRequest.. key: " + iKeyAt + ", value: " + this.o.get(iKeyAt));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseSummary(byte[] bArr) {
        XLog.i("===========================解析Summary开始============================");
        this.b = 0;
        this.c.clear();
        try {
            int i = bArr[0];
            char c = 1;
            int i2 = 1;
            while (i > 0) {
                int i3 = bArr[i2];
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i2, bArr2, 0, i3);
                SportPlusEntity sportPlusEntity = new SportPlusEntity();
                sportPlusEntity.a = ByteUtil.byteToInt(bArr2[c]);
                XLog.i(ByteUtil.byteArrayToString(bArr2));
                XLog.i("tempArray: " + DataTransferUtils.getHexString(bArr2) + ", sportType: " + sportPlusEntity.a);
                int i4 = 2;
                int i5 = 0;
                while (i4 < i3) {
                    int i6 = bArr2[i5 + 2];
                    byte b = bArr2[i5 + 3];
                    int i7 = i6 - 2;
                    byte[] bArr3 = new byte[i7];
                    System.arraycopy(bArr2, i5 + 4, bArr3, 0, i7);
                    setKeyValues(sportPlusEntity, b, bArr3);
                    i5 += i6;
                    i4 += i6;
                }
                this.c.add(sportPlusEntity);
                i2 += i3;
                i--;
                c = 1;
            }
            Log.i("Jxr35", "===========================解析Summary结束============================");
        } catch (Exception e) {
            Log.i("Jxr35", "===========================解析Summary异常============================");
            e.printStackTrace();
        }
    }

    private void setKeyValues(SportPlusEntity sportPlusEntity, int i, byte[] bArr) {
        if (i == 1) {
            sportPlusEntity.b = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 2) {
            sportPlusEntity.c = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 3) {
            sportPlusEntity.d = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 4) {
            sportPlusEntity.e = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 5) {
            sportPlusEntity.f = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 6) {
            sportPlusEntity.g = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 7) {
            sportPlusEntity.h = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 8) {
            sportPlusEntity.i = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 9) {
            sportPlusEntity.j = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 10) {
            sportPlusEntity.k = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 11) {
            sportPlusEntity.l = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 12) {
            sportPlusEntity.m = DataTransferUtils.arrays2Int(bArr);
            return;
        }
        if (i == 13) {
            sportPlusEntity.n = DataTransferUtils.arrays2Int(bArr);
        } else if (i == 14) {
            sportPlusEntity.o = DataTransferUtils.arrays2Int(bArr);
        } else if (i == 19) {
            sportPlusEntity.p = DataTransferUtils.arrays2Int(bArr);
        }
    }

    public void cmdRequest(int i, int i2) {
        byte[] bArr = new byte[5];
        bArr[0] = (byte) i;
        System.arraycopy(DataTransferUtils.intToBytes(i2), 0, bArr, 1, 4);
        BleOperateManager.getInstance().execute(getWriteRequest(addHeader(67, bArr)));
    }

    public void cmdSummary(int i) {
        byte[] bArr = new byte[4];
        System.arraycopy(DataTransferUtils.intToBytes(i), 0, bArr, 0, 4);
        BleOperateManager.getInstance().execute(getWriteRequest(addHeader(65, bArr)));
    }

    public void init(IOpResult iOpResult) {
        Log.i("Jxr35", "init... ");
        this.q = System.currentTimeMillis();
        this.a = iOpResult;
        this.d.clear();
        BleOperateManager.getInstance().setCallback(this.p);
    }
}
