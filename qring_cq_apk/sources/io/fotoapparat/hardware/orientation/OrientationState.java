package io.fotoapparat.hardware.orientation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\u0010\u0006\u001a\u00060\u0002j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\t\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u000b\u001a\u00060\u0002j\u0002`\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ,\u0010\f\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\f\b\u0002\u0010\u0006\u001a\u00060\u0002j\u0002`\u0005HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001b\u0010\u0006\u001a\u00060\u0002j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lio/fotoapparat/hardware/orientation/OrientationState;", "", "Lio/fotoapparat/hardware/orientation/Orientation;", "Lio/fotoapparat/hardware/orientation/DeviceOrientation;", "deviceOrientation", "Lio/fotoapparat/hardware/orientation/ScreenOrientation;", "screenOrientation", "<init>", "(Lio/fotoapparat/hardware/orientation/Orientation;Lio/fotoapparat/hardware/orientation/Orientation;)V", "component1", "()Lio/fotoapparat/hardware/orientation/Orientation;", "component2", "copy", "(Lio/fotoapparat/hardware/orientation/Orientation;Lio/fotoapparat/hardware/orientation/Orientation;)Lio/fotoapparat/hardware/orientation/OrientationState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/fotoapparat/hardware/orientation/Orientation;", "getDeviceOrientation", "b", "getScreenOrientation", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class OrientationState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Orientation deviceOrientation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Orientation screenOrientation;

    public OrientationState(@NotNull Orientation deviceOrientation, @NotNull Orientation screenOrientation) {
        Intrinsics.checkParameterIsNotNull(deviceOrientation, "deviceOrientation");
        Intrinsics.checkParameterIsNotNull(screenOrientation, "screenOrientation");
        this.deviceOrientation = deviceOrientation;
        this.screenOrientation = screenOrientation;
    }

    @NotNull
    public static /* synthetic */ OrientationState copy$default(OrientationState orientationState, Orientation orientation, Orientation orientation2, int i, Object obj) {
        if ((i & 1) != 0) {
            orientation = orientationState.deviceOrientation;
        }
        if ((i & 2) != 0) {
            orientation2 = orientationState.screenOrientation;
        }
        return orientationState.copy(orientation, orientation2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Orientation getDeviceOrientation() {
        return this.deviceOrientation;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Orientation getScreenOrientation() {
        return this.screenOrientation;
    }

    @NotNull
    public final OrientationState copy(@NotNull Orientation deviceOrientation, @NotNull Orientation screenOrientation) {
        Intrinsics.checkParameterIsNotNull(deviceOrientation, "deviceOrientation");
        Intrinsics.checkParameterIsNotNull(screenOrientation, "screenOrientation");
        return new OrientationState(deviceOrientation, screenOrientation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrientationState)) {
            return false;
        }
        OrientationState orientationState = (OrientationState) other;
        return Intrinsics.areEqual(this.deviceOrientation, orientationState.deviceOrientation) && Intrinsics.areEqual(this.screenOrientation, orientationState.screenOrientation);
    }

    @NotNull
    public final Orientation getDeviceOrientation() {
        return this.deviceOrientation;
    }

    @NotNull
    public final Orientation getScreenOrientation() {
        return this.screenOrientation;
    }

    public int hashCode() {
        Orientation orientation = this.deviceOrientation;
        int iHashCode = (orientation != null ? orientation.hashCode() : 0) * 31;
        Orientation orientation2 = this.screenOrientation;
        return iHashCode + (orientation2 != null ? orientation2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrientationState(deviceOrientation=" + this.deviceOrientation + ", screenOrientation=" + this.screenOrientation + ")";
    }
}
