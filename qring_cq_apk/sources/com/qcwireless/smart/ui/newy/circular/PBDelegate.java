package com.qcwireless.smart.ui.newy.circular;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.UiThread;
import com.qcwireless.smart.ui.newy.circular.CircularProgressDrawable;

/* JADX INFO: loaded from: classes4.dex */
interface PBDelegate {
    @UiThread
    void draw(Canvas canvas, Paint paint);

    @UiThread
    void progressiveStop(CircularProgressDrawable.OnEndListener onEndListener);

    @UiThread
    void start();

    @UiThread
    void stop();
}
