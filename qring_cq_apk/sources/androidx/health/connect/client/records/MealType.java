package androidx.health.connect.client.records;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Landroidx/health/connect/client/records/MealType;", "", "<init>", "()V", "", "", "", "b", "Ljava/util/Map;", "MEAL_TYPE_STRING_TO_INT_MAP", "c", "MEAL_TYPE_INT_TO_STRING_MAP", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MealType {
    public static final MealType a = new MealType();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map MEAL_TYPE_STRING_TO_INT_MAP;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Map MEAL_TYPE_INT_TO_STRING_MAP;

    static {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("unknown", 0), TuplesKt.to("breakfast", 1), TuplesKt.to("lunch", 2), TuplesKt.to("dinner", 3), TuplesKt.to("snack", 4));
        MEAL_TYPE_STRING_TO_INT_MAP = mapMapOf;
        MEAL_TYPE_INT_TO_STRING_MAP = UtilsKt.reverse(mapMapOf);
    }

    private MealType() {
    }
}
