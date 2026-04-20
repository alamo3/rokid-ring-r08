package io.fotoapparat.hardware.metering.convert;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.Camera;
import io.fotoapparat.hardware.metering.FocalRequest;
import io.fotoapparat.hardware.metering.PointF;
import io.fotoapparat.parameter.Resolution;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u0010\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0013\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u00020\n*\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\u0001*\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001d\u001a\u00020\t*\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lio/fotoapparat/hardware/metering/FocalRequest;", "", "displayOrientationDegrees", "", "cameraIsMirrored", "", "Landroid/hardware/Camera$Area;", "toFocusAreas", "(Lio/fotoapparat/hardware/metering/FocalRequest;IZ)Ljava/util/List;", "", "Landroid/graphics/Rect;", "focusBounds", "(Lio/fotoapparat/hardware/metering/FocalRequest;FZ)Landroid/graphics/Rect;", "Lio/fotoapparat/hardware/metering/PointF;", "Lio/fotoapparat/parameter/Resolution;", "visibleResolution", "adjustPointToCameraPreview", "(Lio/fotoapparat/hardware/metering/PointF;Lio/fotoapparat/parameter/Resolution;FZ)Lio/fotoapparat/hardware/metering/PointF;", "Landroid/graphics/Matrix;", "configMatrix", "(Landroid/graphics/Matrix;Lio/fotoapparat/parameter/Resolution;FZ)Landroid/graphics/Matrix;", "verifyInBounds", "(F)F", "toBoundsRect", "(Lio/fotoapparat/hardware/metering/PointF;)Landroid/graphics/Rect;", "ensureAreaBound", "(F)I", "min", "max", "clamp", "(FFF)F", "fotoapparat_release"}, k = 2, mv = {1, 4, 0})
public final class FocalPointConverterKt {
    private static final PointF adjustPointToCameraPreview(@NotNull PointF pointF, Resolution resolution, float f, boolean z) {
        Matrix matrixConfigMatrix = configMatrix(new Matrix(), resolution, f, z);
        float[] fArr = {pointF.getX(), pointF.getY()};
        matrixConfigMatrix.mapPoints(fArr);
        return new PointF(verifyInBounds(fArr[0]), verifyInBounds(fArr[1]));
    }

    private static final float clamp(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    private static final Matrix configMatrix(@NotNull Matrix matrix, Resolution resolution, float f, boolean z) {
        matrix.postScale(2000.0f / resolution.width, 2000.0f / resolution.height);
        matrix.postTranslate(-1000.0f, -1000.0f);
        matrix.postRotate(-f);
        matrix.postScale(z ? -1.0f : 1.0f, 1.0f);
        return matrix;
    }

    private static final int ensureAreaBound(float f) {
        return (int) clamp(f, -1000.0f, 1000.0f);
    }

    private static final Rect focusBounds(@NotNull FocalRequest focalRequest, float f, boolean z) {
        return toBoundsRect(adjustPointToCameraPreview(focalRequest.getPoint(), focalRequest.getPreviewResolution(), f, z));
    }

    private static final Rect toBoundsRect(@NotNull PointF pointF) {
        float f = 50;
        return new Rect(ensureAreaBound(pointF.getX() - f), ensureAreaBound(pointF.getY() - f), ensureAreaBound(pointF.getX() + f), ensureAreaBound(pointF.getY() + f));
    }

    @NotNull
    public static final List<Camera.Area> toFocusAreas(@NotNull FocalRequest receiver$0, int i, boolean z) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return CollectionsKt.listOf(new Camera.Area(focusBounds(receiver$0, i, z), 1000));
    }

    private static final float verifyInBounds(float f) {
        Float fValueOf = Float.valueOf(f);
        float fFloatValue = fValueOf.floatValue();
        if (fFloatValue < -1000.0f || fFloatValue > 1000.0f) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        throw new IllegalArgumentException("Point value should be between -1000.0 and 1000.0. Was " + f);
    }
}
