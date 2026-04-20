package com.qcwireless.smart.ui.base.receiver;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RequiresApi;
import androidx.legacy.content.WakefulBroadcastReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class MyAlarmReceiver extends WakefulBroadcastReceiver {
    public AlarmManager a;
    public PendingIntent b;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
    }

    @RequiresApi(api = 23)
    public void setAlarm(Context context) {
        this.a = (AlarmManager) context.getSystemService("alarm");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) MyAlarmReceiver.class), 201326592);
        this.b = broadcast;
        this.a.cancel(broadcast);
        this.a.setInexactRepeating(2, 900000L, 900000L, this.b);
        context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) RebootReceiver.class), 1, 1);
    }
}
