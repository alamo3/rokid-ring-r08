package com.qcwireless.smart.ui.home.muslim.vm;

import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.repository.entity.QuranEntity;
import com.qcwireless.smart.ui.home.muslim.bean.ChapterTitle;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Types;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u000e\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"getQuranContentByLanguage", "", "", "bean", "Lcom/qcwireless/smart/ui/base/repository/entity/QuranEntity;", "getQuranTitleByLanguage", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLanguageUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageUtils.kt\ncom/qcwireless/smart/ui/home/muslim/vm/LanguageUtilsKt\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,38:1\n99#2:39\n33#3:40\n85#3:41\n42#3,2:42\n42#3,2:44\n42#3,2:46\n42#3,2:48\n*S KotlinDebug\n*F\n+ 1 LanguageUtils.kt\ncom/qcwireless/smart/ui/home/muslim/vm/LanguageUtilsKt\n*L\n11#1:39\n11#1:40\n11#1:41\n28#1:42,2\n31#1:44,2\n34#1:46,2\n36#1:48,2\n*E\n"})
public final class LanguageUtilsKt {
    @NotNull
    public static final List<String> getQuranContentByLanguage(@NotNull QuranEntity bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNull(language);
        if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
            MoshiUtils moshiUtils = MoshiUtils.a;
            String listJsonChinese = bean.getListJsonChinese();
            ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, String.class);
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
            List<String> list = (List) moshiUtils.fromJson(listJsonChinese, parameterizedTypeNewParameterizedType);
            return list == null ? new ArrayList() : list;
        }
        if (StringsKt.contains$default((CharSequence) language, (CharSequence) "en", false, 2, (Object) null)) {
            MoshiUtils moshiUtils2 = MoshiUtils.a;
            String listJsonEnglish = bean.getListJsonEnglish();
            ParameterizedType parameterizedTypeNewParameterizedType2 = Types.newParameterizedType(List.class, String.class);
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType2, "newParameterizedType(...)");
            List<String> list2 = (List) moshiUtils2.fromJson(listJsonEnglish, parameterizedTypeNewParameterizedType2);
            return list2 == null ? new ArrayList() : list2;
        }
        if (StringsKt.contains$default((CharSequence) language, (CharSequence) "ar", false, 2, (Object) null)) {
            MoshiUtils moshiUtils3 = MoshiUtils.a;
            String listJsonAr = bean.getListJsonAr();
            ParameterizedType parameterizedTypeNewParameterizedType3 = Types.newParameterizedType(List.class, String.class);
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType3, "newParameterizedType(...)");
            List<String> list3 = (List) moshiUtils3.fromJson(listJsonAr, parameterizedTypeNewParameterizedType3);
            return list3 == null ? new ArrayList() : list3;
        }
        MoshiUtils moshiUtils4 = MoshiUtils.a;
        String listJsonEnglish2 = bean.getListJsonEnglish();
        ParameterizedType parameterizedTypeNewParameterizedType4 = Types.newParameterizedType(List.class, String.class);
        Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType4, "newParameterizedType(...)");
        List<String> list4 = (List) moshiUtils4.fromJson(listJsonEnglish2, parameterizedTypeNewParameterizedType4);
        return list4 == null ? new ArrayList() : list4;
    }

    @NotNull
    public static final String getQuranTitleByLanguage(@NotNull QuranEntity bean) {
        String english;
        Intrinsics.checkNotNullParameter(bean, "bean");
        String language = Locale.getDefault().getLanguage();
        String titleJson = bean.getTitleJson();
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<ChapterTitle>() { // from class: com.qcwireless.smart.ui.home.muslim.vm.LanguageUtilsKt$getQuranTitleByLanguage$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        ChapterTitle chapterTitle = (ChapterTitle) jsonAdapterAdapter.fromJson(titleJson);
        Intrinsics.checkNotNull(language);
        if (StringsKt.contains$default((CharSequence) language, (CharSequence) "zh", false, 2, (Object) null)) {
            if (chapterTitle == null || (english = chapterTitle.getChinese()) == null) {
                return "";
            }
        } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "en", false, 2, (Object) null)) {
            if (chapterTitle == null || (english = chapterTitle.getEnglish()) == null) {
                return "";
            }
        } else if (StringsKt.contains$default((CharSequence) language, (CharSequence) "ar", false, 2, (Object) null)) {
            if (chapterTitle == null || (english = chapterTitle.getArabic()) == null) {
                return "";
            }
        } else if (chapterTitle == null || (english = chapterTitle.getEnglish()) == null) {
            return "";
        }
        return english;
    }
}
