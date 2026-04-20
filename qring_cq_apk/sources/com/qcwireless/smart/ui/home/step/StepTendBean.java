package com.qcwireless.smart.ui.home.step;

import com.oudmon.qc_utils.date.DateUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/home/step/StepTendBean;", "", "", "title", "", "select", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "<init>", "(Ljava/lang/String;ZLcom/oudmon/qc_utils/date/DateUtil;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Lcom/oudmon/qc_utils/date/DateUtil;", "copy", "(Ljava/lang/String;ZLcom/oudmon/qc_utils/date/DateUtil;)Lcom/qcwireless/smart/ui/home/step/StepTendBean;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "b", "Z", "getSelect", "setSelect", "(Z)V", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "getDateUtil", "setDateUtil", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class StepTendBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public boolean select;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public DateUtil dateUtil;

    public StepTendBean(@NotNull String title, boolean z, @NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        this.title = title;
        this.select = z;
        this.dateUtil = dateUtil;
    }

    public static /* synthetic */ StepTendBean copy$default(StepTendBean stepTendBean, String str, boolean z, DateUtil dateUtil, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stepTendBean.title;
        }
        if ((i & 2) != 0) {
            z = stepTendBean.select;
        }
        if ((i & 4) != 0) {
            dateUtil = stepTendBean.dateUtil;
        }
        return stepTendBean.copy(str, z, dateUtil);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSelect() {
        return this.select;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DateUtil getDateUtil() {
        return this.dateUtil;
    }

    @NotNull
    public final StepTendBean copy(@NotNull String title, boolean select, @NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        return new StepTendBean(title, select, dateUtil);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepTendBean)) {
            return false;
        }
        StepTendBean stepTendBean = (StepTendBean) other;
        return Intrinsics.areEqual(this.title, stepTendBean.title) && this.select == stepTendBean.select && Intrinsics.areEqual(this.dateUtil, stepTendBean.dateUtil);
    }

    @NotNull
    public final DateUtil getDateUtil() {
        return this.dateUtil;
    }

    public final boolean getSelect() {
        return this.select;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        boolean z = this.select;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.dateUtil.hashCode();
    }

    public final void setDateUtil(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "<set-?>");
        this.dateUtil = dateUtil;
    }

    public final void setSelect(boolean z) {
        this.select = z;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    @NotNull
    public String toString() {
        return "StepTendBean(title=" + this.title + ", select=" + this.select + ", dateUtil=" + this.dateUtil + ")";
    }
}
