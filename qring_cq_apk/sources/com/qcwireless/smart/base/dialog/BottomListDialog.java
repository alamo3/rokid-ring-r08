package com.qcwireless.smart.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.adapter.EasyAdapter;
import com.qcwireless.smart.base.dialog.bean.ListDataBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BottomListDialog {
    public View a;
    public Dialog b;
    public RecyclerView c;
    public TextView d;
    public TextView e;
    public List f;
    public ModeAdapter g;
    public DialogItemClickListener h;

    public static class Builder {
        public ConstraintLayout a;
        public Dialog b;
        public boolean c = true;
        public Context d;

        public Builder(Context context) {
            this.d = context;
            this.a = (ConstraintLayout) LayoutInflater.from(context).inflate(R.layout.layout_dialog_list, (ViewGroup) null);
        }

        public BottomListDialog create() {
            BottomListDialog bottomListDialog = new BottomListDialog();
            this.b = new Dialog(this.d, R.style.BottomDialog);
            this.a.measure(0, 0);
            this.b.setContentView(this.a);
            Window window = this.b.getWindow();
            window.setGravity(80);
            if (this.c) {
                window.setWindowAnimations(R.style.DialogAnimation);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = (int) BottomListDialog.dp2px(this.d, 16.0f);
            attributes.width = this.d.getResources().getDisplayMetrics().widthPixels;
            attributes.height = this.a.getMeasuredHeight();
            window.setAttributes(attributes);
            this.b.show();
            bottomListDialog.b = this.b;
            bottomListDialog.a = this.a;
            return bottomListDialog;
        }

        public Builder setHasAnimation(boolean z) {
            this.c = z;
            return this;
        }
    }

    public interface DialogItemClickListener {
        void onSelected(int i);
    }

    public class ModeAdapter extends EasyAdapter<MyViewHolder> {
        public LayoutInflater h;
        public Context i;

        public ModeAdapter(Context context) {
            this.i = context;
            this.h = LayoutInflater.from(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return BottomListDialog.this.f.size();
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
            myViewHolder.a.setText(((ListDataBean) BottomListDialog.this.f.get(i)).getLeftText());
            if (((ListDataBean) BottomListDialog.this.f.get(i)).isChecked()) {
                myViewHolder.b.setBackgroundResource(R.mipmap.qc_check_on);
            } else {
                myViewHolder.b.setBackgroundResource(R.mipmap.qc_check_off);
            }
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

    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public void dismiss() {
        this.b.dismiss();
    }

    public View getContentView() {
        return this.a;
    }

    public DialogItemClickListener getListener() {
        return this.h;
    }

    public void initView() {
        this.c = (RecyclerView) this.a.findViewById(R.id.dialog_rcv);
        this.d = (TextView) this.a.findViewById(R.id.dialog_cancel);
        this.e = (TextView) this.a.findViewById(R.id.dialog_title);
        ModeAdapter modeAdapter = new ModeAdapter(this.a.getContext());
        this.g = modeAdapter;
        modeAdapter.setSelectMode(EasyAdapter.SelectMode.SINGLE_SELECT);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.a.getContext());
        linearLayoutManager.setOrientation(1);
        this.c.setLayoutManager(linearLayoutManager);
        this.c.setAdapter(this.g);
        this.g.setOnItemSingleSelectListener(new EasyAdapter.OnItemSingleSelectListener() { // from class: com.qcwireless.smart.base.dialog.BottomListDialog.1
            @Override // com.qcwireless.smart.base.dialog.adapter.EasyAdapter.OnItemSingleSelectListener
            public void onSelected(int i, boolean z) {
                if (BottomListDialog.this.h != null) {
                    BottomListDialog.this.h.onSelected(i);
                }
                BottomListDialog.this.g.notifyDataSetChanged();
                BottomListDialog.this.dismiss();
            }
        });
        this.d.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.base.dialog.BottomListDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomListDialog.this.dismiss();
            }
        });
    }

    public void setCancelable(boolean z) {
        this.b.setCancelable(z);
    }

    public void setCanceledOnTouchOutside(boolean z) {
        this.b.setCanceledOnTouchOutside(z);
    }

    public void setData(List<ListDataBean> list) {
        if (list == null) {
            this.f = new ArrayList();
        } else {
            this.f = list;
        }
        ModeAdapter modeAdapter = this.g;
        if (modeAdapter != null) {
            modeAdapter.notifyDataSetChanged();
        }
    }

    public void setListener(DialogItemClickListener dialogItemClickListener) {
        this.h = dialogItemClickListener;
    }

    public void setSubTitle(String str) {
        this.e.setText(str);
    }

    public void show() {
        this.b.show();
    }

    private BottomListDialog() {
    }
}
