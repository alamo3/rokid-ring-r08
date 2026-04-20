package com.realsil.sdk.core.e;

import android.bluetooth.le.ScanRecord;
import android.os.Build;
import android.os.ParcelUuid;
import android.util.SparseArray;
import com.realsil.sdk.core.utility.DataConverter;
import com.realsil.sdk.core.utility.StringUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static String a(ScanRecord scanRecord) {
        List serviceSolicitationUuids;
        String string;
        StringBuilder sb = new StringBuilder("ScanRecord {");
        int i = Build.VERSION.SDK_INT;
        sb.append(String.format(Locale.US, "\n\tmAdvertiseFlags=0x%04X", Integer.valueOf(scanRecord.getAdvertiseFlags())));
        sb.append("\n\tmManufacturerSpecificData=" + a(scanRecord.getManufacturerSpecificData()));
        sb.append("\n\tserviceData=" + a(scanRecord.getServiceData()));
        List<ParcelUuid> serviceUuids = scanRecord.getServiceUuids();
        String string2 = "";
        if (serviceUuids != null && !serviceUuids.isEmpty()) {
            if (serviceUuids.size() <= 0) {
                string = "";
            } else {
                StringBuilder sb2 = new StringBuilder();
                Iterator<ParcelUuid> it = serviceUuids.iterator();
                while (it.hasNext()) {
                    sb2.append("\n\t" + it.next().toString());
                }
                string = sb2.toString();
            }
            sb.append("\n\tserviceUuids=" + string);
        }
        if (!StringUtils.isEmpty(scanRecord.getDeviceName())) {
            sb.append("\n\tmDeviceName=" + scanRecord.getDeviceName());
        }
        if (i >= 29 && (serviceSolicitationUuids = scanRecord.getServiceSolicitationUuids()) != null && !serviceSolicitationUuids.isEmpty()) {
            Locale locale = Locale.US;
            if (serviceSolicitationUuids.size() > 0) {
                StringBuilder sb3 = new StringBuilder();
                Iterator it2 = serviceSolicitationUuids.iterator();
                while (it2.hasNext()) {
                    sb3.append("\n\t" + ((ParcelUuid) it2.next()).toString());
                }
                string2 = sb3.toString();
            }
            sb.append("\n\tserviceSolicitationUuids=" + string2);
        }
        sb.append("\n}");
        return sb.toString();
    }

    public static String a(SparseArray sparseArray) {
        if (sparseArray == null) {
            return "null";
        }
        if (sparseArray.size() == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < sparseArray.size(); i++) {
            byte[] bArr = (byte[]) sparseArray.valueAt(i);
            int length = bArr != null ? bArr.length : 0;
            sb.append(String.format("0x%04X", Integer.valueOf(sparseArray.keyAt(i))));
            sb.append("=(");
            sb.append(length);
            sb.append(")");
            sb.append(DataConverter.bytes2HexWithSeparate(bArr));
        }
        sb.append('}');
        return sb.toString();
    }

    public static String a(Map map) {
        if (map == null) {
            return "null";
        }
        if (map.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Object key = ((Map.Entry) it.next()).getKey();
            byte[] bArr = (byte[]) map.get(key);
            int length = bArr != null ? bArr.length : 0;
            sb.append(key);
            sb.append("=(");
            sb.append(length);
            sb.append(")");
            sb.append(DataConverter.bytes2HexWithSeparate(bArr));
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
