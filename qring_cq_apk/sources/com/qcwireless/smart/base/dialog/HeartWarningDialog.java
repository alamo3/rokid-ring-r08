package com.qcwireless.smart.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.contrarywind.listener.OnItemSelectedListener;
import com.contrarywind.view.WheelView;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.ArrayWheelAdapter;
import java.util.ArrayList;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class HeartWarningDialog {
    public View a;
    public Dialog b;
    public WheelView c;
    public List d;
    public TextView e;
    public TextView f;
    public TextView g;
    public int h;
    public int i;
    public SelectTimeListener j;

    public interface SelectTimeListener {
        void onSelect(Integer num, int i);
    }

    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public void dismiss() {
        this.b.dismiss();
    }

    public View getContentView() {
        return this.a;
    }

    public SelectTimeListener getListener() {
        return this.j;
    }

    public TextView getTvTitle() {
        return this.g;
    }

    public void initData(Context context, List<Integer> list) {
        this.c = (WheelView) this.a.findViewById(R.id.wheel_view_time);
        this.e = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.f = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        this.g = (TextView) this.a.findViewById(R.id.tv_dialog_title);
        for (int i = 0; i < list.size(); i++) {
            this.d.add(String.valueOf(list.get(i)));
        }
        this.c.setAdapter(new ArrayWheelAdapter(this.d));
        this.c.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.c.setTextSize(30.0f);
        this.c.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.c.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.c.setItemsVisibleCount(5);
        this.c.setLabel("");
        this.c.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.HeartWarningDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i2) {
                HeartWarningDialog.this.i = i2;
                HeartWarningDialog heartWarningDialog = HeartWarningDialog.this;
                heartWarningDialog.h = Integer.parseInt((String) heartWarningDialog.d.get(i2));
                XLog.tag("HeartTest").d("onItemSelected:" + HeartWarningDialog.this.h + "index:" + HeartWarningDialog.this.i);
            }
        });
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.HeartWarningDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HeartWarningDialog.this.dismiss();
            }
        });
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.HeartWarningDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (HeartWarningDialog.this.j != null) {
                    XLog.tag("HeartTest").d("confirm SelectValue:" + HeartWarningDialog.this.h + "index:" + HeartWarningDialog.this.i);
                    HeartWarningDialog.this.j.onSelect(Integer.valueOf(HeartWarningDialog.this.h), HeartWarningDialog.this.i);
                }
                HeartWarningDialog.this.dismiss();
            }
        });
    }

    public void setCancelable(boolean z) {
        this.b.setCancelable(z);
    }

    public void setCanceledOnTouchOutside(boolean z) {
        this.b.setCanceledOnTouchOutside(z);
    }

    public void setCurr(int i) {
        this.i = i;
        this.c.setCurrentItem(i);
    }

    public void setListener(SelectTimeListener selectTimeListener) {
        this.j = selectTimeListener;
    }

    public void show() {
        this.b.show();
    }

    public static class Builder {
        public ConstraintLayout a;
        public View b;
        public Dialog c;
        public boolean d = true;
        public Context e;
        public int f;

        public Builder(Context context) {
            this.e = context;
            this.a = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_bottomdialog, (ViewGroup) null);
        }

        public HeartWarningDialog create() {
            HeartWarningDialog heartWarningDialog = new HeartWarningDialog();
            this.c = new Dialog(this.e, R.style.BottomDialog);
            this.b.measure(0, 0);
            this.a.measure(0, 0);
            this.c.setContentView(this.a);
            Window window = this.c.getWindow();
            window.setGravity(80);
            if (this.d) {
                window.setWindowAnimations(R.style.DialogAnimation);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = (int) HeartWarningDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.c.show();
            heartWarningDialog.b = this.c;
            heartWarningDialog.a = this.b;
            return heartWarningDialog;
        }

        public Builder setContentView(int i) {
            this.f = i;
            this.b = LayoutInflater.from(this.e).inflate(this.f, this.a);
            return this;
        }

        public Builder setHasAnimation(boolean z) {
            this.d = z;
            return this;
        }

        public Builder setContentView(View view) {
            this.b = view;
            this.a.addView(view);
            return this;
        }
    }

    private HeartWarningDialog() {
        this.d = new ArrayList();
        this.i = 0;
    }
}
