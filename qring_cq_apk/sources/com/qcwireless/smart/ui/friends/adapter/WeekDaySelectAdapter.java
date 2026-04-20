package com.qcwireless.smart.ui.friends.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.YDailySportProgressCircle;
import com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class WeekDaySelectAdapter extends WeekDayAdapter<MyViewHolder> {
    private Context context;
    private List<WeekDayTag> data;
    private LayoutInflater mInflater;

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        public YDailySportProgressCircle dailySport;
        public ConstraintLayout item;
        public TextView tvDayStr;
        public TextView tvNumber;

        public MyViewHolder(View view) {
            super(view);
            this.item = (ConstraintLayout) view.findViewById(R.id.item_week_day);
            this.tvDayStr = (TextView) view.findViewById(R.id.tv_day_str);
            this.tvNumber = (TextView) view.findViewById(R.id.tv_day_number);
            this.dailySport = (YDailySportProgressCircle) view.findViewById(R.id.daily_info);
        }
    }

    public WeekDaySelectAdapter(Context context, List<WeekDayTag> list) {
        this.context = context;
        this.mInflater = LayoutInflater.from(context);
        this.data = list == null ? new ArrayList<>() : list;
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
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new MyViewHolder(this.mInflater.inflate(R.layout.recycleview_week_day, viewGroup, false));
    }

    @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter
    public void whenBindViewHolder(MyViewHolder myViewHolder, int i) {
        WeekDayTag weekDayTag = this.data.get(i);
        myViewHolder.tvDayStr.setText(weekDayTag.getWeekStr());
        myViewHolder.tvNumber.setText(weekDayTag.getTag());
        if (weekDayTag.isCheck()) {
            myViewHolder.tvNumber.setBackground(ContextCompat.getDrawable(this.context, R.drawable.activity_day_tag_click));
        } else {
            myViewHolder.tvNumber.setBackground(null);
        }
        textView(myViewHolder.tvDayStr);
    }
}
