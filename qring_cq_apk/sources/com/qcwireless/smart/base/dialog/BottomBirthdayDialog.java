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
import com.oudmon.qc_utils.date.DateUtil;
import com.oudmon.qc_utils.date.LanguageUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.ArrayWheelAdapter;
import com.qcwireless.smart.base.dialog.adapter.MonthArrayWheelAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class BottomBirthdayDialog {
    public View a;
    public Dialog b;
    public TextView c;
    public WheelView d;
    public WheelView e;
    public DialogSaveClickListener f;
    public TextView g;
    public TextView h;
    public int i;
    public int j;
    public List k;
    public List l;
    public ArrayWheelAdapter m;
    public MonthArrayWheelAdapter n;
    public int o;
    public Map p;

    public interface DialogSaveClickListener {
        void itemClick(int i, int i2);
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

    public DialogSaveClickListener getListener() {
        return this.f;
    }

    public void initData(Context context) {
        this.p.put(1, context.getString(R.string.qc_text_435));
        this.p.put(2, context.getString(R.string.qc_text_436));
        this.p.put(3, context.getString(R.string.qc_text_437));
        this.p.put(4, context.getString(R.string.qc_text_438));
        this.p.put(5, context.getString(R.string.qc_text_439));
        this.p.put(6, context.getString(R.string.qc_text_440));
        this.p.put(7, context.getString(R.string.qc_text_441));
        this.p.put(8, context.getString(R.string.qc_text_442));
        this.p.put(9, context.getString(R.string.qc_text_443));
        this.p.put(10, context.getString(R.string.qc_text_444));
        this.p.put(11, context.getString(R.string.qc_text_445));
        this.p.put(12, context.getString(R.string.qc_text_446));
        this.c = (TextView) this.a.findViewById(R.id.tv_dialog_title);
        this.d = (WheelView) this.a.findViewById(R.id.wheel_view_year);
        this.e = (WheelView) this.a.findViewById(R.id.wheel_view_month);
        this.g = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.h = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        this.k = new ArrayList();
        for (int i = this.o; i <= new DateUtil().getYear(); i++) {
            this.k.add(i + "");
        }
        ArrayWheelAdapter arrayWheelAdapter = new ArrayWheelAdapter(this.k);
        this.m = arrayWheelAdapter;
        this.d.setAdapter(arrayWheelAdapter);
        this.d.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.d.setTextSize(30.0f);
        this.d.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.d.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.d.setItemsVisibleCount(5);
        this.d.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomBirthdayDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i2) {
                BottomBirthdayDialog bottomBirthdayDialog = BottomBirthdayDialog.this;
                bottomBirthdayDialog.i = Integer.parseInt((String) bottomBirthdayDialog.k.get(i2));
            }
        });
        this.l = new ArrayList();
        for (int i2 = 1; i2 <= 12; i2++) {
            if (i2 < 10) {
                this.l.add("0" + i2);
            } else {
                this.l.add(i2 + "");
            }
        }
        MonthArrayWheelAdapter monthArrayWheelAdapter = new MonthArrayWheelAdapter(this.l, (Map<Integer, String>) this.p);
        this.n = monthArrayWheelAdapter;
        this.e.setAdapter(monthArrayWheelAdapter);
        this.e.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.e.setTextSize(30.0f);
        this.e.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.e.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.e.setItemsVisibleCount(5);
        this.e.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomBirthdayDialog.2
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i3) {
                BottomBirthdayDialog bottomBirthdayDialog = BottomBirthdayDialog.this;
                bottomBirthdayDialog.j = Integer.parseInt((String) bottomBirthdayDialog.l.get(i3));
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomBirthdayDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomBirthdayDialog.this.dismiss();
            }
        });
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomBirthdayDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BottomBirthdayDialog.this.f != null) {
                    BottomBirthdayDialog.this.f.itemClick(BottomBirthdayDialog.this.i, BottomBirthdayDialog.this.j);
                    BottomBirthdayDialog.this.dismiss();
                }
            }
        });
    }

    public void setCancelable(boolean z) {
        this.b.setCancelable(z);
    }

    public void setCanceledOnTouchOutside(boolean z) {
        this.b.setCanceledOnTouchOutside(z);
    }

    public void setCurrItem(int i, int i2) {
        int i3 = 0;
        if (this.d != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= this.k.size()) {
                    break;
                }
                if ((i + "").equalsIgnoreCase((String) this.k.get(i4))) {
                    this.i = Integer.parseInt((String) this.k.get(i4));
                    break;
                }
                i4++;
            }
            this.d.setCurrentItem(this.i - this.o);
        }
        if (this.e != null) {
            while (true) {
                if (i3 >= this.l.size()) {
                    break;
                }
                if (i2 == Integer.parseInt((String) this.l.get(i3))) {
                    this.j = Integer.parseInt((String) this.l.get(i3));
                    break;
                }
                i3++;
            }
            this.e.setCurrentItem(this.j - 1);
        }
    }

    public void setDialogTitle(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setListener(DialogSaveClickListener dialogSaveClickListener) {
        this.f = dialogSaveClickListener;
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
            if (LanguageUtil.changeDateFormat()) {
                this.a = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_dialog_birthday_m_y_view, (ViewGroup) null);
            } else {
                this.a = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_dialog_birthday_view, (ViewGroup) null);
            }
            this.b = this.a;
        }

        public BottomBirthdayDialog create() {
            BottomBirthdayDialog bottomBirthdayDialog = new BottomBirthdayDialog();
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
            attributes.y = (int) BottomBirthdayDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.c.show();
            bottomBirthdayDialog.b = this.c;
            bottomBirthdayDialog.a = this.b;
            return bottomBirthdayDialog;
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

    private BottomBirthdayDialog() {
        this.o = 1920;
        this.p = new HashMap();
    }
}
