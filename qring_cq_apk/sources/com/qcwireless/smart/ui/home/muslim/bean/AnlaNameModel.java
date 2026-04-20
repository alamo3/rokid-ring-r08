package com.qcwireless.smart.ui.home.muslim.bean;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/bean/AnlaNameModel;", "", "", "arabic", "chinese", "englishName", "index", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getArabic", "()Ljava/lang/String;", "b", "getChinese", "c", "getEnglishName", "d", "getIndex", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AnlaNameModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String arabic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String chinese;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String englishName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String index;

    public AnlaNameModel(@NotNull String arabic, @NotNull String chinese, @NotNull String englishName, @NotNull String index) {
        Intrinsics.checkNotNullParameter(arabic, "arabic");
        Intrinsics.checkNotNullParameter(chinese, "chinese");
        Intrinsics.checkNotNullParameter(englishName, "englishName");
        Intrinsics.checkNotNullParameter(index, "index");
        this.arabic = arabic;
        this.chinese = chinese;
        this.englishName = englishName;
        this.index = index;
    }

    @NotNull
    public final String getArabic() {
        return this.arabic;
    }

    @NotNull
    public final String getChinese() {
        return this.chinese;
    }

    @NotNull
    public final String getEnglishName() {
        return this.englishName;
    }

    @NotNull
    public final String getIndex() {
        return this.index;
    }
}
