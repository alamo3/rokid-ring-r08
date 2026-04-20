package com.qcwireless.smart.ui.friends.adapter;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.ext.StringExtKt;
import com.qcwireless.smart.ui.friends.ext.ViewExtKt;
import com.qcwireless.smart.ui.friends.model.FriendStepModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J&\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0014J(\u0010\u0014\u001a\u00020\t2 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006R4\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/friends/adapter/RankingStepAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/friends/model/FriendStepModel;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "onLikeClick", "Lkotlin/Function3;", "Landroid/view/View;", "", "", "getOnLikeClick", "()Lkotlin/jvm/functions/Function3;", "setOnLikeClick", "(Lkotlin/jvm/functions/Function3;)V", "convert", "holder", "item", "payloads", "", "", "setOnLikeClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RankingStepAdapter extends BaseQuickAdapter<FriendStepModel, BaseViewHolder> {

    @NotNull
    public static final String LIKE_CLICK = "like_click";

    @Nullable
    private Function3<? super RankingStepAdapter, ? super View, ? super Integer, Unit> onLikeClick;

    public RankingStepAdapter() {
        super(R.layout.item_user_steps, null, 2, null);
    }

    @Nullable
    public final Function3<RankingStepAdapter, View, Integer, Unit> getOnLikeClick() {
        return this.onLikeClick;
    }

    public final void setOnLikeClick(@Nullable Function3<? super RankingStepAdapter, ? super View, ? super Integer, Unit> function3) {
        this.onLikeClick = function3;
    }

    public final void setOnLikeClickListener(@Nullable Function3<? super RankingStepAdapter, ? super View, ? super Integer, Unit> listener) {
        this.onLikeClick = listener;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, FriendStepModel friendStepModel, List list) {
        convert2(baseViewHolder, friendStepModel, (List<? extends Object>) list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull FriendStepModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.tv_ranking, String.valueOf(holder.getLayoutPosition() + 1));
        ((ImageView) holder.getView(R.id.iv_like)).setSelected(item.getLike() == 1);
        int i = R.id.tv_name;
        String nickname = item.getNickname();
        holder.setText(i, (nickname == null || nickname.length() == 0) ? StringExtKt.emailPreName(item.getEmail()) : item.getNickname());
        holder.setText(R.id.tv_like_num, String.valueOf(item.getLikeNumber()));
        holder.setText(R.id.tv_steps, String.valueOf(item.getStep()));
        ViewExtKt.setSingleClickListener(holder.getView(R.id.iv_like), 1000L, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.friends.adapter.RankingStepAdapter.convert.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Function3<RankingStepAdapter, View, Integer, Unit> onLikeClick = RankingStepAdapter.this.getOnLikeClick();
                if (onLikeClick != null) {
                    onLikeClick.invoke(RankingStepAdapter.this, it, Integer.valueOf(holder.getLayoutPosition()));
                }
            }
        });
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    public void convert2(@NotNull BaseViewHolder holder, @NotNull FriendStepModel item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.convert(holder, item, payloads);
        if (payloads.contains(LIKE_CLICK)) {
            holder.setText(R.id.tv_like_num, String.valueOf(item.getLikeNumber()));
            ((ImageView) holder.getView(R.id.iv_like)).setSelected(item.getLike() == 1);
        }
    }
}
