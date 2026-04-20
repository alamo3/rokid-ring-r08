package com.qcwireless.smart.ui.plate.bean;

import com.qcwireless.smart.ui.base.repository.entity.WatchFace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "watchFace", "", "progressBar", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;I)V", "component1", "()Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "component2", "()I", "copy", "(Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;I)Lcom/qcwireless/smart/ui/plate/bean/MarketWatchFaceBean;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "getWatchFace", "b", "I", "getProgressBar", "setProgressBar", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MarketWatchFaceBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final WatchFace watchFace;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int progressBar;

    public MarketWatchFaceBean(@NotNull WatchFace watchFace, int i) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        this.watchFace = watchFace;
        this.progressBar = i;
    }

    public static /* synthetic */ MarketWatchFaceBean copy$default(MarketWatchFaceBean marketWatchFaceBean, WatchFace watchFace, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            watchFace = marketWatchFaceBean.watchFace;
        }
        if ((i2 & 2) != 0) {
            i = marketWatchFaceBean.progressBar;
        }
        return marketWatchFaceBean.copy(watchFace, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WatchFace getWatchFace() {
        return this.watchFace;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProgressBar() {
        return this.progressBar;
    }

    @NotNull
    public final MarketWatchFaceBean copy(@NotNull WatchFace watchFace, int progressBar) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        return new MarketWatchFaceBean(watchFace, progressBar);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketWatchFaceBean)) {
            return false;
        }
        MarketWatchFaceBean marketWatchFaceBean = (MarketWatchFaceBean) other;
        return Intrinsics.areEqual(this.watchFace, marketWatchFaceBean.watchFace) && this.progressBar == marketWatchFaceBean.progressBar;
    }

    public final int getProgressBar() {
        return this.progressBar;
    }

    @NotNull
    public final WatchFace getWatchFace() {
        return this.watchFace;
    }

    public int hashCode() {
        return (this.watchFace.hashCode() * 31) + Integer.hashCode(this.progressBar);
    }

    public final void setProgressBar(int i) {
        this.progressBar = i;
    }

    @NotNull
    public String toString() {
        return "MarketWatchFaceBean(watchFace=" + this.watchFace + ", progressBar=" + this.progressBar + ")";
    }
}
