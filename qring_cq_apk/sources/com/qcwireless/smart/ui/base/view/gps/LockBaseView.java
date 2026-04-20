package com.qcwireless.smart.ui.base.view.gps;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.gps.LockProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public class LockBaseView extends FrameLayout implements LockProgressBar.onAnimEnd {
    public LockProgressBar a;
    public ImageView b;
    public boolean c;
    public Handler d;

    public LockBaseView(@NonNull Context context) {
        super(context);
        this.c = false;
        this.d = new Handler() { // from class: com.qcwireless.smart.ui.base.view.gps.LockBaseView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                LockBaseView.this.animBack();
            }
        };
        initView(context);
    }

    public void animBack() {
        this.a.setVisibility(4);
    }

    @Override // com.qcwireless.smart.ui.base.view.gps.LockProgressBar.onAnimEnd
    public void animEndListener(boolean z) {
        this.c = z;
        this.d.sendEmptyMessage(1);
    }

    public void initView(Context context) {
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setPadding(22, 22, 22, 22);
        this.b.setImageResource(R.mipmap.gps_end);
        LockProgressBar lockProgressBar = new LockProgressBar(context, ContextCompat.getColor(context, R.color.gps_run_lock_1), ContextCompat.getColor(context, R.color.gps_run_lock_2));
        this.a = lockProgressBar;
        lockProgressBar.setAnimListener(this);
        addView(this.b);
        addView(this.a);
        this.a.setVisibility(4);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a.startAnim();
        } else if (action == 1) {
            this.a.setCut(true);
        }
        return true;
    }

    public void setImageBg(int i, int i2, int i3) {
        this.b.setImageResource(i);
        this.a.setPaintColor(i2, i3);
    }

    public LockBaseView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
        this.d = new Handler() { // from class: com.qcwireless.smart.ui.base.view.gps.LockBaseView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                LockBaseView.this.animBack();
            }
        };
        initView(context);
    }
}
