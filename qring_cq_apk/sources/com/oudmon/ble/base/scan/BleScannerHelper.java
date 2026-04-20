package com.oudmon.ble.base.scan;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanResult;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.os.HandlerCompat;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.DeviceManager;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BleScannerHelper {
    public static BleScannerHelper d;
    public static final String[] e = {"T80", "T90", "T91", "T93", "T95", "TW68", "S9", "C60", "C66", "C67", "C68", "C80", "C86", "C88", "C96", "wxb_w4"};
    public Handler a = new Handler(Looper.getMainLooper());
    public int b = 12000;
    public List c = new ArrayList();

    private BleScannerHelper() {
    }

    private int filterResult(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (str.startsWith("O_") || str.startsWith("o_")) {
            return 2;
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return 2;
            }
        }
        if (str.startsWith("Q_") || str.startsWith("q_") || str.startsWith("R3L") || str.startsWith("QC") || str.startsWith("qc") || str.startsWith("Wa")) {
            return 3;
        }
        for (String str2 : e) {
            if (str.startsWith(str2)) {
                return 1;
            }
        }
        return -1;
    }

    public static BleScannerHelper getInstance() {
        if (d == null) {
            synchronized (BleScannerHelper.class) {
                try {
                    if (d == null) {
                        d = new BleScannerHelper();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    private void removeBondDevice(BluetoothAdapter bluetoothAdapter, String str) {
        XLog.e("1removeBond:" + str);
        BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(str);
        try {
            Method method = BluetoothDevice.class.getMethod("removeBond", null);
            method.setAccessible(true);
            method.invoke(remoteDevice, null);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    public int getTimeOut() {
        return this.b;
    }

    public void reSetCallback() {
        d = null;
    }

    public void removeMacSystemBond(String str) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
        if (bondedDevices.size() > 0) {
            for (BluetoothDevice bluetoothDevice : bondedDevices) {
                if (bluetoothDevice != null && bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null && !TextUtils.isEmpty(str) && str.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                    removeBondDevice(defaultAdapter, bluetoothDevice.getAddress());
                }
            }
        }
    }

    public void removeSystemBle() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
        if (bondedDevices.size() > 0) {
            for (BluetoothDevice bluetoothDevice : bondedDevices) {
                XLog.i(bluetoothDevice.getName());
                XLog.i(bluetoothDevice.getAddress());
                if (bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null) {
                    String deviceAddress = DeviceManager.getInstance().getDeviceAddress();
                    if (!TextUtils.isEmpty(deviceAddress) && deviceAddress.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                        removeBondDevice(defaultAdapter, bluetoothDevice.getAddress());
                    }
                    if (filterResult(bluetoothDevice.getName()) > 0) {
                        removeBondDevice(defaultAdapter, bluetoothDevice.getAddress());
                    }
                }
            }
        }
    }

    public void scanDevice(final Context context, UUID uuid, final ScanWrapperCallback scanWrapperCallback) {
        this.a.removeCallbacksAndMessages("stop_token");
        if (!BluetoothUtils.isEnabledBluetooth(context)) {
            BleScannerCompat.getScanner(context).c = false;
            return;
        }
        if (BleScannerCompat.getScanner(context).isScanning()) {
            stopScan(context);
        }
        HandlerCompat.postDelayed(this.a, new Runnable() { // from class: com.oudmon.ble.base.scan.BleScannerHelper.1
            @Override // java.lang.Runnable
            public void run() {
                BleScannerHelper.this.stopScan(context);
                ScanWrapperCallback scanWrapperCallback2 = scanWrapperCallback;
                if (scanWrapperCallback2 != null) {
                    scanWrapperCallback2.onScanFailed(0);
                }
            }
        }, "stop_token", 12000L);
        BleScannerCompat.getScanner(context).startScan(scanWrapperCallback);
    }

    public boolean scanTheDevice(final Context context, final String str, final OnTheScanResult onTheScanResult) {
        this.a.removeCallbacksAndMessages("stop_token");
        if (!BluetoothUtils.isEnabledBluetooth(context)) {
            return false;
        }
        HandlerCompat.postDelayed(this.a, new Runnable() { // from class: com.oudmon.ble.base.scan.BleScannerHelper.2
            @Override // java.lang.Runnable
            public void run() {
                BleScannerHelper.this.stopScan(context);
                OnTheScanResult onTheScanResult2 = onTheScanResult;
                if (onTheScanResult2 != null) {
                    onTheScanResult2.onScanFailed(0);
                }
            }
        }, "stop_token", this.b);
        BleScannerCompat.getScanner(context).startScan(new ScanWrapperCallback() { // from class: com.oudmon.ble.base.scan.BleScannerHelper.3
            @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
            public void onBatchScanResults(List<ScanResult> list) {
                Iterator<ScanResult> it = list.iterator();
                while (it.hasNext()) {
                    BluetoothDevice device = it.next().getDevice();
                    if (device.getAddress().equalsIgnoreCase(str)) {
                        onTheScanResult.onResult(device);
                    }
                }
            }

            @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
            public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr, ScanResult scanResult) {
                if (bluetoothDevice.getAddress().equalsIgnoreCase(str)) {
                    onTheScanResult.onResult(bluetoothDevice);
                    XLog.i(bluetoothDevice.getAddress());
                }
            }

            @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
            public void onParsedData(BluetoothDevice bluetoothDevice, ScanRecord scanRecord) {
            }

            @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
            public void onScanFailed(int i) {
                onTheScanResult.onScanFailed(i);
                XLog.e("------------" + i);
            }

            @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
            public void onStart() {
                XLog.i("start");
            }

            @Override // com.oudmon.ble.base.scan.ScanWrapperCallback
            public void onStop() {
                XLog.i("stop");
                try {
                    Set<BluetoothDevice> bondedDevices = BluetoothAdapter.getDefaultAdapter().getBondedDevices();
                    if (bondedDevices.size() > 0) {
                        for (BluetoothDevice bluetoothDevice : bondedDevices) {
                            if (bluetoothDevice != null && bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null && bluetoothDevice.getAddress().equalsIgnoreCase(str)) {
                                onTheScanResult.onResult(bluetoothDevice);
                                XLog.i("系统绑定了手环");
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
        return true;
    }

    public void setScanFilter(List<String> list) {
        this.c = list;
    }

    public void setTimeOut(int i) {
        this.b = i;
    }

    public void stopScan(Context context) {
        this.a.removeCallbacksAndMessages("stop_token");
        if (BluetoothUtils.isEnabledBluetooth(context)) {
            BleScannerCompat.getScanner(context).stopScan();
        } else {
            BleScannerCompat.getScanner(context).c = false;
        }
    }
}
