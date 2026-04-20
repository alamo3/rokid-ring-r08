package com.qcwireless.smart.ui.base.view.gps;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.gps.LockProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public class LockView extends FrameLayout implements LockProgressBar.onAnimEnd {
    public LockProgressBar a;
    public ImageView b;
    public ImageView c;
    public View.OnClickListener d;
    public EndListener e;
    public boolean f;
    public Handler g;

    public interface EndListener {
        void onEnd();
    }

    public LockView(@NonNull Context context) {
        super(context);
        this.f = false;
        this.g = new Handler() { // from class: com.qcwireless.smart.ui.base.view.gps.LockView.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                LockView.this.a.setVisibility(4);
                if (LockView.this.f) {
                    LockView.this.flipAnimator(2);
                }
            }
        };
        initView(context);
    }

    private void initView(Context context) {
        this.b = new ImageView(context);
        this.c = new ImageView(context);
        this.b.setPadding(22, 22, 22, 22);
        this.c.setPadding(22, 22, 22, 22);
        this.b.setImageResource(R.mipmap.gps_pause);
        this.c.setImageResource(R.mipmap.gps_lock);
        LockProgressBar lockProgressBar = new LockProgressBar(context);
        this.a = lockProgressBar;
        lockProgressBar.setAnimListener(this);
        addView(this.c);
        addView(this.b);
        addView(this.a);
        this.c.setVisibility(8);
        this.a.setVisibility(4);
        setImageBg(R.mipmap.gps_pause, R.mipmap.gps_lock, ContextCompat.getColor(context, R.color.gps_run_lock_1), ContextCompat.getColor(context, R.color.gps_run_lock_2));
    }

    @Override // com.qcwireless.smart.ui.base.view.gps.LockProgressBar.onAnimEnd
    public void animEndListener(boolean z) {
        XLog.i(Boolean.valueOf(z));
        this.f = z;
        this.g.sendEmptyMessage(1);
    }

    public void flipAnimator(final int i) {
        ImageView imageView;
        ImageView imageView2;
        if (i == 1) {
            imageView = this.b;
            imageView2 = this.c;
        } else {
            imageView = this.c;
            imageView2 = this.b;
        }
        final ImageView imageView3 = imageView;
        final ImageView imageView4 = imageView2;
        imageView3.setVisibility(0);
        imageView4.setVisibility(8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView3, "rotationY", 0.0f, 90.0f);
        final ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView4, "rotationY", -90.0f, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(new OvershootInterpolator(2.0f));
        objectAnimatorOfFloat.setDuration(200L).start();
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.qcwireless.smart.ui.base.view.gps.LockView.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                imageView3.setVisibility(8);
                imageView4.setVisibility(0);
                objectAnimatorOfFloat2.setDuration(200L).start();
                if (i != 2 || LockView.this.e == null) {
                    return;
                }
                LockView.this.e.onEnd();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    public EndListener getEndListener() {
        return this.e;
    }

    public View.OnClickListener getListener() {
        return this.d;
    }

    public boolean isLock() {
        return this.f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            Log.i("----testEvent", "LockView is Down");
            this.a.startAnim();
        } else if (action == 1) {
            this.a.setCut(true);
        }
        return true;
    }

    public void setEndListener(EndListener endListener) {
        this.e = endListener;
    }

    public void setImageBg(int i, int i2, int i3, int i4) {
        this.b.setImageResource(i);
        this.c.setImageResource(i2);
        this.a.setPaintColor(i3, i4);
    }

    public void setListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setLock(boolean z) {
        this.f = z;
    }

    public LockView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = false;
        this.g = new Handler() { // from class: com.qcwireless.smart.ui.base.view.gps.LockView.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                LockView.this.a.setVisibility(4);
                if (LockView.this.f) {
                    LockView.this.flipAnimator(2);
                }
            }
        };
        initView(context);
    }
}
