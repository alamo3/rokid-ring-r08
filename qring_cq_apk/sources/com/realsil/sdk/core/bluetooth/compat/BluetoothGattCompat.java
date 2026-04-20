package com.realsil.sdk.core.bluetooth.compat;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.realsil.sdk.core.logger.ZLogger;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class BluetoothGattCompat {
    public static final HashMap a;
    public static final HashMap b;
    public static final HashMap c;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(0, "UNKNOW");
        map.put(1, "READ");
        map.put(2, "READ_ENCRYPTED");
        map.put(4, "READ_ENCRYPTED_MITM");
        map.put(16, "WRITE");
        map.put(32, "WRITE_ENCRYPTED");
        map.put(64, "WRITE_ENCRYPTED_MITM");
        map.put(128, "WRITE_SIGNED");
        map.put(256, "WRITE_SIGNED_MITM");
        HashMap map2 = new HashMap();
        b = map2;
        map2.put(1, "BROADCAST");
        map2.put(128, "EXTENDED_PROPS");
        map2.put(32, "INDICATE");
        map2.put(16, "NOTIFY");
        map2.put(2, "READ");
        map2.put(64, "SIGNED_WRITE");
        map2.put(8, "WRITE");
        map2.put(4, "WRITE_NO_RESPONSE");
        HashMap map3 = new HashMap();
        c = map3;
        map3.put(0, "NA");
        map3.put(1, "READ");
        map3.put(2, "READ_ENCRYPTED");
        map3.put(4, "READ_ENCRYPTED_MITM");
        map3.put(16, "WRITE");
        map3.put(32, "WRITE_ENCRYPTED");
        map3.put(64, "WRITE_ENCRYPTED_MITM");
        map3.put(128, "WRITE_SIGNED");
        map3.put(256, "WRITE_SIGNED_MITM");
    }

    public static String a(HashMap map, int i) {
        String str = (String) map.get(Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 32; i2++) {
            int i3 = 1 << i2;
            if ((i & i3) > 0) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        String str2 = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            str2 = str2 + ((String) map.get(arrayList.get(i4))) + "|";
        }
        return str2;
    }

    public static String getCharPermission(int i) {
        return a(a, i);
    }

    public static String getCharPropertie(int i) {
        return a(b, i);
    }

    public static String getDescPermission(int i) {
        return a(c, i);
    }

    public static List<String> parseProperty(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 1) == 1) {
            arrayList.add("BROADCAST");
        }
        if ((i & 2) == 2) {
            arrayList.add("READ");
        }
        if ((i & 4) == 4) {
            arrayList.add("WRITE_NO_RESPONSE");
        }
        if ((i & 8) == 8) {
            arrayList.add("WRITE");
        }
        if ((i & 16) == 16) {
            arrayList.add("NOTIFY");
        }
        if ((i & 32) == 32) {
            arrayList.add("INDICATE");
        }
        return arrayList;
    }

    public static String parseProperty2(int i) {
        StringBuilder sb = new StringBuilder();
        List<String> property = parseProperty(i);
        if (property.size() > 0) {
            for (String str : property) {
                if (sb.length() > 0) {
                    sb.append("|");
                }
                sb.append(str);
            }
        }
        return sb.toString();
    }

    @RequiresApi(api = 18)
    public static boolean refresh(BluetoothGatt bluetoothGatt) {
        try {
            return ((Boolean) bluetoothGatt.getClass().getMethod("refresh", null).invoke(bluetoothGatt, null)).booleanValue();
        } catch (Exception e) {
            ZLogger.w("refreshing device failed: " + e.toString());
            return false;
        }
    }

    @RequiresApi(api = 18)
    public static boolean refreshDeviceCache(BluetoothGatt bluetoothGatt, boolean z) {
        if (z || bluetoothGatt.getDevice().getBondState() == 10) {
            return refresh(bluetoothGatt);
        }
        return false;
    }

    public static boolean requestLeConnectionUpdate(BluetoothGatt bluetoothGatt, int i, int i2, int i3, int i4, int i5, int i6) {
        try {
            Class<?> cls = bluetoothGatt.getClass();
            Class cls2 = Integer.TYPE;
            Method method = cls.getMethod("requestLeConnectionUpdate", cls2, cls2, cls2, cls2, cls2, cls2);
            ZLogger.d("requestLeConnectionUpdate() - min=(" + i + ")" + (((double) i) * 1.25d) + "msec, max=(" + i2 + ")" + (((double) i2) * 1.25d) + "msec, latency=" + i3 + ", timeout=" + i4 + "msec, min_ce=" + i5 + ", max_ce=" + i6);
            return ((Boolean) method.invoke(bluetoothGatt, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i4))).booleanValue();
        } catch (Exception e) {
            ZLogger.w("refreshing device failed: " + e.toString());
            return false;
        }
    }

    public static boolean writeCharacteristic(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, @NonNull byte[] bArr) {
        if (bluetoothGatt == null) {
            ZLogger.w("gatt cannot be null.");
            return false;
        }
        if (bluetoothGattCharacteristic == null) {
            ZLogger.w("characteristic cannot be null.");
            return false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            int iWriteCharacteristic = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic, bArr, bluetoothGattCharacteristic.getWriteType());
            if (iWriteCharacteristic == 0) {
                return true;
            }
            ZLogger.w(String.format(Locale.US, "writeCharacteristic failed, with code: 0x%02X", Integer.valueOf(iWriteCharacteristic)));
            return false;
        }
        bluetoothGattCharacteristic.setValue(bArr);
        boolean zWriteCharacteristic = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
        if (!zWriteCharacteristic) {
            Locale locale = Locale.US;
            ZLogger.w("writeCharacteristic failed,SDK_INT=" + i);
        }
        return zWriteCharacteristic;
    }

    public static boolean writeDescriptor(@NonNull BluetoothGatt bluetoothGatt, @NonNull BluetoothGattDescriptor bluetoothGattDescriptor, @NonNull byte[] bArr) {
        if (Build.VERSION.SDK_INT < 33) {
            bluetoothGattDescriptor.setValue(bArr);
            return bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
        }
        int iWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor, bArr);
        if (iWriteDescriptor == 0) {
            return true;
        }
        ZLogger.w(String.format(Locale.US, "writeDescriptor failed, with code: 0x%02X", Integer.valueOf(iWriteDescriptor)));
        return false;
    }
}
