package com.realsil.sdk.core.d;

import android.os.Handler;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Runnable {
    public final /* synthetic */ f a;

    public c(f fVar) {
        this.a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        f fVar = this.a;
        if (timeInMillis < fVar.l) {
            fVar.l = 0L;
        }
        long j = timeInMillis - fVar.l;
        int i = fVar.j;
        if (i == 1) {
            if (j > 30000) {
                Locale locale = Locale.US;
                ZLogger.d("no scan response received after start scan for 30000 ms");
                this.a.b();
                return;
            }
            return;
        }
        if (i == 2) {
            if (j > 30000) {
                Locale locale2 = Locale.US;
                ZLogger.d("exceed 30000 ms , no scan response received since last time");
                this.a.b();
                return;
            } else {
                Handler handler = fVar.h;
                if (handler == null) {
                    ZLogger.v(fVar.b, "mHandler == null");
                    return;
                } else {
                    handler.removeCallbacksAndMessages(fVar.p);
                    fVar.h.postDelayed(fVar.p, fVar.e.getScanPeriod());
                    return;
                }
            }
        }
        ZLogger.v(fVar.b, "ignore state:" + this.a.j);
        f fVar2 = this.a;
        Handler handler2 = fVar2.h;
        if (handler2 == null) {
            ZLogger.v(fVar2.b, "mHandler == null");
        } else {
            handler2.removeCallbacksAndMessages(fVar2.p);
            fVar2.h.postDelayed(fVar2.p, fVar2.e.getScanPeriod());
        }
    }
}
