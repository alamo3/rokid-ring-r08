package androidx.camera.video;

import android.location.Location;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public abstract class OutputOptions {
    public final OutputOptionsInternal a;

    public static abstract class Builder<T extends OutputOptions, B> {
        public final OutputOptionsInternal.Builder a;

        public Builder(@NonNull OutputOptionsInternal.Builder<?> builder) {
            this.a = builder;
            builder.setFileSizeLimit(0L);
            builder.setDurationLimitMillis(0L);
        }

        @NonNull
        public abstract T build();

        /* JADX WARN: Multi-variable type inference failed */
        @NonNull
        public B setDurationLimitMillis(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j) {
            Preconditions.checkArgument(j >= 0, "The specified duration limit can't be negative.");
            this.a.setDurationLimitMillis(j);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NonNull
        public B setFileSizeLimit(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j) {
            Preconditions.checkArgument(j >= 0, "The specified file size limit can't be negative.");
            this.a.setFileSizeLimit(j);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NonNull
        public B setLocation(@Nullable Location location) {
            if (location != null) {
                boolean z = false;
                Preconditions.checkArgument(location.getLatitude() >= -90.0d && location.getLatitude() <= 90.0d, "Latitude must be in the range [-90, 90]");
                if (location.getLongitude() >= -180.0d && location.getLongitude() <= 180.0d) {
                    z = true;
                }
                Preconditions.checkArgument(z, "Longitude must be in the range [-180, 180]");
            }
            this.a.setLocation(location);
            return this;
        }
    }

    public static abstract class OutputOptionsInternal {

        public static abstract class Builder<B> {
            @NonNull
            public abstract OutputOptionsInternal build();

            @NonNull
            public abstract B setDurationLimitMillis(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j);

            @NonNull
            public abstract B setFileSizeLimit(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j);

            @NonNull
            public abstract B setLocation(@Nullable Location location);
        }

        @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED)
        public abstract long getDurationLimitMillis();

        @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED)
        public abstract long getFileSizeLimit();

        @Nullable
        public abstract Location getLocation();
    }

    public OutputOptions(@NonNull OutputOptionsInternal outputOptionsInternal) {
        this.a = outputOptionsInternal;
    }

    @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED)
    public long getDurationLimitMillis() {
        return this.a.getDurationLimitMillis();
    }

    @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED)
    public long getFileSizeLimit() {
        return this.a.getFileSizeLimit();
    }

    @Nullable
    public Location getLocation() {
        return this.a.getLocation();
    }
}
