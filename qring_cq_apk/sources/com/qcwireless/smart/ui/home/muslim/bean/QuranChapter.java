package com.qcwireless.smart.ui.home.muslim.bean;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JJ\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010¨\u0006&"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/bean/QuranChapter;", "", "", "", "chapterListArabic", "chapterListChinese", "chapterListEnglish", "Lcom/qcwireless/smart/ui/home/muslim/bean/ChapterTitle;", "chapterTitle", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/qcwireless/smart/ui/home/muslim/bean/ChapterTitle;)V", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "()Lcom/qcwireless/smart/ui/home/muslim/bean/ChapterTitle;", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/qcwireless/smart/ui/home/muslim/bean/ChapterTitle;)Lcom/qcwireless/smart/ui/home/muslim/bean/QuranChapter;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getChapterListArabic", "b", "getChapterListChinese", "c", "getChapterListEnglish", "d", "Lcom/qcwireless/smart/ui/home/muslim/bean/ChapterTitle;", "getChapterTitle", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QuranChapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List chapterListArabic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List chapterListChinese;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List chapterListEnglish;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final ChapterTitle chapterTitle;

    public QuranChapter(@NotNull List<String> chapterListArabic, @NotNull List<String> chapterListChinese, @NotNull List<String> chapterListEnglish, @NotNull ChapterTitle chapterTitle) {
        Intrinsics.checkNotNullParameter(chapterListArabic, "chapterListArabic");
        Intrinsics.checkNotNullParameter(chapterListChinese, "chapterListChinese");
        Intrinsics.checkNotNullParameter(chapterListEnglish, "chapterListEnglish");
        Intrinsics.checkNotNullParameter(chapterTitle, "chapterTitle");
        this.chapterListArabic = chapterListArabic;
        this.chapterListChinese = chapterListChinese;
        this.chapterListEnglish = chapterListEnglish;
        this.chapterTitle = chapterTitle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuranChapter copy$default(QuranChapter quranChapter, List list, List list2, List list3, ChapterTitle chapterTitle, int i, Object obj) {
        if ((i & 1) != 0) {
            list = quranChapter.chapterListArabic;
        }
        if ((i & 2) != 0) {
            list2 = quranChapter.chapterListChinese;
        }
        if ((i & 4) != 0) {
            list3 = quranChapter.chapterListEnglish;
        }
        if ((i & 8) != 0) {
            chapterTitle = quranChapter.chapterTitle;
        }
        return quranChapter.copy(list, list2, list3, chapterTitle);
    }

    @NotNull
    public final List<String> component1() {
        return this.chapterListArabic;
    }

    @NotNull
    public final List<String> component2() {
        return this.chapterListChinese;
    }

    @NotNull
    public final List<String> component3() {
        return this.chapterListEnglish;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ChapterTitle getChapterTitle() {
        return this.chapterTitle;
    }

    @NotNull
    public final QuranChapter copy(@NotNull List<String> chapterListArabic, @NotNull List<String> chapterListChinese, @NotNull List<String> chapterListEnglish, @NotNull ChapterTitle chapterTitle) {
        Intrinsics.checkNotNullParameter(chapterListArabic, "chapterListArabic");
        Intrinsics.checkNotNullParameter(chapterListChinese, "chapterListChinese");
        Intrinsics.checkNotNullParameter(chapterListEnglish, "chapterListEnglish");
        Intrinsics.checkNotNullParameter(chapterTitle, "chapterTitle");
        return new QuranChapter(chapterListArabic, chapterListChinese, chapterListEnglish, chapterTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuranChapter)) {
            return false;
        }
        QuranChapter quranChapter = (QuranChapter) other;
        return Intrinsics.areEqual(this.chapterListArabic, quranChapter.chapterListArabic) && Intrinsics.areEqual(this.chapterListChinese, quranChapter.chapterListChinese) && Intrinsics.areEqual(this.chapterListEnglish, quranChapter.chapterListEnglish) && Intrinsics.areEqual(this.chapterTitle, quranChapter.chapterTitle);
    }

    @NotNull
    public final List<String> getChapterListArabic() {
        return this.chapterListArabic;
    }

    @NotNull
    public final List<String> getChapterListChinese() {
        return this.chapterListChinese;
    }

    @NotNull
    public final List<String> getChapterListEnglish() {
        return this.chapterListEnglish;
    }

    @NotNull
    public final ChapterTitle getChapterTitle() {
        return this.chapterTitle;
    }

    public int hashCode() {
        return (((((this.chapterListArabic.hashCode() * 31) + this.chapterListChinese.hashCode()) * 31) + this.chapterListEnglish.hashCode()) * 31) + this.chapterTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuranChapter(chapterListArabic=" + this.chapterListArabic + ", chapterListChinese=" + this.chapterListChinese + ", chapterListEnglish=" + this.chapterListEnglish + ", chapterTitle=" + this.chapterTitle + ")";
    }
}
