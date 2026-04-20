package com.qcwireless.smart.ui.plate.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter;
import com.qcwireless.smart.ui.plate.bean.WatchFaceTag;
import java.util.ArrayList;
import java.util.List;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
public class WatchFaceTagAdapter extends WeekDayAdapter<MyViewHolder> {
    public LayoutInflater a;
    public Context b;
    public List c;

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView a;

        public MyViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_tag);
        }
    }

    public WatchFaceTagAdapter(Context context, List<WatchFaceTag> list) {
        this.b = context;
        this.a = LayoutInflater.from(context);
        this.c = list == null ? new ArrayList<>() : list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new MyViewHolder(this.a.inflate(R.layout.recycleview_item_watch_face_diy, viewGroup, false));
    }

    @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter
    public void whenBindViewHolder(MyViewHolder myViewHolder, int i) {
        myViewHolder.a.setText(((WatchFaceTag) this.c.get(i)).getTag());
        if (((WatchFaceTag) this.c.get(i)).isCheck()) {
            myViewHolder.a.setTextColor(SkinCompatResources.getColor(this.b, R.color.watch_face_common_3));
            myViewHolder.a.setBackgroundResource(R.drawable.bg_rect_corner_8_stroke);
        } else {
            myViewHolder.a.setTextColor(SkinCompatResources.getColor(this.b, R.color.watch_face_common_2));
            myViewHolder.a.setBackgroundResource(R.drawable.bg_rect_corner_8_stroke_1);
        }
    }
}
