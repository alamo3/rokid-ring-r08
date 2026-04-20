package com.qcwireless.smart.ui.base.view.pop;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import com.qcwireless.smart.ui.base.view.pop.WPopupAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u00017B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\n2\n\u0010\"\u001a\u00060\u0002R\u00020\u00002\u0006\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010.R\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00106\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101¨\u00068"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/WPopupAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/qcwireless/smart/ui/base/view/pop/WPopupAdapter$ViewHolder;", "Lcom/qcwireless/smart/ui/base/view/pop/WPopup;", "popup", "<init>", "(Lcom/qcwireless/smart/ui/base/view/pop/WPopup;)V", "", "Lcom/qcwireless/smart/ui/base/view/pop/WPopupModel;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "setData", "(Ljava/util/List;)V", "", "d", "setDirection", "(I)V", "color", "setTextColor", "size", "setTextSize", "padding", "setDrawablePadding", "Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;", "wItemClickListener", "setItemClickListener", "(Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;)V", "Landroid/view/ViewGroup;", "viewGroup", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/qcwireless/smart/ui/base/view/pop/WPopupAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/qcwireless/smart/ui/base/view/pop/WPopupAdapter$ViewHolder;I)V", "a", "Lcom/qcwireless/smart/ui/base/view/pop/WPopup;", "b", "Ljava/util/List;", "mData", "c", "Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;", "mWItemClickListener", "Ljava/lang/Integer;", "direction", "e", "I", "textColor", "f", "textSize", "g", "drawablePadding", "ViewHolder", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WPopupAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WPopup popup;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List mData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public WPopup.Builder.OnItemClickListener mWItemClickListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Integer direction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int textColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int textSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int drawablePadding;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/WPopupAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "view", "<init>", "(Lcom/qcwireless/smart/ui/base/view/pop/WPopupAdapter;Landroid/view/View;)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "b", "Landroid/widget/TextView;", "getTv", "()Landroid/widget/TextView;", "tv", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final View view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final TextView tv;
        public final /* synthetic */ WPopupAdapter c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull WPopupAdapter wPopupAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.c = wPopupAdapter;
            this.view = view;
            this.tv = (TextView) view.findViewById(R.id.mTvItem);
        }

        public final TextView getTv() {
            return this.tv;
        }

        @NotNull
        public final View getView() {
            return this.view;
        }
    }

    public WPopupAdapter(@NotNull WPopup popup) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        this.popup = popup;
        this.textColor = Color.parseColor("#ffffff");
        this.textSize = 14;
        this.drawablePadding = 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(WPopupAdapter this$0, ViewHolder holder, int i, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        if (this$0.mWItemClickListener != null) {
            this$0.popup.dismiss();
            WPopup.Builder.OnItemClickListener onItemClickListener = this$0.mWItemClickListener;
            Intrinsics.checkNotNull(onItemClickListener);
            onItemClickListener.onItemClick(holder.getView(), i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.mData;
        if (list == null) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    public final void setData(@NotNull List<WPopupModel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mData = data;
        notifyDataSetChanged();
    }

    public final void setDirection(int d) {
        this.direction = Integer.valueOf(d);
        notifyDataSetChanged();
    }

    public final void setDrawablePadding(int padding) {
        this.drawablePadding = padding;
        notifyDataSetChanged();
    }

    public final void setItemClickListener(@NotNull WPopup.Builder.OnItemClickListener wItemClickListener) {
        Intrinsics.checkNotNullParameter(wItemClickListener, "wItemClickListener");
        this.mWItemClickListener = wItemClickListener;
    }

    public final void setTextColor(int color) {
        this.textColor = color;
        notifyDataSetChanged();
    }

    public final void setTextSize(int size) {
        this.textSize = size;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull final ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView tv = holder.getTv();
        List list = this.mData;
        Intrinsics.checkNotNull(list);
        tv.setText(((WPopupModel) list.get(position)).getText());
        holder.getTv().setTextColor(this.textColor);
        holder.getTv().setTextSize(this.textSize);
        holder.getView().setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.a5.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WPopupAdapter.onBindViewHolder$lambda$0(this.a, holder, position, view);
            }
        });
        List list2 = this.mData;
        Intrinsics.checkNotNull(list2);
        if (((WPopupModel) list2.get(position)).getImgRes() != -1) {
            Resources resources = this.popup.getContext().getResources();
            List list3 = this.mData;
            Intrinsics.checkNotNull(list3);
            Drawable drawable = resources.getDrawable(((WPopupModel) list3.get(position)).getImgRes());
            Integer num = this.direction;
            if (num != null && num.intValue() == -3) {
                holder.getTv().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
            } else if (num != null && num.intValue() == -4) {
                holder.getTv().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
            } else if (num != null && num.intValue() == -1) {
                holder.getTv().setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            } else if (num != null && num.intValue() == -2) {
                holder.getTv().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            }
            TextView tv2 = holder.getTv();
            Utils utils = Utils.a;
            Context context = holder.getTv().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            tv2.setCompoundDrawablePadding(utils.dp2px(context, this.drawablePadding));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int p1) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.adapter_common_item, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }
}
