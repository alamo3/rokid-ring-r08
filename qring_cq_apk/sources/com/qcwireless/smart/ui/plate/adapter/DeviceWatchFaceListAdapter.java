package com.qcwireless.smart.ui.plate.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.Glide;
import com.bumptech.glide.signature.ObjectKey;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.ui.plate.adapter.DeviceWatchFaceListAdapter;
import com.qcwireless.smart.ui.plate.bean.DeviceWatchFaceBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/plate/adapter/DeviceWatchFaceListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/plate/bean/DeviceWatchFaceBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "holder", "item", "", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/plate/bean/DeviceWatchFaceBean;)V", "Landroidx/lifecycle/MutableLiveData;", "", "a", "Landroidx/lifecycle/MutableLiveData;", "_deletePosition", "Landroidx/lifecycle/LiveData;", "getDeletePosition", "()Landroidx/lifecycle/LiveData;", "deletePosition", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceWatchFaceListAdapter extends BaseQuickAdapter<DeviceWatchFaceBean, BaseViewHolder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MutableLiveData _deletePosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceWatchFaceListAdapter(@NotNull Context context) {
        super(R.layout.recycleview_item_watch_face_device, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this._deletePosition = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(DeviceWatchFaceListAdapter this$0, DeviceWatchFaceBean item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        this$0._deletePosition.postValue(Integer.valueOf(this$0.getItemPosition(item)));
    }

    @NotNull
    public final LiveData<Integer> getDeletePosition() {
        return this._deletePosition;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final DeviceWatchFaceBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) holder.getView(R.id.image_watch_face);
        ImageView imageView2 = (ImageView) holder.getView(R.id.image_delete);
        if (item.getDelete()) {
            ViewKt.visible(imageView2);
        } else {
            ViewKt.gone(imageView2);
        }
        if (item.getWatchFace().getLocalImageUrl().length() > 0) {
            Glide.with(getContext()).load("file://" + item.getWatchFace().getLocalImageUrl()).signature(new ObjectKey(item.getWatchFace().getName())).fitCenter().into(imageView);
        } else {
            Glide.with(getContext()).load(item.getWatchFace().getPreImageUrl()).signature(new ObjectKey(item.getWatchFace().getName())).fitCenter().into(imageView);
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j8.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceWatchFaceListAdapter.convert$lambda$0(this.a, item, view);
            }
        });
    }
}
