package com.qcwireless.smart.ui.device.week.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.bean.WeekRepeat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ModeAdapter extends WeekDayAdapter<MyViewHolder> {
    public LayoutInflater a;
    public Context b;
    public List c;

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView a;
        public ImageView b;

        public MyViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_week_name);
            this.b = (ImageView) view.findViewById(R.id.image_week);
        }
    }

    public ModeAdapter(Context context, List<WeekRepeat> list) {
        this.b = context;
        this.a = LayoutInflater.from(context);
        this.c = list == null ? new ArrayList<>() : list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MyViewHolder(this.a.inflate(R.layout.recycleview_item_week, viewGroup, false));
    }

    @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter
    public void whenBindViewHolder(MyViewHolder myViewHolder, int i) {
        myViewHolder.a.setText(((WeekRepeat) this.c.get(i)).getDay());
        if (((WeekRepeat) this.c.get(i)).isCheck()) {
            myViewHolder.b.setBackgroundResource(R.mipmap.qc_check_on);
        } else {
            myViewHolder.b.setBackgroundResource(R.mipmap.qc_check_off);
        }
    }
}
