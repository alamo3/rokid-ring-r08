package com.qcwireless.smart.ui.home.drag.helper;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.RecyclerView;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.home.drag.helper.DragRecyclerViewAdapter;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0002/0B\u001d\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\"\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020+0*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter$ItemViewHolder;", "Lcom/qcwireless/smart/ui/home/drag/helper/IItemTouchHelperAdapter;", "", "Lcom/qcwireless/smart/ui/home/drag/helper/ItemEntity;", "list", "Lcom/qcwireless/smart/ui/home/drag/helper/OnStartDragListener;", "mDragListener", "<init>", "(Ljava/util/List;Lcom/qcwireless/smart/ui/home/drag/helper/OnStartDragListener;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter$ItemViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter$ItemViewHolder;I)V", "getItemCount", "()I", "fromPosition", "toPosition", "onItemMove", "(II)V", "onItemDismiss", "(I)V", "Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter$OnClickSwitchListener;", "onClickSwitchListener", "setOnClickSwitchListener", "(Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter$OnClickSwitchListener;)V", "a", "Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter$OnClickSwitchListener;", "mOnClickSwitchListener", "b", "Ljava/util/List;", "dataList", "c", "Lcom/qcwireless/smart/ui/home/drag/helper/OnStartDragListener;", "", "", "d", "Ljava/util/Map;", "moduleTypeMap", "ItemViewHolder", "OnClickSwitchListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DragRecyclerViewAdapter extends RecyclerView.Adapter<ItemViewHolder> implements IItemTouchHelperAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public OnClickSwitchListener mOnClickSwitchListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List dataList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public OnStartDragListener mDragListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Map moduleTypeMap;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/qcwireless/smart/ui/home/drag/helper/IItemTouchHelperViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter;Landroid/view/View;)V", "", "onItemSelected", "()V", "onItemClear", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "title", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "getMenu", "()Landroid/widget/ImageView;", "menu", "Landroidx/appcompat/widget/AppCompatCheckBox;", "c", "Landroidx/appcompat/widget/AppCompatCheckBox;", "getCheckBox", "()Landroidx/appcompat/widget/AppCompatCheckBox;", "checkBox", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ItemViewHolder extends RecyclerView.ViewHolder implements IItemTouchHelperViewHolder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final TextView title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ImageView menu;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final AppCompatCheckBox checkBox;
        public final /* synthetic */ DragRecyclerViewAdapter d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull DragRecyclerViewAdapter dragRecyclerViewAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.d = dragRecyclerViewAdapter;
            View viewFindViewById = itemView.findViewById(R.id.item_list_text_textView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.title = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.item_list_menu_imageView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.menu = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.item_list_switchCompat);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.checkBox = (AppCompatCheckBox) viewFindViewById3;
        }

        @NotNull
        public final AppCompatCheckBox getCheckBox() {
            return this.checkBox;
        }

        @NotNull
        public final ImageView getMenu() {
            return this.menu;
        }

        @NotNull
        public final TextView getTitle() {
            return this.title;
        }

        @Override // com.qcwireless.smart.ui.home.drag.helper.IItemTouchHelperViewHolder
        public void onItemClear() {
            this.itemView.setTranslationZ(0.0f);
        }

        @Override // com.qcwireless.smart.ui.home.drag.helper.IItemTouchHelperViewHolder
        public void onItemSelected() {
            this.itemView.setTranslationZ(10.0f);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/home/drag/helper/DragRecyclerViewAdapter$OnClickSwitchListener;", "", "onClick", "", "position", "", "isChecked", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnClickSwitchListener {
        void onClick(int position, boolean isChecked);
    }

    public DragRecyclerViewAdapter(@NotNull List<ItemEntity> list, @NotNull OnStartDragListener mDragListener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mDragListener, "mDragListener");
        this.dataList = list;
        this.mDragListener = mDragListener;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.moduleTypeMap = linkedHashMap;
        linkedHashMap.put(2, GlobalKt.getString(R.string.qc_text_85));
        this.moduleTypeMap.put(1, GlobalKt.getString(R.string.qc_text_84));
        this.moduleTypeMap.put(8, GlobalKt.getString(R.string.qc_text_83));
        this.moduleTypeMap.put(11, GlobalKt.getString(R.string.qc_text_94));
        this.moduleTypeMap.put(4, GlobalKt.getString(R.string.qc_text_87));
        this.moduleTypeMap.put(5, GlobalKt.getString(R.string.qc_text_6666561));
        this.moduleTypeMap.put(6, GlobalKt.getString(R.string.qc_text_86));
        if (UserConfig.INSTANCE.getInstance().getSupportSkinTemperature()) {
            this.moduleTypeMap.put(13, GlobalKt.getString(R.string.ring_text_temp_6));
        } else {
            this.moduleTypeMap.put(13, GlobalKt.getString(R.string.qc_text_93));
        }
        this.moduleTypeMap.put(12, GlobalKt.getString(R.string.qc_text_569));
        this.moduleTypeMap.put(3, GlobalKt.getString(R.string.qc_text_8060));
        this.moduleTypeMap.put(14, GlobalKt.getString(R.string.qc_text_801024));
        this.moduleTypeMap.put(20, GlobalKt.getString(R.string.qc_muslim_1));
        this.moduleTypeMap.put(18, GlobalKt.getString(R.string.qc_muslim_6));
        this.moduleTypeMap.put(15, GlobalKt.getString(R.string.ecg_text_6));
        this.moduleTypeMap.put(16, GlobalKt.getString(R.string.rescue_1));
        this.moduleTypeMap.put(-1, GlobalKt.getString(R.string.qc_text_6666066));
        this.moduleTypeMap.put(17, GlobalKt.getString(R.string.friends_text_1));
        this.moduleTypeMap.put(19, GlobalKt.getString(R.string.friends_text_2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onBindViewHolder$lambda$0(Ref.ObjectRef item, DragRecyclerViewAdapter this$0, int i, View view) {
        Intrinsics.checkNotNullParameter(item, "$item");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        boolean zIsChecked = ((ItemEntity) item.element).isChecked();
        ((ItemEntity) item.element).setChecked(!zIsChecked);
        OnClickSwitchListener onClickSwitchListener = this$0.mOnClickSwitchListener;
        Intrinsics.checkNotNull(onClickSwitchListener);
        onClickSwitchListener.onClick(i, !zIsChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onBindViewHolder$lambda$1(DragRecyclerViewAdapter this$0, ItemViewHolder holder, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        if (motionEvent.getAction() != 0) {
            return false;
        }
        this$0.mDragListener.onStartDrag(holder);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    @Override // com.qcwireless.smart.ui.home.drag.helper.IItemTouchHelperAdapter
    public void onItemDismiss(int position) {
        this.dataList.remove(position);
        notifyItemRemoved(position);
    }

    @Override // com.qcwireless.smart.ui.home.drag.helper.IItemTouchHelperAdapter
    public void onItemMove(int fromPosition, int toPosition) {
        Collections.swap(this.dataList, fromPosition, toPosition);
        notifyItemMoved(fromPosition, toPosition);
        this.mDragListener.onEndDrag(this.dataList);
    }

    public final void setOnClickSwitchListener(@NotNull OnClickSwitchListener onClickSwitchListener) {
        Intrinsics.checkNotNullParameter(onClickSwitchListener, "onClickSwitchListener");
        this.mOnClickSwitchListener = onClickSwitchListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(@NotNull final ItemViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.dataList.get(position);
        holder.getTitle().setText((CharSequence) this.moduleTypeMap.get(Integer.valueOf(((ItemEntity) objectRef.element).getModelType())));
        holder.getCheckBox().setChecked(((ItemEntity) objectRef.element).isChecked());
        if (this.mOnClickSwitchListener != null) {
            holder.getCheckBox().setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k6.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DragRecyclerViewAdapter.onBindViewHolder$lambda$0(objectRef, this, position, view);
                }
            });
        }
        holder.getMenu().setOnTouchListener(new View.OnTouchListener() { // from class: com.realsil.sdk.bbpro.k6.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return DragRecyclerViewAdapter.onBindViewHolder$lambda$1(this.a, holder, view, motionEvent);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.drag_item_rcv, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ItemViewHolder(this, viewInflate);
    }
}
