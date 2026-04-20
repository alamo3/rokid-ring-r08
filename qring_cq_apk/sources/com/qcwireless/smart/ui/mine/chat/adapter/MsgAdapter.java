package com.qcwireless.smart.ui.mine.chat.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.mine.chat.bean.Msg;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MsgAdapter extends RecyclerView.Adapter<ViewHolder> {
    public List a;

    public class ViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout a;
        public LinearLayout b;
        public TextView c;
        public TextView d;

        public ViewHolder(View view) {
            super(view);
            this.a = (LinearLayout) view.findViewById(R.id.left_layout);
            this.b = (LinearLayout) view.findViewById(R.id.right_layout);
            this.c = (TextView) view.findViewById(R.id.received_msg);
            this.d = (TextView) view.findViewById(R.id.send_msg);
        }
    }

    public MsgAdapter(List<Msg> list) {
        this.a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        Msg msg = (Msg) this.a.get(i);
        if (msg.getType() == 0) {
            viewHolder.a.setVisibility(0);
            viewHolder.b.setVisibility(8);
            viewHolder.c.setText(msg.getContent());
        } else if (msg.getType() == 1) {
            viewHolder.b.setVisibility(0);
            viewHolder.a.setVisibility(8);
            viewHolder.d.setText(msg.getContent());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.recycle_msg_item, viewGroup, false));
    }
}
