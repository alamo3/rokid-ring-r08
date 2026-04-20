package com.qcwireless.smart.ui.newy.swipe_rcy;

import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qcwireless.smart.ui.newy.swipe_rcy.ExpandableAdapter.ViewHolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ExpandableAdapter<VH extends ViewHolder> extends RecyclerView.Adapter<VH> {
    public final SparseBooleanArray a = new SparseBooleanArray();
    public final List b = new ArrayList();

    public static abstract class ViewHolder extends RecyclerView.ViewHolder {
        public ExpandableAdapter a;

        public ViewHolder(@NonNull View view, ExpandableAdapter expandableAdapter) {
            super(view);
            this.a = expandableAdapter;
        }

        public final int childItemPosition() {
            if (isParentItem()) {
                throw new IllegalStateException("This item is not a child item.");
            }
            return this.a.childItemPosition(getAdapterPosition());
        }

        public final boolean isParentExpanded() {
            return this.a.isExpanded(parentItemPosition());
        }

        public final boolean isParentItem() {
            return this.a.isParentItem(getAdapterPosition());
        }

        public final int parentItemPosition() {
            return this.a.parentItemPosition(getAdapterPosition());
        }
    }

    private int positionFromChildPosition(int i, int i2) {
        int iParentItemCount = parentItemCount();
        int iChildItemCount = 0;
        for (int i3 = 0; i3 < iParentItemCount; i3++) {
            iChildItemCount++;
            if (i == i3) {
                if (i2 < childItemCount(i)) {
                    return (iChildItemCount + (i2 + 1)) - 1;
                }
                throw new IllegalStateException("The child position is invalid: " + i2);
            }
            if (isExpanded(i3)) {
                iChildItemCount += childItemCount(i3);
            }
        }
        throw new IllegalStateException("The parent position is invalid: " + i);
    }

    private int positionFromParentPosition(int i) {
        int iParentItemCount = parentItemCount();
        int i2 = 0;
        for (int i3 = 0; i3 < iParentItemCount; i3++) {
            int iChildItemCount = i2 + 1;
            if (i == i3) {
                return i2;
            }
            if (isExpanded(i3)) {
                iChildItemCount += childItemCount(i3);
            }
            i2 = iChildItemCount;
        }
        throw new IllegalStateException("The parent position is invalid: " + i);
    }

    public abstract void bindChildHolder(@NonNull VH vh, int i, int i2);

    public void bindChildHolder(@NonNull VH vh, int i, int i2, @NonNull List<Object> list) {
        bindChildHolder(vh, i, i2);
    }

    public abstract void bindParentHolder(@NonNull VH vh, int i);

    public void bindParentHolder(@NonNull VH vh, int i, @NonNull List<Object> list) {
        bindParentHolder(vh, i);
    }

    public abstract int childItemCount(int i);

    public final int childItemPosition(int i) {
        int iChildItemCount;
        int iParentItemCount = parentItemCount();
        int iChildItemCount2 = 0;
        for (int i2 = 0; i2 < iParentItemCount; i2++) {
            iChildItemCount2++;
            if (isExpanded(i2) && i < (iChildItemCount2 = iChildItemCount2 + (iChildItemCount = childItemCount(i2)))) {
                return iChildItemCount - (iChildItemCount2 - i);
            }
        }
        throw new IllegalStateException("The adapter position is invalid: " + i);
    }

    public int childItemViewType(int i, int i2) {
        return 20000000;
    }

    public final void collapseParent(int i) {
        if (isExpanded(i)) {
            this.a.append(i, false);
            notifyItemRangeRemoved(positionFromParentPosition(i) + 1, childItemCount(i));
        }
    }

    public abstract VH createChildHolder(@NonNull ViewGroup viewGroup, int i);

    public abstract VH createParentHolder(@NonNull ViewGroup viewGroup, int i);

    public final void expandParent(int i) {
        if (isExpanded(i)) {
            return;
        }
        this.a.append(i, true);
        notifyItemRangeInserted(positionFromParentPosition(i) + 1, childItemCount(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int iParentItemCount = parentItemCount();
        for (int i = 0; i < iParentItemCount; i++) {
            if (isExpanded(i)) {
                iParentItemCount += childItemCount(i);
            }
        }
        return iParentItemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int iParentItemPosition = parentItemPosition(i);
        if (!isParentItem(i)) {
            return childItemViewType(iParentItemPosition, childItemPosition(i));
        }
        int iParentItemViewType = parentItemViewType(iParentItemPosition);
        if (!this.b.contains(Integer.valueOf(iParentItemViewType))) {
            this.b.add(Integer.valueOf(iParentItemViewType));
        }
        return iParentItemViewType;
    }

    public final boolean isExpanded(int i) {
        return this.a.get(i, false);
    }

    public final boolean isParentItem(int i) {
        int iParentItemCount = parentItemCount();
        int iChildItemCount = 0;
        for (int i2 = 0; i2 < iParentItemCount; i2++) {
            if (iChildItemCount == i) {
                return true;
            }
            iChildItemCount++;
            if (isExpanded(i2)) {
                iChildItemCount += childItemCount(i2);
            }
        }
        return false;
    }

    public final void notifyChildChanged(int i, int i2) {
        notifyItemChanged(positionFromChildPosition(i, i2));
    }

    public final void notifyChildInserted(int i, int i2) {
        notifyItemInserted(positionFromChildPosition(i, i2));
    }

    public final void notifyChildRemoved(int i, int i2) {
        notifyItemRemoved(positionFromChildPosition(i, i2));
    }

    public final void notifyParentChanged(int i) {
        notifyItemChanged(positionFromParentPosition(i));
    }

    public final void notifyParentInserted(int i) {
        notifyItemInserted(positionFromParentPosition(i));
    }

    public final void notifyParentRemoved(int i) {
        notifyItemRemoved(positionFromParentPosition(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.qcwireless.smart.ui.newy.swipe_rcy.ExpandableAdapter.1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    if (ExpandableAdapter.this.isParentItem(i)) {
                        return gridLayoutManager.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                    if (spanSizeLookup2 != null) {
                        return spanSizeLookup2.getSpanSize(i);
                    }
                    return 1;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @Deprecated
    public final void onBindViewHolder(@NonNull VH vh, int i) {
    }

    public abstract int parentItemCount();

    public final int parentItemPosition(int i) {
        int iChildItemCount = 0;
        for (int i2 = 0; i2 < parentItemCount(); i2++) {
            iChildItemCount++;
            if (isExpanded(i2)) {
                iChildItemCount += childItemCount(i2);
            }
            if (i < iChildItemCount) {
                return i2;
            }
        }
        throw new IllegalStateException("The adapter position is not a parent type: " + i);
    }

    public int parentItemViewType(int i) {
        return 10000000;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return this.b.contains(Integer.valueOf(i)) ? (VH) createParentHolder(viewGroup, i) : (VH) createChildHolder(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull VH vh) {
        if (isParentItem(vh.getAdapterPosition())) {
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List list) {
        onBindViewHolder((ViewHolder) viewHolder, i, (List<Object>) list);
    }

    public final void onBindViewHolder(@NonNull VH vh, int i, @NonNull List<Object> list) {
        int iParentItemPosition = parentItemPosition(i);
        if (isParentItem(i)) {
            bindParentHolder(vh, iParentItemPosition, list);
        } else {
            bindChildHolder(vh, iParentItemPosition, childItemPosition(i), list);
        }
    }
}
