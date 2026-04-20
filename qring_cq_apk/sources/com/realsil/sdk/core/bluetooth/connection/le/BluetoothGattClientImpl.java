package com.realsil.sdk.core.bluetooth.connection.le;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.content.Context;
import androidx.annotation.NonNull;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BluetoothGattClientImpl extends BluetoothGattClient {
    public static final /* synthetic */ int t = 0;
    public final ThreadPoolExecutor n;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;
    public final Runnable r = new Runnable() { // from class: com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl.1
        @Override // java.lang.Runnable
        public void run() {
            ZLogger.v(((BluetoothClient) BluetoothGattClientImpl.this).DBG, "connection procedure started");
            BluetoothGattClientImpl bluetoothGattClientImpl = BluetoothGattClientImpl.this;
            bluetoothGattClientImpl.o = false;
            bluetoothGattClientImpl.d = true;
            bluetoothGattClientImpl.m = false;
            bluetoothGattClientImpl.q = false;
            bluetoothGattClientImpl.k = false;
            BluetoothDevice bluetoothDeviceA = bluetoothGattClientImpl.a(((BluetoothClient) bluetoothGattClientImpl).mDeviceAddress);
            if (BluetoothGattClientImpl.this.mGattConnParams.isCreateBond()) {
                if (BluetoothGattClientImpl.this.getBondState() != 12) {
                    BluetoothGattClientImpl bluetoothGattClientImpl2 = BluetoothGattClientImpl.this;
                    bluetoothGattClientImpl2.a(bluetoothDeviceA, bluetoothGattClientImpl2.mGattConnParams.getBondTransport());
                }
                if (!BluetoothClient.a(bluetoothDeviceA)) {
                    ZLogger.v(((BluetoothClient) BluetoothGattClientImpl.this).DBG, "device(" + BluetoothHelper.formatAddress(((BluetoothClient) BluetoothGattClientImpl.this).mDeviceAddress, true) + ") bond failed");
                }
            }
            if (BluetoothGattClientImpl.this.mGattConnParams.isA2dpEnabled() && BluetoothClient.a(bluetoothDeviceA)) {
                BluetoothGattClientImpl.this.a();
            }
            if (BluetoothGattClientImpl.this.mGattConnParams.isHfpEnabled() && BluetoothClient.a(bluetoothDeviceA)) {
                BluetoothGattClientImpl.this.b();
            }
            BluetoothGattClientImpl bluetoothGattClientImpl3 = BluetoothGattClientImpl.this;
            if (!bluetoothGattClientImpl3.d) {
                BluetoothGattClientImpl.a(bluetoothGattClientImpl3, 1);
                return;
            }
            bluetoothGattClientImpl3.updateConnectionState(1);
            int i = 0;
            do {
                boolean z = i == BluetoothGattClientImpl.this.mGattConnParams.getReconnectTimes();
                boolean z2 = ((BluetoothClient) BluetoothGattClientImpl.this).DBG;
                Locale locale = Locale.US;
                ZLogger.d(z2, "connect to " + BluetoothHelper.formatAddress(((BluetoothClient) BluetoothGattClientImpl.this).mDeviceAddress, true) + " , times=" + i + "/" + z);
                i++;
                boolean zD = BluetoothGattClientImpl.d(BluetoothGattClientImpl.this);
                int i2 = !zD ? 8 : 0;
                ZLogger.v(((BluetoothClient) BluetoothGattClientImpl.this).VDBG, "establishConnection.ret=" + zD + ",statusCode=" + i2);
                if (zD) {
                    break;
                }
                BluetoothGattClientImpl.f(BluetoothGattClientImpl.this);
                if (z) {
                    BluetoothGattClientImpl.a(BluetoothGattClientImpl.this, i2);
                    return;
                }
            } while (BluetoothGattClientImpl.this.d);
            if (!BluetoothGattClientImpl.this.isConnected()) {
                BluetoothGattClientImpl.a(BluetoothGattClientImpl.this, 2);
                return;
            }
            int iG = BluetoothGattClientImpl.g(BluetoothGattClientImpl.this);
            if (iG != 0) {
                BluetoothGattClientImpl.a(BluetoothGattClientImpl.this, iG);
                return;
            }
            BluetoothGattClientImpl bluetoothGattClientImpl4 = BluetoothGattClientImpl.this;
            bluetoothGattClientImpl4.processServices(bluetoothGattClientImpl4.mBluetoothGatt);
            if (BluetoothGattClientImpl.this.mGattConnParams.isRequestMtuEnabled()) {
                BluetoothGattClientImpl bluetoothGattClientImpl5 = BluetoothGattClientImpl.this;
                if (!bluetoothGattClientImpl5.d) {
                    BluetoothGattClientImpl.a(bluetoothGattClientImpl5, 1);
                    return;
                }
                BluetoothGattClientImpl.h(bluetoothGattClientImpl5);
            } else {
                BluetoothGattClientImpl bluetoothGattClientImpl6 = BluetoothGattClientImpl.this;
                bluetoothGattClientImpl6.e = bluetoothGattClientImpl6.mGattConnParams.getDefaultMtuSize();
                BluetoothGattClientImpl bluetoothGattClientImpl7 = BluetoothGattClientImpl.this;
                bluetoothGattClientImpl7.f.setTxMtu(bluetoothGattClientImpl7.mGattConnParams.getDefaultMtuSize());
            }
            if (BluetoothGattClientImpl.this.mGattConnParams.isPhyEnabled()) {
                BluetoothGattClientImpl bluetoothGattClientImpl8 = BluetoothGattClientImpl.this;
                if (!bluetoothGattClientImpl8.d) {
                    BluetoothGattClientImpl.a(bluetoothGattClientImpl8, 1);
                    return;
                } else if (BluetoothGattClientImpl.b(bluetoothGattClientImpl8, bluetoothGattClientImpl8.mGattConnParams.phyLevel)) {
                    BluetoothGattClientImpl.i(BluetoothGattClientImpl.this);
                }
            }
            BluetoothGattClientImpl bluetoothGattClientImpl9 = BluetoothGattClientImpl.this;
            if (!bluetoothGattClientImpl9.d) {
                BluetoothGattClientImpl.a(bluetoothGattClientImpl9, 1);
                return;
            }
            boolean zEnableCccd = bluetoothGattClientImpl9.enableCccd();
            if (!BluetoothGattClientImpl.this.mGattConnParams.ignoreEnableNotificationResponse() && !zEnableCccd) {
                BluetoothGattClientImpl.f(BluetoothGattClientImpl.this);
                BluetoothGattClientImpl.a(BluetoothGattClientImpl.this, 5);
                return;
            }
            BluetoothGattClientImpl bluetoothGattClientImpl10 = BluetoothGattClientImpl.this;
            if (!bluetoothGattClientImpl10.d) {
                BluetoothGattClientImpl.a(bluetoothGattClientImpl10, 1);
            } else {
                bluetoothGattClientImpl10.processConnectionTask();
                BluetoothGattClientImpl.a(BluetoothGattClientImpl.this, 0);
            }
        }
    };
    public final BluetoothGattCallbackCompat s = new BluetoothGattCallbackCompat() { // from class: com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl.2
        public final void a() {
            BluetoothGattClientImpl.this.mBluetoothGatt = null;
            StringBuilder sb = new StringBuilder("onConnectionLostOrFailed.connectionProcedureStarted=");
            BluetoothGattClientImpl bluetoothGattClientImpl = BluetoothGattClientImpl.this;
            int i = BluetoothGattClientImpl.t;
            sb.append(bluetoothGattClientImpl.d);
            ZLogger.v(sb.toString());
            BluetoothGattClientImpl bluetoothGattClientImpl2 = BluetoothGattClientImpl.this;
            if (!bluetoothGattClientImpl2.d) {
                bluetoothGattClientImpl2.updateConnectionState(0);
                return;
            }
            bluetoothGattClientImpl2.p = false;
            if (!bluetoothGattClientImpl2.o) {
                bluetoothGattClientImpl2.closeGatt();
            }
            BluetoothGattClientImpl.this.notifyConnLock();
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onCharacteristicChanged(@NonNull BluetoothGatt bluetoothGatt, @NonNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NonNull byte[] bArr) {
            super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
            BluetoothGattClientImpl.this.processCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onCharacteristicRead(@NonNull BluetoothGatt bluetoothGatt, @NonNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NonNull byte[] bArr, int i) {
            super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, bArr, i);
            BluetoothGattClientImpl.this.processCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, bArr, i);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
            BluetoothGattClientImpl.this.processCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            if (i != 0) {
                a();
                return;
            }
            if (i2 != 2) {
                if (i2 == 0) {
                    a();
                }
            } else {
                BluetoothGattClientImpl bluetoothGattClientImpl = BluetoothGattClientImpl.this;
                bluetoothGattClientImpl.mBluetoothGatt = bluetoothGatt;
                bluetoothGattClientImpl.p = true;
                if (bluetoothGattClientImpl.d) {
                    bluetoothGattClientImpl.notifyConnLockWithState(1);
                }
            }
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i, int i2, int i3, int i4) {
            super.onConnectionUpdated(bluetoothGatt, i, i2, i3, i4);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onDescriptorRead(@NonNull BluetoothGatt bluetoothGatt, @NonNull BluetoothGattDescriptor bluetoothGattDescriptor, int i, @NonNull byte[] bArr) {
            super.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i, bArr);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            BluetoothGattClientImpl.this.processDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
            super.onMtuChanged(bluetoothGatt, i, i2);
            BluetoothGattClientImpl bluetoothGattClientImpl = BluetoothGattClientImpl.this;
            int i3 = BluetoothGattClientImpl.t;
            synchronized (bluetoothGattClientImpl.h) {
                try {
                    if (i2 == 0) {
                        BluetoothGattClientImpl bluetoothGattClientImpl2 = BluetoothGattClientImpl.this;
                        int i4 = i - 3;
                        bluetoothGattClientImpl2.e = i4;
                        bluetoothGattClientImpl2.f.setTxMtu(i4);
                        BluetoothGattClientImpl.this.q = true;
                    } else {
                        BluetoothGattClientImpl.this.q = false;
                    }
                    BluetoothGattClientImpl bluetoothGattClientImpl3 = BluetoothGattClientImpl.this;
                    if (bluetoothGattClientImpl3.l == 3) {
                        try {
                            bluetoothGattClientImpl3.h.notifyAll();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onPhyRead(BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
            super.onPhyRead(bluetoothGatt, i, i2, i3);
            if (i3 == 0) {
                BluetoothGattClientImpl bluetoothGattClientImpl = BluetoothGattClientImpl.this;
                int i4 = BluetoothGattClientImpl.t;
                bluetoothGattClientImpl.f.setPhy(i, i2);
            }
            BluetoothGattClientImpl.this.notifyConnLockWithState(5);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
            super.onPhyUpdate(bluetoothGatt, i, i2, i3);
            if (i3 == 0) {
                BluetoothGattClientImpl bluetoothGattClientImpl = BluetoothGattClientImpl.this;
                int i4 = BluetoothGattClientImpl.t;
                bluetoothGattClientImpl.f.setPhy(i, i2);
            }
            BluetoothGattClientImpl.this.notifyConnLockWithState(4);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
            super.onReadRemoteRssi(bluetoothGatt, i, i2);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i) {
            super.onReliableWriteCompleted(bluetoothGatt, i);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onServiceChanged(@NonNull BluetoothGatt bluetoothGatt) {
            super.onServiceChanged(bluetoothGatt);
        }

        @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattCallbackCompat
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            if (i == 0 && ((BluetoothClient) BluetoothGattClientImpl.this).DBG) {
                ZLogger.v(BluetoothHelper.dumpBluetoothGattService(bluetoothGatt));
            }
            BluetoothGattClientImpl bluetoothGattClientImpl = BluetoothGattClientImpl.this;
            int i2 = BluetoothGattClientImpl.t;
            synchronized (bluetoothGattClientImpl.h) {
                BluetoothGattClientImpl bluetoothGattClientImpl2 = BluetoothGattClientImpl.this;
                bluetoothGattClientImpl2.m = i == 0;
                if (bluetoothGattClientImpl2.l == 2) {
                    try {
                        bluetoothGattClientImpl2.h.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    };

    public BluetoothGattClientImpl(Context context, BluetoothGattClientCallback bluetoothGattClientCallback) {
        this.mContext = context;
        this.mCallback = bluetoothGattClientCallback;
        c();
        this.n = new ThreadPoolExecutor(10, 10, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.AbortPolicy());
    }

    public static boolean d(BluetoothGattClientImpl bluetoothGattClientImpl) {
        bluetoothGattClientImpl.p = false;
        bluetoothGattClientImpl.l = 1;
        ZLogger.v(bluetoothGattClientImpl.DBG, "establishConnection.connectionEstablished=" + bluetoothGattClientImpl.p);
        boolean zConnect = bluetoothGattClientImpl.mGlobalGatt.connect(bluetoothGattClientImpl.mDeviceAddress, bluetoothGattClientImpl.mGattConnParams.getConnectionTransport(), bluetoothGattClientImpl.s);
        if (zConnect) {
            if (!bluetoothGattClientImpl.p || bluetoothGattClientImpl.mBluetoothGatt == null) {
                bluetoothGattClientImpl.a(30000L);
                if (!bluetoothGattClientImpl.p) {
                    zConnect = false;
                }
            }
            bluetoothGattClientImpl.p = bluetoothGattClientImpl.isConnected();
            ZLogger.v(bluetoothGattClientImpl.DBG, "connectionEstablished=" + bluetoothGattClientImpl.p);
        } else {
            ZLogger.w("establish connection failed");
        }
        bluetoothGattClientImpl.l = 0;
        return zConnect;
    }

    public static void f(BluetoothGattClientImpl bluetoothGattClientImpl) {
        bluetoothGattClientImpl.o = true;
        if (bluetoothGattClientImpl.isConnected()) {
            bluetoothGattClientImpl.disconnect();
            ZLogger.v(bluetoothGattClientImpl.TVDBG, "disconnectAndCheckState.wait connection disconnect");
            bluetoothGattClientImpl.a(10000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int g(com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl r4) {
        /*
            android.bluetooth.BluetoothGatt r0 = r4.mBluetoothGatt
            if (r0 != 0) goto Le
            boolean r4 = r4.DBG
            java.lang.String r0 = "device disconnected"
            com.realsil.sdk.core.logger.ZLogger.v(r4, r0)
            r4 = 9
            return r4
        Le:
            boolean r0 = r4.DBG
            java.lang.String r1 = "discoverServices ..."
            com.realsil.sdk.core.logger.ZLogger.v(r0, r1)
            r0 = 2
            r4.l = r0
            android.bluetooth.BluetoothGatt r0 = r4.mBluetoothGatt
            boolean r0 = r0.discoverServices()
            r1 = 0
            if (r0 == 0) goto L37
            boolean r0 = r4.m
            if (r0 != 0) goto L35
            r2 = 15000(0x3a98, double:7.411E-320)
            r4.a(r2)
            boolean r0 = r4.m
            if (r0 != 0) goto L35
            java.lang.String r0 = "discover Services timeout"
            com.realsil.sdk.core.logger.ZLogger.w(r0)
            r0 = 4
            goto L3d
        L35:
            r0 = r1
            goto L3d
        L37:
            java.lang.String r0 = "discoverServices failed"
            com.realsil.sdk.core.logger.ZLogger.w(r0)
            r0 = 3
        L3d:
            r4.l = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl.g(com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClientImpl):int");
    }

    public static void h(BluetoothGattClientImpl bluetoothGattClientImpl) {
        BluetoothGatt bluetoothGatt = bluetoothGattClientImpl.mBluetoothGatt;
        if (bluetoothGatt == null) {
            ZLogger.v(bluetoothGattClientImpl.DBG, "device disconnected");
            return;
        }
        bluetoothGattClientImpl.q = false;
        bluetoothGattClientImpl.l = 3;
        if (!bluetoothGatt.requestMtu(256)) {
            ZLogger.w("requestMtu failed");
        } else if (!bluetoothGattClientImpl.q) {
            bluetoothGattClientImpl.a(10000L);
            if (!bluetoothGattClientImpl.q) {
                ZLogger.w("requestMtu timeout");
            }
        }
        bluetoothGattClientImpl.l = 0;
    }

    public static void i(BluetoothGattClientImpl bluetoothGattClientImpl) {
        if (bluetoothGattClientImpl.mBluetoothGatt == null) {
            ZLogger.v(bluetoothGattClientImpl.DBG, "device disconnected");
            return;
        }
        bluetoothGattClientImpl.l = 5;
        ZLogger.v(bluetoothGattClientImpl.DBG, "readPhy...");
        bluetoothGattClientImpl.mBluetoothGatt.readPhy();
        if (bluetoothGattClientImpl.l == 5) {
            bluetoothGattClientImpl.a(10000L);
        }
    }

    public void closeGatt() {
        if (isConnected()) {
            disconnect();
        }
        this.mGlobalGatt.close(this.mDeviceAddress);
    }

    public boolean connect(GattConnParams gattConnParams) {
        if (gattConnParams == null) {
            ZLogger.w("connectParams can not be null");
            return false;
        }
        if (gattConnParams.getAddress() == null) {
            ZLogger.w("address is null");
            return false;
        }
        if (this.d) {
            ZLogger.v(this.VDBG, "connection procedure already started");
            return true;
        }
        if (this.DBG) {
            ZLogger.d(gattConnParams.toString());
        }
        this.mGattConnParams = gattConnParams;
        this.mDeviceAddress = gattConnParams.getAddress();
        this.n.execute(this.r);
        return true;
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClient, com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public void destroy() {
        super.destroy();
        this.o = true;
        closeGatt();
        ThreadPoolExecutor threadPoolExecutor = this.n;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.BluetoothGattClient, com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public void disconnect() {
        super.disconnect();
        this.mGlobalGatt.disconnect(this.mDeviceAddress);
        this.n.remove(this.r);
    }

    public boolean enableCccd() {
        ZLogger.v(this.DBG, "enable notification");
        return true;
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.BluetoothClient
    public void processBondStateChanged(BluetoothDevice bluetoothDevice, int i) {
        if (b(bluetoothDevice.getAddress())) {
            ZLogger.v(this.TVDBG, "bonded device(" + BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ") not match with current device(" + BluetoothHelper.formatAddress(this.mDeviceAddress, true) + ")");
            return;
        }
        this.mBondState = i;
        if (i == 10) {
            if (this.c == 5) {
                notifyConnLock();
            }
        } else if (i == 12 && this.c == 5) {
            notifyConnLock();
        }
    }

    public void processCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, @NonNull byte[] bArr) {
    }

    public void processCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, @NonNull byte[] bArr, int i) {
    }

    public void processCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
    }

    public boolean processConnectionTask() {
        return true;
    }

    public void processDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        notifyCccdEnabled(i == 0);
    }

    public boolean processServices(BluetoothGatt bluetoothGatt) {
        return true;
    }

    public boolean writeCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        if (bluetoothGattCharacteristic == null) {
            if (this.DBG) {
                ZLogger.w("mTXCharacteristic == null.");
            }
            return false;
        }
        if (isConnected()) {
            this.mGlobalGatt.writeCharacteristic(this.mDeviceAddress, bluetoothGattCharacteristic, bArr);
            return true;
        }
        if (this.DBG) {
            ZLogger.w("disconnect.");
        }
        return false;
    }

    public static void a(BluetoothGattClientImpl bluetoothGattClientImpl, int i) {
        ZLogger.v(bluetoothGattClientImpl.VDBG, "connection procedure complete:" + i);
        if (bluetoothGattClientImpl.isConnected()) {
            bluetoothGattClientImpl.updateConnectionState(2, i);
        } else {
            bluetoothGattClientImpl.updateConnectionState(0, i);
        }
        bluetoothGattClientImpl.d = false;
    }

    public static boolean b(BluetoothGattClientImpl bluetoothGattClientImpl, int i) {
        if (bluetoothGattClientImpl.mBluetoothGatt == null) {
            ZLogger.v(bluetoothGattClientImpl.DBG, "device disconnected");
            return false;
        }
        bluetoothGattClientImpl.l = 4;
        ZLogger.v(bluetoothGattClientImpl.DBG, "setPreferredPhy:" + i);
        if (i == 0) {
            bluetoothGattClientImpl.mBluetoothGatt.setPreferredPhy(1, 1, 0);
        } else if (i == 1) {
            bluetoothGattClientImpl.mBluetoothGatt.setPreferredPhy(2, 2, 0);
        } else if (i == 2) {
            bluetoothGattClientImpl.mBluetoothGatt.setPreferredPhy(4, 4, 1);
        } else if (i != 3) {
            bluetoothGattClientImpl.mBluetoothGatt.setPreferredPhy(2, 2, 0);
        } else {
            bluetoothGattClientImpl.mBluetoothGatt.setPreferredPhy(4, 4, 2);
        }
        if (bluetoothGattClientImpl.l == 4) {
            bluetoothGattClientImpl.a(10000L);
        }
        return true;
    }
}
