package androidx.camera.core;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.camera.core.RetryPolicy;
import androidx.camera.core.impl.CameraProviderInitRetryPolicy;
import androidx.camera.core.impl.RetryPolicyInternal;
import androidx.camera.core.impl.TimeoutRetryPolicy;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalRetryPolicy
public interface RetryPolicy {
    public static final RetryPolicy a = new RetryPolicy() { // from class: com.realsil.sdk.bbpro.y.g0
        @Override // androidx.camera.core.RetryPolicy
        public final RetryPolicy.RetryConfig onRetryDecisionRequested(RetryPolicy.ExecutionState executionState) {
            return RetryPolicy.lambda$static$0(executionState);
        }
    };
    public static final RetryPolicy b = new CameraProviderInitRetryPolicy.Legacy(getDefaultRetryTimeoutInMillis());
    public static final RetryPolicy c = new CameraProviderInitRetryPolicy(getDefaultRetryTimeoutInMillis());

    @ExperimentalRetryPolicy
    public static final class Builder {
        public final RetryPolicy a;
        public long b;

        public Builder(@NonNull RetryPolicy retryPolicy) {
            this.a = retryPolicy;
            this.b = retryPolicy.getTimeoutInMillis();
        }

        @NonNull
        public RetryPolicy build() {
            RetryPolicy retryPolicy = this.a;
            return retryPolicy instanceof RetryPolicyInternal ? ((RetryPolicyInternal) retryPolicy).copy(this.b) : new TimeoutRetryPolicy(this.b, this.a);
        }

        @NonNull
        public Builder setTimeoutInMillis(long j) {
            this.b = j;
            return this;
        }
    }

    @ExperimentalRetryPolicy
    public interface ExecutionState {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public @interface Status {
        }

        @Nullable
        Throwable getCause();

        long getExecutedTimeInMillis();

        int getNumOfAttempts();

        int getStatus();
    }

    @ExperimentalRetryPolicy
    public static final class RetryConfig {
        public static final RetryConfig d = new RetryConfig(false, 0);
        public static final RetryConfig e = new RetryConfig(true);
        public static final RetryConfig f = new RetryConfig(true, 100);
        public static RetryConfig g = new RetryConfig(false, 0L, true);
        public final long a;
        public final boolean b;
        public final boolean c;

        @ExperimentalRetryPolicy
        public static final class Builder {
            public boolean a = true;
            public long b = RetryConfig.getDefaultRetryDelayInMillis();

            @NonNull
            public RetryConfig build() {
                return new RetryConfig(this.a, this.b);
            }

            @NonNull
            public Builder setRetryDelayInMillis(@IntRange(from = 100, to = 2000) long j) {
                this.b = j;
                return this;
            }

            @NonNull
            public Builder setShouldRetry(boolean z) {
                this.a = z;
                return this;
            }
        }

        public static long getDefaultRetryDelayInMillis() {
            return 500L;
        }

        public long getRetryDelayInMillis() {
            return this.a;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public boolean shouldCompleteWithoutFailure() {
            return this.c;
        }

        public boolean shouldRetry() {
            return this.b;
        }

        private RetryConfig(boolean z) {
            this(z, getDefaultRetryDelayInMillis());
        }

        private RetryConfig(boolean z, long j) {
            this(z, j, false);
        }

        private RetryConfig(boolean z, long j, boolean z2) {
            this.b = z;
            this.a = j;
            if (z2) {
                Preconditions.checkArgument(!z, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.c = z2;
        }
    }

    static long getDefaultRetryTimeoutInMillis() {
        return 6000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ RetryConfig lambda$static$0(ExecutionState executionState) {
        return RetryConfig.d;
    }

    default long getTimeoutInMillis() {
        return 0L;
    }

    @NonNull
    RetryConfig onRetryDecisionRequested(@NonNull ExecutionState executionState);
}
