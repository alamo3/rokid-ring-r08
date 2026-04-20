package com.qcwireless.smart.ui.mine.question.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.QHeartSportDetailLineChartView;
import com.qcwireless.smart.ui.base.view.QSportItemView;
import com.qcwireless.smart.ui.home.sport.bean.DataListTree;
import com.qcwireless.smart.ui.home.sport.bean.HeartDetail;
import com.qcwireless.smart.ui.home.sport.bean.ItemStatus;
import com.qcwireless.smart.ui.home.sport.bean.SportDetail;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QuestionExpandableRecyclerViewAdapter extends RecyclerView.Adapter {
    public Context a;
    public List b;
    public List c;
    public Map d = new HashMap();
    public DecimalFormat e = new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US));

    public static class GroupItemViewHolder extends RecyclerView.ViewHolder {
        public TextView a;
        public ImageView b;

        public GroupItemViewHolder(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_item_group_title);
            this.b = (ImageView) view.findViewById(R.id.image_click);
        }
    }

    public static class SubItemViewHolder extends RecyclerView.ViewHolder {
        public QSportItemView a;
        public QSportItemView b;
        public QSportItemView c;
        public Group d;
        public ImageView e;
        public ImageView f;
        public ConstraintLayout g;
        public QHeartSportDetailLineChartView h;

        public SubItemViewHolder(View view) {
            super(view);
            this.a = (QSportItemView) view.findViewById(R.id.total_days);
            this.b = (QSportItemView) view.findViewById(R.id.detail_1);
            this.c = (QSportItemView) view.findViewById(R.id.detail_2);
            this.d = (Group) view.findViewById(R.id.group_sport_detail);
            this.f = (ImageView) view.findViewById(R.id.sport_type_image);
            this.e = (ImageView) view.findViewById(R.id.image_click);
            this.g = (ConstraintLayout) view.findViewById(R.id.item_layout);
            this.h = (QHeartSportDetailLineChartView) view.findViewById(R.id.sport_detail_heart_line);
        }
    }

    public QuestionExpandableRecyclerViewAdapter(Context context) {
        this.a = context;
        this.d.put(4, new int[]{R.string.qc_text_213, R.mipmap.ic_sport_4});
        this.d.put(5, new int[]{R.string.qc_text_271, R.mipmap.ic_sport_5});
        this.d.put(7, new int[]{R.string.qc_text_92, R.mipmap.ic_sport_7});
        this.d.put(8, new int[]{R.string.qc_text_214, R.mipmap.ic_sport_8});
        this.d.put(9, new int[]{R.string.qc_text_216, R.mipmap.ic_sport_9});
        this.d.put(10, new int[]{R.string.qc_text_215, R.mipmap.ic_sport_10});
        this.d.put(11, new int[]{R.string.qc_text_217, R.mipmap.ic_sport_11});
        this.e.setRoundingMode(RoundingMode.HALF_UP);
    }

    private ItemStatus getItemStatusByPosition(int i) {
        ItemStatus itemStatus = new ItemStatus();
        int i2 = 0;
        int size = 0;
        while (true) {
            if (i2 >= this.c.size()) {
                break;
            }
            if (size == i) {
                itemStatus.setViewType(0);
                itemStatus.setGroupItemIndex(i2);
                break;
            }
            if (size > i) {
                itemStatus.setViewType(1);
                int i3 = i2 - 1;
                itemStatus.setGroupItemIndex(i3);
                itemStatus.setSubItemIndex(i - (size - ((DataListTree) this.b.get(i3)).getSubItem().size()));
                break;
            }
            size++;
            if (((Boolean) this.c.get(i2)).booleanValue()) {
                size += ((DataListTree) this.b.get(i2)).getSubItem().size();
            }
            i2++;
        }
        if (i2 >= this.c.size()) {
            itemStatus.setViewType(1);
            int i4 = i2 - 1;
            itemStatus.setGroupItemIndex(i4);
            itemStatus.setSubItemIndex(i - (size - ((DataListTree) this.b.get(i4)).getSubItem().size()));
        }
        return itemStatus;
    }

    private void initGroupItemStatus() {
        this.c = new ArrayList();
        for (int i = 0; i < this.b.size(); i++) {
            this.c.add(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(int i, GroupItemViewHolder groupItemViewHolder, DataListTree dataListTree, View view) {
        if (((Boolean) this.c.get(i)).booleanValue()) {
            this.c.set(i, Boolean.FALSE);
            groupItemViewHolder.b.setImageResource(R.mipmap.icon_next);
            notifyItemRangeRemoved(groupItemViewHolder.getAdapterPosition() + 1, dataListTree.getSubItem().size());
        } else {
            this.c.set(i, Boolean.TRUE);
            groupItemViewHolder.b.setImageResource(R.mipmap.icon_down);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.c.size() == 0) {
            return 0;
        }
        int size = 0;
        for (int i = 0; i < this.b.size(); i++) {
            size++;
            if (((Boolean) this.c.get(i)).booleanValue()) {
                size += ((DataListTree) this.b.get(i)).getSubItem().size();
            }
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return getItemStatusByPosition(i).getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ItemStatus itemStatusByPosition = getItemStatusByPosition(i);
        final DataListTree dataListTree = (DataListTree) this.b.get(itemStatusByPosition.getGroupItemIndex());
        if (itemStatusByPosition.getViewType() == 0) {
            final GroupItemViewHolder groupItemViewHolder = (GroupItemViewHolder) viewHolder;
            groupItemViewHolder.a.setText((CharSequence) dataListTree.getGroupItem());
            final int groupItemIndex = itemStatusByPosition.getGroupItemIndex();
            groupItemViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.mine.question.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$0(groupItemIndex, groupItemViewHolder, dataListTree, view);
                }
            });
            return;
        }
        if (itemStatusByPosition.getViewType() == 1) {
            final SubItemViewHolder subItemViewHolder = (SubItemViewHolder) viewHolder;
            SportDetail sportDetail = (SportDetail) dataListTree.getSubItem().get(itemStatusByPosition.getSubItemIndex());
            try {
                subItemViewHolder.a.setItemTitle(this.a.getString(((int[]) this.d.get(Integer.valueOf(sportDetail.getSportType())))[0]));
                subItemViewHolder.f.setImageResource(((int[]) this.d.get(Integer.valueOf(sportDetail.getSportType())))[1]);
                subItemViewHolder.a.setItemUnit(new DateUtil(sportDetail.getStartTime(), true).getY_M_D_H_M_S());
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (sportDetail.getDuration() >= 3600) {
                subItemViewHolder.b.setItemTitle("0" + (sportDetail.getDuration() / 3600) + ":" + DateUtil.dayMinToStr(sportDetail.getDuration()));
            } else {
                subItemViewHolder.b.setItemTitle(DateUtil.dayMinToStrSymbol(sportDetail.getDuration()));
            }
            subItemViewHolder.c.setItemTitle(this.e.format((sportDetail.getCalorie() * 1.0f) / 1000.0f));
            subItemViewHolder.e.setOnClickListener(new View.OnClickListener() { // from class: com.qcwireless.smart.ui.mine.question.adapter.QuestionExpandableRecyclerViewAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (subItemViewHolder.d.getVisibility() == 0) {
                        subItemViewHolder.d.setVisibility(8);
                        subItemViewHolder.e.setImageResource(R.mipmap.icon_next);
                    } else {
                        subItemViewHolder.d.setVisibility(0);
                        subItemViewHolder.e.setImageResource(R.mipmap.icon_down);
                    }
                }
            });
            ArrayList arrayList = new ArrayList();
            for (HeartDetail heartDetail : sportDetail.getHeartData()) {
                if (heartDetail.getHeartValue() != 0) {
                    arrayList.add(new QHeartSportDetailLineChartView.HeartDataBean((int) heartDetail.getTime(), heartDetail.getHeartValue(), false));
                }
            }
            if (arrayList.size() > 0) {
                subItemViewHolder.h.setData(sportDetail.getStartTime(), sportDetail.getStartTime() + ((long) sportDetail.getDuration()), arrayList);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new GroupItemViewHolder(LayoutInflater.from(this.a).inflate(R.layout.recycleview_exp_list_group, viewGroup, false));
        }
        if (i == 1) {
            return new SubItemViewHolder(LayoutInflater.from(this.a).inflate(R.layout.recycleview_item_sport_detail, viewGroup, false));
        }
        return null;
    }

    public void setData(List<DataListTree<String, SportDetail>> list) {
        this.b = list;
        initGroupItemStatus();
        notifyDataSetChanged();
    }
}
