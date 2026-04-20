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
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class BottomHeightWeightDialog {
    public View a;
    public Dialog b;
    public TextView c;
    public WheelView d;
    public WheelView e;
    public DialogSaveClickListener f;
    public TextView g;
    public TextView h;
    public List i;
    public List j;
    public List k;
    public ArrayWheelAdapter l;
    public Context m;
    public boolean n;
    public int o;
    public int p;
    public boolean q;
    public int r;
    public int s;
    public int t;
    public int u;

    public interface DialogSaveClickListener {
        void itemClick(int i, boolean z, boolean z2);
    }

    public static float cm2Inch(float f) {
        try {
            return Math.round(f / 2.54f);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float inch2Cm(int i) {
        return i * 2.54f;
    }

    public static float kg2Lbs(float f) {
        return new BigDecimal(((double) f) * 2.2046226d).floatValue();
    }

    public static float lbs2Kg(float f) {
        return new BigDecimal(f * 0.45359f).floatValue();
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

    public void initData(Context context, List<String> list, List<String> list2, boolean z, boolean z2) {
        this.m = context;
        this.c = (TextView) this.a.findViewById(R.id.tv_dialog_title);
        this.d = (WheelView) this.a.findViewById(R.id.wheel_view);
        this.e = (WheelView) this.a.findViewById(R.id.wheel_view_unit);
        this.g = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.h = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        this.j = list;
        this.k = list2;
        if (z) {
            this.n = true;
            this.i = list;
        } else {
            this.n = false;
            this.i = list2;
        }
        initData();
        ArrayList arrayList = new ArrayList();
        if (z2) {
            this.q = true;
            arrayList.add("cm");
            arrayList.add("Ft-in");
        } else {
            this.q = false;
            arrayList.add("kg");
            arrayList.add("lbs");
        }
        this.e.setAdapter(new ArrayWheelAdapter(arrayList));
        this.e.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.e.setTextSize(30.0f);
        this.e.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.e.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.e.setItemsVisibleCount(2);
        this.e.setCyclic(false);
        this.e.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomHeightWeightDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i) {
                XLog.i(Integer.valueOf(i));
                if (i == BottomHeightWeightDialog.this.u) {
                    return;
                }
                BottomHeightWeightDialog.this.u = i;
                if (i == 0) {
                    BottomHeightWeightDialog.this.n = true;
                    BottomHeightWeightDialog bottomHeightWeightDialog = BottomHeightWeightDialog.this;
                    bottomHeightWeightDialog.i = bottomHeightWeightDialog.j;
                    if (BottomHeightWeightDialog.this.f != null) {
                        BottomHeightWeightDialog.this.f.itemClick(BottomHeightWeightDialog.this.r, true, false);
                    }
                    BottomHeightWeightDialog.this.initData();
                    return;
                }
                if (i == 1) {
                    BottomHeightWeightDialog bottomHeightWeightDialog2 = BottomHeightWeightDialog.this;
                    bottomHeightWeightDialog2.i = bottomHeightWeightDialog2.k;
                    BottomHeightWeightDialog.this.n = false;
                    if (BottomHeightWeightDialog.this.f != null) {
                        BottomHeightWeightDialog.this.f.itemClick(BottomHeightWeightDialog.this.r, false, false);
                    }
                    BottomHeightWeightDialog.this.initData();
                }
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomHeightWeightDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomHeightWeightDialog.this.dismiss();
            }
        });
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomHeightWeightDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BottomHeightWeightDialog.this.f != null) {
                    XLog.i(Integer.valueOf(BottomHeightWeightDialog.this.r));
                    BottomHeightWeightDialog.this.f.itemClick(BottomHeightWeightDialog.this.r, BottomHeightWeightDialog.this.n, true);
                    BottomHeightWeightDialog.this.dismiss();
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

    public void setCurrItem(int i, boolean z) {
        this.r = i;
        XLog.i(Integer.valueOf(i));
        if (this.e != null) {
            if (this.q) {
                if (z) {
                    this.d.setCurrentItem(i - this.p);
                    this.e.setCurrentItem(0);
                    return;
                } else {
                    this.d.setCurrentItem(((int) cm2Inch(i)) - this.o);
                    this.e.setCurrentItem(1);
                    return;
                }
            }
            if (z) {
                this.d.setCurrentItem(i - this.s);
                this.e.setCurrentItem(0);
                this.u = 0;
            } else {
                this.d.setCurrentItem(i - this.t);
                this.e.setCurrentItem(1);
                this.u = 1;
            }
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
            ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_dialog_height_weight_view, (ViewGroup) null);
            this.a = constraintLayout;
            this.b = constraintLayout;
        }

        public BottomHeightWeightDialog create() {
            BottomHeightWeightDialog bottomHeightWeightDialog = new BottomHeightWeightDialog();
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
            attributes.y = (int) BottomHeightWeightDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.c.show();
            bottomHeightWeightDialog.b = this.c;
            bottomHeightWeightDialog.a = this.b;
            return bottomHeightWeightDialog;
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

    private BottomHeightWeightDialog() {
        this.o = 13;
        this.p = 33;
        this.s = 30;
        this.t = 60;
        this.u = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        ArrayWheelAdapter arrayWheelAdapter = new ArrayWheelAdapter(this.i);
        this.l = arrayWheelAdapter;
        this.d.setAdapter(arrayWheelAdapter);
        this.d.setTextColorCenter(SkinCompatResources.getColor(this.m, R.color.color_FF6A00));
        this.d.setTextSize(30.0f);
        this.d.setDividerColor(ContextCompat.getColor(this.m, R.color.dialog_wheel_driver));
        this.d.setTextColorOut(ContextCompat.getColor(this.m, R.color.dialog_wheel_text_out));
        this.d.setItemsVisibleCount(5);
        this.d.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomHeightWeightDialog.4
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i) {
                if (!BottomHeightWeightDialog.this.q) {
                    BottomHeightWeightDialog bottomHeightWeightDialog = BottomHeightWeightDialog.this;
                    bottomHeightWeightDialog.r = Integer.parseInt((String) bottomHeightWeightDialog.i.get(i));
                    return;
                }
                if (BottomHeightWeightDialog.this.n) {
                    BottomHeightWeightDialog bottomHeightWeightDialog2 = BottomHeightWeightDialog.this;
                    bottomHeightWeightDialog2.r = Integer.parseInt((String) bottomHeightWeightDialog2.i.get(i));
                } else {
                    String str = (String) BottomHeightWeightDialog.this.i.get(i);
                    if (str.length() == 5) {
                        String strSubstring = str.substring(0, 1);
                        String strSubstring2 = str.substring(2, 3);
                        XLog.i(Integer.valueOf((Integer.parseInt(strSubstring) * 12) + Integer.parseInt(strSubstring2)));
                        BottomHeightWeightDialog.this.r = (int) BottomHeightWeightDialog.inch2Cm((Integer.parseInt(strSubstring) * 12) + Integer.parseInt(strSubstring2));
                    } else if (str.length() == 6) {
                        String strSubstring3 = str.substring(0, 1);
                        String strSubstring4 = str.substring(2, 4);
                        XLog.i(Integer.valueOf((Integer.parseInt(strSubstring3) * 12) + Integer.parseInt(strSubstring4)));
                        BottomHeightWeightDialog.this.r = (int) BottomHeightWeightDialog.inch2Cm((Integer.parseInt(strSubstring3) * 12) + Integer.parseInt(strSubstring4));
                    }
                }
                XLog.i(Integer.valueOf(BottomHeightWeightDialog.this.r));
            }
        });
        if (this.q) {
            if (this.n) {
                this.d.setCurrentItem(this.r - this.p);
                return;
            } else {
                this.d.setCurrentItem((int) (cm2Inch(this.r) - this.o));
                return;
            }
        }
        if (this.n) {
            int iRound = Math.round(lbs2Kg(this.r));
            this.r = iRound;
            this.d.setCurrentItem(iRound - this.s);
        } else {
            int iRound2 = Math.round(kg2Lbs(this.r));
            this.r = iRound2;
            this.d.setCurrentItem(iRound2 - this.t);
        }
    }
}
