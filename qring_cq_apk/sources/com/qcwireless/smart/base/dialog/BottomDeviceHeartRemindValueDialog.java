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
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.ArrayList;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class BottomDeviceHeartRemindValueDialog {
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
    public boolean k;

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

    public void initData(Context context) {
        this.c = (WheelView) this.a.findViewById(R.id.wheel_view_second);
        this.f = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.g = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        this.h = (TextView) this.a.findViewById(R.id.tv_dialog_title);
        if (this.k) {
            this.d.add(100 + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(100));
            this.d.add(110 + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(110));
            this.d.add(120 + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(120));
            this.d.add(GattError.GATT_WRONG_STATE + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(GattError.GATT_WRONG_STATE));
            this.d.add(GattError.GATT_SERVICE_STARTED + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(GattError.GATT_SERVICE_STARTED));
            this.d.add(150 + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(150));
        } else {
            this.d.add(40 + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(40));
            this.d.add(45 + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(45));
            this.d.add(50 + context.getString(R.string.qc_text_89));
            this.e.add(String.valueOf(50));
        }
        this.d.add(context.getString(R.string.qc_text_6666063));
        this.e.add(String.valueOf(0));
        this.c.setAdapter(new ArrayWheelAdapter(this.d));
        this.c.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.c.setTextSize(30.0f);
        this.c.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.c.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.c.setItemsVisibleCount(5);
        this.c.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomDeviceHeartRemindValueDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i) {
                BottomDeviceHeartRemindValueDialog bottomDeviceHeartRemindValueDialog = BottomDeviceHeartRemindValueDialog.this;
                bottomDeviceHeartRemindValueDialog.i = (String) bottomDeviceHeartRemindValueDialog.e.get(i);
            }
        });
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomDeviceHeartRemindValueDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDeviceHeartRemindValueDialog.this.dismiss();
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomDeviceHeartRemindValueDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BottomDeviceHeartRemindValueDialog.this.j != null && !TextUtils.isEmpty(BottomDeviceHeartRemindValueDialog.this.i)) {
                    BottomDeviceHeartRemindValueDialog.this.j.showSecond(BottomDeviceHeartRemindValueDialog.this.i);
                }
                BottomDeviceHeartRemindValueDialog.this.dismiss();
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
        public boolean g;

        public Builder(Context context) {
            this.e = context;
            this.a = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_bottomdialog, (ViewGroup) null);
        }

        public BottomDeviceHeartRemindValueDialog create() {
            BottomDeviceHeartRemindValueDialog bottomDeviceHeartRemindValueDialog = new BottomDeviceHeartRemindValueDialog();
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
            attributes.y = (int) BottomDeviceHeartRemindValueDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            bottomDeviceHeartRemindValueDialog.k = this.g;
            this.c.show();
            bottomDeviceHeartRemindValueDialog.b = this.c;
            bottomDeviceHeartRemindValueDialog.a = this.b;
            return bottomDeviceHeartRemindValueDialog;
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

        public void setTooHigh(boolean z) {
            this.g = z;
        }

        public Builder setContentView(View view) {
            this.b = view;
            this.a.addView(view);
            return this;
        }
    }

    private BottomDeviceHeartRemindValueDialog() {
        this.d = new ArrayList();
        this.e = new ArrayList();
    }
}
