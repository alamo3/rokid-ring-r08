package androidx.core.content;

import android.content.LocusId;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import com.realsil.sdk.bbpro.vendor.VendorConstants;

/* JADX INFO: loaded from: classes.dex */
public final class LocusIdCompat {
    public final String a;
    public final LocusId b;

    @RequiresApi(VendorConstants.Operation.SET_MMI)
    public static class Api29Impl {
        private Api29Impl() {
        }

        @NonNull
        public static LocusId create(@NonNull String str) {
            return new LocusId(str);
        }

        @NonNull
        public static String getId(@NonNull LocusId locusId) {
            return locusId.getId();
        }
    }

    public LocusIdCompat(@NonNull String str) {
        this.a = (String) Preconditions.checkStringNotEmpty(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = Api29Impl.create(str);
        } else {
            this.b = null;
        }
    }

    @NonNull
    private String getSanitizedId() {
        return this.a.length() + "_chars";
    }

    @NonNull
    @RequiresApi(VendorConstants.Operation.SET_MMI)
    public static LocusIdCompat toLocusIdCompat(@NonNull LocusId locusId) {
        Preconditions.checkNotNull(locusId, "locusId cannot be null");
        return new LocusIdCompat((String) Preconditions.checkStringNotEmpty(Api29Impl.getId(locusId), "id cannot be empty"));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LocusIdCompat.class != obj.getClass()) {
            return false;
        }
        LocusIdCompat locusIdCompat = (LocusIdCompat) obj;
        String str = this.a;
        return str == null ? locusIdCompat.a == null : str.equals(locusIdCompat.a);
    }

    @NonNull
    public String getId() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    @NonNull
    @RequiresApi(VendorConstants.Operation.SET_MMI)
    public LocusId toLocusId() {
        return this.b;
    }

    @NonNull
    public String toString() {
        return "LocusIdCompat[" + getSanitizedId() + "]";
    }
}
