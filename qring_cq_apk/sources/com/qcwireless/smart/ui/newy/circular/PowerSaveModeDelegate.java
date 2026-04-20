package com.qcwireless.smart.ui.newy.circular;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.qcwireless.smart.ui.newy.circular.CircularProgressDrawable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class PowerSaveModeDelegate implements PBDelegate {
    public static final long d = TimeUnit.SECONDS.toMillis(1);
    public final CircularProgressDrawable a;
    public int b;
    public final Runnable c = new Runnable() { // from class: com.qcwireless.smart.ui.newy.circular.PowerSaveModeDelegate.1
        @Override // java.lang.Runnable
        public void run() {
            PowerSaveModeDelegate.this.b += 50;
            PowerSaveModeDelegate.this.b %= 360;
            if (PowerSaveModeDelegate.this.a.isRunning()) {
                PowerSaveModeDelegate.this.a.scheduleSelf(this, SystemClock.uptimeMillis() + PowerSaveModeDelegate.d);
            }
            PowerSaveModeDelegate.this.a.invalidate();
        }
    };

    public PowerSaveModeDelegate(@NonNull CircularProgressDrawable circularProgressDrawable) {
        this.a = circularProgressDrawable;
    }

    @Override // com.qcwireless.smart.ui.newy.circular.PBDelegate
    public void draw(Canvas canvas, Paint paint) {
        canvas.drawArc(this.a.getDrawableBounds(), this.b, 300.0f, false, paint);
    }

    @Override // com.qcwireless.smart.ui.newy.circular.PBDelegate
    public void progressiveStop(CircularProgressDrawable.OnEndListener onEndListener) {
        this.a.stop();
    }

    @Override // com.qcwireless.smart.ui.newy.circular.PBDelegate
    public void start() {
        this.a.invalidate();
        this.a.scheduleSelf(this.c, SystemClock.uptimeMillis() + d);
    }

    @Override // com.qcwireless.smart.ui.newy.circular.PBDelegate
    public void stop() {
        this.a.unscheduleSelf(this.c);
    }
}
