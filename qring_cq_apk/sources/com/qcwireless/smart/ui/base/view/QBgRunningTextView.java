package com.qcwireless.smart.ui.base.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class QBgRunningTextView extends ConstraintLayout {
    public TextView A;
    public TextView B;
    public TextView C;

    public QBgRunningTextView(Context context) {
        super(context);
    }

    public void setBtnText(String str) {
        this.C.setText(str);
    }

    public void setBtnTextColor(int i) {
        this.C.setTextColor(i);
    }

    public void setClickListener(View.OnClickListener onClickListener) {
        this.C.setOnClickListener(onClickListener);
    }

    public void setImgBackground(Drawable drawable) {
        this.C.setBackground(drawable);
    }

    public QBgRunningTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.qc_appbackground_text, this);
        this.A = (TextView) viewInflate.findViewById(R.id.app_title);
        this.B = (TextView) viewInflate.findViewById(R.id.app_des);
        this.C = (TextView) viewInflate.findViewById(R.id.btn_app_setting);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.qc_background_setting);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.qc_background_setting_qc_tv_title);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.qc_background_setting_qc_tv_des);
        this.A.setText(string);
        this.B.setText(string2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public QBgRunningTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
