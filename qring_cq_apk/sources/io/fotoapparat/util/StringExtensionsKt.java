package io.fotoapparat.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0005\"\"\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"", "", "", "wrap", "(Ljava/util/Set;)Ljava/lang/String;", "(Ljava/lang/Object;)Ljava/lang/String;", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "getLineSeparator", "()Ljava/lang/String;", "lineSeparator", "fotoapparat_release"}, k = 2, mv = {1, 4, 0})
public final class StringExtensionsKt {
    public static final String a = System.getProperty("line.separator");

    public static final String getLineSeparator() {
        return a;
    }

    @NotNull
    public static final String wrap(@NotNull Set<? extends Object> receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(receiver$0, 10));
        Iterator<T> it = receiver$0.iterator();
        while (it.hasNext()) {
            arrayList.add(a + "\t\t" + it.next());
        }
        sb.append(arrayList);
        sb.append(a);
        return sb.toString();
    }

    @NotNull
    public static final String wrap(@Nullable Object obj) {
        if (obj == null) {
            obj = "null";
        }
        return "\t\t" + obj + a;
    }
}
