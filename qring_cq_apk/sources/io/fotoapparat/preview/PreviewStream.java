package io.fotoapparat.preview;

import android.hardware.Camera;
import com.google.firebase.messaging.Constants;
import io.fotoapparat.hardware.ExecutorKt;
import io.fotoapparat.hardware.orientation.Orientation;
import io.fotoapparat.parameter.Resolution;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\u0010\u001a\u00020\u00062%\u0010\u000f\u001a!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\tj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0013\u0010\u0014\u001a\u00020\u0006*\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u0017\u0010\u0017\u001a\u00020\u0016*\u00060\u0015R\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J8\u0010$\u001a\u00020\u00062)\u0010#\u001a%\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tj\u0004\u0018\u0001`\u000e¢\u0006\u0004\b$\u0010\u0011R9\u0010(\u001a'\u0012#\u0012!\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\tj\u0002`\u000e0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lio/fotoapparat/preview/PreviewStream;", "", "Landroid/hardware/Camera;", "camera", "<init>", "(Landroid/hardware/Camera;)V", "", "clearProcessors", "()V", "Lkotlin/Function1;", "Lio/fotoapparat/preview/Frame;", "Lkotlin/ParameterName;", "name", "frame", "Lio/fotoapparat/util/FrameProcessor;", "processor", "addProcessor", "(Lkotlin/jvm/functions/Function1;)V", "start", "stop", "addFrameToBuffer", "Landroid/hardware/Camera$Parameters;", "", "allocateBuffer", "(Landroid/hardware/Camera$Parameters;)[B", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "dispatchFrameOnBackgroundThread", "([B)V", "image", "dispatchFrame", "Lio/fotoapparat/parameter/Resolution;", "ensurePreviewSizeAvailable", "()Lio/fotoapparat/parameter/Resolution;", "returnFrameToBuffer", "(Lio/fotoapparat/preview/Frame;)V", "frameProcessor", "updateProcessorSafely", "Ljava/util/LinkedHashSet;", "a", "Ljava/util/LinkedHashSet;", "frameProcessors", "b", "Lio/fotoapparat/parameter/Resolution;", "previewResolution", "Lio/fotoapparat/hardware/orientation/Orientation;", "c", "Lio/fotoapparat/hardware/orientation/Orientation;", "getFrameOrientation", "()Lio/fotoapparat/hardware/orientation/Orientation;", "setFrameOrientation", "(Lio/fotoapparat/hardware/orientation/Orientation;)V", "frameOrientation", "d", "Landroid/hardware/Camera;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class PreviewStream {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LinkedHashSet frameProcessors;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Resolution previewResolution;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Orientation frameOrientation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Camera camera;

    public PreviewStream(@NotNull Camera camera) {
        Intrinsics.checkParameterIsNotNull(camera, "camera");
        this.camera = camera;
        this.frameProcessors = new LinkedHashSet();
        this.frameOrientation = Orientation.Vertical.Portrait.b;
    }

    private final void addFrameToBuffer(@NotNull Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Intrinsics.checkExpressionValueIsNotNull(parameters, "parameters");
        camera.addCallbackBuffer(allocateBuffer(parameters));
    }

    private final void addProcessor(Function1<? super Frame, Unit> processor) {
        synchronized (this.frameProcessors) {
            this.frameProcessors.add(processor);
        }
    }

    private final byte[] allocateBuffer(@NotNull Camera.Parameters parameters) {
        PreviewStreamKt.ensureNv21Format(parameters);
        this.previewResolution = new Resolution(parameters.getPreviewSize().width, parameters.getPreviewSize().height);
        Camera.Size previewSize = parameters.getPreviewSize();
        Intrinsics.checkExpressionValueIsNotNull(previewSize, "previewSize");
        return new byte[PreviewStreamKt.bytesPerFrame(previewSize)];
    }

    private final void clearProcessors() {
        synchronized (this.frameProcessors) {
            this.frameProcessors.clear();
            Unit unit = Unit.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchFrame(byte[] image) {
        Frame frame = new Frame(ensurePreviewSizeAvailable(), image, this.frameOrientation.getDegrees());
        Iterator it = this.frameProcessors.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(frame);
        }
        returnFrameToBuffer(frame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchFrameOnBackgroundThread(final byte[] data) {
        ExecutorKt.getFrameProcessingExecutor().execute(new Runnable() { // from class: io.fotoapparat.preview.PreviewStream.dispatchFrameOnBackgroundThread.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (PreviewStream.this.frameProcessors) {
                    PreviewStream.this.dispatchFrame(data);
                    Unit unit = Unit.a;
                }
            }
        });
    }

    private final Resolution ensurePreviewSizeAvailable() {
        Resolution resolution = this.previewResolution;
        if (resolution != null) {
            return resolution;
        }
        throw new IllegalStateException("previewSize is null. Frame was not added?");
    }

    private final void returnFrameToBuffer(Frame frame) {
        this.camera.addCallbackBuffer(frame.getImage());
    }

    private final void start() {
        addFrameToBuffer(this.camera);
        this.camera.setPreviewCallbackWithBuffer(new Camera.PreviewCallback() { // from class: io.fotoapparat.preview.PreviewStream.start.1
            @Override // android.hardware.Camera.PreviewCallback
            public final void onPreviewFrame(byte[] data, Camera camera) {
                PreviewStream previewStream = PreviewStream.this;
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                previewStream.dispatchFrameOnBackgroundThread(data);
            }
        });
    }

    private final void stop() {
        this.camera.setPreviewCallbackWithBuffer(null);
    }

    @NotNull
    public final Orientation getFrameOrientation() {
        return this.frameOrientation;
    }

    public final void setFrameOrientation(@NotNull Orientation orientation) {
        Intrinsics.checkParameterIsNotNull(orientation, "<set-?>");
        this.frameOrientation = orientation;
    }

    public final void updateProcessorSafely(@Nullable Function1<? super Frame, Unit> frameProcessor) {
        clearProcessors();
        if (frameProcessor == null) {
            stop();
        } else {
            addProcessor(frameProcessor);
            start();
        }
    }
}
