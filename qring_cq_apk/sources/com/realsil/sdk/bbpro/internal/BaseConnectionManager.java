package com.realsil.sdk.bbpro.internal;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.realsil.sdk.bbpro.BeeProParams;
import com.realsil.sdk.bbpro.BumblebeeCallback;
import com.realsil.sdk.bbpro.authentication.AuthenticationConfigure;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothGattPeripheral;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothPeripheral;
import com.realsil.sdk.bbpro.core.peripheral.BluetoothSppPeripheral;
import com.realsil.sdk.bbpro.core.peripheral.ConnectionParameters;
import com.realsil.sdk.bbpro.core.peripheral.Peripheral;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback;
import com.realsil.sdk.bbpro.core.peripheral.PeripheralManager;
import com.realsil.sdk.bbpro.core.protocol.CommandContract;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.CommandFactory;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.d.d;
import com.realsil.sdk.bbpro.equalizer.EqModelClient;
import com.realsil.sdk.bbpro.j.e;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.realsil.sdk.bbpro.profile.GetCfgSettingsReq;
import com.realsil.sdk.bbpro.profile.GetStatusReq;
import com.realsil.sdk.bbpro.profile.MmiReq;
import com.realsil.sdk.bbpro.profile.SetCfgSettingsReq;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import com.realsil.sdk.bbpro.vendor.VendorModelCallback;
import com.realsil.sdk.bbpro.vendor.VendorModelClient;
import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.bluetooth.BluetoothProfileManager;
import com.realsil.sdk.core.bluetooth.RtkBluetoothManager;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseConnectionManager {
    public static final int STATE_DATA_PREPARED = 264;
    public static final int STATE_DATA_SYNC_FAILED = 265;
    public static final int STATE_DATA_SYNC_MASK = 512;
    public static final int STATE_DATA_SYNC_PROCESSING = 513;
    public static final int STATE_DEVICE_CONNECTED = 263;
    public static final int STATE_DEVICE_CONNECTING = 261;
    public static final int STATE_DEVICE_DISCONNECTED = 260;
    public static final int STATE_DEVICE_DISCONNECTING = 262;
    public static final int STATE_IDLE_MASK = 256;
    public static final int STATE_INIT = 257;
    public static boolean p = true;
    public static boolean q = false;
    public static boolean r = false;
    public static BeeProParams s;
    public BluetoothAdapter a;
    public Object d;
    public String g;
    public BluetoothPeripheral h;
    public VendorModelClient i;
    public EqModelClient j;
    public ConcurrentHashMap k;

    @Keep
    protected Context mContext;
    public c n;
    public boolean b = false;
    public int c = 257;
    public boolean e = false;
    public List f = new CopyOnWriteArrayList();
    public final PeripheralCallback l = new a();
    public final VendorModelCallback m = new b();
    public boolean o = false;

    public class a extends PeripheralCallback {
        public a() {
        }

        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onAckReceive(Peripheral peripheral, AckPacket ackPacket) {
            super.onAckReceive(peripheral, ackPacket);
            BaseConnectionManager.this.processAckPacket(peripheral, ackPacket);
        }

        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onConnectionStateChanged(Peripheral peripheral, int i) {
            super.onConnectionStateChanged(peripheral, i);
            BaseConnectionManager.this.a(peripheral, i);
        }

        @Override // com.realsil.sdk.bbpro.core.peripheral.PeripheralCallback
        public void onDataReceive(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
            super.onDataReceive(peripheral, transportLayerPacket);
            BaseConnectionManager.this.processEventPacket(peripheral, transportLayerPacket);
        }
    }

    public class b extends VendorModelCallback {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
        @Override // com.realsil.sdk.bbpro.vendor.VendorModelCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onDeviceInfoChanged(int r2, com.realsil.sdk.bbpro.model.DeviceInfo r3) {
            /*
                r1 = this;
                super.onDeviceInfoChanged(r2, r3)
                r0 = 2
                if (r2 == r0) goto Le
                r0 = 58
                if (r2 == r0) goto Le
                switch(r2) {
                    case 11: goto Le;
                    case 12: goto Le;
                    case 13: goto Le;
                    default: goto Ld;
                }
            Ld:
                goto L13
            Le:
                com.realsil.sdk.bbpro.internal.BaseConnectionManager r0 = com.realsil.sdk.bbpro.internal.BaseConnectionManager.this
                r0.a()
            L13:
                com.realsil.sdk.bbpro.internal.BaseConnectionManager r0 = com.realsil.sdk.bbpro.internal.BaseConnectionManager.this
                r0.notifyDeviceInfoChanged(r3, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.bbpro.internal.BaseConnectionManager.b.onDeviceInfoChanged(int, com.realsil.sdk.bbpro.model.DeviceInfo):void");
        }

        @Override // com.realsil.sdk.bbpro.internal.ModelClientCallback
        public void onOperationComplete(int i, byte b) {
            super.onOperationComplete(i, b);
            if (i == 23) {
                if (b != 0) {
                    BaseConnectionManager.this.a();
                    return;
                }
                return;
            }
            if (i == 34) {
                if (b != 0) {
                    BaseConnectionManager.this.a();
                    return;
                }
                return;
            }
            switch (i) {
                case VendorConstants.Operation.SET_MMI /* 29 */:
                    if (b != 0) {
                        BaseConnectionManager.this.a();
                    }
                    break;
                case VendorConstants.Operation.GET_INFO_REQ /* 30 */:
                    if (b != 0) {
                        BaseConnectionManager.this.a();
                    }
                    break;
                case 31:
                    if (b != 0) {
                        BaseConnectionManager.this.a();
                    }
                    break;
            }
        }
    }

    public class c extends Thread {
        public c() {
        }

        public final boolean a() {
            if (BaseConnectionManager.this.isConnected()) {
                return true;
            }
            BaseConnectionManager.this.a(260, false);
            ZLogger.v("sync interrupted, because of connection disconnected");
            return false;
        }

        public final boolean b() {
            return a(new GetCfgSettingsReq.Builder((byte) 1).build().encode());
        }

        public final boolean c() {
            return a(CommandFactory.fromCommandIdWithParameters(12, new byte[]{1}));
        }

        public final boolean d() {
            return a(CommandFactory.fromCommandId(CommandContract.CMD_GET_PACKAGE_ID));
        }

        public final boolean e() {
            return a(new e.b().a(262).b(d.a()).a().encode());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            BaseConnectionManager.this.a(BaseConnectionManager.STATE_DATA_SYNC_PROCESSING, true);
            BaseConnectionManager.this.o = true;
            if (d() && e() && c()) {
                if (BaseConnectionManager.this.getChannelType() != 1 || b()) {
                    ZLogger.v(BaseConnectionManager.q, ">> no more data to sync");
                    DeviceInfo deviceInfo = BaseConnectionManager.this.getDeviceInfo();
                    if (BaseConnectionManager.p) {
                        ZLogger.v(deviceInfo.toString());
                    }
                    if (deviceInfo.isIcBindingSupported()) {
                        ZLogger.v(BaseConnectionManager.q, "auto start authentication");
                        BaseConnectionManager.this.getVendorClient().autoAuth();
                    }
                    BaseConnectionManager baseConnectionManager = BaseConnectionManager.this;
                    baseConnectionManager.o = false;
                    baseConnectionManager.a(BaseConnectionManager.STATE_DATA_PREPARED, true);
                }
            }
        }

        public /* synthetic */ c(BaseConnectionManager baseConnectionManager, a aVar) {
            this();
        }

        public final boolean a(Command command) {
            if (!a()) {
                BaseConnectionManager.this.o = false;
                return false;
            }
            BaseConnectionManager baseConnectionManager = BaseConnectionManager.this;
            baseConnectionManager.e = true;
            if (baseConnectionManager.sendVendorCommand(command).code == 0) {
                BaseConnectionManager.this.c();
                return true;
            }
            BaseConnectionManager baseConnectionManager2 = BaseConnectionManager.this;
            baseConnectionManager2.o = false;
            baseConnectionManager2.a(BaseConnectionManager.STATE_DATA_SYNC_FAILED, true);
            return false;
        }
    }

    public BaseConnectionManager(Context context, String str) {
        this.d = new Object();
        ZLogger.v(p, "create BaseConnectionManager:" + str);
        this.mContext = context;
        this.g = str;
        this.a = BluetoothAdapter.getDefaultAdapter();
        this.d = new Object();
        p = RtkCore.DEBUG;
        q = RtkCore.VDBG;
        if (RtkBluetoothManager.getInstance() == null) {
            RtkBluetoothManager.initial(context);
        }
        if (BluetoothProfileManager.getInstance() == null) {
            BluetoothProfileManager.initial(context);
        }
    }

    public static BeeProParams getBeeProParams() {
        if (s == null) {
            s = new BeeProParams();
        }
        return s;
    }

    public boolean addIgnoreAckEvent(int i) {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral == null) {
            return false;
        }
        bluetoothPeripheral.addIgnoreAckEvent(i);
        return true;
    }

    public void addManagerCallback(@NonNull BumblebeeCallback bumblebeeCallback) {
        if (this.f == null) {
            this.f = new CopyOnWriteArrayList();
        }
        if (!this.f.contains(bumblebeeCallback)) {
            this.f.add(bumblebeeCallback);
        }
        ZLogger.v(r, "mManagerCallback.size=" + this.f.size());
    }

    public void authentication(@NonNull AuthenticationConfigure authenticationConfigure) {
        getVendorClient().authentication(authenticationConfigure);
    }

    public final void b() {
        c cVar = this.n;
        if (cVar != null) {
            cVar.interrupt();
            this.n = null;
        }
        this.o = false;
    }

    public void c() {
        synchronized (this.d) {
            if (this.e) {
                try {
                    this.d.wait(DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
                } catch (InterruptedException e) {
                    ZLogger.w(e.toString());
                }
            }
        }
    }

    public BeeError changeDeviceName(byte b2, @NonNull String str) {
        return sendVendorCommand(new SetCfgSettingsReq.Builder(b2).cfgData(str.getBytes()).assembleDataLength(true).build().encode());
    }

    public BeeError changeRwsChannelSetting() {
        return sendMmiReq(Mmi.AU_MMI_RWS_SWITCH_CHANNEL);
    }

    public void clearDeviceInfo() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            String deviceAddress = bluetoothPeripheral.getDeviceAddress();
            if (this.k.containsKey(deviceAddress)) {
                this.k.put(deviceAddress, new DeviceInfo());
            }
        }
    }

    public void clearManagerCallback() {
        List list = this.f;
        if (list != null) {
            list.clear();
            this.f = null;
        }
    }

    public void destroy() {
        ZLogger.v(q, "destroy...");
        VendorModelClient vendorModelClient = this.i;
        if (vendorModelClient != null) {
            vendorModelClient.destroy();
            this.i = null;
        }
        EqModelClient eqModelClient = this.j;
        if (eqModelClient != null) {
            eqModelClient.destroy();
            this.j = null;
        }
        removePeripheral();
        clearManagerCallback();
        a(257, false);
        this.b = false;
    }

    public BeeError disconnect() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.disconnect();
        }
        ZLogger.v(p, String.format("peripheral(%s) not registered", this.g));
        return new BeeError(17);
    }

    public BeeError enterPairingMode() {
        return sendMmiReq((byte) 81);
    }

    public BeeError exitPairingMode() {
        return sendVendorCommand(new MmiReq.Builder((byte) 82).build().encode());
    }

    public int getChannelType() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.getChannelType();
        }
        return 1;
    }

    public int getCmdSetVersion() {
        return getDeviceInfo().getCmdSetVersion();
    }

    public int getConnectState() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.getConnectState();
        }
        ZLogger.v(p, String.format("peripheral(%s) not registered", this.g));
        return 0;
    }

    public BluetoothDevice getConnectedDevice() {
        return getConnectedDevice(1);
    }

    @Deprecated
    public BluetoothDevice getCurDevice() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            return a(bluetoothPeripheral.getDeviceAddress());
        }
        ZLogger.v(p, String.format("peripheral(%s) not registered", this.g));
        return null;
    }

    public String getDeviceAddress() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.getDeviceAddress();
        }
        ZLogger.v(p, String.format("peripheral(%s) not registered", this.g));
        return "";
    }

    public DeviceInfo getDeviceInfo() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            String deviceAddress = bluetoothPeripheral.getDeviceAddress();
            if (this.k.containsKey(deviceAddress)) {
                return (DeviceInfo) this.k.get(deviceAddress);
            }
        }
        return new DeviceInfo();
    }

    public EqModelClient getEqModelClient() {
        if (this.j == null) {
            this.j = com.realsil.sdk.bbpro.d.c.a().b(this.g);
        }
        return this.j;
    }

    public BeeError getLeAddr() {
        return sendVendorCommand(CommandFactory.fromCommandId(261));
    }

    @Deprecated
    public BeeError getName(byte b2) {
        return reqDeviceName(b2);
    }

    public BeeError getOtaDeviceInfo() {
        return sendVendorCommand(CommandFactory.fromCommandId(1536));
    }

    public int getState() {
        return this.c;
    }

    public BeeError getStatus(byte b2) {
        return sendVendorCommand(new GetStatusReq.Builder(b2).build().encode());
    }

    public VendorModelClient getVendorClient() {
        if (this.i == null) {
            VendorModelClient vendorModelClientB = com.realsil.sdk.bbpro.k.c.a().b(this.g);
            this.i = vendorModelClientB;
            vendorModelClientB.registerCallback(this.m);
        }
        return this.i;
    }

    public boolean initialize(BeeProParams beeProParams) {
        s = beeProParams;
        this.k = new ConcurrentHashMap();
        a(this.c, true);
        this.b = true;
        ZLogger.v(q, "initialize success");
        return true;
    }

    public boolean isConnected(String str) {
        BluetoothPeripheral peripheral = PeripheralManager.getInstance().getPeripheral(str);
        if (peripheral == null) {
            return false;
        }
        return peripheral.isConnected();
    }

    public boolean isConnectionStateChanged() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.isConnectionStateChanged();
        }
        ZLogger.v(p, String.format("peripheral(%s) not registered", this.g));
        return false;
    }

    public boolean isDeviceAuthenticationVerified() {
        return getVendorClient().isDeviceAuthenticationVerified();
    }

    public boolean isDisconnected() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            return bluetoothPeripheral.isDisConnected();
        }
        ZLogger.v(p, String.format("peripheral(%s) not registered", this.g));
        return false;
    }

    public void notifyDeviceInfoChanged(DeviceInfo deviceInfo, int i) {
        List list = this.f;
        if (list == null || list.isEmpty()) {
            ZLogger.v(r, "no callback registered");
            return;
        }
        if (q) {
            ZLogger.v(r, String.format(Locale.US, "notifyDeviceInfoChanged: indicator=0x%02X to %d subscribers", Integer.valueOf(i), Integer.valueOf(this.f.size())));
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((BumblebeeCallback) it.next()).onDeviceInfoChanged(deviceInfo, i);
        }
    }

    public BeeError powerOff() {
        return sendMmiReq(Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS);
    }

    public boolean processAckPacket(Peripheral peripheral, AckPacket ackPacket) {
        List list = this.f;
        if (list == null || list.isEmpty()) {
            ZLogger.v(r, "no callback registered");
            return false;
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((BumblebeeCallback) it.next()).onAckReceived(peripheral, ackPacket);
        }
        return false;
    }

    public boolean processEventPacket(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
        List list = this.f;
        if (list == null || list.isEmpty()) {
            if (!r) {
                return false;
            }
            ZLogger.v("no callback registered");
            return false;
        }
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((BumblebeeCallback) it.next()).onDataReceived(peripheral, transportLayerPacket);
        }
        return false;
    }

    public boolean registerModel(ModelClient modelClient) {
        if (modelClient == null) {
            ZLogger.w("model can not be null");
            return false;
        }
        modelClient.setup(this);
        return true;
    }

    public void registerPeripheralCallback(PeripheralCallback peripheralCallback) {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            bluetoothPeripheral.registerPeripheralCallback(peripheralCallback);
        }
    }

    public void registerVendorModelCallback(VendorModelCallback vendorModelCallback) {
        getVendorClient().registerCallback(vendorModelCallback);
    }

    public boolean removeIgnoreAckEvent(int i) {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral == null) {
            return false;
        }
        bluetoothPeripheral.removeIgnoreAckEvent(i);
        return true;
    }

    public void removeManagerCallback(BumblebeeCallback bumblebeeCallback) {
        List list = this.f;
        if (list != null) {
            list.remove(bumblebeeCallback);
            ZLogger.v(r, "mManagerCallback.size=" + this.f.size());
        }
    }

    public void removePeripheral() {
        ZLogger.v(q, "removePeripheral...");
        this.e = false;
        b();
        disconnect();
        PeripheralManager.getInstance().unregisterPeripheral(this.g);
        this.h = null;
    }

    @Deprecated
    public BeeError reqBrEdrName(byte b2) {
        return reqDeviceName((byte) 1);
    }

    public BeeError reqCapability() {
        return sendVendorPayload(CommandContract.reqCmdInfo((byte) 1));
    }

    public BeeError reqCmdSetVersion() {
        return sendVendorCommand(new e.b().a(262).b(d.a()).a().encode());
    }

    public BeeError reqDeviceName(byte b2) {
        return sendVendorCommand(new GetCfgSettingsReq.Builder(b2).build().encode());
    }

    @Deprecated
    public BeeError reqLeName() {
        return reqDeviceName((byte) 0);
    }

    public BeeError reqPackageId() {
        return sendVendorCommand(CommandFactory.fromCommandId(CommandContract.CMD_GET_PACKAGE_ID));
    }

    public BeeError sendATone(int i) {
        return sendVendorCommand(CommandFactory.fromCommandIdWithParameters(8, new byte[]{(byte) i}));
    }

    public BeeError sendAppReq(@NonNull AppReq appReq) {
        return getVendorClient().sendAppReq(appReq);
    }

    public BeeError sendMmiReq(byte b2) {
        return sendVendorCommand(new MmiReq.Builder(b2).build().encode());
    }

    @Deprecated
    public BeeError sendUserCommand(byte[] bArr) {
        return sendVendorPayload(bArr);
    }

    @Deprecated
    public BeeError sendVendorCommand(byte[] bArr) {
        return sendVendorCommand(new Command.Builder().writeType(2).payload(bArr).build());
    }

    public BeeError sendVendorPayload(byte[] bArr) {
        return sendVendorCommand(new Command.Builder().writeType(2).payload(bArr).build());
    }

    public void setupAuthenticationConfigure(@NonNull AuthenticationConfigure authenticationConfigure) {
        getVendorClient().setupAuthenticationConfigure(authenticationConfigure);
    }

    public int startConnect(@NonNull ConnectionParameters connectionParameters) {
        ZLogger.v(connectionParameters.toString());
        String deviceAddress = connectionParameters.getDeviceAddress();
        String str = this.g;
        if (str == null || !str.equalsIgnoreCase(deviceAddress)) {
            ZLogger.v(q, "device changed, clear vendor and eq client");
            this.i = null;
            this.j = null;
        }
        if (!this.k.containsKey(deviceAddress)) {
            this.k.put(deviceAddress, new DeviceInfo());
        }
        this.g = deviceAddress;
        BluetoothPeripheral bluetoothPeripheralRegisterPeripheral = PeripheralManager.getInstance().registerPeripheral(this.mContext, connectionParameters.getChannelType(), deviceAddress, connectionParameters.getPeripheralParameters(), this.l);
        this.h = bluetoothPeripheralRegisterPeripheral;
        if (bluetoothPeripheralRegisterPeripheral instanceof BluetoothSppPeripheral) {
            return ((BluetoothSppPeripheral) bluetoothPeripheralRegisterPeripheral).startConnect(connectionParameters.getSppTransportConnParams());
        }
        if (bluetoothPeripheralRegisterPeripheral instanceof BluetoothGattPeripheral) {
            return ((BluetoothGattPeripheral) bluetoothPeripheralRegisterPeripheral).startConnect(connectionParameters.getGattTransportConnParams());
        }
        ZLogger.w("not support this peripheral for channel:" + connectionParameters.getChannelType());
        return 1;
    }

    public synchronized boolean syncData() {
        try {
            if (this.c != 513 && !this.o) {
                ZLogger.v(q, "sync data ...");
                a aVar = null;
                try {
                    if (this.n == null) {
                        c cVar = new c(this, aVar);
                        this.n = cVar;
                        cVar.start();
                    } else {
                        ZLogger.v(q, "sync thread isAlive:" + this.n.isAlive());
                        if (this.n.isAlive()) {
                            ZLogger.v(p, "sync thread is already started");
                        } else {
                            ZLogger.v(q, "restart sync thread when it's dead");
                            this.n.start();
                        }
                    }
                } catch (Exception e) {
                    ZLogger.w(e.toString());
                    c cVar2 = new c(this, aVar);
                    this.n = cVar2;
                    cVar2.start();
                }
                return true;
            }
            ZLogger.v("already in syncing data");
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public BeeError toggleDspPassthrough() {
        return sendMmiReq(Mmi.AU_MMI_AUDIO_PASS_THROUGH);
    }

    public BeeError triggerBleAdvertising() {
        return sendMmiReq((byte) -96);
    }

    public void unregisterPeripheralCallback(PeripheralCallback peripheralCallback) {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral != null) {
            bluetoothPeripheral.unregisterPeripheralCallback(peripheralCallback);
        }
    }

    public void unregisterVendorModelCallback(VendorModelCallback vendorModelCallback) {
        VendorModelClient vendorModelClient = this.i;
        if (vendorModelClient != null) {
            vendorModelClient.unregisterCallback(vendorModelCallback);
        }
    }

    public final String a(int i) {
        if (i == 257) {
            return "STATE_INIT";
        }
        if (i == 513) {
            return "STATE_DATA_SYNC_PROCESSING";
        }
        switch (i) {
            case 260:
                return "STATE_DEVICE_DISCONNECTED";
            case 261:
                return "STATE_DEVICE_CONNECTING";
            case 262:
                return "STATE_DEVICE_DISCONNECTING";
            case 263:
                return "STATE_DEVICE_CONNECTED";
            case STATE_DATA_PREPARED /* 264 */:
                return "STATE_DATA_PREPARED";
            case STATE_DATA_SYNC_FAILED /* 265 */:
                return "STATE_DATA_SYNC_FAILED";
            default:
                return "";
        }
    }

    public BluetoothDevice getConnectedDevice(int i) {
        BluetoothDevice bluetoothDeviceA = a(getDeviceAddress());
        if (bluetoothDeviceA != null) {
            return bluetoothDeviceA;
        }
        List<BluetoothDevice> connectedDevices = PeripheralManager.getConnectedDevices(i, getBeeProParams().getTransport(), getBeeProParams().getUuid());
        if (connectedDevices.isEmpty()) {
            return null;
        }
        return connectedDevices.get(0);
    }

    public boolean isConnected() {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral == null) {
            ZLogger.v(p, String.format("peripheral(%s) not registered", this.g));
            return false;
        }
        return bluetoothPeripheral.isConnected();
    }

    public BeeError sendVendorCommand(Command command) {
        BluetoothPeripheral bluetoothPeripheral = this.h;
        if (bluetoothPeripheral == null) {
            ZLogger.v(p, String.format("peripheral(%s) not registered", this.g));
            return new BeeError(17);
        }
        return bluetoothPeripheral.sendVendorCommand(command);
    }

    public void a(int i, boolean z) {
        int i2 = this.c;
        if (i != i2) {
            ZLogger.d(p, String.format("state 0x%04X > 0x%04X(%s)", Integer.valueOf(i2), Integer.valueOf(i), a(i)));
            this.c = i;
        }
        if (z) {
            List list = this.f;
            if (list != null && !list.isEmpty()) {
                Iterator it = this.f.iterator();
                while (it.hasNext()) {
                    ((BumblebeeCallback) it.next()).onStateChanged(this.c);
                }
                return;
            }
            ZLogger.v(r, "no callback registered");
        }
    }

    public final void a(Peripheral peripheral, int i) {
        BluetoothPeripheral bluetoothPeripheral;
        ZLogger.v(p, String.format("notifyConnectionStateChanged:%s, state=%04X", peripheral.mDeviceAddress, Integer.valueOf(i)));
        if (i == 2) {
            if (peripheral.getPeripheralParameters().isConnectA2dp() && (bluetoothPeripheral = this.h) != null) {
                bluetoothPeripheral.autoConnectA2dp();
            }
            a(263, true);
            if (isConnectionStateChanged()) {
                if (peripheral.getPeripheralParameters().isSyncDataWhenConnected()) {
                    syncData();
                } else {
                    if (q) {
                        ZLogger.v(getDeviceInfo().toString());
                    }
                    a(STATE_DATA_PREPARED, true);
                }
            } else {
                ZLogger.v("connection state no changed");
                if (q) {
                    ZLogger.v(getDeviceInfo().toString());
                }
                a(STATE_DATA_PREPARED, false);
            }
        } else if (i == 0) {
            clearDeviceInfo();
            a(260, true);
            b();
        } else if (i == 3) {
            a(262, true);
        } else {
            a(261, true);
        }
        List list = this.f;
        if (list != null && list.size() > 0) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((BumblebeeCallback) it.next()).onConnectionStateChanged(peripheral, i);
            }
            return;
        }
        ZLogger.v(r, "no callback registered");
    }

    public final BluetoothDevice a(String str) {
        BluetoothAdapter bluetoothAdapter;
        if (TextUtils.isEmpty(str) || (bluetoothAdapter = this.a) == null) {
            return null;
        }
        try {
            return bluetoothAdapter.getRemoteDevice(str);
        } catch (Exception e) {
            ZLogger.w(e.toString());
            return null;
        }
    }

    public void a() {
        synchronized (this.d) {
            this.e = false;
            this.d.notifyAll();
        }
    }
}
