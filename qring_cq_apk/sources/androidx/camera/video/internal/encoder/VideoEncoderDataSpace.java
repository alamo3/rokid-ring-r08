package androidx.camera.video.internal.encoder;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class VideoEncoderDataSpace {
    public static final VideoEncoderDataSpace a = create(0, 0, 0);
    public static final VideoEncoderDataSpace b = create(1, 3, 2);
    public static final VideoEncoderDataSpace c = create(6, 7, 1);
    public static final VideoEncoderDataSpace d = create(6, 6, 1);

    @NonNull
    public static VideoEncoderDataSpace create(int i, int i2, int i3) {
        return new AutoValue_VideoEncoderDataSpace(i, i2, i3);
    }

    public abstract int getRange();

    public abstract int getStandard();

    public abstract int getTransfer();
}
