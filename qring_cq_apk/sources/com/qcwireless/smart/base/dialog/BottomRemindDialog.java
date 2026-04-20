package com.qcwireless.smart.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.contrarywind.listener.OnItemSelectedListener;
import com.contrarywind.view.WheelView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.ArrayWheelAdapter;
import com.qcwireless.smart.base.dialog.adapter.EasyAdapter;
import com.qcwireless.smart.base.dialog.bean.WeekRepeat;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class BottomRemindDialog {
    public View a;
    public Dialog b;
    public WheelView c;
    public WheelView d;
    public RecyclerView e;
    public List f;
    public List g;
    public List h;
    public ModeAdapter i;
    public RemindDialogListener j;
    public TextView k;
    public TextView l;
    public EditText m;
    public int n;
    public int o;
    public String p;
    public int q;

    public class ModeAdapter extends EasyAdapter<MyViewHolder> {
        public LayoutInflater h;
        public Context i;

        public ModeAdapter(Context context) {
            this.i = context;
            this.h = LayoutInflater.from(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return BottomRemindDialog.this.h.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new MyViewHolder(this.h.inflate(R.layout.recycleview_item_week, viewGroup, false));
        }

        @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter
        public void whenBindViewHolder(MyViewHolder myViewHolder, int i) {
            myViewHolder.a.setText(((WeekRepeat) BottomRemindDialog.this.h.get(i)).getDay());
            if (((WeekRepeat) BottomRemindDialog.this.h.get(i)).isCheck()) {
                myViewHolder.b.setBackgroundResource(R.mipmap.qc_check_on);
            } else {
                myViewHolder.b.setBackgroundResource(R.mipmap.qc_check_off);
            }
        }
    }

    public class MyTextWatcher implements TextWatcher {
        public CharSequence a;
        public EditText b;
        public int c;

        public MyTextWatcher(EditText editText, int i) {
            this.b = editText;
            this.c = i;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Editable text = this.b.getText();
            if (text.toString().getBytes().length > this.c) {
                int selectionEnd = Selection.getSelectionEnd(text);
                this.b.setText(BottomRemindDialog.this.getWholeText(text.toString(), this.c));
                Editable text2 = this.b.getText();
                if (selectionEnd > text2.length()) {
                    selectionEnd = text2.length();
                }
                Selection.setSelection(text2, selectionEnd);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.a = charSequence;
        }
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView a;
        public ImageView b;

        public MyViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_week_name);
            this.b = (ImageView) view.findViewById(R.id.image_week);
        }
    }

    public interface RemindDialogListener {
        void time(int i, int i2, String str, int i3);
    }

    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void modifyWeek() {
        int i;
        byte b = 0;
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            switch (i2) {
                case 0:
                    if (((WeekRepeat) this.h.get(0)).isCheck()) {
                        i = b | 1;
                        b = (byte) i;
                    }
                    break;
                case 1:
                    if (((WeekRepeat) this.h.get(1)).isCheck()) {
                        i = b | 2;
                        b = (byte) i;
                    }
                    break;
                case 2:
                    if (((WeekRepeat) this.h.get(2)).isCheck()) {
                        i = b | 4;
                        b = (byte) i;
                    }
                    break;
                case 3:
                    if (((WeekRepeat) this.h.get(3)).isCheck()) {
                        i = b | 8;
                        b = (byte) i;
                    }
                    break;
                case 4:
                    if (((WeekRepeat) this.h.get(4)).isCheck()) {
                        i = b | 16;
                        b = (byte) i;
                    }
                    break;
                case 5:
                    if (((WeekRepeat) this.h.get(5)).isCheck()) {
                        i = b | 32;
                        b = (byte) i;
                    }
                    break;
                case 6:
                    if (((WeekRepeat) this.h.get(6)).isCheck()) {
                        i = b | 64;
                        b = (byte) i;
                    }
                    break;
            }
        }
        this.q = b;
    }

    private void weekInit(Context context, int i) {
        this.h.clear();
        this.q = i;
        if ((i & 1) != 0) {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_208), true));
        } else {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_208), false));
        }
        if ((i & 2) != 0) {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_202), true));
        } else {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_202), false));
        }
        if ((i & 4) != 0) {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_203), true));
        } else {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_203), false));
        }
        if ((i & 8) != 0) {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_204), true));
        } else {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_204), false));
        }
        if ((i & 16) != 0) {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_205), true));
        } else {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_205), false));
        }
        if ((i & 32) != 0) {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_206), true));
        } else {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_206), false));
        }
        if ((i & 64) != 0) {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_207), true));
        } else {
            this.h.add(new WeekRepeat(context.getString(R.string.qc_text_207), false));
        }
        this.i.notifyDataSetChanged();
    }

    public void dismiss() {
        this.b.dismiss();
    }

    public View getContentView() {
        return this.a;
    }

    public RemindDialogListener getListener() {
        return this.j;
    }

    public String getTitle() {
        return TextUtils.isEmpty(this.m.getText().toString()) ? "" : this.m.getText().toString();
    }

    public String getWholeText(String str, int i) {
        if (str == null) {
            return str;
        }
        try {
            if (str.getBytes("utf-8").length <= i) {
                return str;
            }
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = 0;
                    break;
                }
                char c = charArray[i2];
                i3 = (c < 0 || c > 127) ? (c < 128 || c > 2047) ? i3 + 3 : i3 + 2 : i3 + 1;
                if (i3 > i) {
                    break;
                }
                i2++;
            }
            return String.valueOf(charArray, 0, i2);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public void initData(Context context, int i) {
        this.c = (WheelView) this.a.findViewById(R.id.wheel_view_hour);
        this.d = (WheelView) this.a.findViewById(R.id.wheel_view_min);
        this.e = (RecyclerView) this.a.findViewById(R.id.week_day_recycler);
        this.k = (TextView) this.a.findViewById(R.id.tv_dialog_cancel);
        this.l = (TextView) this.a.findViewById(R.id.tv_dialog_confirm);
        this.m = (EditText) this.a.findViewById(R.id.tv_dialog_title);
        ModeAdapter modeAdapter = new ModeAdapter(context);
        this.i = modeAdapter;
        modeAdapter.setSelectMode(EasyAdapter.SelectMode.MULTI_SELECT);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(1);
        this.e.setLayoutManager(linearLayoutManager);
        this.e.setAdapter(this.i);
        this.i.notifyDataSetChanged();
        for (int i2 = 0; i2 < 24; i2++) {
            if (i2 < 10) {
                this.f.add("0" + i2);
            } else {
                this.f.add(i2 + "");
            }
        }
        for (int i3 = 0; i3 < 60; i3++) {
            if (i3 < 10) {
                this.g.add("0" + i3);
            } else {
                this.g.add(i3 + "");
            }
        }
        EditText editText = this.m;
        editText.addTextChangedListener(new MyTextWatcher(editText, 27));
        this.c.setAdapter(new ArrayWheelAdapter(this.f));
        this.c.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.c.setTextSize(30.0f);
        this.c.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.c.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.d.setAdapter(new ArrayWheelAdapter(this.g));
        this.d.setTextColorCenter(SkinCompatResources.getColor(context, R.color.color_FF6A00));
        this.d.setTextSize(30.0f);
        this.d.setDividerColor(ContextCompat.getColor(context, R.color.dialog_wheel_driver));
        this.d.setTextColorOut(ContextCompat.getColor(context, R.color.dialog_wheel_text_out));
        this.c.setItemsVisibleCount(5);
        this.d.setItemsVisibleCount(5);
        this.c.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomRemindDialog.1
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i4) {
                BottomRemindDialog.this.n = i4;
            }
        });
        this.d.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.qcwireless.smart.base.dialog.BottomRemindDialog.2
            @Override // com.contrarywind.listener.OnItemSelectedListener
            public void onItemSelected(int i4) {
                BottomRemindDialog.this.o = i4;
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomRemindDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomRemindDialog.this.dismiss();
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomRemindDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomRemindDialog bottomRemindDialog = BottomRemindDialog.this;
                RemindDialogListener remindDialogListener = bottomRemindDialog.j;
                if (remindDialogListener != null) {
                    remindDialogListener.time(bottomRemindDialog.n, BottomRemindDialog.this.o, BottomRemindDialog.this.getTitle(), BottomRemindDialog.this.q);
                }
                BottomRemindDialog.this.dismiss();
            }
        });
        this.i.setOnItemMultiSelectListener(new EasyAdapter.OnItemMultiSelectListener() { // from class: com.qcwireless.smart.base.dialog.BottomRemindDialog.5
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemMultiSelectListener
            public void onSelected(EasyAdapter.Operation operation, int i4, boolean z) {
                ((WeekRepeat) BottomRemindDialog.this.h.get(i4)).setCheck(!((WeekRepeat) BottomRemindDialog.this.h.get(i4)).isCheck());
                BottomRemindDialog.this.modifyWeek();
            }
        });
        weekInit(context, i);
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
        this.n = i;
        this.o = i2;
    }

    public void setListener(RemindDialogListener remindDialogListener) {
        this.j = remindDialogListener;
    }

    public void setTitle(String str) {
        this.m.setText(str);
        this.p = str;
    }

    public void setTitleGone() {
        this.m.setVisibility(8);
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

        public BottomRemindDialog create() {
            BottomRemindDialog bottomRemindDialog = new BottomRemindDialog();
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
            attributes.y = (int) BottomRemindDialog.dp2px(this.e, 16.0f);
            attributes.width = this.e.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.c.show();
            bottomRemindDialog.b = this.c;
            bottomRemindDialog.a = this.b;
            return bottomRemindDialog;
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

    private BottomRemindDialog() {
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
    }
}
