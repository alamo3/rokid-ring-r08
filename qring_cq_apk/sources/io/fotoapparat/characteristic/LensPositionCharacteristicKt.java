package io.fotoapparat.characteristic;

import android.hardware.Camera;
import io.fotoapparat.characteristic.LensPosition;
import io.fotoapparat.exception.camera.CameraException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "Lio/fotoapparat/characteristic/LensPosition;", "toLensPosition", "(I)Lio/fotoapparat/characteristic/LensPosition;", "toCameraId", "(Lio/fotoapparat/characteristic/LensPosition;)I", "fotoapparat_release"}, k = 2, mv = {1, 4, 0})
public final class LensPositionCharacteristicKt {
    public static final int toCameraId(@NotNull LensPosition receiver$0) {
        Integer next;
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Iterator<Integer> it = RangesKt.until(0, Camera.getNumberOfCameras()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(receiver$0, CameraInfoProviderKt.getCharacteristics(next.intValue()).getLensPosition())) {
                break;
            }
        }
        Integer num = next;
        if (num != null) {
            return num.intValue();
        }
        throw new CameraException("Device has no camera for the desired lens position(s).", null, 2, null);
    }

    @NotNull
    public static final LensPosition toLensPosition(int i) {
        if (i == 0) {
            return LensPosition.Back.a;
        }
        if (i == 1) {
            return LensPosition.Front.a;
        }
        if (i == 2) {
            return LensPosition.External.a;
        }
        throw new IllegalArgumentException("Lens position " + i + " is not supported.");
    }
}
