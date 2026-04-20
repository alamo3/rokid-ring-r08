package com.qcwireless.smart.ui.base.view.gps;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class GpsEndView extends LockBaseView {
    public GpsEndListener e;

    public interface GpsEndListener {
        void gpsEnd();
    }

    public GpsEndView(@NonNull Context context) {
        super(context);
    }

    @Override // com.qcwireless.smart.ui.base.view.gps.LockBaseView
    public void animBack() {
        GpsEndListener gpsEndListener;
        super.animBack();
        if (!this.c || (gpsEndListener = this.e) == null) {
            return;
        }
        gpsEndListener.gpsEnd();
    }

    public GpsEndListener getListener() {
        return this.e;
    }

    public void setListener(GpsEndListener gpsEndListener) {
        this.e = gpsEndListener;
    }

    public GpsEndView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
