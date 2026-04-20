package com.baidu.location.b;

import android.location.GnssNavigationMessage;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
class aq extends Handler {
    final /* synthetic */ ap a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq(ap apVar, Looper looper) {
        super(looper);
        this.a = apVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (message.what) {
            case 1:
                Bundle data = message.getData();
                try {
                    Location location = (Location) data.getParcelable("loc");
                    data.getInt("satnum");
                    if (location != null) {
                        o.a().a(location);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 2:
                ao.a(aj.c(), com.baidu.location.f.h.a().u(), aj.d(), aj.a(), aj.e());
                break;
            case 3:
                ao.a(aj.c(), (com.baidu.location.f.p) null, aj.d(), c.a().d(), aj.e());
                break;
            case 4:
                boolean zM = com.baidu.location.f.h.a().m();
                boolean z = false;
                if (com.baidu.location.h.s.b()) {
                    zM = false;
                }
                if (!zM) {
                    z = zM;
                } else if (s.a().d() != 1) {
                    z = true;
                }
                if (z) {
                    if (com.baidu.location.c.d.a().e()) {
                        com.baidu.location.e.i.a().m();
                        com.baidu.location.e.i.a().i();
                    }
                    com.baidu.location.c.h.a().c();
                    if (com.baidu.location.c.d.a().e()) {
                        ao.a().c();
                    }
                }
                try {
                    if (this.a.d != null) {
                        this.a.d.sendEmptyMessageDelayed(4, com.baidu.location.h.s.Q);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                an.a().b();
                break;
            case 5:
                com.baidu.location.c.h.a().b();
                break;
            case 7:
                ao.a().c();
                com.baidu.location.c.h.a().c();
                break;
            case 8:
            case 9:
                message.getData();
                break;
            case 11:
                Bundle data2 = message.getData();
                try {
                    an.a().a((GnssNavigationMessage) data2.getParcelable("gnss_navigation_message"), data2.getLong("gps_time"));
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
