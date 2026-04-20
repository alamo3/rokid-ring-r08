package io.fotoapparat.preview;

import io.fotoapparat.parameter.Resolution;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J.\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0012¨\u0006#"}, d2 = {"Lio/fotoapparat/preview/Frame;", "", "Lio/fotoapparat/parameter/Resolution;", "size", "", "image", "", "rotation", "<init>", "(Lio/fotoapparat/parameter/Resolution;[BI)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "()Lio/fotoapparat/parameter/Resolution;", "component2", "()[B", "component3", "copy", "(Lio/fotoapparat/parameter/Resolution;[BI)Lio/fotoapparat/preview/Frame;", "a", "Lio/fotoapparat/parameter/Resolution;", "getSize", "b", "[B", "getImage", "c", "I", "getRotation", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class Frame {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Resolution size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final byte[] image;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int rotation;

    public Frame(@NotNull Resolution size, @NotNull byte[] image, int i) {
        Intrinsics.checkParameterIsNotNull(size, "size");
        Intrinsics.checkParameterIsNotNull(image, "image");
        this.size = size;
        this.image = image;
        this.rotation = i;
    }

    @NotNull
    public static /* synthetic */ Frame copy$default(Frame frame, Resolution resolution, byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            resolution = frame.size;
        }
        if ((i2 & 2) != 0) {
            bArr = frame.image;
        }
        if ((i2 & 4) != 0) {
            i = frame.rotation;
        }
        return frame.copy(resolution, bArr, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Resolution getSize() {
        return this.size;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    @NotNull
    public final Frame copy(@NotNull Resolution size, @NotNull byte[] image, int rotation) {
        Intrinsics.checkParameterIsNotNull(size, "size");
        Intrinsics.checkParameterIsNotNull(image, "image");
        return new Frame(size, image, rotation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(Frame.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type io.fotoapparat.preview.Frame");
        }
        Frame frame = (Frame) other;
        return Intrinsics.areEqual(this.size, frame.size) && Arrays.equals(this.image, frame.image) && this.rotation == frame.rotation;
    }

    @NotNull
    public final byte[] getImage() {
        return this.image;
    }

    public final int getRotation() {
        return this.rotation;
    }

    @NotNull
    public final Resolution getSize() {
        return this.size;
    }

    public int hashCode() {
        return (((this.size.hashCode() * 31) + Arrays.hashCode(this.image)) * 31) + this.rotation;
    }

    @NotNull
    public String toString() {
        return "Frame{size=" + this.size + ", image= array(" + this.image.length + "), rotation=" + this.rotation + '}';
    }
}
