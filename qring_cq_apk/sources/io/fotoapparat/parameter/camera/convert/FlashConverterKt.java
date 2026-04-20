package io.fotoapparat.parameter.camera.convert;

import io.fotoapparat.parameter.Flash;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u0001H\u0000¨\u0006\u0004"}, d2 = {"toCode", "", "Lio/fotoapparat/parameter/Flash;", "toFlash", "fotoapparat_release"}, k = 2, mv = {1, 1, 13})
public final class FlashConverterKt {
    @NotNull
    public static final String toCode(@NotNull Flash receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        if (Intrinsics.areEqual(receiver$0, Flash.On.a)) {
            return "on";
        }
        if (Intrinsics.areEqual(receiver$0, Flash.Off.a)) {
            return "off";
        }
        if (Intrinsics.areEqual(receiver$0, Flash.Auto.a)) {
            return "auto";
        }
        if (Intrinsics.areEqual(receiver$0, Flash.Torch.a)) {
            return "torch";
        }
        if (Intrinsics.areEqual(receiver$0, Flash.AutoRedEye.a)) {
            return "red-eye";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static final Flash toFlash(@NotNull String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        switch (receiver$0.hashCode()) {
            case 3551:
                if (receiver$0.equals("on")) {
                    return Flash.On.a;
                }
                return null;
            case 109935:
                if (receiver$0.equals("off")) {
                    return Flash.Off.a;
                }
                return null;
            case 3005871:
                if (receiver$0.equals("auto")) {
                    return Flash.Auto.a;
                }
                return null;
            case 110547964:
                if (receiver$0.equals("torch")) {
                    return Flash.Torch.a;
                }
                return null;
            case 1081542389:
                if (receiver$0.equals("red-eye")) {
                    return Flash.AutoRedEye.a;
                }
                return null;
            default:
                return null;
        }
    }
}
