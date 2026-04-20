package com.qcwireless.smart.ui.base.view.pop;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010JV\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0010J\u001a\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b\u0007\u0010\u0014\"\u0004\b+\u0010,R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u00101R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010*\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010,R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010$\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u00108R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010$\u001a\u0004\b:\u0010\u0010\"\u0004\b;\u00108R*\u0010D\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010L\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010P\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010$\u001a\u0004\bN\u0010\u0010\"\u0004\bO\u00108R\"\u0010T\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010$\u001a\u0004\bR\u0010\u0010\"\u0004\bS\u00108R\"\u0010X\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010$\u001a\u0004\bV\u0010\u0010\"\u0004\bW\u00108R\"\u0010\\\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010$\u001a\u0004\bZ\u0010\u0010\"\u0004\b[\u00108R\"\u0010`\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010$\u001a\u0004\b^\u0010\u0010\"\u0004\b_\u00108R\"\u0010d\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010$\u001a\u0004\bb\u0010\u0010\"\u0004\bc\u00108R\"\u0010h\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010$\u001a\u0004\bf\u0010\u0010\"\u0004\bg\u00108R\"\u0010l\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010$\u001a\u0004\bj\u0010\u0010\"\u0004\bk\u00108R\"\u0010p\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010$\u001a\u0004\bn\u0010\u0010\"\u0004\bo\u00108R\"\u0010t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010$\u001a\u0004\br\u0010\u0010\"\u0004\bs\u00108R$\u0010|\u001a\u0004\u0018\u00010u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R#\u0010\u0080\u0001\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010$\u001a\u0004\b~\u0010\u0010\"\u0004\b\u007f\u00108¨\u0006\u0081\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;", "", "", "layoutRes", "Landroid/app/Activity;", "activity", "", "isDim", "", "dimValue", "cancelable", "width", "height", "<init>", "(ILandroid/app/Activity;ZFZII)V", "component1", "()I", "component2", "()Landroid/app/Activity;", "component3", "()Z", "component4", "()F", "component5", "component6", "component7", "copy", "(ILandroid/app/Activity;ZFZII)Lcom/qcwireless/smart/ui/base/view/pop/WPopParams;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getLayoutRes", "b", "Landroid/app/Activity;", "getActivity", "c", "Z", "setDim", "(Z)V", "d", "F", "getDimValue", "setDimValue", "(F)V", "e", "getCancelable", "setCancelable", "f", "getWidth", "setWidth", "(I)V", "g", "getHeight", "setHeight", "", "Lcom/qcwireless/smart/ui/base/view/pop/WPopupModel;", "h", "Ljava/util/List;", "getMCommonData", "()Ljava/util/List;", "setMCommonData", "(Ljava/util/List;)V", "mCommonData", "Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;", "i", "Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;", "getMWItemClickListener", "()Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;", "setMWItemClickListener", "(Lcom/qcwireless/smart/ui/base/view/pop/WPopup$Builder$OnItemClickListener;)V", "mWItemClickListener", "j", "getCommonPopupOrientation", "setCommonPopupOrientation", "commonPopupOrientation", "k", "getCommonPopupDividerColor", "setCommonPopupDividerColor", "commonPopupDividerColor", "l", "getCommonPopupDividerSize", "setCommonPopupDividerSize", "commonPopupDividerSize", "m", "getCommonPopupDividerMargin", "setCommonPopupDividerMargin", "commonPopupDividerMargin", "n", "getCommonPopupBgColor", "setCommonPopupBgColor", "commonPopupBgColor", "o", "getCommonItemTextColor", "setCommonItemTextColor", "commonItemTextColor", "p", "getCommonItemTextSize", "setCommonItemTextSize", "commonItemTextSize", "q", "getCommonPopMargin", "setCommonPopMargin", "commonPopMargin", "r", "getCommonIconDirection", "setCommonIconDirection", "commonIconDirection", "s", "getCommonDraablePadding", "setCommonDraablePadding", "commonDraablePadding", "Landroid/view/View;", "t", "Landroid/view/View;", "getLongClickView", "()Landroid/view/View;", "setLongClickView", "(Landroid/view/View;)V", "longClickView", "u", "getAnimRes", "setAnimRes", "animRes", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class WPopParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int layoutRes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Activity activity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public boolean isDim;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public float dimValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public boolean cancelable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int width;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public int height;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public List mCommonData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public WPopup.Builder.OnItemClickListener mWItemClickListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int commonPopupOrientation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int commonPopupDividerColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int commonPopupDividerSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int commonPopupDividerMargin;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int commonPopupBgColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int commonItemTextColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int commonItemTextSize;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int commonPopMargin;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int commonIconDirection;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int commonDraablePadding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public View longClickView;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int animRes;

    public WPopParams(int i, @NotNull Activity activity, boolean z, float f, boolean z2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.layoutRes = i;
        this.activity = activity;
        this.isDim = z;
        this.dimValue = f;
        this.cancelable = z2;
        this.width = i2;
        this.height = i3;
        this.commonPopupOrientation = 1;
        this.commonPopupDividerColor = -1;
        this.commonPopupDividerSize = 1;
        this.commonPopupDividerMargin = 10;
        this.commonPopupBgColor = Color.parseColor("#A5000000");
        this.commonItemTextColor = Color.parseColor("#ffffff");
        this.commonItemTextSize = 14;
        this.commonPopMargin = 1;
        this.commonIconDirection = -1;
        this.commonDraablePadding = 5;
        this.animRes = WPopupAnim.a.getANIM_ALPHA();
    }

    public static /* synthetic */ WPopParams copy$default(WPopParams wPopParams, int i, Activity activity, boolean z, float f, boolean z2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = wPopParams.layoutRes;
        }
        if ((i4 & 2) != 0) {
            activity = wPopParams.activity;
        }
        Activity activity2 = activity;
        if ((i4 & 4) != 0) {
            z = wPopParams.isDim;
        }
        boolean z3 = z;
        if ((i4 & 8) != 0) {
            f = wPopParams.dimValue;
        }
        float f2 = f;
        if ((i4 & 16) != 0) {
            z2 = wPopParams.cancelable;
        }
        boolean z4 = z2;
        if ((i4 & 32) != 0) {
            i2 = wPopParams.width;
        }
        int i5 = i2;
        if ((i4 & 64) != 0) {
            i3 = wPopParams.height;
        }
        return wPopParams.copy(i, activity2, z3, f2, z4, i5, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLayoutRes() {
        return this.layoutRes;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Activity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDim() {
        return this.isDim;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getDimValue() {
        return this.dimValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCancelable() {
        return this.cancelable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final WPopParams copy(int layoutRes, @NotNull Activity activity, boolean isDim, float dimValue, boolean cancelable, int width, int height) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new WPopParams(layoutRes, activity, isDim, dimValue, cancelable, width, height);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WPopParams)) {
            return false;
        }
        WPopParams wPopParams = (WPopParams) other;
        return this.layoutRes == wPopParams.layoutRes && Intrinsics.areEqual(this.activity, wPopParams.activity) && this.isDim == wPopParams.isDim && Float.compare(this.dimValue, wPopParams.dimValue) == 0 && this.cancelable == wPopParams.cancelable && this.width == wPopParams.width && this.height == wPopParams.height;
    }

    @NotNull
    public final Activity getActivity() {
        return this.activity;
    }

    public final int getAnimRes() {
        return this.animRes;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    public final int getCommonDraablePadding() {
        return this.commonDraablePadding;
    }

    public final int getCommonIconDirection() {
        return this.commonIconDirection;
    }

    public final int getCommonItemTextColor() {
        return this.commonItemTextColor;
    }

    public final int getCommonItemTextSize() {
        return this.commonItemTextSize;
    }

    public final int getCommonPopMargin() {
        return this.commonPopMargin;
    }

    public final int getCommonPopupBgColor() {
        return this.commonPopupBgColor;
    }

    public final int getCommonPopupDividerColor() {
        return this.commonPopupDividerColor;
    }

    public final int getCommonPopupDividerMargin() {
        return this.commonPopupDividerMargin;
    }

    public final int getCommonPopupDividerSize() {
        return this.commonPopupDividerSize;
    }

    public final int getCommonPopupOrientation() {
        return this.commonPopupOrientation;
    }

    public final float getDimValue() {
        return this.dimValue;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLayoutRes() {
        return this.layoutRes;
    }

    @Nullable
    public final View getLongClickView() {
        return this.longClickView;
    }

    @Nullable
    public final List<WPopupModel> getMCommonData() {
        return this.mCommonData;
    }

    @Nullable
    public final WPopup.Builder.OnItemClickListener getMWItemClickListener() {
        return this.mWItemClickListener;
    }

    public final int getWidth() {
        return this.width;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.layoutRes) * 31) + this.activity.hashCode()) * 31;
        boolean z = this.isDim;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode2 = (((iHashCode + r1) * 31) + Float.hashCode(this.dimValue)) * 31;
        boolean z2 = this.cancelable;
        return ((((iHashCode2 + (z2 ? 1 : z2)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
    }

    public final boolean isDim() {
        return this.isDim;
    }

    public final void setAnimRes(int i) {
        this.animRes = i;
    }

    public final void setCancelable(boolean z) {
        this.cancelable = z;
    }

    public final void setCommonDraablePadding(int i) {
        this.commonDraablePadding = i;
    }

    public final void setCommonIconDirection(int i) {
        this.commonIconDirection = i;
    }

    public final void setCommonItemTextColor(int i) {
        this.commonItemTextColor = i;
    }

    public final void setCommonItemTextSize(int i) {
        this.commonItemTextSize = i;
    }

    public final void setCommonPopMargin(int i) {
        this.commonPopMargin = i;
    }

    public final void setCommonPopupBgColor(int i) {
        this.commonPopupBgColor = i;
    }

    public final void setCommonPopupDividerColor(int i) {
        this.commonPopupDividerColor = i;
    }

    public final void setCommonPopupDividerMargin(int i) {
        this.commonPopupDividerMargin = i;
    }

    public final void setCommonPopupDividerSize(int i) {
        this.commonPopupDividerSize = i;
    }

    public final void setCommonPopupOrientation(int i) {
        this.commonPopupOrientation = i;
    }

    public final void setDim(boolean z) {
        this.isDim = z;
    }

    public final void setDimValue(float f) {
        this.dimValue = f;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setLongClickView(@Nullable View view) {
        this.longClickView = view;
    }

    public final void setMCommonData(@Nullable List<WPopupModel> list) {
        this.mCommonData = list;
    }

    public final void setMWItemClickListener(@Nullable WPopup.Builder.OnItemClickListener onItemClickListener) {
        this.mWItemClickListener = onItemClickListener;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    @NotNull
    public String toString() {
        return "WPopParams(layoutRes=" + this.layoutRes + ", activity=" + this.activity + ", isDim=" + this.isDim + ", dimValue=" + this.dimValue + ", cancelable=" + this.cancelable + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public /* synthetic */ WPopParams(int i, Activity activity, boolean z, float f, boolean z2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, activity, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? 0.4f : f, (i4 & 16) != 0 ? true : z2, (i4 & 32) != 0 ? -2 : i2, (i4 & 64) != 0 ? -2 : i3);
    }
}
