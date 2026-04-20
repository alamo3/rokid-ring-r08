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
public class BottomYMDDialog {
    public View a;
    public Dialog b;
    public TextView c;
    public WheelView d;
    public WheelView e;
    public WheelView f;
    public DialogSaveClickListener g;
    public TextView h;
    public TextView i;
    public int j;
    public int k;
    public int l;
    public List m;
    public List n;
    public List o;
    public ArrayWheelAdapter p;
    public MonthArrayWheelAdapter q;
    public int r;
    public Map s;
    public Context t;

    public interface DialogSaveClickListener {
        void itemClick(int i, int i2, int i3);
    }

    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initDays(Context context) {
        this.t = context;
        this.o = new ArrayList();
        int daysOfMonth = DateUtil.getDaysOfMonth(new DateUtil(this.j, this.k, 10).toDate());
        for (int i = 1; i <= daysOfMonth; i++) {
            if (i < 10) {
                this.o.add("0" + i);
            } else {
                this.o.add(i + "");
            }
        }
        this.f.setAdapter(new ArrayWheelAdapter(this.o));
        this.f.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.f.setTextSize(30.0f);
        this.f.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.f.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.f.setItemsVisibleCount(5);
        this.f.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomYMDDialog.5
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i2) {
                BottomYMDDialog bottomYMDDialog = BottomYMDDialog.this;
                bottomYMDDialog.l = Integer.parseInt((String) bottomYMDDialog.o.get(i2));
            }
        });
    }

    public void dismiss() {
        this.b.dismiss();
    }

    public View getContentView() {
        return this.a;
    }

    public DialogSaveClickListener getListener() {
        return this.g;
    }

    public void initData(final Context context) {
        this.t = context;
        this.s.put(1, context.getString(R.string.qc_text_435));
        this.s.put(2, context.getString(R.string.qc_text_436));
        this.s.put(3, context.getString(R.string.qc_text_437));
        this.s.put(4, context.getString(R.string.qc_text_438));
        this.s.put(5, context.getString(R.string.qc_text_439));
        this.s.put(6, context.getString(R.string.qc_text_440));
        this.s.put(7, context.getString(R.string.qc_text_441));
        this.s.put(8, context.getString(R.string.qc_text_442));
        this.s.put(9, context.getString(R.string.qc_text_443));
        this.s.put(10, context.getString(R.string.qc_text_444));
        this.s.put(11, context.getString(R.string.qc_text_445));
        this.s.put(12, context.getString(R.string.qc_text_446));
        this.c = (TextView) this.a.findViewById(R.id.tv_dialog_title);
        this.d = (WheelView) this.a.findViewById(R.id.wheel_view_year);
        this.e = (WheelView) this.a.findViewById(R.id.wheel_view_month);
        this.f = (WheelView) this.a.findViewById(R.id.wheel_view_day);
        this.h = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.i = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        this.m = new ArrayList();
        for (int i = this.r; i <= new DateUtil().getYear(); i++) {
            this.m.add(i + "");
        }
        ArrayWheelAdapter arrayWheelAdapter = new ArrayWheelAdapter(this.m);
        this.p = arrayWheelAdapter;
        this.d.setAdapter(arrayWheelAdapter);
        this.d.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.d.setTextSize(30.0f);
        this.d.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.d.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.d.setItemsVisibleCount(5);
        this.d.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomYMDDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i2) {
                BottomYMDDialog bottomYMDDialog = BottomYMDDialog.this;
                bottomYMDDialog.j = Integer.parseInt((String) bottomYMDDialog.m.get(i2));
            }
        });
        this.n = new ArrayList();
        for (int i2 = 1; i2 <= 12; i2++) {
            if (i2 < 10) {
                this.n.add("0" + i2);
            } else {
                this.n.add(i2 + "");
            }
        }
        MonthArrayWheelAdapter monthArrayWheelAdapter = new MonthArrayWheelAdapter(this.n, (Map<Integer, String>) this.s);
        this.q = monthArrayWheelAdapter;
        this.e.setAdapter(monthArrayWheelAdapter);
        this.e.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.e.setTextSize(30.0f);
        this.e.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.e.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.e.setItemsVisibleCount(5);
        this.e.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomYMDDialog.2
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i3) {
                BottomYMDDialog bottomYMDDialog = BottomYMDDialog.this;
                bottomYMDDialog.k = Integer.parseInt((String) bottomYMDDialog.n.get(i3));
                BottomYMDDialog.this.initDays(context);
            }
        });
        initDays(context);
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomYMDDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomYMDDialog.this.dismiss();
            }
        });
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomYMDDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BottomYMDDialog.this.g != null) {
                    BottomYMDDialog.this.g.itemClick(BottomYMDDialog.this.j, BottomYMDDialog.this.k, BottomYMDDialog.this.l);
                    BottomYMDDialog.this.dismiss();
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

    public void setCurrItem(int i, int i2, int i3) {
        int i4 = 0;
        if (this.d != null) {
            int i5 = 0;
            while (true) {
                if (i5 >= this.m.size()) {
                    break;
                }
                if ((i + "").equalsIgnoreCase((String) this.m.get(i5))) {
                    this.j = Integer.parseInt((String) this.m.get(i5));
                    break;
                }
                i5++;
            }
            this.d.setCurrentItem(this.j - this.r);
        }
        if (this.e != null) {
            int i6 = 0;
            while (true) {
                if (i6 >= this.n.size()) {
                    break;
                }
                if (i2 == Integer.parseInt((String) this.n.get(i6))) {
                    this.k = Integer.parseInt((String) this.n.get(i6));
                    break;
                }
                i6++;
            }
            this.e.setCurrentItem(this.k - 1);
        }
        initDays(this.t);
        if (this.f != null) {
            while (true) {
                if (i4 >= this.o.size()) {
                    break;
                }
                if (i3 == Integer.parseInt((String) this.o.get(i4))) {
                    this.l = Integer.parseInt((String) this.o.get(i4));
                    break;
                }
                i4++;
            }
            this.f.setCurrentItem(this.l - 1);
        }
    }

    public void setDialogTitle(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setListener(DialogSaveClickListener dialogSaveClickListener) {
        this.g = dialogSaveClickListener;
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
                this.a = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_dialog_dmy_view, (ViewGroup) null);
            } else {
                this.a = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_dialog_ymd_view, (ViewGroup) null);
            }
            this.b = this.a;
        }

        public BottomYMDDialog create() {
            BottomYMDDialog bottomYMDDialog = new BottomYMDDialog();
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
            attributes.y = (int) BottomYMDDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.c.show();
            bottomYMDDialog.b = this.c;
            bottomYMDDialog.a = this.b;
            return bottomYMDDialog;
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

    private BottomYMDDialog() {
        this.r = 1920;
        this.s = new HashMap();
    }
}
