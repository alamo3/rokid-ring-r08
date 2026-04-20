package com.qcwireless.smart.ui.device.contact.helper;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.repository.entity.ContactsEntity;
import com.qcwireless.smart.ui.device.contact.helper.DragRecyclerViewAdapter;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001&B\u001d\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/helper/DragRecyclerViewAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/qcwireless/smart/ui/device/contact/helper/IItemTouchHelperAdapter;", "", "list", "Lcom/qcwireless/smart/ui/device/contact/helper/OnStartDragListener;", "mDragListener", "<init>", "(Ljava/util/List;Lcom/qcwireless/smart/ui/device/contact/helper/OnStartDragListener;)V", "", "getItemCount", "()I", "fromPosition", "toPosition", "", "onItemMove", "(II)V", "position", "onItemDismiss", "(I)V", "Lcom/qcwireless/smart/ui/device/contact/helper/DragRecyclerViewAdapter$OnClickSwitchListener;", "onClickSwitchListener", "setOnClickSwitchListener", "(Lcom/qcwireless/smart/ui/device/contact/helper/DragRecyclerViewAdapter$OnClickSwitchListener;)V", "holder", "item", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;)V", "a", "Lcom/qcwireless/smart/ui/device/contact/helper/DragRecyclerViewAdapter$OnClickSwitchListener;", "mOnClickSwitchListener", "b", "Ljava/util/List;", "dataList", "c", "Lcom/qcwireless/smart/ui/device/contact/helper/OnStartDragListener;", "OnClickSwitchListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DragRecyclerViewAdapter extends BaseQuickAdapter<ContactsEntity, BaseViewHolder> implements IItemTouchHelperAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public OnClickSwitchListener mOnClickSwitchListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List dataList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public OnStartDragListener mDragListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/helper/DragRecyclerViewAdapter$OnClickSwitchListener;", "", "onDeleteItem", "", "position", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnClickSwitchListener {
        void onDeleteItem(int position);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragRecyclerViewAdapter(@NotNull List<ContactsEntity> list, @NotNull OnStartDragListener mDragListener) {
        super(R.layout.contact_item_rcv, list);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mDragListener, "mDragListener");
        this.dataList = list;
        this.mDragListener = mDragListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean convert$lambda$0(DragRecyclerViewAdapter this$0, BaseViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        this$0.mDragListener.onStartDrag(holder);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1(DragRecyclerViewAdapter this$0, ContactsEntity item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        OnClickSwitchListener onClickSwitchListener = this$0.mOnClickSwitchListener;
        if (onClickSwitchListener != null) {
            onClickSwitchListener.onDeleteItem(this$0.getItemPosition(item));
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.dataList.size();
    }

    @Override // com.qcwireless.smart.ui.device.contact.helper.IItemTouchHelperAdapter
    public void onItemDismiss(int position) {
        this.dataList.remove(position);
        notifyItemRemoved(position);
    }

    @Override // com.qcwireless.smart.ui.device.contact.helper.IItemTouchHelperAdapter
    public void onItemMove(int fromPosition, int toPosition) {
        Collections.swap(this.dataList, fromPosition, toPosition);
        notifyItemMoved(fromPosition, toPosition);
        this.mDragListener.onEndDrag(this.dataList);
    }

    public final void setOnClickSwitchListener(@NotNull OnClickSwitchListener onClickSwitchListener) {
        Intrinsics.checkNotNullParameter(onClickSwitchListener, "onClickSwitchListener");
        this.mOnClickSwitchListener = onClickSwitchListener;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull final ContactsEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getContactName().length() > 0) {
            holder.setText(R.id.item_list_text_textView, item.getContactName());
        } else {
            holder.setText(R.id.item_list_text_textView, item.getPhoneNumber());
        }
        ImageView imageView = (ImageView) holder.getView(R.id.item_list_menu_imageView);
        Button button = (Button) holder.getView(R.id.btn_delete);
        imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.realsil.sdk.bbpro.m5.a
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return DragRecyclerViewAdapter.convert$lambda$0(this.a, holder, view);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.m5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DragRecyclerViewAdapter.convert$lambda$1(this.a, item, view);
            }
        });
    }
}
