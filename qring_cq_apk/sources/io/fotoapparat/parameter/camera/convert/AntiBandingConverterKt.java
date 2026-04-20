package io.fotoapparat.parameter.camera.convert;

import io.fotoapparat.parameter.AntiBandingMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0004"}, d2 = {"toAntiBandingMode", "Lio/fotoapparat/parameter/AntiBandingMode;", "", "toCode", "fotoapparat_release"}, k = 2, mv = {1, 1, 13})
public final class AntiBandingConverterKt {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static final AntiBandingMode toAntiBandingMode(@NotNull String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        switch (receiver$0.hashCode()) {
            case 109935:
                if (receiver$0.equals("off")) {
                    return AntiBandingMode.None.a;
                }
                return null;
            case 1628397:
                if (receiver$0.equals("50hz")) {
                    return AntiBandingMode.HZ50.a;
                }
                return null;
            case 1658188:
                if (receiver$0.equals("60hz")) {
                    return AntiBandingMode.HZ60.a;
                }
                return null;
            case 3005871:
                if (receiver$0.equals("auto")) {
                    return AntiBandingMode.Auto.a;
                }
                return null;
            default:
                return null;
        }
    }

    @NotNull
    public static final String toCode(@NotNull AntiBandingMode receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        if (Intrinsics.areEqual(receiver$0, AntiBandingMode.Auto.a)) {
            return "auto";
        }
        if (Intrinsics.areEqual(receiver$0, AntiBandingMode.HZ50.a)) {
            return "50hz";
        }
        if (Intrinsics.areEqual(receiver$0, AntiBandingMode.HZ60.a)) {
            return "60hz";
        }
        if (Intrinsics.areEqual(receiver$0, AntiBandingMode.None.a)) {
            return "off";
        }
        throw new NoWhenBranchMatchedException();
    }
}
