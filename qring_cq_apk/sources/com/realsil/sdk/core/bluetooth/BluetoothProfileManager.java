package com.realsil.sdk.core.bluetooth;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.a.a;
import com.realsil.sdk.core.bluetooth.compat.BluetoothAdapterCompat;
import com.realsil.sdk.core.bluetooth.compat.BluetoothDeviceCompat;
import com.realsil.sdk.core.bluetooth.compat.BluetoothInputDeviceCompat;
import com.realsil.sdk.core.bluetooth.compat.BluetoothProfileCompat;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.compat.RtkContextCompat;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class BluetoothProfileManager {
    public static final String BLUETOOTH_HEADSET_CLASS_NAME = "android.bluetooth.BluetoothHeadset";
    public static final String CLASS_NAME_BLUETOOTH_HID_HOST = "android.bluetooth.BluetoothHidHost";
    public static final int INDICATOR_A2DP = 1;
    public static final int INDICATOR_FULL = 255;
    public static final int INDICATOR_HEADSET = 4;
    public static final int INDICATOR_HID = 8;
    public static BluetoothProfileManager k;
    public final boolean a;
    public final boolean b;
    public final Context c;
    public CopyOnWriteArrayList d;
    public final BluetoothAdapter e;
    public ProfileBroadcastReceiver i;
    public BluetoothHeadset f = null;
    public BluetoothA2dp g = null;
    public BluetoothProfile h = null;
    public final a j = new a(this);

    public class ProfileBroadcastReceiver extends BroadcastReceiver {
        public ProfileBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action;
            action = intent.getAction();
            action.getClass();
            switch (action) {
                case "android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) com.realsil.sdk.core.f.a.a(intent, BluetoothDevice.class);
                    if (bluetoothDevice != null) {
                        int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                        if (BluetoothProfileManager.this.a) {
                            Locale locale = Locale.US;
                            ZLogger.d(BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ": action=" + action + ", state: " + intExtra2 + "->" + intExtra);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList = BluetoothProfileManager.this.d;
                        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                            Iterator it = BluetoothProfileManager.this.d.iterator();
                            while (it.hasNext()) {
                                ((BluetoothProfileCallback) it.next()).onHfpAudioStateChanged(bluetoothDevice, intExtra);
                            }
                        } else {
                            ZLogger.v(BluetoothProfileManager.this.b, "no callback registered");
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.input.profile.action.CONNECTION_STATE_CHANGED":
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) com.realsil.sdk.core.f.a.a(intent, BluetoothDevice.class);
                    int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    int intExtra4 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                    if (bluetoothDevice2 != null) {
                        if (BluetoothProfileManager.this.a) {
                            Locale locale2 = Locale.US;
                            ZLogger.d(BluetoothHelper.formatAddress(bluetoothDevice2.getAddress(), true) + ": action=" + action + ", state: " + intExtra4 + "->" + intExtra3);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList2 = BluetoothProfileManager.this.d;
                        if (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() > 0) {
                            Iterator it2 = BluetoothProfileManager.this.d.iterator();
                            while (it2.hasNext()) {
                                ((BluetoothProfileCallback) it2.next()).onHidStateChanged(bluetoothDevice2, intExtra3);
                            }
                        } else {
                            ZLogger.v(BluetoothProfileManager.this.b, "no callback registered");
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED":
                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) com.realsil.sdk.core.f.a.a(intent, BluetoothDevice.class);
                    int intExtra5 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    int intExtra6 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                    if (bluetoothDevice3 != null) {
                        if (BluetoothProfileManager.this.a) {
                            Locale locale3 = Locale.US;
                            ZLogger.d(BluetoothHelper.formatAddress(bluetoothDevice3.getAddress(), true) + ": action=" + action + ", state: " + intExtra6 + "->" + intExtra5);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList3 = BluetoothProfileManager.this.d;
                        if (copyOnWriteArrayList3 != null && copyOnWriteArrayList3.size() > 0) {
                            Iterator it3 = BluetoothProfileManager.this.d.iterator();
                            while (it3.hasNext()) {
                                ((BluetoothProfileCallback) it3.next()).onA2dpPlayingStateChanged(bluetoothDevice3, intExtra5);
                            }
                        } else {
                            ZLogger.v(BluetoothProfileManager.this.b, "no callback registered");
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED":
                    BluetoothDevice bluetoothDevice4 = (BluetoothDevice) com.realsil.sdk.core.f.a.a(intent, BluetoothDevice.class);
                    int intExtra7 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    int intExtra8 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                    if (bluetoothDevice4 != null) {
                        if (BluetoothProfileManager.this.a) {
                            Locale locale4 = Locale.US;
                            ZLogger.d("action=" + action + ", device:" + BluetoothHelper.formatAddress(bluetoothDevice4.getAddress(), true) + ", state: " + intExtra8 + "->" + intExtra7);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList4 = BluetoothProfileManager.this.d;
                        if (copyOnWriteArrayList4 != null && copyOnWriteArrayList4.size() > 0) {
                            Iterator it4 = BluetoothProfileManager.this.d.iterator();
                            while (it4.hasNext()) {
                                ((BluetoothProfileCallback) it4.next()).onHfpConnectionStateChanged(bluetoothDevice4, intExtra7);
                            }
                        } else {
                            ZLogger.v(BluetoothProfileManager.this.b, "no callback registered");
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED":
                    BluetoothDevice bluetoothDevice5 = (BluetoothDevice) com.realsil.sdk.core.f.a.a(intent, BluetoothDevice.class);
                    int intExtra9 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    int intExtra10 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                    if (bluetoothDevice5 != null) {
                        if (BluetoothProfileManager.this.a) {
                            Locale locale5 = Locale.US;
                            ZLogger.d(BluetoothHelper.formatAddress(bluetoothDevice5.getAddress(), true) + ": action=" + action + ", state: " + intExtra10 + "->" + intExtra9);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList5 = BluetoothProfileManager.this.d;
                        if (copyOnWriteArrayList5 != null && copyOnWriteArrayList5.size() > 0) {
                            Iterator it5 = BluetoothProfileManager.this.d.iterator();
                            while (it5.hasNext()) {
                                ((BluetoothProfileCallback) it5.next()).onA2dpStateChanged(bluetoothDevice5, intExtra9);
                            }
                        } else {
                            ZLogger.v(BluetoothProfileManager.this.b, "no callback registered");
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public BluetoothProfileManager(Context context) {
        this.a = false;
        this.b = false;
        this.i = null;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        this.a = RtkCore.DEBUG;
        this.b = RtkCore.VDBG;
        if (applicationContext == null) {
            ZLogger.w("not initialized");
            return;
        }
        if (this.e == null) {
            BluetoothAdapter bluetoothAdapter = BluetoothAdapterCompat.getBluetoothAdapter(applicationContext);
            this.e = bluetoothAdapter;
            if (bluetoothAdapter == null) {
                ZLogger.w("Unable to obtain a BluetoothAdapter.");
                return;
            }
        }
        registerProfiles();
        this.i = new ProfileBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        intentFilter.addAction(BluetoothInputDeviceCompat.ACTION_CONNECTION_STATE_CHANGED);
        RtkContextCompat.registerReceiver(applicationContext, this.i, intentFilter);
    }

    public static BluetoothProfileManager getInstance() {
        return k;
    }

    public static void initial(Context context) {
        if (k == null) {
            synchronized (BluetoothProfileManager.class) {
                try {
                    if (k == null) {
                        k = new BluetoothProfileManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean a() {
        BluetoothAdapter bluetoothAdapter = this.e;
        if (bluetoothAdapter == null) {
            return false;
        }
        return bluetoothAdapter.isEnabled();
    }

    public void addManagerCallback(BluetoothProfileCallback bluetoothProfileCallback) {
        if (bluetoothProfileCallback == null) {
            return;
        }
        if (this.d == null) {
            this.d = new CopyOnWriteArrayList();
        }
        if (!this.d.contains(bluetoothProfileCallback)) {
            this.d.add(bluetoothProfileCallback);
        }
        ZLogger.v(this.b, "mManagerCallbacks.size=" + this.d.size());
    }

    public void close() {
        if (this.b) {
            ZLogger.v("close()");
        }
        Context context = this.c;
        if (context != null) {
            try {
                context.unregisterReceiver(this.i);
            } catch (Exception e) {
                ZLogger.e(e.toString());
            }
        }
    }

    public void closeProfileProxy(int i) {
        if (!a()) {
            ZLogger.w("BT not enabled");
            return;
        }
        try {
            Locale locale = Locale.US;
            ZLogger.v("profile=" + i);
            if (i == 1) {
                this.e.closeProfileProxy(i, this.f);
            } else if (i == 2) {
                this.e.closeProfileProxy(i, this.g);
            } else {
                if (i != 4) {
                    return;
                }
                this.e.closeProfileProxy(i, this.h);
            }
        } catch (Exception e) {
            ZLogger.e(e.toString());
        }
    }

    public boolean connectA2dpSource(byte[] bArr) {
        return connectA2dpSource(getRemoteDevice(BluetoothHelper.convertMac(bArr)));
    }

    public boolean connectHfpAg(byte[] bArr) {
        return connectHfpAg(BluetoothHelper.convertMac(bArr));
    }

    public boolean connectHid(BluetoothDevice bluetoothDevice) {
        return Build.VERSION.SDK_INT >= 28 ? BluetoothProfileCompat.connectProfile(this.h, CLASS_NAME_BLUETOOTH_HID_HOST, bluetoothDevice) : BluetoothProfileCompat.connectProfile(this.h, BluetoothInputDeviceCompat.CLASS_NAME, bluetoothDevice);
    }

    public boolean connectProfile(int i, BluetoothDevice bluetoothDevice) {
        if (i != 4) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? BluetoothProfileCompat.connectProfile(this.h, CLASS_NAME_BLUETOOTH_HID_HOST, bluetoothDevice) : BluetoothProfileCompat.connectProfile(this.h, BluetoothInputDeviceCompat.CLASS_NAME, bluetoothDevice);
    }

    public boolean disConnectHid(BluetoothDevice bluetoothDevice) {
        return Build.VERSION.SDK_INT >= 28 ? BluetoothProfileCompat.disconnect(this.h, CLASS_NAME_BLUETOOTH_HID_HOST, bluetoothDevice) : BluetoothProfileCompat.disconnect(this.h, BluetoothInputDeviceCompat.CLASS_NAME, bluetoothDevice);
    }

    public boolean disconnectA2dpSource(byte[] bArr) {
        return disconnectA2dpSource(getRemoteDevice(BluetoothHelper.convertMac(bArr)));
    }

    public boolean disconnectHfp(byte[] bArr) {
        return disconnectHfp(BluetoothHelper.convertMac(bArr));
    }

    public boolean disconnectProfile(int i, BluetoothDevice bluetoothDevice) {
        if (i != 4) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? BluetoothProfileCompat.disconnect(this.h, CLASS_NAME_BLUETOOTH_HID_HOST, bluetoothDevice) : BluetoothProfileCompat.disconnect(this.h, BluetoothInputDeviceCompat.CLASS_NAME, bluetoothDevice);
    }

    public List<BluetoothDevice> getConnectedDevices(int i) {
        if (!a()) {
            ZLogger.w("BT not enabled");
            return new ArrayList();
        }
        if (i == 1) {
            BluetoothHeadset bluetoothHeadset = this.f;
            if (bluetoothHeadset != null) {
                return bluetoothHeadset.getConnectedDevices();
            }
            ZLogger.d("HEADSET profile not connected");
            getProfileProxy(1);
        } else if (i == 2) {
            BluetoothA2dp bluetoothA2dp = this.g;
            if (bluetoothA2dp != null) {
                return bluetoothA2dp.getConnectedDevices();
            }
            ZLogger.d("A2DP profile not connected");
            getProfileProxy(2);
        } else if (i == 4) {
            BluetoothProfile bluetoothProfile = this.h;
            if (bluetoothProfile != null) {
                return Build.VERSION.SDK_INT >= 28 ? BluetoothProfileCompat.getConnectedDevices(bluetoothProfile, CLASS_NAME_BLUETOOTH_HID_HOST) : BluetoothProfileCompat.getConnectedDevices(bluetoothProfile, BluetoothInputDeviceCompat.CLASS_NAME);
            }
            ZLogger.d("HID_HOST profile not connected");
            getProfileProxy(4);
        }
        return new ArrayList();
    }

    public int getConnectionState(int i, String str) {
        return getConnectionState(i, getRemoteDevice(str));
    }

    public BluetoothProfile getProfile(int i) {
        if (i == 1) {
            return this.f;
        }
        if (i == 2) {
            return this.g;
        }
        if (i != 4) {
            return null;
        }
        return this.h;
    }

    public boolean getProfileProxy(int i) {
        try {
            if (!this.e.getProfileProxy(this.c, this.j, i)) {
                Locale locale = Locale.US;
                ZLogger.w("getProfileProxy " + i + " failed");
                return false;
            }
            if (!this.b) {
                return true;
            }
            Locale locale2 = Locale.US;
            ZLogger.v("getProfileProxy " + i + " success");
            return true;
        } catch (Exception e) {
            Locale locale3 = Locale.US;
            ZLogger.w("getProfileProxy " + i + " exception: " + e.toString());
            return false;
        }
    }

    public int getProfileState(BluetoothProfile bluetoothProfile, BluetoothDevice bluetoothDevice) {
        if (!a()) {
            ZLogger.w("BT not enabled");
            return -1;
        }
        if (bluetoothProfile != null) {
            return bluetoothProfile.getConnectionState(bluetoothDevice);
        }
        ZLogger.d("profile is not supported");
        return -1;
    }

    public BluetoothDevice getRemoteDevice(String str) {
        if (a()) {
            return this.e.getRemoteDevice(str);
        }
        ZLogger.w("BT not enabled");
        return null;
    }

    public boolean isDeviceConnected(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            ZLogger.d("no activeBluetoothDevice exist");
            return false;
        }
        int connectionState = getInstance().getConnectionState(1, bluetoothDevice);
        int connectionState2 = getInstance().getConnectionState(2, bluetoothDevice);
        boolean zIsConnected = BluetoothDeviceCompat.isConnected(bluetoothDevice);
        Locale locale = Locale.US;
        ZLogger.v(BluetoothHelper.formatAddress(bluetoothDevice.getAddress(), true) + ", connected=" + zIsConnected + ", hfpState= " + connectionState + ",a2dpState= " + connectionState2);
        return zIsConnected || 2 == connectionState || 2 == connectionState2;
    }

    public boolean isHidConnected(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && getInstance().getConnectionState(4, bluetoothDevice) == 2;
    }

    public boolean isProfileSupported(int i) {
        return i != 1 ? i != 2 ? i == 4 && this.h != null : this.g != null : this.f != null;
    }

    public void registerProfiles() {
        if (this.e == null) {
            ZLogger.w("mBluetoothAdapter == null");
            return;
        }
        this.i = new ProfileBroadcastReceiver();
        IntentFilter intentFilter = new IntentFilter();
        getProfileProxy(2);
        getProfileProxy(1);
        getProfileProxy(4);
        RtkContextCompat.registerReceiver(this.c, this.i, intentFilter);
    }

    public void removeManagerCallback(BluetoothProfileCallback bluetoothProfileCallback) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(bluetoothProfileCallback);
        }
    }

    public boolean connectHfpAg(String str) {
        return connectHfpAg(str, false);
    }

    public boolean disconnectHfp(String str) {
        return disconnectHfp(str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getConnectionState(int r4, android.bluetooth.BluetoothDevice r5) {
        /*
            r3 = this;
            boolean r0 = r3.a()
            if (r0 != 0) goto Ld
            java.lang.String r4 = "BT not enabled"
            com.realsil.sdk.core.logger.ZLogger.d(r4)
            r4 = -1
            return r4
        Ld:
            r0 = 4
            r1 = 2
            r2 = 1
            if (r4 == r2) goto L17
            if (r4 == r1) goto L28
            if (r4 == r0) goto L39
            goto L59
        L17:
            android.bluetooth.BluetoothHeadset r4 = r3.f
            if (r4 == 0) goto L20
            int r4 = r4.getConnectionState(r5)
            return r4
        L20:
            java.lang.String r4 = "HEADSET profile not connected"
            com.realsil.sdk.core.logger.ZLogger.d(r4)
            r3.getProfileProxy(r2)
        L28:
            android.bluetooth.BluetoothA2dp r4 = r3.g
            if (r4 == 0) goto L31
            int r4 = r4.getConnectionState(r5)
            return r4
        L31:
            java.lang.String r4 = "A2DP profile not connected"
            com.realsil.sdk.core.logger.ZLogger.d(r4)
            r3.getProfileProxy(r1)
        L39:
            android.bluetooth.BluetoothProfile r4 = r3.h
            if (r4 == 0) goto L51
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L4a
            java.lang.String r0 = "android.bluetooth.BluetoothHidHost"
            int r4 = com.realsil.sdk.core.bluetooth.compat.BluetoothProfileCompat.getConnectionState(r4, r0, r5)
            return r4
        L4a:
            java.lang.String r0 = "android.bluetooth.BluetoothInputDevice"
            int r4 = com.realsil.sdk.core.bluetooth.compat.BluetoothProfileCompat.getConnectionState(r4, r0, r5)
            return r4
        L51:
            java.lang.String r4 = "HID_HOST profile not connected"
            com.realsil.sdk.core.logger.ZLogger.d(r4)
            r3.getProfileProxy(r0)
        L59:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.core.bluetooth.BluetoothProfileManager.getConnectionState(int, android.bluetooth.BluetoothDevice):int");
    }

    @Deprecated
    public boolean connectA2dpSource(String str) {
        return connectA2dpSource(getRemoteDevice(str), false);
    }

    public boolean connectHfpAg(String str, boolean z) {
        BluetoothDevice remoteDevice = getRemoteDevice(str);
        if (remoteDevice == null) {
            return false;
        }
        BluetoothHeadset bluetoothHeadset = this.f;
        if (bluetoothHeadset == null) {
            ZLogger.w("BluetoothHeadset service is not connected");
            getProfileProxy(1);
            return false;
        }
        if (z && bluetoothHeadset.getConnectionState(remoteDevice) == 2) {
            ZLogger.w("BluetoothHeadset profile is already connected");
            return true;
        }
        return BluetoothProfileCompat.connectProfile(this.f, remoteDevice);
    }

    public boolean disconnectA2dpSource(String str) {
        return disconnectA2dpSource(getRemoteDevice(str));
    }

    public boolean disconnectHfp(String str, boolean z) {
        BluetoothDevice remoteDevice = getRemoteDevice(str);
        if (remoteDevice == null) {
            return false;
        }
        BluetoothHeadset bluetoothHeadset = this.f;
        if (bluetoothHeadset == null) {
            ZLogger.w("BluetoothHeadset service is not connected");
            getProfileProxy(1);
            return false;
        }
        if (z && bluetoothHeadset.getConnectionState(remoteDevice) != 2) {
            ZLogger.w("BluetoothHeadset profile is not connected");
            return false;
        }
        return BluetoothProfileCompat.disconnect(this.f, remoteDevice);
    }

    @Deprecated
    public boolean connectA2dpSource(BluetoothDevice bluetoothDevice) {
        return connectA2dpSource(bluetoothDevice, false);
    }

    public boolean disconnectA2dpSource(BluetoothDevice bluetoothDevice) {
        return disconnectA2dpSource(bluetoothDevice, false);
    }

    @Deprecated
    public boolean connectA2dpSource(String str, boolean z) {
        return connectA2dpSource(getRemoteDevice(str), z);
    }

    public boolean disconnectA2dpSource(BluetoothDevice bluetoothDevice, boolean z) {
        if (bluetoothDevice == null) {
            ZLogger.w("device is null");
            return false;
        }
        BluetoothA2dp bluetoothA2dp = this.g;
        if (bluetoothA2dp == null) {
            ZLogger.w("A2DP not initialized");
            getProfileProxy(2);
            return false;
        }
        if (z && bluetoothA2dp.getConnectionState(bluetoothDevice) != 2) {
            ZLogger.w("A2DP already disconnected");
            return false;
        }
        if (!BluetoothProfileCompat.setPriority(this.g, bluetoothDevice, 100)) {
            ZLogger.v(this.b, "setPriority failed");
        }
        return BluetoothProfileCompat.disconnect(this.g, bluetoothDevice);
    }

    public boolean connectA2dpSource(BluetoothDevice bluetoothDevice, boolean z) {
        if (bluetoothDevice == null) {
            ZLogger.w("can't find remote device.");
            return false;
        }
        BluetoothA2dp bluetoothA2dp = this.g;
        if (bluetoothA2dp == null) {
            ZLogger.w("A2DP not initialized");
            getProfileProxy(2);
            return false;
        }
        if (z && bluetoothA2dp.getConnectionState(bluetoothDevice) == 2) {
            ZLogger.w("a2dp already connected");
            return true;
        }
        if (!a()) {
            ZLogger.w("BT not enabled");
            return false;
        }
        if (!BluetoothProfileCompat.setPriority(this.g, bluetoothDevice, 100)) {
            ZLogger.v(this.b, "setPriority failed");
        }
        return BluetoothProfileCompat.connectProfile(this.g, bluetoothDevice);
    }
}
