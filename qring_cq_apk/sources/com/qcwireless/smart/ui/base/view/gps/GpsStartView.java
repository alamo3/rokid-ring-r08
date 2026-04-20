package com.qcwireless.smart.ui.base.view.gps;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class GpsStartView extends FrameLayout {
    public ImageView a;

    public GpsStartView(@NonNull Context context) {
        super(context);
        initView(context);
    }

    public void initView(Context context) {
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setPadding(22, 22, 22, 22);
        this.a.setImageResource(R.mipmap.gps_start);
        addView(this.a);
    }

    public GpsStartView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }
}
