package com.qcwireless.smart.ui.friends.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/LoveLevelModel;", "", "level", "", "progress", "(II)V", "getLevel", "()I", "setLevel", "(I)V", "getProgress", "setProgress", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LoveLevelModel {
    private int level;
    private int progress;

    public LoveLevelModel(int i, int i2) {
        this.level = i;
        this.progress = i2;
    }

    public static /* synthetic */ LoveLevelModel copy$default(LoveLevelModel loveLevelModel, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = loveLevelModel.level;
        }
        if ((i3 & 2) != 0) {
            i2 = loveLevelModel.progress;
        }
        return loveLevelModel.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    @NotNull
    public final LoveLevelModel copy(int level, int progress) {
        return new LoveLevelModel(level, progress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoveLevelModel)) {
            return false;
        }
        LoveLevelModel loveLevelModel = (LoveLevelModel) other;
        return this.level == loveLevelModel.level && this.progress == loveLevelModel.progress;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getProgress() {
        return this.progress;
    }

    public int hashCode() {
        return (Integer.hashCode(this.level) * 31) + Integer.hashCode(this.progress);
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    @NotNull
    public String toString() {
        return "LoveLevelModel(level=" + this.level + ", progress=" + this.progress + ")";
    }
}
