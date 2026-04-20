package androidx.camera.video.internal.encoder;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.Observable;
import androidx.camera.video.internal.BufferProvider;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface Encoder {

    public interface ByteBufferInput extends EncoderInput, BufferProvider<InputBuffer> {
        @Override // androidx.camera.video.internal.BufferProvider
        @NonNull
        /* synthetic */ ListenableFuture<InputBuffer> acquireBuffer();

        @Override // androidx.camera.video.internal.BufferProvider, androidx.camera.core.impl.Observable
        /* synthetic */ void addObserver(@NonNull Executor executor, @NonNull Observable.Observer<? super BufferProvider.State> observer);

        @Override // androidx.camera.video.internal.BufferProvider, androidx.camera.core.impl.Observable
        @NonNull
        /* synthetic */ ListenableFuture<BufferProvider.State> fetchData();

        @Override // androidx.camera.video.internal.BufferProvider, androidx.camera.core.impl.Observable
        /* synthetic */ void removeObserver(@NonNull Observable.Observer<? super BufferProvider.State> observer);
    }

    public interface EncoderInput {
    }

    public interface SurfaceInput extends EncoderInput {

        public interface OnSurfaceUpdateListener {
            void onSurfaceUpdate(@NonNull Surface surface);
        }

        void setOnSurfaceUpdateListener(@NonNull Executor executor, @NonNull OnSurfaceUpdateListener onSurfaceUpdateListener);
    }

    int getConfiguredBitrate();

    @NonNull
    EncoderInfo getEncoderInfo();

    @NonNull
    EncoderInput getInput();

    @NonNull
    ListenableFuture<Void> getReleasedFuture();

    void pause();

    void release();

    void requestKeyFrame();

    void setEncoderCallback(@NonNull EncoderCallback encoderCallback, @NonNull Executor executor);

    void start();

    void stop();

    void stop(long j);
}
