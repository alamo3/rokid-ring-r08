package androidx.health.connect.client.records;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Landroidx/health/connect/client/records/BodyTemperatureMeasurementLocation;", "", "<init>", "()V", "", "", "", "b", "Ljava/util/Map;", "MEASUREMENT_LOCATION_STRING_TO_INT_MAP", "c", "MEASUREMENT_LOCATION_INT_TO_STRING_MAP", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BodyTemperatureMeasurementLocation {
    public static final BodyTemperatureMeasurementLocation a = new BodyTemperatureMeasurementLocation();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map MEASUREMENT_LOCATION_STRING_TO_INT_MAP;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Map MEASUREMENT_LOCATION_INT_TO_STRING_MAP;

    static {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("armpit", 1), TuplesKt.to("finger", 2), TuplesKt.to("forehead", 3), TuplesKt.to("mouth", 4), TuplesKt.to("rectum", 5), TuplesKt.to("temporal_artery", 6), TuplesKt.to("toe", 7), TuplesKt.to("ear", 8), TuplesKt.to("wrist", 9), TuplesKt.to("vagina", 10));
        MEASUREMENT_LOCATION_STRING_TO_INT_MAP = mapMapOf;
        MEASUREMENT_LOCATION_INT_TO_STRING_MAP = UtilsKt.reverse(mapMapOf);
    }

    private BodyTemperatureMeasurementLocation() {
    }
}
