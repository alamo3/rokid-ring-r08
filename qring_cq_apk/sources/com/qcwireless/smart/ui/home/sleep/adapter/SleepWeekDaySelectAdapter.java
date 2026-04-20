package com.qcwireless.smart.ui.home.sleep.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.YDailySleepProgressCircle;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SleepWeekDaySelectAdapter extends com.qcwireless.smart.ui.home.step.adapter.WeekDayAdapter<MyViewHolder> {
    public LayoutInflater h;
    public Context i;
    public List j;

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView a;
        public TextView b;
        public YDailySleepProgressCircle c;

        public MyViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_day_str);
            this.b = (TextView) view.findViewById(R.id.tv_day_number);
            this.c = (YDailySleepProgressCircle) view.findViewById(R.id.daily_info);
        }
    }

    public SleepWeekDaySelectAdapter(Context context, List<WeekDayTag> list) {
        this.i = context;
        this.h = LayoutInflater.from(context);
        this.j = list == null ? new ArrayList<>() : list;
    }

    private void textView(TextView textView) {
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setSingleLine();
        textView.setSelected(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new MyViewHolder(this.h.inflate(R.layout.recycleview_week_sleep_day, viewGroup, false));
    }

    @Override // com.qcwireless.smart.ui.home.step.adapter.WeekDayAdapter
    public void whenBindViewHolder(MyViewHolder myViewHolder, int i) {
        WeekDayTag weekDayTag = (WeekDayTag) this.j.get(i);
        myViewHolder.a.setText(weekDayTag.getWeekStr());
        myViewHolder.b.setText(weekDayTag.getTag());
        myViewHolder.c.refreshView(weekDayTag.getStep(), weekDayTag.getStand(), weekDayTag.getStep(), weekDayTag.getTargetStep(), weekDayTag.getTargetStand(), weekDayTag.getTargetStep());
        if (weekDayTag.isCheck()) {
            myViewHolder.b.setBackground(ContextCompat.getDrawable(this.i, R.mipmap.sleep_tag));
        } else {
            myViewHolder.b.setBackground(null);
        }
        textView(myViewHolder.a);
    }
}
