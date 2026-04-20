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
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.ArrayWheelAdapter;
import java.util.ArrayList;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class BottomTimeDialog {
    public View a;
    public Dialog b;
    public WheelView c;
    public WheelView d;
    public List e;
    public List f;
    public TextView g;
    public TextView h;
    public TextView i;
    public int j;
    public int k;
    public TimeListener l;

    public interface TimeListener {
        void min(int i);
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

    public TimeListener getListener() {
        return this.l;
    }

    public void initData(Context context) {
        this.c = (WheelView) this.a.findViewById(R.id.wheel_view_hour);
        this.d = (WheelView) this.a.findViewById(R.id.wheel_view_min);
        this.g = (TextView) this.a.findViewById(R.id.tv_dialog_title);
        this.h = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.i = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        for (int i = 0; i <= 23; i++) {
            if (i < 10) {
                this.e.add("0" + i);
            } else {
                this.e.add(i + "");
            }
        }
        for (int i2 = 0; i2 < 60; i2++) {
            if (i2 < 10) {
                this.f.add("0" + i2);
            } else {
                this.f.add(i2 + "");
            }
        }
        this.c.setAdapter(new ArrayWheelAdapter(this.e));
        this.c.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.c.setTextSize(30.0f);
        this.c.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.c.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.d.setAdapter(new ArrayWheelAdapter(this.f));
        this.d.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.d.setTextSize(30.0f);
        this.d.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.d.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.c.setItemsVisibleCount(5);
        this.d.setItemsVisibleCount(5);
        this.c.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomTimeDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i3) {
                BottomTimeDialog.this.j = i3;
            }
        });
        this.d.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomTimeDialog.2
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i3) {
                BottomTimeDialog.this.k = i3;
            }
        });
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomTimeDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomTimeDialog.this.dismiss();
            }
        });
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomTimeDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BottomTimeDialog.this.l != null) {
                    BottomTimeDialog.this.l.min((BottomTimeDialog.this.j * 60) + BottomTimeDialog.this.k);
                }
                BottomTimeDialog.this.dismiss();
            }
        });
    }

    public void setCancelable(boolean z) {
        this.b.setCancelable(z);
    }

    public void setCanceledOnTouchOutside(boolean z) {
        this.b.setCanceledOnTouchOutside(z);
    }

    public void setCurrTime(int i, int i2) {
        this.c.setCurrentItem(i);
        this.d.setCurrentItem(i2);
        this.j = i;
        this.k = i2;
    }

    public void setListener(TimeListener timeListener) {
        this.l = timeListener;
    }

    public void setTitle(String str) {
        this.g.setText(str);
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

        public BottomTimeDialog create() {
            BottomTimeDialog bottomTimeDialog = new BottomTimeDialog();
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
            attributes.y = (int) BottomTimeDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.c.show();
            bottomTimeDialog.b = this.c;
            bottomTimeDialog.a = this.b;
            return bottomTimeDialog;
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

    private BottomTimeDialog() {
        this.e = new ArrayList();
        this.f = new ArrayList();
    }
}
