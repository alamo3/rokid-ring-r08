package com.oudmon.ble.base.communication.file;

import android.util.Log;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.dfu_temperature.TemperatureEntity;
import com.oudmon.ble.base.communication.dfu_temperature.TemperatureOnceEntity;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.oudmon.qc_utils.date.DateUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataHelper {
    public static DataHelper a;

    public static DataHelper getInstance() {
        if (a == null) {
            synchronized (DataHelper.class) {
                try {
                    if (a == null) {
                        a = new DataHelper();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public static List<PlateEntity> parsePlate(byte[] bArr) {
        Log.i("DataHelper", "=========================== Parse Plate Start ============================");
        ArrayList arrayList = new ArrayList();
        Log.i("DataHelper", "length: " + ((int) bArr[0]));
        int i = 1;
        while (i < bArr.length) {
            try {
                int i2 = i + 1;
                int i3 = bArr[i] & 255;
                int i4 = i + 2;
                int i5 = bArr[i2] & 255;
                byte[] bArr2 = new byte[i5];
                System.arraycopy(bArr, i4, bArr2, 0, i5);
                i = i4 + i5;
                arrayList.add(new PlateEntity(i3 == 1, new String(bArr2)));
            } catch (Exception e) {
                e.printStackTrace();
                Log.i("DataHelper", "=========================== Parse Plate Error ============================");
            }
        }
        Log.i("DataHelper", "=========================== Parse Plate End ============================" + arrayList.size());
        return arrayList;
    }

    public static TemperatureEntity parseTemperature(byte[] bArr) {
        Log.i("DataHelper", "=========================== ParseTemperature Start ============================");
        TemperatureEntity temperatureEntity = new TemperatureEntity();
        int i = 0;
        try {
            temperatureEntity.a = bArr[0];
            int i2 = 1;
            int i3 = bArr[1];
            temperatureEntity.b = i3;
            if (i3 != 0) {
                i2 = 1440 / i3;
            }
            temperatureEntity.c = new float[i2];
            int i4 = 2;
            while (i4 < bArr.length) {
                temperatureEntity.c[i] = (((bArr[i4] & 255) * 1.0f) / 10.0f) + 20.0f;
                i4++;
                i++;
            }
            Log.i("DataHelper", "temperature: " + temperatureEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.i("DataHelper", "=========================== ParseTemperature End ============================");
        return temperatureEntity;
    }

    public static List<TemperatureOnceEntity> parseTemperatureOnce(byte[] bArr) {
        Log.i("DataHelper", "=========================== ParseTemperatureOnce Start ============================");
        ArrayList arrayList = new ArrayList();
        try {
            DateUtil dateUtil = new DateUtil();
            dateUtil.addDay(-bArr[0]);
            int i = 1;
            while (i < bArr.length) {
                TemperatureOnceEntity temperatureOnceEntity = new TemperatureOnceEntity();
                temperatureOnceEntity.a = dateUtil.getZeroTime() + ((long) (DataTransferUtils.bytesToShort(bArr, i) * 60));
                int i2 = i + 2;
                i += 3;
                temperatureOnceEntity.b = ((bArr[i2] * 1.0f) / 10.0f) + 20.0f;
                arrayList.add(temperatureOnceEntity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        XLog.i("=========================== ParseTemperatureOnce End ============================");
        return arrayList;
    }
}
