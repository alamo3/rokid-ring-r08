package com.realsil.sdk.bbpro.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.realsil.sdk.bbpro.BumblebeeCallback;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.peripheral.Peripheral;
import com.realsil.sdk.bbpro.core.protocol.Contract;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import com.realsil.sdk.bbpro.internal.ModelClientCallback;
import com.realsil.sdk.bbpro.model.DeviceInfo;
import com.realsil.sdk.bbpro.profile.AppReq;
import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.bluetooth.compat.BluetoothUuidCompat;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ModelClient<MCB extends ModelClientCallback> {
    public static boolean DBG = true;
    public static final int STATUS_SUCCESS = 0;
    public static boolean TDBG = false;
    public static boolean VDBG = false;
    public BaseConnectionManager a;
    public ThreadPoolExecutor b;
    public ConcurrentMap c;
    public final BumblebeeCallback d;
    public String deviceAddress;
    public List<MCB> mCallbacks;
    public Context mContext;
    public static final UUID UUID_QUERY_LISTENING_MODE_INFO = BluetoothUuidCompat.fromShortValue(256);
    public static final UUID UUID_TTS_REGISTER_MODEL = BluetoothUuidCompat.fromShortValue(257);
    public static final UUID UUID_EQ_QUERY_BASIC_INFO = BluetoothUuidCompat.fromShortValue(Contract.CMD_SET_VERSION.V1_2);
    public static final UUID UUID_QUERY_BUD_INFO = BluetoothUuidCompat.fromShortValue(Contract.CMD_SET_VERSION.V1_3);
    public static final UUID UUID_IC_AUTHENTICATION = BluetoothUuidCompat.fromShortValue(260);

    public class a extends BumblebeeCallback {
        public a() {
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onAckReceived(Peripheral peripheral, AckPacket ackPacket) {
            super.onAckReceived(peripheral, ackPacket);
            ModelClient.this.processAckPacket(ackPacket);
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onConnectionStateChanged(Peripheral peripheral, int i) {
            super.onConnectionStateChanged(peripheral, i);
            ModelClient.this.processConnectionStateChanged(peripheral.getDeviceAddress(), i);
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onDataReceived(Peripheral peripheral, TransportLayerPacket transportLayerPacket) {
            super.onDataReceived(peripheral, transportLayerPacket);
            ModelClient.this.processEventPacket(transportLayerPacket);
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onDeviceInfoChanged(DeviceInfo deviceInfo, int i) {
            super.onDeviceInfoChanged(deviceInfo, i);
            ModelClient.this.processDeviceInfoChanged(deviceInfo, i);
        }

        @Override // com.realsil.sdk.bbpro.BumblebeeCallback
        public void onStateChanged(int i) {
            super.onStateChanged(i);
            ModelClient.this.notifyStateChanged(i);
            if (i == 264) {
                ModelClient.this.registerModel();
            }
        }
    }

    @Deprecated
    public ModelClient(Context context) {
        this(context, "");
    }

    public final void a(UserTask userTask) {
        if (this.c == null) {
            this.c = new ConcurrentHashMap();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.get(Integer.valueOf(userTask.getOpcode()));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
        }
        if (!copyOnWriteArrayList.contains(userTask)) {
            copyOnWriteArrayList.add(userTask);
        }
        ZLogger.v(VDBG, String.format(Locale.US, "contains %d sub tasks", Integer.valueOf(copyOnWriteArrayList.size())));
        this.c.put(Integer.valueOf(userTask.getOpcode()), copyOnWriteArrayList);
    }

    public boolean addIgnoreAckEvent(int i) {
        BaseConnectionManager baseConnectionManager = this.a;
        if (baseConnectionManager == null) {
            return false;
        }
        baseConnectionManager.addIgnoreAckEvent(i);
        return true;
    }

    public void close() {
        ZLogger.v(VDBG, "close model");
        List<MCB> list = this.mCallbacks;
        if (list != null) {
            list.clear();
            this.mCallbacks = null;
        }
        BaseConnectionManager baseConnectionManager = this.a;
        if (baseConnectionManager != null) {
            baseConnectionManager.removeManagerCallback(this.d);
        }
    }

    public void destroy() {
        close();
        ThreadPoolExecutor threadPoolExecutor = this.b;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
    }

    public BeeError execute(UserTask userTask) {
        if (this.b == null) {
            return new BeeError(48, "Executor has not been initialized");
        }
        if (userTask == null) {
            return new BeeError(48, "task can not be null");
        }
        a(userTask);
        this.b.execute(userTask);
        return new BeeError(0);
    }

    public int getChannelType() {
        BaseConnectionManager baseConnectionManager = this.a;
        if (baseConnectionManager == null) {
            return 1;
        }
        return baseConnectionManager.getChannelType();
    }

    public int getCmdSetVersion() {
        BaseConnectionManager baseConnectionManager = this.a;
        if (baseConnectionManager == null) {
            return 0;
        }
        return baseConnectionManager.getCmdSetVersion();
    }

    public BaseConnectionManager getConnectionManager() {
        return this.a;
    }

    public UserTask getUserTask(int i, UUID uuid) {
        List<UserTask> list = (List) this.c.get(Integer.valueOf(i));
        if (list != null && !list.isEmpty()) {
            for (UserTask userTask : list) {
                if (uuid.equals(userTask.getUuid())) {
                    return userTask;
                }
            }
        }
        return null;
    }

    public List<UserTask> getUserTasks(int i) {
        return (List) this.c.get(Integer.valueOf(i));
    }

    @Deprecated
    public BaseConnectionManager getVendorClient() {
        return this.a;
    }

    @Deprecated
    public int getVendorCmd() {
        return 0;
    }

    public DeviceInfo getVendorDeviceInfo() {
        BaseConnectionManager baseConnectionManager = this.a;
        if (baseConnectionManager == null) {
            return null;
        }
        return baseConnectionManager.getDeviceInfo();
    }

    @Deprecated
    public int getVendorEvent() {
        return 0;
    }

    public void notifyModelRegistered() {
        List<MCB> list = this.mCallbacks;
        if (list == null || list.isEmpty()) {
            ZLogger.v(VDBG, "no callback registered");
            return;
        }
        Iterator<MCB> it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onModelClientRegistered();
        }
    }

    public void notifyOperationComplete(int i, byte b) {
        List<MCB> list = this.mCallbacks;
        if (list == null || list.isEmpty()) {
            if (TDBG) {
                ZLogger.v("no callback registered");
            }
        } else {
            Iterator<MCB> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onOperationComplete(i, b);
            }
        }
    }

    public void notifyStateChanged(int i) {
        List<MCB> list = this.mCallbacks;
        if (list == null || list.isEmpty()) {
            if (TDBG) {
                ZLogger.v("no callback registered");
            }
        } else {
            Iterator<MCB> it = this.mCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onStateChanged(i);
            }
        }
    }

    public boolean processAckPacket(AckPacket ackPacket) {
        return false;
    }

    public void processConnectionStateChanged(String str, int i) {
    }

    public void processDeviceInfoChanged(DeviceInfo deviceInfo, int i) {
    }

    @Deprecated
    public boolean processEvent(byte[] bArr) {
        return false;
    }

    public boolean processEventPacket(TransportLayerPacket transportLayerPacket) {
        return false;
    }

    public boolean processStatusReport(byte b, byte[] bArr) {
        return false;
    }

    public void registerCallback(MCB mcb) {
        if (mcb == null) {
            return;
        }
        if (this.mCallbacks == null) {
            this.mCallbacks = new CopyOnWriteArrayList();
        }
        if (!this.mCallbacks.contains(mcb)) {
            this.mCallbacks.add(mcb);
        }
        ZLogger.v(VDBG, "mCallbacks.size=" + this.mCallbacks.size());
    }

    public BeeError registerModel() {
        return new BeeError(0);
    }

    public boolean removeIgnoreAckEvent(int i) {
        BaseConnectionManager baseConnectionManager = this.a;
        if (baseConnectionManager == null) {
            return false;
        }
        baseConnectionManager.removeIgnoreAckEvent(i);
        return true;
    }

    public void removeTask(@NonNull UserTask userTask) {
        userTask.stopSubTask();
        if (this.c == null) {
            this.c = new ConcurrentHashMap();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.c.get(Integer.valueOf(userTask.getOpcode()));
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(userTask);
            this.c.put(Integer.valueOf(userTask.getOpcode()), copyOnWriteArrayList);
        }
    }

    public BeeError sendAppReq(@NonNull AppReq appReq) {
        if (VDBG) {
            ZLogger.v(appReq.toString());
        }
        return this.a.sendVendorCommand(appReq.encode(getCmdSetVersion()));
    }

    public BeeError sendVendorCommand(Command command) {
        BaseConnectionManager baseConnectionManager = this.a;
        return baseConnectionManager == null ? new BeeError(16) : baseConnectionManager.sendVendorCommand(command);
    }

    public BeeError sendVendorData(byte[] bArr) {
        if (bArr == null) {
            return new BeeError(48);
        }
        BaseConnectionManager baseConnectionManager = this.a;
        return baseConnectionManager == null ? new BeeError(16) : baseConnectionManager.sendVendorPayload(bArr);
    }

    public void setup(BaseConnectionManager baseConnectionManager) {
        this.a = baseConnectionManager;
        if (baseConnectionManager != null) {
            baseConnectionManager.addManagerCallback(this.d);
        }
    }

    public void unregisterCallback(MCB mcb) {
        List<MCB> list = this.mCallbacks;
        if (list != null) {
            list.remove(mcb);
        }
    }

    public synchronized void updateUserTasks(UUID uuid, byte b) {
        UserTask userTask = getUserTask(uuid);
        if (userTask != null) {
            userTask.notifyTaskUpdate(b);
            if (userTask.isLastAction()) {
                removeTask(userTask);
            }
        }
    }

    public ModelClient(Context context, String str) {
        this.mCallbacks = new CopyOnWriteArrayList();
        this.c = new ConcurrentHashMap();
        this.d = new a();
        this.mContext = context;
        this.deviceAddress = str;
        DBG = RtkCore.DEBUG;
        VDBG = RtkCore.VDBG;
        TDBG = RtkCore.TDBG;
        this.c = new ConcurrentHashMap();
        this.b = new ThreadPoolExecutor(10, 10, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.AbortPolicy());
    }

    public boolean processStatusReport(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return false;
        }
        return processStatusReport(bArr[0], bArr);
    }

    public UserTask getUserTask(UUID uuid) {
        ConcurrentMap concurrentMap = this.c;
        if (concurrentMap == null) {
            return null;
        }
        Iterator it = concurrentMap.keySet().iterator();
        while (it.hasNext()) {
            UserTask userTask = getUserTask(((Integer) it.next()).intValue(), uuid);
            if (userTask != null) {
                return userTask;
            }
        }
        return null;
    }

    @Deprecated
    public BeeError sendVendorData(Command command) {
        BaseConnectionManager baseConnectionManager = this.a;
        if (baseConnectionManager == null) {
            return new BeeError(16);
        }
        return baseConnectionManager.sendVendorCommand(command);
    }
}
