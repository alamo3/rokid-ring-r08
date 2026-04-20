package com.batoulapps.adhan2;

import com.batoulapps.adhan2.internal.QiblaUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/batoulapps/adhan2/Qibla;", "", "Lcom/batoulapps/adhan2/Coordinates;", "coordinates", "<init>", "(Lcom/batoulapps/adhan2/Coordinates;)V", "", "a", "D", "getDirection", "()D", "direction", "b", "Companion", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Qibla {
    public static final Coordinates c = new Coordinates(21.4225241d, 39.8261818d);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double direction;

    public Qibla(@NotNull Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        this.direction = QiblaUtil.a.calculateQiblaDirection(coordinates);
    }

    public final double getDirection() {
        return this.direction;
    }
}
