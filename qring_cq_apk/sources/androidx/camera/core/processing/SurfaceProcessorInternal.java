package androidx.camera.core.processing;

import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceProcessor;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public interface SurfaceProcessorInternal extends SurfaceProcessor {
    @Override // androidx.camera.core.SurfaceProcessor
    /* synthetic */ void onInputSurface(@NonNull SurfaceRequest surfaceRequest) throws ProcessingException;

    @Override // androidx.camera.core.SurfaceProcessor
    /* synthetic */ void onOutputSurface(@NonNull SurfaceOutput surfaceOutput) throws ProcessingException;

    void release();

    @NonNull
    default ListenableFuture<Void> snapshot(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED, to = 100) int i, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED, to = 359) int i2) {
        return Futures.immediateFuture(null);
    }
}
