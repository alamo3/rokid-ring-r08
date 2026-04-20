package io.fotoapparat.view;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lio/fotoapparat/view/Preview;", "", "()V", "Surface", "Texture", "Lio/fotoapparat/view/Preview$Texture;", "Lio/fotoapparat/view/Preview$Surface;", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
public abstract class Preview {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/fotoapparat/view/Preview$Surface;", "Lio/fotoapparat/view/Preview;", "Landroid/view/SurfaceHolder;", "surfaceHolder", "<init>", "(Landroid/view/SurfaceHolder;)V", "component1", "()Landroid/view/SurfaceHolder;", "copy", "(Landroid/view/SurfaceHolder;)Lio/fotoapparat/view/Preview$Surface;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/view/SurfaceHolder;", "getSurfaceHolder", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
    public static final /* data */ class Surface extends Preview {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final SurfaceHolder surfaceHolder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Surface(@NotNull SurfaceHolder surfaceHolder) {
            super(null);
            Intrinsics.checkParameterIsNotNull(surfaceHolder, "surfaceHolder");
            this.surfaceHolder = surfaceHolder;
        }

        @NotNull
        public static /* synthetic */ Surface copy$default(Surface surface, SurfaceHolder surfaceHolder, int i, Object obj) {
            if ((i & 1) != 0) {
                surfaceHolder = surface.surfaceHolder;
            }
            return surface.copy(surfaceHolder);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SurfaceHolder getSurfaceHolder() {
            return this.surfaceHolder;
        }

        @NotNull
        public final Surface copy(@NotNull SurfaceHolder surfaceHolder) {
            Intrinsics.checkParameterIsNotNull(surfaceHolder, "surfaceHolder");
            return new Surface(surfaceHolder);
        }

        public boolean equals(@Nullable Object other) {
            if (this != other) {
                return (other instanceof Surface) && Intrinsics.areEqual(this.surfaceHolder, ((Surface) other).surfaceHolder);
            }
            return true;
        }

        @NotNull
        public final SurfaceHolder getSurfaceHolder() {
            return this.surfaceHolder;
        }

        public int hashCode() {
            SurfaceHolder surfaceHolder = this.surfaceHolder;
            if (surfaceHolder != null) {
                return surfaceHolder.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "Surface(surfaceHolder=" + this.surfaceHolder + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/fotoapparat/view/Preview$Texture;", "Lio/fotoapparat/view/Preview;", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "<init>", "(Landroid/graphics/SurfaceTexture;)V", "component1", "()Landroid/graphics/SurfaceTexture;", "copy", "(Landroid/graphics/SurfaceTexture;)Lio/fotoapparat/view/Preview$Texture;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/graphics/SurfaceTexture;", "getSurfaceTexture", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
    public static final /* data */ class Texture extends Preview {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final SurfaceTexture surfaceTexture;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Texture(@NotNull SurfaceTexture surfaceTexture) {
            super(null);
            Intrinsics.checkParameterIsNotNull(surfaceTexture, "surfaceTexture");
            this.surfaceTexture = surfaceTexture;
        }

        @NotNull
        public static /* synthetic */ Texture copy$default(Texture texture, SurfaceTexture surfaceTexture, int i, Object obj) {
            if ((i & 1) != 0) {
                surfaceTexture = texture.surfaceTexture;
            }
            return texture.copy(surfaceTexture);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SurfaceTexture getSurfaceTexture() {
            return this.surfaceTexture;
        }

        @NotNull
        public final Texture copy(@NotNull SurfaceTexture surfaceTexture) {
            Intrinsics.checkParameterIsNotNull(surfaceTexture, "surfaceTexture");
            return new Texture(surfaceTexture);
        }

        public boolean equals(@Nullable Object other) {
            if (this != other) {
                return (other instanceof Texture) && Intrinsics.areEqual(this.surfaceTexture, ((Texture) other).surfaceTexture);
            }
            return true;
        }

        @NotNull
        public final SurfaceTexture getSurfaceTexture() {
            return this.surfaceTexture;
        }

        public int hashCode() {
            SurfaceTexture surfaceTexture = this.surfaceTexture;
            if (surfaceTexture != null) {
                return surfaceTexture.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "Texture(surfaceTexture=" + this.surfaceTexture + ")";
        }
    }

    private Preview() {
    }

    public /* synthetic */ Preview(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
