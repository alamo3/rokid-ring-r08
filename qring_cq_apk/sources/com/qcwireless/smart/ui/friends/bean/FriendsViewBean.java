package com.qcwireless.smart.ui.friends.bean;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/qcwireless/smart/ui/friends/bean/FriendsViewBean;", "", "ranking", "", "step", "date", "", "(IILjava/lang/String;)V", "getDate", "()Ljava/lang/String;", "setDate", "(Ljava/lang/String;)V", "getRanking", "()I", "setRanking", "(I)V", "getStep", "setStep", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FriendsViewBean {

    @NotNull
    private String date;
    private int ranking;
    private int step;

    public FriendsViewBean() {
        this(0, 0, null, 7, null);
    }

    public static /* synthetic */ FriendsViewBean copy$default(FriendsViewBean friendsViewBean, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = friendsViewBean.ranking;
        }
        if ((i3 & 2) != 0) {
            i2 = friendsViewBean.step;
        }
        if ((i3 & 4) != 0) {
            str = friendsViewBean.date;
        }
        return friendsViewBean.copy(i, i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRanking() {
        return this.ranking;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final FriendsViewBean copy(int ranking, int step, @NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return new FriendsViewBean(ranking, step, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FriendsViewBean)) {
            return false;
        }
        FriendsViewBean friendsViewBean = (FriendsViewBean) other;
        return this.ranking == friendsViewBean.ranking && this.step == friendsViewBean.step && Intrinsics.areEqual(this.date, friendsViewBean.date);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    public final int getRanking() {
        return this.ranking;
    }

    public final int getStep() {
        return this.step;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.ranking) * 31) + Integer.hashCode(this.step)) * 31) + this.date.hashCode();
    }

    public final void setDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.date = str;
    }

    public final void setRanking(int i) {
        this.ranking = i;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    @NotNull
    public String toString() {
        return "FriendsViewBean(ranking=" + this.ranking + ", step=" + this.step + ", date=" + this.date + ")";
    }

    public FriendsViewBean(int i, int i2, @NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.ranking = i;
        this.step = i2;
        this.date = date;
    }

    public /* synthetic */ FriendsViewBean(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str);
    }
}
