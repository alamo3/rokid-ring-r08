package com.qcwireless.smart.ui.mine.ai_analysis.bean;

import com.google.firebase.messaging.Constants;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JR\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\u000fR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ai_analysis/bean/AiAnalysisContentData;", "", "", "comprehensiveOptimization", "", "Lcom/qcwireless/smart/ui/mine/ai_analysis/bean/AiDataModel;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "createTime", "summarize", "riskWarning", "", "score", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "component6", "()I", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/qcwireless/smart/ui/mine/ai_analysis/bean/AiAnalysisContentData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getComprehensiveOptimization", "b", "Ljava/util/List;", "getData", "c", "getCreateTime", "d", "getSummarize", "e", "getRiskWarning", "f", "I", "getScore", "setScore", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AiAnalysisContentData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String comprehensiveOptimization;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List data;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String createTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String summarize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String riskWarning;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int score;

    public AiAnalysisContentData(@NotNull String comprehensiveOptimization, @NotNull List<AiDataModel> data, @NotNull String createTime, @NotNull String summarize, @NotNull String riskWarning, int i) {
        Intrinsics.checkNotNullParameter(comprehensiveOptimization, "comprehensiveOptimization");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        Intrinsics.checkNotNullParameter(summarize, "summarize");
        Intrinsics.checkNotNullParameter(riskWarning, "riskWarning");
        this.comprehensiveOptimization = comprehensiveOptimization;
        this.data = data;
        this.createTime = createTime;
        this.summarize = summarize;
        this.riskWarning = riskWarning;
        this.score = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiAnalysisContentData copy$default(AiAnalysisContentData aiAnalysisContentData, String str, List list, String str2, String str3, String str4, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aiAnalysisContentData.comprehensiveOptimization;
        }
        if ((i2 & 2) != 0) {
            list = aiAnalysisContentData.data;
        }
        List list2 = list;
        if ((i2 & 4) != 0) {
            str2 = aiAnalysisContentData.createTime;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = aiAnalysisContentData.summarize;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            str4 = aiAnalysisContentData.riskWarning;
        }
        String str7 = str4;
        if ((i2 & 32) != 0) {
            i = aiAnalysisContentData.score;
        }
        return aiAnalysisContentData.copy(str, list2, str5, str6, str7, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComprehensiveOptimization() {
        return this.comprehensiveOptimization;
    }

    @NotNull
    public final List<AiDataModel> component2() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSummarize() {
        return this.summarize;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRiskWarning() {
        return this.riskWarning;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getScore() {
        return this.score;
    }

    @NotNull
    public final AiAnalysisContentData copy(@NotNull String comprehensiveOptimization, @NotNull List<AiDataModel> data, @NotNull String createTime, @NotNull String summarize, @NotNull String riskWarning, int score) {
        Intrinsics.checkNotNullParameter(comprehensiveOptimization, "comprehensiveOptimization");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        Intrinsics.checkNotNullParameter(summarize, "summarize");
        Intrinsics.checkNotNullParameter(riskWarning, "riskWarning");
        return new AiAnalysisContentData(comprehensiveOptimization, data, createTime, summarize, riskWarning, score);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiAnalysisContentData)) {
            return false;
        }
        AiAnalysisContentData aiAnalysisContentData = (AiAnalysisContentData) other;
        return Intrinsics.areEqual(this.comprehensiveOptimization, aiAnalysisContentData.comprehensiveOptimization) && Intrinsics.areEqual(this.data, aiAnalysisContentData.data) && Intrinsics.areEqual(this.createTime, aiAnalysisContentData.createTime) && Intrinsics.areEqual(this.summarize, aiAnalysisContentData.summarize) && Intrinsics.areEqual(this.riskWarning, aiAnalysisContentData.riskWarning) && this.score == aiAnalysisContentData.score;
    }

    @NotNull
    public final String getComprehensiveOptimization() {
        return this.comprehensiveOptimization;
    }

    @NotNull
    public final String getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final List<AiDataModel> getData() {
        return this.data;
    }

    @NotNull
    public final String getRiskWarning() {
        return this.riskWarning;
    }

    public final int getScore() {
        return this.score;
    }

    @NotNull
    public final String getSummarize() {
        return this.summarize;
    }

    public int hashCode() {
        return (((((((((this.comprehensiveOptimization.hashCode() * 31) + this.data.hashCode()) * 31) + this.createTime.hashCode()) * 31) + this.summarize.hashCode()) * 31) + this.riskWarning.hashCode()) * 31) + Integer.hashCode(this.score);
    }

    public final void setScore(int i) {
        this.score = i;
    }

    @NotNull
    public String toString() {
        return "AiAnalysisContentData(comprehensiveOptimization=" + this.comprehensiveOptimization + ", data=" + this.data + ", createTime=" + this.createTime + ", summarize=" + this.summarize + ", riskWarning=" + this.riskWarning + ", score=" + this.score + ")";
    }
}
