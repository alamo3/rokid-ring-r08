package com.batoulapps.adhan2.internal;

import com.batoulapps.adhan2.Coordinates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/batoulapps/adhan2/internal/QiblaUtil;", "", "<init>", "()V", "Lcom/batoulapps/adhan2/Coordinates;", "coordinates", "", "calculateQiblaDirection", "(Lcom/batoulapps/adhan2/Coordinates;)D", "b", "Lcom/batoulapps/adhan2/Coordinates;", "MAKKAH", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QiblaUtil {
    public static final QiblaUtil a = new QiblaUtil();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Coordinates MAKKAH = new Coordinates(21.4225241d, 39.8261818d);

    private QiblaUtil() {
    }

    public final double calculateQiblaDirection(@NotNull Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Coordinates coordinates2 = MAKKAH;
        double radians = DoubleExtensionsKt.toRadians(coordinates2.getLongitude()) - DoubleExtensionsKt.toRadians(coordinates.getLongitude());
        double radians2 = DoubleExtensionsKt.toRadians(coordinates.getLatitude());
        return DoubleUtil.a.unwindAngle(DoubleExtensionsKt.toDegrees(Math.atan2(Math.sin(radians), (Math.cos(radians2) * Math.tan(DoubleExtensionsKt.toRadians(coordinates2.getLatitude()))) - (Math.sin(radians2) * Math.cos(radians)))));
    }
}
