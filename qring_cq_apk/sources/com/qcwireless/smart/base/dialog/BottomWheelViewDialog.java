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
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class BottomWheelViewDialog {
    public View a;
    public Dialog b;
    public TextView c;
    public WheelView d;
    public SaveClickListener e;
    public TextView f;
    public TextView g;
    public int h;
    public TextView i;
    public List j;

    public interface SaveClickListener {
        void itemClick(int i);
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

    public SaveClickListener getListener() {
        return this.e;
    }

    public void initData(Context context, List<String> list) {
        this.c = (TextView) this.a.findViewById(R.id.tv_dialog_title);
        this.d = (WheelView) this.a.findViewById(R.id.wheel_view);
        this.f = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.g = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        this.i = (TextView) this.a.findViewById(R.id.dialog_unit);
        this.j = list;
        this.d.setAdapter(new ArrayWheelAdapter(list));
        this.d.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.d.setTextSize(30.0f);
        this.d.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.d.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.d.setItemsVisibleCount(5);
        this.d.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomWheelViewDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i) {
                BottomWheelViewDialog.this.h = i;
            }
        });
        this.f.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomWheelViewDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomWheelViewDialog.this.dismiss();
            }
        });
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomWheelViewDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BottomWheelViewDialog.this.e != null) {
                    BottomWheelViewDialog.this.e.itemClick(BottomWheelViewDialog.this.h);
                    BottomWheelViewDialog.this.dismiss();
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

    public void setCurrItem(int i) {
        WheelView wheelView = this.d;
        if (wheelView != null) {
            this.h = i;
            wheelView.setCurrentItem(i);
        }
    }

    public void setCurrItemText(String str) {
        if (this.d != null) {
            for (int i = 0; i < this.j.size(); i++) {
                if (((String) this.j.get(i)).equalsIgnoreCase(str)) {
                    this.h = i;
                    this.d.setCurrentItem(i);
                    return;
                }
            }
        }
    }

    public void setCyclic(boolean z) {
        this.d.setCyclic(z);
    }

    public void setDialogTitle(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setListener(SaveClickListener saveClickListener) {
        this.e = saveClickListener;
    }

    public void setUnitText(String str) {
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(str);
        }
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
            ConstraintLayout constraintLayout = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_dialog_wheel_view, (ViewGroup) null);
            this.a = constraintLayout;
            this.b = constraintLayout;
        }

        public BottomWheelViewDialog create() {
            BottomWheelViewDialog bottomWheelViewDialog = new BottomWheelViewDialog();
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
            attributes.y = (int) BottomWheelViewDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.c.show();
            bottomWheelViewDialog.b = this.c;
            bottomWheelViewDialog.a = this.b;
            return bottomWheelViewDialog;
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

    private BottomWheelViewDialog() {
    }
}
