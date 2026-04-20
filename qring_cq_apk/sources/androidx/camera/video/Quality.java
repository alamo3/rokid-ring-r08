package androidx.camera.video;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.google.auto.value.AutoValue;
import com.realsil.sdk.core.bluetooth.compat.BluetoothClassCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class Quality {
    public static final Quality a;
    public static final Quality b;
    public static final Quality c;
    public static final Quality d;
    public static final Quality e;
    public static final Quality f;
    public static final Quality g;
    public static final Set h;
    public static final List i;

    @AutoValue
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static abstract class ConstantQuality extends Quality {
        public ConstantQuality() {
            super();
        }

        @NonNull
        public static ConstantQuality of(int i, @NonNull String str, @NonNull List<Size> list) {
            return new AutoValue_Quality_ConstantQuality(i, str, list);
        }

        @NonNull
        public abstract String getName();

        @NonNull
        public abstract List<Size> getTypicalSizes();

        public abstract int getValue();
    }

    static {
        ConstantQuality constantQualityOf = ConstantQuality.of(4, "SD", Collections.unmodifiableList(Arrays.asList(new Size(720, 480), new Size(640, 480))));
        a = constantQualityOf;
        ConstantQuality constantQualityOf2 = ConstantQuality.of(5, "HD", Collections.singletonList(new Size(BluetoothClassCompat.Device.PERIPHERAL_NON_KEYBOARD_NON_POINTING, 720)));
        b = constantQualityOf2;
        ConstantQuality constantQualityOf3 = ConstantQuality.of(6, "FHD", Collections.singletonList(new Size(1920, 1080)));
        c = constantQualityOf3;
        ConstantQuality constantQualityOf4 = ConstantQuality.of(8, "UHD", Collections.singletonList(new Size(3840, 2160)));
        d = constantQualityOf4;
        ConstantQuality constantQualityOf5 = ConstantQuality.of(0, "LOWEST", Collections.emptyList());
        e = constantQualityOf5;
        ConstantQuality constantQualityOf6 = ConstantQuality.of(1, "HIGHEST", Collections.emptyList());
        f = constantQualityOf6;
        g = ConstantQuality.of(-1, "NONE", Collections.emptyList());
        h = new HashSet(Arrays.asList(constantQualityOf5, constantQualityOf6, constantQualityOf, constantQualityOf2, constantQualityOf3, constantQualityOf4));
        i = Arrays.asList(constantQualityOf4, constantQualityOf3, constantQualityOf2, constantQualityOf);
    }

    public static boolean containsQuality(@NonNull Quality quality) {
        return h.contains(quality);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static List<Quality> getSortedQualities() {
        return new ArrayList(i);
    }

    private Quality() {
    }
}
