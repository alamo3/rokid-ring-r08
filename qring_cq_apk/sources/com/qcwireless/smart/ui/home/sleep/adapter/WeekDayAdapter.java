package com.qcwireless.smart.ui.home.sleep.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class WeekDayAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> implements View.OnClickListener {
    public OnItemClickListener a;
    public OnItemSingleSelectListener b;
    public OnItemMultiSelectListener c;
    public SelectMode d;
    public int e = 0;
    public List f = new ArrayList();
    public int g = -1;

    public interface OnItemClickListener {
        void onClicked(int i);
    }

    public interface OnItemMultiSelectListener {
        void onSelected(Operation operation, int i, boolean z);
    }

    public interface OnItemSingleSelectListener {
        void onSelected(int i, boolean z);
    }

    public enum Operation {
        ORDINARY,
        ALL_SELECTED,
        REVERSE_SELECTED,
        ALL_CANCEL,
        SET_MAX_COUNT
    }

    public enum SelectMode {
        CLICK,
        SINGLE_SELECT,
        MULTI_SELECT
    }

    public void clearSelected() {
        if (this.d == SelectMode.MULTI_SELECT) {
            this.f.clear();
            OnItemMultiSelectListener onItemMultiSelectListener = this.c;
            if (onItemMultiSelectListener != null) {
                onItemMultiSelectListener.onSelected(Operation.ALL_CANCEL, -1, false);
            }
            notifyDataSetChanged();
        }
    }

    public int getMaxSelectedCount() {
        return this.g;
    }

    public List<Integer> getMultiSelectedPosition() {
        return this.f;
    }

    public SelectMode getSelectMode() {
        return this.d;
    }

    public int getSingleSelected() {
        return this.e;
    }

    public int getSingleSelectedPosition() {
        return this.e;
    }

    public boolean isSelected(int i) {
        SelectMode selectMode = this.d;
        if (selectMode == SelectMode.SINGLE_SELECT) {
            return i == this.e;
        }
        if (selectMode == SelectMode.MULTI_SELECT) {
            return this.f.contains(Integer.valueOf(i));
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh, int i) {
        whenBindViewHolder(vh, i);
        vh.itemView.setTag(Integer.valueOf(i));
        vh.itemView.setOnClickListener(this);
        SelectMode selectMode = this.d;
        if (selectMode == SelectMode.CLICK) {
            vh.itemView.setSelected(false);
            return;
        }
        if (selectMode == SelectMode.SINGLE_SELECT) {
            if (this.e == i) {
                vh.itemView.setSelected(true);
                return;
            } else {
                vh.itemView.setSelected(false);
                return;
            }
        }
        if (selectMode == SelectMode.MULTI_SELECT) {
            if (this.f.contains(Integer.valueOf(i))) {
                vh.itemView.setSelected(true);
            } else {
                vh.itemView.setSelected(false);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer num = (Integer) view.getTag();
        int iIntValue = num.intValue();
        SelectMode selectMode = this.d;
        if (selectMode == SelectMode.CLICK) {
            OnItemClickListener onItemClickListener = this.a;
            if (onItemClickListener != null) {
                onItemClickListener.onClicked(iIntValue);
                return;
            }
            return;
        }
        if (selectMode == SelectMode.SINGLE_SELECT) {
            OnItemSingleSelectListener onItemSingleSelectListener = this.b;
            if (onItemSingleSelectListener != null) {
                if (this.e == iIntValue) {
                    onItemSingleSelectListener.onSelected(iIntValue, false);
                } else {
                    this.e = iIntValue;
                    onItemSingleSelectListener.onSelected(iIntValue, true);
                }
            }
            notifyDataSetChanged();
            return;
        }
        if (selectMode == SelectMode.MULTI_SELECT) {
            if (this.g <= 0 || this.f.size() < this.g) {
                if (this.f.contains(num)) {
                    this.f.remove(num);
                    OnItemMultiSelectListener onItemMultiSelectListener = this.c;
                    if (onItemMultiSelectListener != null) {
                        onItemMultiSelectListener.onSelected(Operation.ORDINARY, iIntValue, false);
                    }
                } else {
                    this.f.add(num);
                    OnItemMultiSelectListener onItemMultiSelectListener2 = this.c;
                    if (onItemMultiSelectListener2 != null) {
                        onItemMultiSelectListener2.onSelected(Operation.ORDINARY, iIntValue, true);
                    }
                }
            } else if (this.f.size() == this.g && this.f.contains(num)) {
                this.f.remove(num);
                OnItemMultiSelectListener onItemMultiSelectListener3 = this.c;
                if (onItemMultiSelectListener3 != null) {
                    onItemMultiSelectListener3.onSelected(Operation.ORDINARY, iIntValue, false);
                }
            }
            notifyDataSetChanged();
        }
    }

    public void reverseSelected() {
        if (this.g <= 0) {
            OnItemMultiSelectListener onItemMultiSelectListener = this.c;
            if (onItemMultiSelectListener != null) {
                onItemMultiSelectListener.onSelected(Operation.REVERSE_SELECTED, -1, false);
            }
            for (int i = 0; i < getItemCount(); i++) {
                if (this.f.contains(Integer.valueOf(i))) {
                    this.f.remove(Integer.valueOf(i));
                } else {
                    this.f.add(Integer.valueOf(i));
                }
            }
            notifyDataSetChanged();
        }
    }

    public void selectAll() {
        if (this.g <= 0) {
            this.f.clear();
            for (int i = 0; i < getItemCount(); i++) {
                this.f.add(Integer.valueOf(i));
            }
            OnItemMultiSelectListener onItemMultiSelectListener = this.c;
            if (onItemMultiSelectListener != null) {
                onItemMultiSelectListener.onSelected(Operation.ALL_SELECTED, -1, false);
            }
            notifyDataSetChanged();
        }
    }

    public void setMaxSelectedCount(int i) {
        if (i < this.f.size()) {
            this.f.clear();
        }
        this.g = i;
        OnItemMultiSelectListener onItemMultiSelectListener = this.c;
        if (onItemMultiSelectListener != null) {
            onItemMultiSelectListener.onSelected(Operation.SET_MAX_COUNT, -1, false);
        }
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.a = onItemClickListener;
    }

    public void setOnItemMultiSelectListener(OnItemMultiSelectListener onItemMultiSelectListener) {
        this.c = onItemMultiSelectListener;
    }

    public void setOnItemSingleSelectListener(OnItemSingleSelectListener onItemSingleSelectListener) {
        this.b = onItemSingleSelectListener;
    }

    public void setSelectMode(SelectMode selectMode) {
        this.d = selectMode;
        notifyDataSetChanged();
    }

    public void setSelected(int... iArr) {
        this.f.clear();
        if (this.d == SelectMode.SINGLE_SELECT) {
            int i = iArr[0];
            this.e = i;
            OnItemSingleSelectListener onItemSingleSelectListener = this.b;
            if (onItemSingleSelectListener != null) {
                onItemSingleSelectListener.onSelected(i, true);
            }
        } else {
            for (int i2 : iArr) {
                this.f.add(Integer.valueOf(i2));
                OnItemMultiSelectListener onItemMultiSelectListener = this.c;
                if (onItemMultiSelectListener != null) {
                    onItemMultiSelectListener.onSelected(Operation.ORDINARY, i2, true);
                }
            }
        }
        notifyDataSetChanged();
    }

    public abstract void whenBindViewHolder(VH vh, int i);
}
