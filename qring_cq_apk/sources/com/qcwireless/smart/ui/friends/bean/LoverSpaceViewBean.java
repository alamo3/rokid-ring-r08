package com.qcwireless.smart.ui.friends.bean;

import com.qcwireless.smart.ui.friends.model.LoveLevelModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006&"}, d2 = {"Lcom/qcwireless/smart/ui/friends/bean/LoverSpaceViewBean;", "", "day", "", "name", "", "loverName", "levelModel", "Lcom/qcwireless/smart/ui/friends/model/LoveLevelModel;", "date", "(ILjava/lang/String;Ljava/lang/String;Lcom/qcwireless/smart/ui/friends/model/LoveLevelModel;Ljava/lang/String;)V", "getDate", "()Ljava/lang/String;", "setDate", "(Ljava/lang/String;)V", "getDay", "()I", "setDay", "(I)V", "getLevelModel", "()Lcom/qcwireless/smart/ui/friends/model/LoveLevelModel;", "setLevelModel", "(Lcom/qcwireless/smart/ui/friends/model/LoveLevelModel;)V", "getLoverName", "setLoverName", "getName", "setName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoverSpaceViewBean {

    @NotNull
    private String date;
    private int day;

    @NotNull
    private LoveLevelModel levelModel;

    @NotNull
    private String loverName;

    @NotNull
    private String name;

    public LoverSpaceViewBean() {
        this(0, null, null, null, null, 31, null);
    }

    public static /* synthetic */ LoverSpaceViewBean copy$default(LoverSpaceViewBean loverSpaceViewBean, int i, String str, String str2, LoveLevelModel loveLevelModel, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = loverSpaceViewBean.day;
        }
        if ((i2 & 2) != 0) {
            str = loverSpaceViewBean.name;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = loverSpaceViewBean.loverName;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            loveLevelModel = loverSpaceViewBean.levelModel;
        }
        LoveLevelModel loveLevelModel2 = loveLevelModel;
        if ((i2 & 16) != 0) {
            str3 = loverSpaceViewBean.date;
        }
        return loverSpaceViewBean.copy(i, str4, str5, loveLevelModel2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoverName() {
        return this.loverName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LoveLevelModel getLevelModel() {
        return this.levelModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final LoverSpaceViewBean copy(int day, @NotNull String name, @NotNull String loverName, @NotNull LoveLevelModel levelModel, @NotNull String date) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(loverName, "loverName");
        Intrinsics.checkNotNullParameter(levelModel, "levelModel");
        Intrinsics.checkNotNullParameter(date, "date");
        return new LoverSpaceViewBean(day, name, loverName, levelModel, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoverSpaceViewBean)) {
            return false;
        }
        LoverSpaceViewBean loverSpaceViewBean = (LoverSpaceViewBean) other;
        return this.day == loverSpaceViewBean.day && Intrinsics.areEqual(this.name, loverSpaceViewBean.name) && Intrinsics.areEqual(this.loverName, loverSpaceViewBean.loverName) && Intrinsics.areEqual(this.levelModel, loverSpaceViewBean.levelModel) && Intrinsics.areEqual(this.date, loverSpaceViewBean.date);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    public final int getDay() {
        return this.day;
    }

    @NotNull
    public final LoveLevelModel getLevelModel() {
        return this.levelModel;
    }

    @NotNull
    public final String getLoverName() {
        return this.loverName;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.day) * 31) + this.name.hashCode()) * 31) + this.loverName.hashCode()) * 31) + this.levelModel.hashCode()) * 31) + this.date.hashCode();
    }

    public final void setDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.date = str;
    }

    public final void setDay(int i) {
        this.day = i;
    }

    public final void setLevelModel(@NotNull LoveLevelModel loveLevelModel) {
        Intrinsics.checkNotNullParameter(loveLevelModel, "<set-?>");
        this.levelModel = loveLevelModel;
    }

    public final void setLoverName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loverName = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @NotNull
    public String toString() {
        return "LoverSpaceViewBean(day=" + this.day + ", name=" + this.name + ", loverName=" + this.loverName + ", levelModel=" + this.levelModel + ", date=" + this.date + ")";
    }

    public LoverSpaceViewBean(int i, @NotNull String name, @NotNull String loverName, @NotNull LoveLevelModel levelModel, @NotNull String date) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(loverName, "loverName");
        Intrinsics.checkNotNullParameter(levelModel, "levelModel");
        Intrinsics.checkNotNullParameter(date, "date");
        this.day = i;
        this.name = name;
        this.loverName = loverName;
        this.levelModel = levelModel;
        this.date = date;
    }

    public /* synthetic */ LoverSpaceViewBean(int i, String str, String str2, LoveLevelModel loveLevelModel, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? new LoveLevelModel(0, 0) : loveLevelModel, (i2 & 16) != 0 ? "" : str3);
    }
}
