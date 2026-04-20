package com.oudmon.ble.base.communication.rsp;

import android.util.Log;
import com.oudmon.ble.base.communication.entity.BlePressure;
import com.oudmon.ble.base.communication.utils.DataParseUtils;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class ReadBlePressureRsp extends BaseRspCmd {
    public int c = 0;
    public List d = new ArrayList();
    public Calendar e = Calendar.getInstance();

    public static float getTimeZone() {
        return TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3600000.0f;
    }

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        Log.i("Jxr35", "ReadBlePressureRsp -> acceptData -> data: " + DataTransferUtils.getHexString(bArr));
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 4);
        if ("ffffffff".equalsIgnoreCase(DataTransferUtils.getHexString(bArrCopyOfRange))) {
            this.c = 0;
            return false;
        }
        this.c++;
        long jByteArrayToInt = DataParseUtils.byteArrayToInt(bArrCopyOfRange);
        int timeZone = (int) (getTimeZone() * 3600.0f);
        long j = jByteArrayToInt - ((long) timeZone);
        Log.i("Jxr35", "timeStamp: " + j + ", timeOffset: " + timeZone);
        this.d.add(new BlePressure(j, bArr[5] & 255, bArr[4] & 255));
        if (this.c < 50) {
            return true;
        }
        this.c = 0;
        return false;
    }

    public List<BlePressure> getValueList() {
        return this.d;
    }
}
