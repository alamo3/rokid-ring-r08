package com.qcwireless.smart.ui.mine.ai_analysis.bean;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ai_analysis/bean/AiDataModel;", "", "", "content", "title", "suggestion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qcwireless/smart/ui/mine/ai_analysis/bean/AiDataModel;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getContent", "b", "getTitle", "c", "getSuggestion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AiDataModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String suggestion;

    public AiDataModel(@NotNull String content, @NotNull String title, @NotNull String suggestion) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        this.content = content;
        this.title = title;
        this.suggestion = suggestion;
    }

    public static /* synthetic */ AiDataModel copy$default(AiDataModel aiDataModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aiDataModel.content;
        }
        if ((i & 2) != 0) {
            str2 = aiDataModel.title;
        }
        if ((i & 4) != 0) {
            str3 = aiDataModel.suggestion;
        }
        return aiDataModel.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSuggestion() {
        return this.suggestion;
    }

    @NotNull
    public final AiDataModel copy(@NotNull String content, @NotNull String title, @NotNull String suggestion) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        return new AiDataModel(content, title, suggestion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiDataModel)) {
            return false;
        }
        AiDataModel aiDataModel = (AiDataModel) other;
        return Intrinsics.areEqual(this.content, aiDataModel.content) && Intrinsics.areEqual(this.title, aiDataModel.title) && Intrinsics.areEqual(this.suggestion, aiDataModel.suggestion);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getSuggestion() {
        return this.suggestion;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.content.hashCode() * 31) + this.title.hashCode()) * 31) + this.suggestion.hashCode();
    }

    @NotNull
    public String toString() {
        return "AiDataModel(content=" + this.content + ", title=" + this.title + ", suggestion=" + this.suggestion + ")";
    }
}
