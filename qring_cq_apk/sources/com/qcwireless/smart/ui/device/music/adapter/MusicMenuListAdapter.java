package com.qcwireless.smart.ui.device.music.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.device.music.bean.MenuSongBean;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/adapter/MusicMenuListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/device/music/bean/MenuSongBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "holder", "item", "", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/device/music/bean/MenuSongBean;)V", "Landroidx/lifecycle/MutableLiveData;", "", "a", "Landroidx/lifecycle/MutableLiveData;", "_deletePosition", "Landroidx/lifecycle/LiveData;", "getDeletePosition", "()Landroidx/lifecycle/LiveData;", "deletePosition", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MusicMenuListAdapter extends BaseQuickAdapter<MenuSongBean, BaseViewHolder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MutableLiveData _deletePosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicMenuListAdapter(@NotNull Context context) {
        super(R.layout.recycleview_item_music_menu, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this._deletePosition = new MutableLiveData();
    }

    @NotNull
    public final LiveData<Integer> getDeletePosition() {
        return this._deletePosition;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull MenuSongBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) holder.getView(R.id.tv_menu_name);
        TextView textView2 = (TextView) holder.getView(R.id.tv_song_count);
        textView.setText(item.getMenuName());
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(GlobalKt.getString(R.string.qc_text_541), Arrays.copyOf(new Object[]{Integer.valueOf(item.getSongCounts())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView2.setText(str);
    }
}
