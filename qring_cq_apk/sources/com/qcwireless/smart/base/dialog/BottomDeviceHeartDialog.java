package com.qcwireless.smart.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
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
public class BottomDeviceHeartDialog {
    public View a;
    public Dialog b;
    public WheelView c;
    public List d;
    public List e;
    public TextView f;
    public TextView g;
    public TextView h;
    public String i;
    public SelectSecondListener j;
    public int k;

    public interface SelectSecondListener {
        void showSecond(String str);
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

    public SelectSecondListener getListener() {
        return this.j;
    }

    public int getMinStart() {
        return this.k;
    }

    public void initData(Context context) {
        this.c = (WheelView) this.a.findViewById(R.id.wheel_view_second);
        this.f = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.g = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        TextView textView = (TextView) this.a.findViewById(R.id.tv_dialog_title);
        this.h = textView;
        textView.setText(R.string.qc_text_5008);
        int i = this.k;
        if (i == 5) {
            this.d.add(5 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(5));
            this.d.add(10 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(10));
            this.d.add(15 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(15));
            this.d.add(20 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(20));
        } else if (i == 10) {
            this.d.add(10 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(10));
            this.d.add(15 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(15));
            this.d.add(20 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(20));
        } else if (i == 15) {
            this.d.add(15 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(15));
            this.d.add(20 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(20));
        } else if (i == 20) {
            this.d.add(20 + context.getString(R.string.qc_text_8087));
            this.e.add(String.valueOf(20));
        }
        this.d.add(30 + context.getString(R.string.qc_text_8087));
        this.e.add(String.valueOf(30));
        this.d.add(60 + context.getString(R.string.qc_text_8087));
        this.e.add(String.valueOf(60));
        this.d.add(context.getString(R.string.qc_text_6666063));
        this.e.add(String.valueOf(99));
        this.c.setAdapter(new ArrayWheelAdapter(this.d));
        this.c.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.c.setTextSize(30.0f);
        this.c.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.c.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.c.setItemsVisibleCount(5);
        this.c.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomDeviceHeartDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i2) {
                BottomDeviceHeartDialog bottomDeviceHeartDialog = BottomDeviceHeartDialog.this;
                bottomDeviceHeartDialog.i = (String) bottomDeviceHeartDialog.e.get(i2);
            }
        });
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomDeviceHeartDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDeviceHeartDialog.this.dismiss();
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomDeviceHeartDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BottomDeviceHeartDialog.this.j != null && !TextUtils.isEmpty(BottomDeviceHeartDialog.this.i)) {
                    BottomDeviceHeartDialog.this.j.showSecond(BottomDeviceHeartDialog.this.i);
                }
                BottomDeviceHeartDialog.this.dismiss();
            }
        });
    }

    public void setCancelable(boolean z) {
        this.b.setCancelable(z);
    }

    public void setCanceledOnTouchOutside(boolean z) {
        this.b.setCanceledOnTouchOutside(z);
    }

    public void setCurrItemText(String str) {
        XLog.i(str);
        if (this.c != null) {
            for (int i = 0; i < this.d.size(); i++) {
                if (((String) this.d.get(i)).equalsIgnoreCase(str)) {
                    this.i = (String) this.e.get(i);
                    this.c.setCurrentItem(i);
                    return;
                }
            }
        }
    }

    public void setListener(SelectSecondListener selectSecondListener) {
        this.j = selectSecondListener;
    }

    public void setMinStart(int i) {
        this.k = i;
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

        public BottomDeviceHeartDialog create() {
            BottomDeviceHeartDialog bottomDeviceHeartDialog = new BottomDeviceHeartDialog();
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
            attributes.y = (int) BottomDeviceHeartDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.c.show();
            bottomDeviceHeartDialog.b = this.c;
            bottomDeviceHeartDialog.a = this.b;
            return bottomDeviceHeartDialog;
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

    private BottomDeviceHeartDialog() {
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.k = 5;
    }
}
