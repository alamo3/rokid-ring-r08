package com.baidu.location.c;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.baidu.location.b.aa;
import com.baidu.location.h.s;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static b a;
    private boolean b = false;
    private Handler c = null;
    private AlarmManager d = null;
    private a e = null;
    private PendingIntent f = null;
    private long g = 0;

    public class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (b.this.b && intent.getAction().equals("com.baidu.location.autonotifyloc_9.6.5.1") && b.this.c != null) {
                b.this.f = null;
                b.this.c.sendEmptyMessage(1);
            }
        }

        public /* synthetic */ a(b bVar, c cVar) {
            this();
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (System.currentTimeMillis() - this.g < 1000) {
            return;
        }
        PendingIntent pendingIntent = this.f;
        if (pendingIntent != null) {
            this.d.cancel(pendingIntent);
            this.f = null;
        }
        if (this.f == null) {
            this.f = PendingIntent.getBroadcast(com.baidu.location.f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.6.5.1"), 201326592);
            this.d.set(0, System.currentTimeMillis() + ((long) s.W), this.f);
        }
        Message message = new Message();
        message.what = 22;
        if (System.currentTimeMillis() - this.g < s.X) {
            return;
        }
        this.g = System.currentTimeMillis();
        if (com.baidu.location.f.e.a().k()) {
            return;
        }
        aa.c().b(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.b) {
            try {
                PendingIntent pendingIntent = this.f;
                if (pendingIntent != null) {
                    this.d.cancel(pendingIntent);
                    this.f = null;
                }
                com.baidu.location.f.getServiceContext().unregisterReceiver(this.e);
            } catch (Exception unused) {
            }
            this.d = null;
            this.e = null;
            this.c = null;
            this.b = false;
        }
    }

    public void b() {
        if (!this.b && s.W >= 10000) {
            if (this.c == null) {
                this.c = new c(this);
            }
            this.d = (AlarmManager) com.baidu.location.f.getServiceContext().getSystemService("alarm");
            this.e = new a(this, null);
            if (Build.VERSION.SDK_INT > 33) {
                com.baidu.location.f.getServiceContext().registerReceiver(this.e, new IntentFilter("com.baidu.location.autonotifyloc_9.6.5.1"), "android.permission.ACCESS_FINE_LOCATION", null, 2);
            } else {
                com.baidu.location.f.getServiceContext().registerReceiver(this.e, new IntentFilter("com.baidu.location.autonotifyloc_9.6.5.1"), "android.permission.ACCESS_FINE_LOCATION", null);
            }
            this.f = PendingIntent.getBroadcast(com.baidu.location.f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.6.5.1"), 201326592);
            this.d.set(0, System.currentTimeMillis() + ((long) s.W), this.f);
            this.b = true;
            this.g = System.currentTimeMillis();
        }
    }

    public void c() {
        Handler handler;
        if (this.b && (handler = this.c) != null) {
            handler.sendEmptyMessage(2);
        }
    }

    public void e() {
        Handler handler;
        if (this.b && (handler = this.c) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    public static synchronized b a() {
        try {
            if (a == null) {
                a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public void d() {
        Handler handler;
        if (this.b && (handler = this.c) != null) {
            handler.sendEmptyMessage(1);
        }
    }
}
