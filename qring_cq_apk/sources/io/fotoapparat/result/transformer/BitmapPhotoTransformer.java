package io.fotoapparat.result.transformer;

import android.graphics.Bitmap;
import io.fotoapparat.exception.UnableToDecodeBitmapException;
import io.fotoapparat.parameter.Resolution;
import io.fotoapparat.result.BitmapPhoto;
import io.fotoapparat.result.Photo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0001j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0001j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/fotoapparat/result/transformer/BitmapPhotoTransformer;", "Lkotlin/Function1;", "Lio/fotoapparat/result/Photo;", "Lio/fotoapparat/result/BitmapPhoto;", "Lio/fotoapparat/parameter/Resolution;", "Lio/fotoapparat/result/transformer/ResolutionTransformer;", "sizeTransformer", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "input", "invoke", "(Lio/fotoapparat/result/Photo;)Lio/fotoapparat/result/BitmapPhoto;", "a", "Lkotlin/jvm/functions/Function1;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public final class BitmapPhotoTransformer implements Function1<Photo, BitmapPhoto> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1 sizeTransformer;

    public BitmapPhotoTransformer(@NotNull Function1<? super Resolution, Resolution> sizeTransformer) {
        Intrinsics.checkParameterIsNotNull(sizeTransformer, "sizeTransformer");
        this.sizeTransformer = sizeTransformer;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public BitmapPhoto invoke(@NotNull Photo input) {
        Intrinsics.checkParameterIsNotNull(input, "input");
        Resolution resolution = BitmapPhotoTransformerKt.readResolution(input);
        Resolution resolution2 = (Resolution) this.sizeTransformer.invoke(resolution);
        Bitmap bitmap = BitmapPhotoTransformerKt.decodeBitmap(input, BitmapPhotoTransformerKt.computeScaleFactor(resolution, resolution2));
        if (bitmap == null) {
            throw new UnableToDecodeBitmapException();
        }
        if (bitmap.getWidth() != resolution2.width || bitmap.getHeight() != resolution2.height) {
            bitmap = Bitmap.createScaledBitmap(bitmap, resolution2.width, resolution2.height, true);
        }
        Intrinsics.checkExpressionValueIsNotNull(bitmap, "bitmap");
        return new BitmapPhoto(bitmap, input.rotationDegrees);
    }
}
