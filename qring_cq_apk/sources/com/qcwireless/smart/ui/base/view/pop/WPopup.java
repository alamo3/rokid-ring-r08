package com.qcwireless.smart.ui.base.view.pop;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.view.pop.rvDivider.HorizontalDividerItemDecoration;
import com.qcwireless.smart.ui.base.view.pop.rvDivider.VerticalDividerItemDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/WPopup;", "Lcom/qcwireless/smart/ui/base/view/pop/BasePopup;", "Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;", "popParams", "<init>", "(Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;)V", "Landroid/view/View;", "view", "", "showDirection", "", "setTriangle", "(Landroid/view/View;I)V", "showAtView", "(Landroid/view/View;)V", "direction", "showAtFingerLocation", "(I)V", "showAtDirectionByView", "Lcom/qcwireless/smart/ui/base/view/pop/WPopupAdapter;", "m", "Lcom/qcwireless/smart/ui/base/view/pop/WPopupAdapter;", "commonAdapter", "Landroidx/recyclerview/widget/RecyclerView;", "n", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/widget/LinearLayout;", "o", "Landroid/widget/LinearLayout;", "commonRootLayout", "Landroid/widget/ImageView;", "p", "Landroid/widget/ImageView;", "triangle", "q", "I", "oldDirection", "Builder", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WPopup extends BasePopup {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public WPopupAdapter commonAdapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final LinearLayout commonRootLayout;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ImageView triangle;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int oldDirection;

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 :2\u00020\u0001:\u0002;<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u0016J\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b#\u0010\u0016J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b$\u0010\u0016J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0013¢\u0006\u0004\b*\u0010\u0016J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0013¢\u0006\u0004\b,\u0010\u0016J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u001b¢\u0006\u0004\b.\u0010\u001eJ\u0015\u0010/\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b/\u0010\u0016J\u0015\u00100\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b0\u0010\u0016J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u0013¢\u0006\u0004\b2\u0010\u0016J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006="}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "Lcom/qcwireless/smart/ui/base/view/pop/WPopupModel;", "commonData", "setData", "(Ljava/util/List;)Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder;", "Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;", "itemClickListener", "setOnItemClickListener", "(Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;)Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder;", "", "orientation", "setPopupOrientation", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder;", "", "color", "setDividerColor", "(I)Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder;", "size", "setDividerSize", "margin", "setDividerMargin", "", "isDim", "setIsDim", "(Z)Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder;", "", "dimValue", "setDimValue", "(F)Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder;", "setPopupBgColor", "setPopupMargin", "Landroid/view/View;", "view", "setClickView", "(Landroid/view/View;)Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder;", "anim", "setAnim", "d", "setIconDirection", "cancelable", "setCancelable", "setTextColor", "setTextSize", "padding", "setDrawablePadding", "Lcom/qcwireless/smart/ui/base/view/pop/WPopup;", "create", "()Lcom/qcwireless/smart/ui/base/view/pop/WPopup;", "Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;", "a", "Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;", "popParams", "b", "Companion", "OnItemClickListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final WPopParams popParams;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;", "", "onItemClick", "", "view", "Landroid/view/View;", "position", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public interface OnItemClickListener {
            void onItemClick(@NotNull View view, int position);
        }

        public Builder(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.popParams = new WPopParams(R.layout.pop_common, activity, false, 0.0f, false, 0, 0, 124, null);
        }

        @NotNull
        public final WPopup create() {
            return new WPopup(this.popParams);
        }

        @NotNull
        public final Builder setAnim(int anim) {
            this.popParams.setAnimRes(anim);
            return this;
        }

        @NotNull
        public final Builder setCancelable(boolean cancelable) {
            this.popParams.setCancelable(cancelable);
            return this;
        }

        @NotNull
        public final Builder setClickView(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.popParams.setLongClickView(view);
            return this;
        }

        @NotNull
        public final Builder setData(@NotNull List<WPopupModel> commonData) {
            Intrinsics.checkNotNullParameter(commonData, "commonData");
            this.popParams.setMCommonData(commonData);
            return this;
        }

        @NotNull
        public final Builder setDimValue(float dimValue) {
            this.popParams.setDimValue(dimValue);
            return this;
        }

        @NotNull
        public final Builder setDividerColor(int color) {
            this.popParams.setCommonPopupDividerColor(color);
            return this;
        }

        @NotNull
        public final Builder setDividerMargin(int margin) {
            this.popParams.setCommonPopupDividerMargin(margin);
            return this;
        }

        @NotNull
        public final Builder setDividerSize(int size) {
            this.popParams.setCommonPopupDividerSize(size);
            return this;
        }

        @NotNull
        public final Builder setDrawablePadding(int padding) {
            this.popParams.setCommonDraablePadding(padding);
            return this;
        }

        @NotNull
        public final Builder setIconDirection(int d) {
            this.popParams.setCommonIconDirection(d);
            return this;
        }

        @NotNull
        public final Builder setIsDim(boolean isDim) {
            this.popParams.setDim(isDim);
            return this;
        }

        @NotNull
        public final Builder setOnItemClickListener(@NotNull OnItemClickListener itemClickListener) {
            Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
            this.popParams.setMWItemClickListener(itemClickListener);
            return this;
        }

        @NotNull
        public final Builder setPopupBgColor(int color) {
            this.popParams.setCommonPopupBgColor(color);
            return this;
        }

        @NotNull
        public final Builder setPopupMargin(int margin) {
            this.popParams.setCommonPopMargin(margin);
            return this;
        }

        @NotNull
        public final Builder setPopupOrientation(@NotNull String orientation) {
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            if (Intrinsics.areEqual(orientation, "VERTICAL")) {
                this.popParams.setCommonPopupOrientation(1);
            } else if (Intrinsics.areEqual(orientation, "HORIZONTAL")) {
                this.popParams.setCommonPopupOrientation(0);
            }
            return this;
        }

        @NotNull
        public final Builder setTextColor(int color) {
            this.popParams.setCommonItemTextColor(color);
            return this;
        }

        @NotNull
        public final Builder setTextSize(int size) {
            this.popParams.setCommonItemTextSize(size);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WPopup(@NotNull WPopParams popParams) {
        super(popParams);
        Intrinsics.checkNotNullParameter(popParams, "popParams");
        WPopupAdapter wPopupAdapter = new WPopupAdapter(this);
        this.commonAdapter = wPopupAdapter;
        this.oldDirection = -100;
        List<WPopupModel> mCommonData = popParams.getMCommonData();
        Intrinsics.checkNotNull(mCommonData);
        wPopupAdapter.setData(mCommonData);
        if (popParams.getMWItemClickListener() != null) {
            WPopupAdapter wPopupAdapter2 = this.commonAdapter;
            Builder.OnItemClickListener mWItemClickListener = popParams.getMWItemClickListener();
            Intrinsics.checkNotNull(mWItemClickListener);
            wPopupAdapter2.setItemClickListener(mWItemClickListener);
        } else {
            Log.e("WPopup", "No item clickListener.");
        }
        this.commonAdapter.setDirection(popParams.getCommonIconDirection());
        this.commonAdapter.setTextColor(popParams.getCommonItemTextColor());
        this.commonAdapter.setTextSize(popParams.getCommonItemTextSize());
        this.commonAdapter.setDrawablePadding(popParams.getCommonDraablePadding());
        View viewFindViewById = getContentView().findViewById(R.id.mRvCommon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = getContentView().findViewById(R.id.mCommonRootLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.commonRootLayout = (LinearLayout) viewFindViewById2;
        this.recyclerView.setAdapter(this.commonAdapter);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), popParams.getCommonPopupOrientation(), false));
        int commonPopupOrientation = popParams.getCommonPopupOrientation();
        if (commonPopupOrientation == 0) {
            this.recyclerView.addItemDecoration(new VerticalDividerItemDecoration.Builder(getContext()).margin(popParams.getCommonPopupDividerMargin()).size(popParams.getCommonPopupDividerSize()).color(popParams.getCommonPopupDividerColor()).build());
        } else {
            if (commonPopupOrientation != 1) {
                return;
            }
            this.recyclerView.addItemDecoration(new HorizontalDividerItemDecoration.Builder(getContext()).margin(popParams.getCommonPopupDividerMargin()).size(popParams.getCommonPopupDividerSize()).color(popParams.getCommonPopupDividerColor()).build());
        }
    }

    private final void setTriangle(View view, int showDirection) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int measuredWidth = ((iArr[0] + (view.getMeasuredWidth() / 2)) - getPopupShowLocation(view)[0]) - getDefaultMargin();
        XLog.i(Integer.valueOf(measuredWidth));
        if (showDirection != this.oldDirection) {
            ImageView imageView = this.triangle;
            if (imageView != null) {
                this.commonRootLayout.removeView(imageView);
                this.triangle = null;
            }
            if (this.triangle == null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = measuredWidth;
                ImageView imageView2 = new ImageView(view.getContext());
                this.triangle = imageView2;
                if (showDirection == -4) {
                    Intrinsics.checkNotNull(imageView2);
                    imageView2.setBackgroundResource(R.drawable.triangle_down);
                    this.commonRootLayout.addView(this.triangle, 1, layoutParams);
                } else {
                    Intrinsics.checkNotNull(imageView2);
                    imageView2.setBackgroundResource(R.drawable.triangle_up);
                    this.commonRootLayout.addView(this.triangle, 0, layoutParams);
                }
            }
            this.oldDirection = showDirection;
        } else {
            ImageView imageView3 = this.triangle;
            if (imageView3 != null) {
                Intrinsics.checkNotNull(imageView3);
                ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                layoutParams3.leftMargin = measuredWidth;
                ImageView imageView4 = this.triangle;
                Intrinsics.checkNotNull(imageView4);
                imageView4.setLayoutParams(layoutParams3);
            }
        }
        ImageView imageView5 = this.triangle;
        Intrinsics.checkNotNull(imageView5);
        Drawable background = imageView5.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        Drawable drawable = ((LayerDrawable) background).getDrawable(0);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.RotateDrawable");
        Drawable drawable2 = ((RotateDrawable) drawable).getDrawable();
        Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) drawable2).setColor(getPopParams().getCommonPopupBgColor());
        Drawable background2 = this.recyclerView.getBackground();
        Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background2).setColor(getPopParams().getCommonPopupBgColor());
    }

    @Override // com.qcwireless.smart.ui.base.view.pop.BasePopup
    public void showAtDirectionByView(@NotNull View view, int direction) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (direction == -4 || direction == -3) {
            setTriangle(view, direction);
        } else {
            ImageView imageView = this.triangle;
            if (imageView != null) {
                this.commonRootLayout.removeView(imageView);
                this.triangle = null;
            }
            this.oldDirection = direction;
        }
        super.showAtDirectionByView(view, direction);
    }

    @Override // com.qcwireless.smart.ui.base.view.pop.BasePopup
    public void showAtFingerLocation(int direction) {
        switch (direction) {
            case LocationConst.TrafficStatus.TRAFFIC_ERROR_MODEL_LOAD_FAILED /* -8 */:
            case -6:
            case -3:
                View longClickView = getPopParams().getLongClickView();
                Intrinsics.checkNotNull(longClickView);
                setTriangle(longClickView, -3);
                break;
            case LocationConst.TrafficStatus.TRAFFIC_ERROR_LOC_KNOWN /* -7 */:
            case -5:
            case -4:
                View longClickView2 = getPopParams().getLongClickView();
                Intrinsics.checkNotNull(longClickView2);
                setTriangle(longClickView2, -4);
                break;
        }
        super.showAtFingerLocation(direction);
    }

    @Override // com.qcwireless.smart.ui.base.view.pop.BasePopup
    public void showAtView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getShowDirection(view);
        super.showAtView(view);
    }
}
