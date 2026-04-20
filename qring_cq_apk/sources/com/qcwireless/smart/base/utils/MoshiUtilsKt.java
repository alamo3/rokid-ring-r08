package com.qcwireless.smart.base.utils;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0086\b¢\u0006\u0002\u0010\u0004\u001a\n\u0010\u0005\u001a\u00020\u0003*\u00020\u0002¨\u0006\u0006"}, d2 = {"fromJson", "T", "", "", "(Ljava/lang/String;)Ljava/lang/Object;", "toJson", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoshiUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,103:1\n33#2:104\n85#2:105\n81#2,5:106\n*S KotlinDebug\n*F\n+ 1 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n*L\n99#1:104\n99#1:105\n102#1:106,5\n*E\n"})
public final class MoshiUtilsKt {
    public static final /* synthetic */ <T> T fromJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Moshi moshiBuild = MoshiUtils.a.getMoshiBuild();
        Intrinsics.needClassReification();
        JsonAdapter<T> jsonAdapterAdapter = moshiBuild.adapter(new TypeToken<T>() { // from class: com.qcwireless.smart.base.utils.MoshiUtilsKt$fromJson$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        return jsonAdapterAdapter.fromJson(str);
    }

    @NotNull
    public static final String toJson(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<Object>() { // from class: com.qcwireless.smart.base.utils.MoshiUtilsKt$toJson$$inlined$toJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        String json = jsonAdapterAdapter.toJson(obj);
        if (json == null) {
            return "";
        }
        Intrinsics.checkNotNull(json);
        return json;
    }
}
