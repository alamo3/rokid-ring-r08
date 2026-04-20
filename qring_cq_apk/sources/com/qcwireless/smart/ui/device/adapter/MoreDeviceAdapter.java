package com.qcwireless.smart.ui.device.adapter;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import com.qcwireless.smart.ui.device.adapter.MoreDeviceAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\r\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/device/adapter/MoreDeviceAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "Lcom/qcwireless/smart/ui/device/adapter/MoreDeviceAdapter$InitListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "initListener", "(Lcom/qcwireless/smart/ui/device/adapter/MoreDeviceAdapter$InitListener;)V", "holder", "item", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;)V", "", "", "payloads", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;Ljava/util/List;)V", "a", "Lcom/qcwireless/smart/ui/device/adapter/MoreDeviceAdapter$InitListener;", "InitListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MoreDeviceAdapter extends BaseQuickAdapter<QcDeviceEntity, BaseViewHolder> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public InitListener listener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/device/adapter/MoreDeviceAdapter$InitListener;", "", "onDeleteItem", "", "position", "", "onItemClick", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface InitListener {
        void onDeleteItem(int position);

        void onItemClick(int position);
    }

    public MoreDeviceAdapter() {
        super(R.layout.item_more_device, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(MoreDeviceAdapter this$0, QcDeviceEntity item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        int itemPosition = this$0.getItemPosition(item);
        InitListener initListener = this$0.listener;
        if (initListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            initListener = null;
        }
        initListener.onDeleteItem(itemPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1(MoreDeviceAdapter this$0, QcDeviceEntity item, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "$item");
        int itemPosition = this$0.getItemPosition(item);
        InitListener initListener = this$0.listener;
        if (initListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            initListener = null;
        }
        initListener.onItemClick(itemPosition);
    }

    public final void initListener(@NotNull InitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, QcDeviceEntity qcDeviceEntity, List list) {
        convert2(baseViewHolder, qcDeviceEntity, (List<? extends Object>) list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final QcDeviceEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.tv_name, item.getDeviceName());
        holder.setText(R.id.tv_mac, item.getDeviceAddress());
        ((Button) holder.getView(R.id.btn_delete)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.g5.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreDeviceAdapter.convert$lambda$0(this.a, item, view);
            }
        });
        ((ConstraintLayout) holder.getView(R.id.csv_click)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.g5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MoreDeviceAdapter.convert$lambda$1(this.a, item, view);
            }
        });
        final ImageView imageView = (ImageView) holder.getView(R.id.iv_device_icon);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = R.mipmap.ring_icon_1;
        if (UserConfig.INSTANCE.getInstance().getIsBindBand()) {
            intRef.element = R.mipmap.band_icon_1;
        }
        if (item.getImgLocalUrl().length() > 0) {
            Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load("file://" + item.getImgLocalUrl()).placeholder(intRef.element).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.device.adapter.MoreDeviceAdapter.convert.3
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(@Nullable Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable errorDrawable) {
                    super.onLoadFailed(errorDrawable);
                    final QcDeviceEntity qcDeviceEntity = item;
                    final MoreDeviceAdapter moreDeviceAdapter = this;
                    final Ref.IntRef intRef2 = intRef;
                    final ImageView imageView2 = imageView;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass3, Unit>() { // from class: com.qcwireless.smart.ui.device.adapter.MoreDeviceAdapter$convert$3$onLoadFailed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MoreDeviceAdapter.AnonymousClass3 anonymousClass3) {
                            invoke2(anonymousClass3);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MoreDeviceAdapter.AnonymousClass3 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            XLog.i(qcDeviceEntity.getImgUrl());
                            Glide.with(moreDeviceAdapter.getContext()).load(qcDeviceEntity.getImgUrl()).placeholder(intRef2.element).error(intRef2.element).into(imageView2);
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    imageView.setImageBitmap(resource);
                }
            });
            return;
        }
        Glide.with(getContext()).load(item.getImgUrl()).placeholder(imageView.getDrawable()).dontAnimate().error(intRef.element).into(imageView);
    }

    /* JADX INFO: renamed from: convert, reason: avoid collision after fix types in other method */
    public void convert2(@NotNull BaseViewHolder holder, @NotNull final QcDeviceEntity item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.convert(holder, item, payloads);
        if (payloads.contains("deviceUrl")) {
            final ImageView imageView = (ImageView) holder.getView(R.id.iv_device_icon);
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = R.mipmap.ring_icon_1;
            if (UserConfig.INSTANCE.getInstance().getIsBindBand()) {
                intRef.element = R.mipmap.band_icon_1;
            }
            if (item.getImgLocalUrl().length() > 0) {
                Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load("file://" + item.getImgLocalUrl()).placeholder(intRef.element).into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.device.adapter.MoreDeviceAdapter.convert.4
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }

                    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                        super.onLoadFailed(errorDrawable);
                        final QcDeviceEntity qcDeviceEntity = item;
                        final MoreDeviceAdapter moreDeviceAdapter = this;
                        final Ref.IntRef intRef2 = intRef;
                        final ImageView imageView2 = imageView;
                        ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass4, Unit>() { // from class: com.qcwireless.smart.ui.device.adapter.MoreDeviceAdapter$convert$4$onLoadFailed$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(MoreDeviceAdapter.AnonymousClass4 anonymousClass4) {
                                invoke2(anonymousClass4);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull MoreDeviceAdapter.AnonymousClass4 ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                XLog.i(qcDeviceEntity.getImgUrl());
                                Glide.with(moreDeviceAdapter.getContext()).load(qcDeviceEntity.getImgUrl()).placeholder(intRef2.element).error(intRef2.element).into(imageView2);
                            }
                        });
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                    }

                    public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        imageView.setImageBitmap(resource);
                    }
                });
                return;
            }
            Glide.with(getContext()).load(item.getImgUrl()).placeholder(imageView.getDrawable()).dontAnimate().error(intRef.element).into(imageView);
        }
    }
}
