package com.batoulapps.adhan2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/batoulapps/adhan2/Coordinates;", "", "", "latitude", "longitude", "<init>", "(DD)V", "a", "D", "getLatitude", "()D", "b", "getLongitude", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Coordinates.kt\ncom/batoulapps/adhan2/Coordinates\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,16:1\n1#2:17\n*E\n"})
public final class Coordinates {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double latitude;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final double longitude;

    public Coordinates(double d, double d2) {
        this.latitude = d;
        this.longitude = d2;
        if (-90.0d > d || d > 90.0d) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90 degrees");
        }
        if (-180.0d > d2 || d2 > 180.0d) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180 degrees");
        }
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }
}
