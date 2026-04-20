package com.qcwireless.smart.ui.base.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.device.camera.CameraActivity;
import com.qcwireless.smart.ui.mine.chat.QcChatActivity;
import com.realsil.sdk.bbpro.vendor.VendorConstants;

/* JADX INFO: loaded from: classes4.dex */
public class NotificationUtils extends ContextWrapper {
    public static boolean c = false;
    public NotificationManager a;
    public Notification b;

    public NotificationUtils(Context context) {
        super(context);
        initManager();
    }

    private void initManager() {
        if (this.a == null) {
            this.a = (NotificationManager) getSystemService("notification");
        }
    }

    public void cancelNotification() {
        try {
            this.a.cancel(9999);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @RequiresApi(api = VendorConstants.Operation.SET_CONFIGURATION)
    public void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel("com.qring.channel_2", "com.qring.channel_name_2", 3);
        notificationChannel.enableLights(false);
        notificationChannel.enableVibration(false);
        notificationChannel.setSound(null, null);
        this.a.createNotificationChannel(notificationChannel);
    }

    public Notification initBandNotification() {
        try {
            String str = "--";
            if (BleOperateManager.getInstance().isConnected()) {
                str = PreUtil.getInt("com.qc.today_steps", 0) + "";
            }
            createNotificationChannel();
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "com.qring.channel_2");
            builder.setSmallIcon(R.mipmap.notification).setContentTitle(getResources().getString(R.string.app_name)).setContentText(getResources().getString(R.string.qc_text_76, str + "")).setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592)).setOngoing(true).setSound(null).setLights(0, 0, 0).setVibrate(null).setWhen(System.currentTimeMillis()).setPriority(0);
            Notification notificationBuild = builder.build();
            this.b = notificationBuild;
            notificationBuild.flags = 2 | 32 | 64;
            this.a.notify(95272330, notificationBuild);
            return this.b;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Notification initCSNotification() {
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("002", "channel_name", 4));
            NotificationCompat.Builder builder = new NotificationCompat.Builder(QJavaApplication.getInstance().getApplication(), "002");
            builder.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) QcChatActivity.class), 201326592));
            builder.setSmallIcon(R.mipmap.notification).setContentTitle(getResources().getString(R.string.app_name));
            builder.setContentText(getResources().getString(R.string.ring_text_mine_123));
            Notification notificationBuild = builder.build();
            this.b = notificationBuild;
            notificationManager.notify(9999, notificationBuild);
            return this.b;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Notification initCameraNotification() {
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("001", "channel_name", 4));
            NotificationCompat.Builder builder = new NotificationCompat.Builder(QJavaApplication.getInstance().getApplication(), "001");
            builder.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) CameraActivity.class), 201326592));
            builder.setSmallIcon(R.mipmap.notification).setContentTitle(getResources().getString(R.string.app_name));
            builder.setContentText(getResources().getString(R.string.qc_text_513));
            Notification notificationBuild = builder.build();
            this.b = notificationBuild;
            notificationManager.notify(9999, notificationBuild);
            return this.b;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Notification initCmdNotification(String str, String str2) {
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("001", "channel_name", 4));
            NotificationCompat.Builder builder = new NotificationCompat.Builder(QJavaApplication.getInstance().getApplication(), "001");
            builder.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592));
            builder.setSmallIcon(R.mipmap.notification).setContentTitle(str);
            builder.setContentText(str2);
            Notification notificationBuild = builder.build();
            this.b = notificationBuild;
            notificationManager.notify(997, notificationBuild);
            return this.b;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.app.Notification initLoveClickNotification(com.qcwireless.smart.ui.friends.model.PushMessageModel r13) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.util.NotificationUtils.initLoveClickNotification(com.qcwireless.smart.ui.friends.model.PushMessageModel):android.app.Notification");
    }

    public Notification initLowBatteryNotification() {
        try {
            c = true;
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("001", "channel_name", 4));
            NotificationCompat.Builder builder = new NotificationCompat.Builder(QJavaApplication.getInstance().getApplication(), "001");
            builder.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592));
            builder.setSmallIcon(R.mipmap.notification).setContentTitle(getResources().getString(R.string.app_name));
            builder.setContentText(getResources().getString(R.string.qc_text_76660022));
            Notification notificationBuild = builder.build();
            this.b = notificationBuild;
            notificationManager.notify(9998, notificationBuild);
            return this.b;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Notification initMuslinNotification() {
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("001", "channel_name", 4));
            NotificationCompat.Builder builder = new NotificationCompat.Builder(QJavaApplication.getInstance().getApplication(), "001");
            builder.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592));
            builder.setSmallIcon(R.mipmap.notification).setContentTitle(getResources().getString(R.string.app_name));
            builder.setContentText(getResources().getString(R.string.ring_text_mine_164));
            Notification notificationBuild = builder.build();
            this.b = notificationBuild;
            notificationManager.notify(9997, notificationBuild);
            return this.b;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Notification initMuslinWorshipNotification() {
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("001", "channel_name", 4));
            NotificationCompat.Builder builder = new NotificationCompat.Builder(QJavaApplication.getInstance().getApplication(), "001");
            builder.setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592));
            builder.setSmallIcon(R.mipmap.notification).setContentTitle(getResources().getString(R.string.app_name));
            builder.setContentText(getResources().getString(R.string.qc_muslim_15));
            Notification notificationBuild = builder.build();
            this.b = notificationBuild;
            notificationManager.notify(8888, notificationBuild);
            return this.b;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
