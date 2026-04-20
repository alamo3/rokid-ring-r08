package io.fotoapparat.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.widget.FrameLayout;
import io.fotoapparat.exception.camera.UnavailableSurfaceException;
import io.fotoapparat.parameter.Resolution;
import io.fotoapparat.parameter.ScaleType;
import io.fotoapparat.view.Preview;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010&\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lio/fotoapparat/view/CameraView;", "Landroid/widget/FrameLayout;", "Lio/fotoapparat/view/CameraRenderer;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lio/fotoapparat/view/Preview$Texture;", "getPreviewAfterLatch", "()Lio/fotoapparat/view/Preview$Texture;", "Landroid/view/TextureView;", "Landroid/graphics/SurfaceTexture;", "tryInitialize", "(Landroid/view/TextureView;)Landroid/graphics/SurfaceTexture;", "", "onDetachedFromWindow", "()V", "Lio/fotoapparat/parameter/ScaleType;", "scaleType", "setScaleType", "(Lio/fotoapparat/parameter/ScaleType;)V", "Lio/fotoapparat/parameter/Resolution;", "resolution", "setPreviewResolution", "(Lio/fotoapparat/parameter/Resolution;)V", "Lio/fotoapparat/view/Preview;", "getPreview", "()Lio/fotoapparat/view/Preview;", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "Ljava/util/concurrent/CountDownLatch;", "a", "Ljava/util/concurrent/CountDownLatch;", "textureLatch", "b", "Landroid/view/TextureView;", "textureView", "c", "Lio/fotoapparat/parameter/Resolution;", "previewResolution", "d", "Lio/fotoapparat/parameter/ScaleType;", "e", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class CameraView extends FrameLayout implements CameraRenderer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CountDownLatch textureLatch;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TextureView textureView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Resolution previewResolution;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ScaleType scaleType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public SurfaceTexture surfaceTexture;

    /* JADX INFO: renamed from: io.fotoapparat.view.CameraView$onLayout$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 13})
    final class AnonymousClass1 extends MutablePropertyReference0 {
        public AnonymousClass1(CameraView cameraView) {
            super(cameraView);
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference0, kotlin.reflect.KMutableProperty0, kotlin.reflect.KProperty0
        @Nullable
        public Object get() {
            return CameraView.access$getPreviewResolution$p((CameraView) this.receiver);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable, kotlin.reflect.KFunction
        public String getName() {
            return "previewResolution";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(CameraView.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public String getSignature() {
            return "getPreviewResolution()Lio/fotoapparat/parameter/Resolution;";
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference0, kotlin.reflect.KMutableProperty0
        public void set(@Nullable Object obj) {
            ((CameraView) this.receiver).previewResolution = (Resolution) obj;
        }
    }

    /* JADX INFO: renamed from: io.fotoapparat.view.CameraView$onLayout$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 13})
    final class AnonymousClass2 extends MutablePropertyReference0 {
        public AnonymousClass2(CameraView cameraView) {
            super(cameraView);
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference0, kotlin.reflect.KMutableProperty0, kotlin.reflect.KProperty0
        @Nullable
        public Object get() {
            return CameraView.access$getScaleType$p((CameraView) this.receiver);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable, kotlin.reflect.KFunction
        public String getName() {
            return "scaleType";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(CameraView.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public String getSignature() {
            return "getScaleType()Lio/fotoapparat/parameter/ScaleType;";
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference0, kotlin.reflect.KMutableProperty0
        public void set(@Nullable Object obj) {
            ((CameraView) this.receiver).scaleType = (ScaleType) obj;
        }
    }

    @JvmOverloads
    public CameraView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @NotNull
    public static final /* synthetic */ Resolution access$getPreviewResolution$p(CameraView cameraView) {
        Resolution resolution = cameraView.previewResolution;
        if (resolution == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewResolution");
        }
        return resolution;
    }

    @NotNull
    public static final /* synthetic */ ScaleType access$getScaleType$p(CameraView cameraView) {
        ScaleType scaleType = cameraView.scaleType;
        if (scaleType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scaleType");
        }
        return scaleType;
    }

    private final Preview.Texture getPreviewAfterLatch() throws InterruptedException {
        Preview.Texture preview;
        this.textureLatch.await();
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture == null || (preview = PreviewKt.toPreview(surfaceTexture)) == null) {
            throw new UnavailableSurfaceException();
        }
        return preview;
    }

    private final SurfaceTexture tryInitialize(@NotNull final TextureView textureView) {
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null) {
            return surfaceTexture;
        }
        textureView.setSurfaceTextureListener(new TextureAvailabilityListener(new Function1<SurfaceTexture, Unit>() { // from class: io.fotoapparat.view.CameraView$tryInitialize$$inlined$also$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SurfaceTexture surfaceTexture2) {
                invoke2(surfaceTexture2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SurfaceTexture receiver$0) {
                Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
                this.this$0.surfaceTexture = receiver$0;
                this.this$0.textureLatch.countDown();
            }
        }));
        return null;
    }

    @Override // io.fotoapparat.view.CameraRenderer
    @NotNull
    public Preview getPreview() {
        Preview.Texture preview;
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        return (surfaceTexture == null || (preview = PreviewKt.toPreview(surfaceTexture)) == null) ? getPreviewAfterLatch() : preview;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.textureLatch.countDown();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        Resolution resolution;
        if (isInEditMode() || (resolution = this.previewResolution) == null || this.scaleType == null) {
            super.onLayout(changed, left, top2, right, bottom);
            return;
        }
        if (resolution == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewResolution");
        }
        ScaleType scaleType = this.scaleType;
        if (scaleType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scaleType");
        }
        CameraViewKt.layoutTextureView(this, resolution, scaleType);
    }

    @Override // io.fotoapparat.view.CameraRenderer
    public void setPreviewResolution(@NotNull final Resolution resolution) {
        Intrinsics.checkParameterIsNotNull(resolution, "resolution");
        post(new Runnable() { // from class: io.fotoapparat.view.CameraView.setPreviewResolution.1
            @Override // java.lang.Runnable
            public final void run() {
                CameraView.this.previewResolution = resolution;
                CameraView.this.requestLayout();
            }
        });
    }

    @Override // io.fotoapparat.view.CameraRenderer
    public void setScaleType(@NotNull ScaleType scaleType) {
        Intrinsics.checkParameterIsNotNull(scaleType, "scaleType");
        this.scaleType = scaleType;
    }

    @JvmOverloads
    public CameraView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @JvmOverloads
    public /* synthetic */ CameraView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CameraView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.textureLatch = new CountDownLatch(1);
        TextureView textureView = new TextureView(context);
        this.textureView = textureView;
        this.surfaceTexture = tryInitialize(textureView);
        addView(textureView);
    }
}
