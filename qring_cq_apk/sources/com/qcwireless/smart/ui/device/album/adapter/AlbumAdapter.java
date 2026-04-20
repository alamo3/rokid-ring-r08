package com.qcwireless.smart.ui.device.album.adapter;

import android.content.Context;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.device.album.bean.AlbumBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/device/album/adapter/AlbumAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/device/album/bean/AlbumBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/content/Context;", "context", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "holder", "item", "", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/device/album/bean/AlbumBean;)V", "", "a", "I", "width", "b", "height", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlbumAdapter extends BaseQuickAdapter<AlbumBean, BaseViewHolder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int width;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int height;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumAdapter(@NotNull Context context, @NotNull List<AlbumBean> data) {
        super(R.layout.recycleview_item_album, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.width = 368;
        this.height = 448;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull AlbumBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) holder.getView(R.id.image_select);
        ImageView imageView2 = (ImageView) holder.getView(R.id.image_result);
        TextView textView = (TextView) holder.getView(R.id.tv_status);
        TextView textView2 = (TextView) holder.getView(R.id.tv_progress_value);
        ProgressBar progressBar = (ProgressBar) holder.getView(R.id.progress_style);
        Glide.with(getContext()).load("file://" + item.getPath()).centerCrop().override(this.width, this.height).into(imageView);
        int type = item.getType();
        if (type == -1) {
            textView.setText(GlobalKt.getString(R.string.qc_text_582));
            imageView2.setImageResource(R.mipmap.album_fail);
            ViewKt.visible(imageView2);
        } else if (type == 1) {
            textView.setText(GlobalKt.getString(R.string.qc_text_583));
            ViewKt.gone(imageView2);
        } else if (type != 100) {
            textView.setText(GlobalKt.getString(R.string.qc_text_584));
            ViewKt.gone(imageView2);
        } else {
            textView.setText(GlobalKt.getString(R.string.qc_text_581));
            imageView2.setImageResource(R.mipmap.album_success);
            ViewKt.visible(imageView2);
        }
        textView2.setText(item.getProgress() + "%");
        progressBar.setProgress(item.getProgress());
    }
}
