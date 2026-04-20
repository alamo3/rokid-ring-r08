package com.qcwireless.smart.ui.config.supdia.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderContentProgress;
import com.qcwireless.smart.ui.config.supdia.callback.ProviderHeader;
import com.qcwireless.smart.ui.config.supdia.res.drawable.BgBtn;
import com.qcwireless.smart.ui.config.supdia.res.drawable.Progress;
import com.qcwireless.smart.ui.config.supdia.view.Controller;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes4.dex */
class BodyProgressView extends AutoLinearLayout {
    public ProgressBar a;
    public Handler b;
    public Controller.Params c;

    public BodyProgressView(Context context, Controller.Params params) {
        super(context);
        this.c = params;
        initData();
    }

    public static Field getDeclaredField(Object obj, String str) {
        return getDeclaredField((Class) obj.getClass(), str);
    }

    private static Drawable getMethod(String str, Object obj, Object[] objArr) {
        try {
            Method declaredMethod = ProgressBar.class.getDeclaredMethod(str, Drawable.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return (Drawable) declaredMethod.invoke(obj, objArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void initData() {
        setOrientation(1);
        Controller.Params params = this.c;
        ProviderHeader providerHeader = params.mProviderHeader;
        if (providerHeader != null && params.mFooterNegative == null && params.mFooterPositive == null) {
            int i = params.mRadius;
            setBackgroundDrawable(new BgBtn(0, 0, i, i, this.c.mBackgroundColor));
        } else if (providerHeader == null && (params.mFooterNegative != null || params.mFooterPositive != null)) {
            int i2 = params.mRadius;
            setBackgroundDrawable(new BgBtn(i2, i2, 0, 0, this.c.mBackgroundColor));
        } else if (params.mFooterNegative == null && params.mFooterPositive == null && providerHeader == null) {
            int i3 = params.mRadius;
            setBackgroundDrawable(new BgBtn(i3, i3, i3, i3, this.c.mBackgroundColor));
        } else {
            setBackgroundColor(params.mBackgroundColor);
        }
        ProviderContentProgress providerContentProgress = (ProviderContentProgress) this.c.mProviderContent;
        if (providerContentProgress == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, providerContentProgress.getHeight());
        int[] margins = providerContentProgress.getMargins();
        layoutParams.setMargins(margins[0], margins[1], margins[2], margins[3]);
        ProgressBar progressBar = new ProgressBar(getContext());
        this.a = progressBar;
        setFieldValue(progressBar, "mOnlyIndeterminate", new Boolean(false));
        this.a.setIndeterminate(false);
        Drawable progressDrawable = providerContentProgress.getProgressDrawable();
        if (progressDrawable == null) {
            this.a.setProgressDrawableTiled(new Progress().getLayerDrawable());
        } else {
            this.a.setProgressDrawable(progressDrawable);
        }
        addView(this.a, layoutParams);
        final SuperTextView superTextView = new SuperTextView(getContext());
        superTextView.setTextSize(providerContentProgress.getTextSize());
        superTextView.setTextColor(providerContentProgress.getTextColor());
        addView(superTextView);
        this.b = new Handler() { // from class: com.qcwireless.smart.ui.config.supdia.view.BodyProgressView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                SuperTextView superTextView2 = superTextView;
                superTextView2.setText(((int) ((BodyProgressView.this.a.getProgress() / BodyProgressView.this.a.getMax()) * 100.0f)) + "%");
            }
        };
    }

    public static void makeAccessible(Field field) {
        if (Modifier.isPublic(field.getModifiers()) && Modifier.isPublic(field.getDeclaringClass().getModifiers())) {
            return;
        }
        field.setAccessible(true);
    }

    private void onProgressChanged() {
        Handler handler = this.b;
        if (handler == null || handler.hasMessages(0)) {
            return;
        }
        this.b.sendEmptyMessage(0);
    }

    private static void setFieldValue(Object obj, String str, Object obj2) {
        Field declaredField = getDeclaredField(obj, str);
        if (declaredField != null) {
            makeAccessible(declaredField);
            try {
                declaredField.set(obj, obj2);
                return;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return;
            }
        }
        throw new IllegalArgumentException("Could not find field [" + str + "] on target [" + obj + "]");
    }

    public void setProgress(int i, int i2) {
        this.a.setMax(i);
        this.a.setProgress(i2);
        this.a.setSecondaryProgress(i2 + 10);
        onProgressChanged();
    }

    public static Field getDeclaredField(Class cls, String str) {
        while (cls != Object.class) {
            try {
                return cls.getDeclaredField(str);
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
                cls = cls.getSuperclass();
            }
        }
        return null;
    }
}
