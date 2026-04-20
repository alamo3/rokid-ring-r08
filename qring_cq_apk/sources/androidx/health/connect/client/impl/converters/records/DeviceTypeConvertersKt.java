package androidx.health.connect.client.impl.converters.records;

import androidx.annotation.RestrictTo;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\t\"#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"", "", "", "a", "Ljava/util/Map;", "getDEVICE_TYPE_STRING_TO_INT_MAP", "()Ljava/util/Map;", "DEVICE_TYPE_STRING_TO_INT_MAP", "b", "getDEVICE_TYPE_INT_TO_STRING_MAP", "DEVICE_TYPE_INT_TO_STRING_MAP", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
@SourceDebugExtension({"SMAP\nDeviceTypeConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceTypeConverters.kt\nandroidx/health/connect/client/impl/converters/records/DeviceTypeConvertersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1179#2,2:40\n1253#2,4:42\n*S KotlinDebug\n*F\n+ 1 DeviceTypeConverters.kt\nandroidx/health/connect/client/impl/converters/records/DeviceTypeConvertersKt\n*L\n38#1:40,2\n38#1:42,4\n*E\n"})
public final class DeviceTypeConvertersKt {
    public static final Map a;
    public static final Map b;

    static {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("UNKNOWN", 0), TuplesKt.to("CHEST_STRAP", 7), TuplesKt.to("FITNESS_BAND", 6), TuplesKt.to("HEAD_MOUNTED", 5), TuplesKt.to("PHONE", 2), TuplesKt.to("RING", 4), TuplesKt.to("SCALE", 3), TuplesKt.to("SMART_DISPLAY", 8), TuplesKt.to("WATCH", 1));
        a = mapMapOf;
        Set<Map.Entry> setEntrySet = mapMapOf.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Pair pair = TuplesKt.to(entry.getValue(), entry.getKey());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        b = linkedHashMap;
    }

    @NotNull
    public static final Map<Integer, String> getDEVICE_TYPE_INT_TO_STRING_MAP() {
        return b;
    }

    @NotNull
    public static final Map<String, Integer> getDEVICE_TYPE_STRING_TO_INT_MAP() {
        return a;
    }
}
