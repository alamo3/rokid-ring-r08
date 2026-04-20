package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class DynamicRange {
    public static final DynamicRange c = new DynamicRange(0, 0);
    public static final DynamicRange d = new DynamicRange(1, 8);
    public static final DynamicRange e = new DynamicRange(2, 10);
    public static final DynamicRange f = new DynamicRange(3, 10);
    public static final DynamicRange g = new DynamicRange(4, 10);
    public static final DynamicRange h = new DynamicRange(5, 10);
    public static final DynamicRange i = new DynamicRange(6, 10);
    public static final DynamicRange j = new DynamicRange(6, 8);
    public final int a;
    public final int b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface BitDepth {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface DynamicRangeEncoding {
    }

    public DynamicRange(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    @NonNull
    private static String getEncodingLabel(int i2) {
        switch (i2) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicRange)) {
            return false;
        }
        DynamicRange dynamicRange = (DynamicRange) obj;
        return this.a == dynamicRange.getEncoding() && this.b == dynamicRange.getBitDepth();
    }

    public int getBitDepth() {
        return this.b;
    }

    public int getEncoding() {
        return this.a;
    }

    public int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean is10BitHdr() {
        return isFullySpecified() && getEncoding() != 1 && getBitDepth() == 10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean isFullySpecified() {
        return (getEncoding() == 0 || getEncoding() == 2 || getBitDepth() == 0) ? false : true;
    }

    @NonNull
    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + getEncodingLabel(this.a) + ", bitDepth=" + this.b + "}";
    }
}
