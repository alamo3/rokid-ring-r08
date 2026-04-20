package com.oudmon.ble.base.bluetooth;

import android.annotation.SuppressLint;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.oudmon.ble.base.bluetooth.spp.MyBumblebeeCallback;
import com.oudmon.ble.base.bluetooth.spp.RtkMusicSpp;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.Constants;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener;
import com.oudmon.ble.base.communication.responseImpl.DeviceSportNotifyListener;
import com.oudmon.ble.base.communication.responseImpl.InnerCameraNotifyListener;
import com.oudmon.ble.base.communication.responseImpl.MusicCommandListener;
import com.oudmon.ble.base.communication.responseImpl.PackageLengthListener;
import com.oudmon.ble.base.request.BaseRequest;
import com.oudmon.ble.base.request.EnableNotifyRequest;
import com.oudmon.ble.base.request.LocalWriteRequest;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class BleOperateManager extends HandlerThread implements IBleListener {
    public static BleOperateManager s;
    public final Handler a;
    public Handler b;
    public final Object c;
    public boolean d;
    public final Context e;
    public ConcurrentHashMap f;
    public SparseArray g;
    public InnerCameraNotifyListener h;
    public OnGattEventCallback i;
    public String j;
    public DeviceNotifyListener k;
    public MyBumblebeeCallback l;
    public Application m;
    public FirmwareRunnable n;
    public DeviceSportNotifyListener o;
    public boolean p;
    public Runnable q;
    public Runnable r;

    public class FirmwareRunnable implements Runnable {
        public FirmwareRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BleOperateManager.this.runCommonCmd();
        }
    }

    private BleOperateManager(Context context) {
        super("DeviceOperateManager");
        this.a = new Handler(Looper.getMainLooper());
        this.c = new Object();
        this.d = false;
        this.f = new ConcurrentHashMap();
        this.g = new SparseArray();
        this.k = new DeviceNotifyListener();
        this.n = new FirmwareRunnable();
        this.o = new DeviceSportNotifyListener();
        this.q = new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleOperateManager.2
            @Override // java.lang.Runnable
            public void run() {
                XLog.i("---lock timeout---");
                BleOperateManager.this.d = true;
                BleOperateManager.this.notifyLock();
            }
        };
        this.r = new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleOperateManager.6
            @Override // java.lang.Runnable
            public void run() {
                BleOperateManager.this.d = true;
                BleOperateManager.this.notifyLock();
                EnableNotifyRequest enableNotifyRequest = new EnableNotifyRequest(Constants.a, Constants.b, new EnableNotifyRequest.ListenerCallback() { // from class: com.oudmon.ble.base.bluetooth.BleOperateManager.6.1
                    @Override // com.oudmon.ble.base.request.EnableNotifyRequest.ListenerCallback
                    public void enable(boolean z) {
                        XLog.i("enableUUID:" + z);
                        BleOperateManager.this.a.removeCallbacks(BleOperateManager.this.r);
                    }
                });
                enableNotifyRequest.setEnable(true);
                BleOperateManager unused = BleOperateManager.s;
                BleOperateManager.getInstance().execute(enableNotifyRequest);
            }
        };
        this.e = context;
        BleBaseControl.getInstance(context).setListener(this);
        this.h = new InnerCameraNotifyListener(context);
        this.g.put(29, new MusicCommandListener(context));
        this.g.put(2, this.h);
        this.g.put(47, new PackageLengthListener());
        this.g.put(115, this.k);
        this.g.put(120, this.o);
        start();
        this.b = new Handler(getLooper());
    }

    public static BleOperateManager getInstance(Application application) {
        if (s == null) {
            synchronized (BleOperateManager.class) {
                try {
                    if (s == null) {
                        s = new BleOperateManager(application);
                    }
                } finally {
                }
            }
        }
        return s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mySendBroadcast(Intent intent) {
        LocalBroadcastManager.getInstance(this.e).sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runCommonCmd() {
        CommandHandle.getInstance().execReadCmd(CommandHandle.getInstance().getReadHwRequest());
        CommandHandle.getInstance().execReadCmd(CommandHandle.getInstance().getReadFmRequest());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitUntilActionResponse() {
        while (!this.d) {
            try {
                this.c.wait();
            } catch (Exception e) {
                Log.e("DeviceOperateManager", "Sleeping interrupted", e);
                return;
            }
        }
    }

    public boolean addNotifyListener(int i, ICommandResponse iCommandResponse) {
        if (iCommandResponse == null) {
            return false;
        }
        this.g.put(i, iCommandResponse);
        return true;
    }

    public void addOutCameraListener(ICommandResponse iCommandResponse) {
        this.h.setOutRspIOdmOpResponse(iCommandResponse);
    }

    public void addOutDeviceListener(int i, ICommandResponse iCommandResponse) {
        this.k.setOutRspIOdmOpResponse(i, iCommandResponse);
    }

    public void addSportDeviceListener(int i, ICommandResponse iCommandResponse) {
        this.o.setOutRspIOdmOpResponse(i, iCommandResponse);
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleCharacteristicChanged(String str, String str2, byte[] bArr) {
        Intent intent = new Intent("com.swatchdevice.pro.characteristic_changed_qc");
        intent.putExtra("ADDRESS", str);
        intent.putExtra("CHARACTER_UUID", str2);
        intent.putExtra("VALUE", bArr);
        mySendBroadcast(intent);
        OnGattEventCallback onGattEventCallback = this.i;
        if (onGattEventCallback != null) {
            onGattEventCallback.onReceivedData(str2, bArr);
        }
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleCharacteristicNotification() {
        mySendBroadcast(new Intent("com.swatchdevice.pro.sdk.ble.characteristic_notification_qc"));
        notifyLock();
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleCharacteristicRead(String str, String str2, int i, byte[] bArr) {
        Intent intent = new Intent("com.swatchdevice.pro.sdk.ble.characteristic_read");
        intent.putExtra("ADDRESS", str);
        intent.putExtra("CHARACTER_UUID", str2);
        intent.putExtra("STATUS", i);
        intent.putExtra("VALUE", bArr);
        mySendBroadcast(intent);
        notifyLock();
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleCharacteristicWrite(String str, String str2, int i, byte[] bArr) {
        Intent intent = new Intent("com.swatchdevice.pro.characteristic_write_qc");
        intent.putExtra("ADDRESS", str);
        intent.putExtra("CHARACTER_UUID", str2);
        intent.putExtra("STATUS", i);
        intent.putExtra("DATA", bArr);
        mySendBroadcast(intent);
        notifyLock();
    }

    public void bleCreateBond() {
        BleBaseControl.getInstance().bleCreateBond();
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleGattConnected(BluetoothDevice bluetoothDevice) {
        Intent intent = new Intent("com.swatchdevice.pro.sdk.ble.gatt_connected");
        intent.putExtra("DEVICE", bluetoothDevice);
        intent.putExtra("ADDRESS", bluetoothDevice.getAddress());
        mySendBroadcast(intent);
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleGattDisconnect(BluetoothDevice bluetoothDevice) {
        Intent intent = new Intent("com.swatchdevice.pro.sdk.ble.gatt_disconnected");
        intent.putExtra("DEVICE", bluetoothDevice);
        intent.putExtra("ADDRESS", bluetoothDevice.getAddress());
        mySendBroadcast(intent);
        synchronized (this.c) {
            this.f.clear();
            notifyLock();
        }
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleNoCallback() {
        mySendBroadcast(new Intent("com.swatchdevice.pro.sdk.ble.BLE_NO_CALLBACK"));
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleServiceDiscovered(int i, String str) {
        XLog.i("---------bleServiceDiscovered address");
        enableUUID();
        this.a.postDelayed(new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleOperateManager.4
            @Override // java.lang.Runnable
            public void run() {
                BleOperateManager.this.runCommonCmd();
            }
        }, 500L);
        this.a.postDelayed(this.n, 1000L);
        this.a.postDelayed(this.n, 1500L);
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void bleStatus(int i, int i2) {
        Intent intent = new Intent("com.swatchdevice.pro.sdk.ble.BLE_STATUS");
        intent.putExtra("EXTRA_STATUS", i);
        intent.putExtra("EXTRA_BLE_NEW_STATE", i2);
        mySendBroadcast(intent);
    }

    public void classicBluetoothStartScan() {
        BleBaseControl.getInstance().classicBluetoothScan();
    }

    public void classicBluetoothStopScan() {
        BleBaseControl.getInstance().cancelScanBluetooth();
    }

    public void connectDirectly(String str) {
        BleBaseControl.getInstance().connect(str);
    }

    public void connectRtkSPP(BluetoothDevice bluetoothDevice) {
        RtkMusicSpp.getInstance().initModelClient();
    }

    public void connectWithScan(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.j)) {
            return;
        }
        BleBaseControl.getInstance().setmDeviceAddress(str);
        BleBaseControl.getInstance().setNeedReconnect(true);
        BleBaseControl.getInstance().reconnectOpeningUp();
    }

    public void createBondBlueTooth(BluetoothDevice bluetoothDevice) {
        BleBaseControl.getInstance().createBondBlueTooth(bluetoothDevice);
    }

    public void createBondBluetoothJieLi(BluetoothDevice bluetoothDevice) {
        BleBaseControl.getInstance().createBond(bluetoothDevice, 1);
    }

    @SuppressLint({"MissingPermission"})
    public void createBondBluetoothJieLiFailRepeat(BluetoothDevice bluetoothDevice) {
        try {
            bluetoothDevice.createBond();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void disconnect() {
        this.p = false;
        XLog.e("disconnect...");
        BleBaseControl.getInstance().disconnectDevice(BleBaseControl.getInstance().getmDeviceAddress());
    }

    public void disconnectRtkSPP() {
    }

    public void disconnectSpp() {
    }

    public void enableUUID() {
        this.a.removeCallbacks(this.r);
        this.a.postDelayed(this.r, 4000L);
        EnableNotifyRequest enableNotifyRequest = new EnableNotifyRequest(Constants.a, Constants.b, new EnableNotifyRequest.ListenerCallback() { // from class: com.oudmon.ble.base.bluetooth.BleOperateManager.5
            @Override // com.oudmon.ble.base.request.EnableNotifyRequest.ListenerCallback
            public void enable(boolean z) {
                XLog.i("enableUUID:" + z);
                BleOperateManager.this.a.removeCallbacks(BleOperateManager.this.r);
            }
        });
        enableNotifyRequest.setEnable(true);
        getInstance().execute(enableNotifyRequest);
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public boolean execute(final BaseRequest baseRequest) {
        if (!BluetoothUtils.isEnabledBluetooth(this.e)) {
            Log.e("DeviceOperateManager", "connectDirectly: 蓝牙未打开");
            return false;
        }
        if (!BleBaseControl.getInstance().ismIsConnected()) {
            return false;
        }
        if (baseRequest.a && !this.p) {
            return false;
        }
        this.b.postDelayed(this.q, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
        this.b.post(new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleOperateManager.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (BleOperateManager.this.c) {
                    try {
                        if (baseRequest.needInitCharacteristic()) {
                            BluetoothGattCharacteristic bluetoothGattCharacteristicFindTheGattCharacteristic = BleBaseControl.getInstance().findTheGattCharacteristic(baseRequest.getServiceUuid(), baseRequest.getCharUuid());
                            if (bluetoothGattCharacteristicFindTheGattCharacteristic == null) {
                                return;
                            }
                            if (!baseRequest.execute(BleBaseControl.getInstance().getGatt(BleBaseControl.getInstance().getmDeviceAddress()), bluetoothGattCharacteristicFindTheGattCharacteristic)) {
                                BleOperateManager.this.notifyLock();
                            }
                        } else {
                            boolean zExecute = baseRequest.execute(BleBaseControl.getInstance().getGatt(BleBaseControl.getInstance().getmDeviceAddress()), null);
                            XLog.i(Boolean.valueOf(zExecute));
                            if (!zExecute) {
                                BleOperateManager.this.notifyLock();
                            }
                        }
                        BleOperateManager.this.d = false;
                        if (BleBaseControl.getInstance().ismIsConnected()) {
                            BleOperateManager.this.waitUntilActionResponse();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        return true;
    }

    public ConcurrentHashMap<Integer, LocalWriteRequest> getLocalWriteRequestConcurrentHashMap() {
        return this.f;
    }

    public BluetoothDevice getMacSystemBond(String str) {
        Set<BluetoothDevice> bondedDevices = BluetoothAdapter.getDefaultAdapter().getBondedDevices();
        if (bondedDevices.size() <= 0) {
            return null;
        }
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (bluetoothDevice != null && bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null && !TextUtils.isEmpty(str) && str.equalsIgnoreCase(bluetoothDevice.getAddress())) {
                return bluetoothDevice;
            }
        }
        return null;
    }

    public SparseArray<ICommandResponse> getNotifySparseArray() {
        return this.g;
    }

    public String getReConnectMac() {
        return this.j;
    }

    public void init() {
        IntentFilter intentFilter = BleAction.getIntentFilter();
        LocalBroadcastManager.getInstance(this.e).registerReceiver(new QCBluetoothCallbackReceiver(), intentFilter);
        LocalBroadcastManager.getInstance(this.e).registerReceiver(new QCBluetoothCallbackCloneReceiver(), intentFilter);
        LocalBroadcastManager.getInstance(this.e).registerReceiver(new QCBluetoothCallbackBigDataCloneReceiver(), intentFilter);
    }

    public void initRTKSPP(Application application) {
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public boolean isConnected() {
        boolean zIsmIsConnected = BleBaseControl.getInstance().ismIsConnected();
        if (!zIsmIsConnected) {
            this.p = false;
        }
        return zIsmIsConnected;
    }

    public boolean isReady() {
        return this.p;
    }

    public void notifyLock() {
        this.b.removeCallbacks(this.q);
        synchronized (this.c) {
            this.d = true;
            this.c.notifyAll();
        }
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        notifyLock();
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        notifyLock();
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
        notifyLock();
    }

    public void registerSppCallback(MyBumblebeeCallback myBumblebeeCallback) {
        this.l = myBumblebeeCallback;
    }

    public void removeNotifyListener(int i) {
        this.g.delete(i);
    }

    public void removeOthersListener() {
        this.k.removeOtherCallbacks();
    }

    public void removeOutCameraListener() {
        this.h.setOutRspIOdmOpResponse(null);
    }

    public void removeOutDeviceListener(int i) {
        this.k.removeCallback(i);
    }

    public void removeSportDeviceListener(int i) {
        this.o.removeCallback(i);
    }

    public void removeSppCallback() {
        this.l = null;
    }

    public void setApplication(Application application) {
        this.m = application;
    }

    public void setBluetoothTurnOff(boolean z) {
        BleBaseControl.getInstance().setBluetoothTurnOff(z);
    }

    public void setCallback(OnGattEventCallback onGattEventCallback) {
        this.i = onGattEventCallback;
    }

    public void setMacNull() {
        BleBaseControl.getInstance().setmDeviceAddress(null);
    }

    public void setNeedConnect(boolean z) {
        BleBaseControl.getInstance().setNeedReconnect(z);
    }

    public void setReConnectMac(String str) {
        this.j = str;
    }

    public void setReady(boolean z) {
        this.a.removeCallbacks(this.n);
        if (this.p) {
            XLog.i("已经更新过版本号");
        } else {
            this.a.postDelayed(new Runnable() { // from class: com.oudmon.ble.base.bluetooth.BleOperateManager.3
                @Override // java.lang.Runnable
                public void run() {
                    Intent intent = new Intent("com.swatchdevice.pro.sdk.ble.service_discovered");
                    intent.putExtra("ADDRESS", BleBaseControl.getInstance().getmDeviceAddress());
                    BleOperateManager.this.mySendBroadcast(intent);
                }
            }, 2500L);
            this.p = z;
        }
    }

    public void setRtkBindTag(Boolean bool) {
        BleBaseControl.getInstance().setRtkBindTag(bool);
    }

    @Override // com.oudmon.ble.base.bluetooth.IBleListener
    public void startConnect() {
        mySendBroadcast(new Intent("com.swatchdevice.pro.sdk.ble.start_connect"));
    }

    public void unBindDevice() {
        setNeedConnect(false);
        disconnect();
        setMacNull();
    }

    public static BleOperateManager getInstance() {
        return s;
    }
}
