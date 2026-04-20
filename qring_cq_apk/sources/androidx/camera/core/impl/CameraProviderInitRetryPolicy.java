package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.camera.core.ExperimentalRetryPolicy;
import androidx.camera.core.Logger;
import androidx.camera.core.RetryPolicy;
import androidx.camera.core.impl.CameraValidator;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalRetryPolicy
public final class CameraProviderInitRetryPolicy implements RetryPolicyInternal {
    public final RetryPolicy d;

    public static final class Legacy implements RetryPolicyInternal {
        public final RetryPolicy d;

        public Legacy(long j) {
            this.d = new CameraProviderInitRetryPolicy(j);
        }

        @Override // androidx.camera.core.impl.RetryPolicyInternal
        @NonNull
        public RetryPolicy copy(long j) {
            return new Legacy(j);
        }

        @Override // androidx.camera.core.impl.RetryPolicyInternal, androidx.camera.core.RetryPolicy
        public long getTimeoutInMillis() {
            return this.d.getTimeoutInMillis();
        }

        @Override // androidx.camera.core.impl.RetryPolicyInternal, androidx.camera.core.RetryPolicy
        @NonNull
        public RetryPolicy.RetryConfig onRetryDecisionRequested(@NonNull RetryPolicy.ExecutionState executionState) {
            if (this.d.onRetryDecisionRequested(executionState).shouldRetry()) {
                return RetryPolicy.RetryConfig.e;
            }
            Throwable cause = executionState.getCause();
            if (cause instanceof CameraValidator.CameraIdListIncorrectException) {
                Logger.e("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((CameraValidator.CameraIdListIncorrectException) cause).getAvailableCameraCount() > 0) {
                    return RetryPolicy.RetryConfig.g;
                }
            }
            return RetryPolicy.RetryConfig.d;
        }
    }

    public CameraProviderInitRetryPolicy(final long j) {
        this.d = new TimeoutRetryPolicy(j, new RetryPolicy() { // from class: androidx.camera.core.impl.CameraProviderInitRetryPolicy.1
            @Override // androidx.camera.core.RetryPolicy
            public long getTimeoutInMillis() {
                return j;
            }

            @Override // androidx.camera.core.RetryPolicy
            @NonNull
            public RetryPolicy.RetryConfig onRetryDecisionRequested(@NonNull RetryPolicy.ExecutionState executionState) {
                return executionState.getStatus() == 1 ? RetryPolicy.RetryConfig.d : RetryPolicy.RetryConfig.e;
            }
        });
    }

    @Override // androidx.camera.core.impl.RetryPolicyInternal
    @NonNull
    public RetryPolicy copy(long j) {
        return new CameraProviderInitRetryPolicy(j);
    }

    @Override // androidx.camera.core.impl.RetryPolicyInternal, androidx.camera.core.RetryPolicy
    public long getTimeoutInMillis() {
        return this.d.getTimeoutInMillis();
    }

    @Override // androidx.camera.core.impl.RetryPolicyInternal, androidx.camera.core.RetryPolicy
    @NonNull
    public RetryPolicy.RetryConfig onRetryDecisionRequested(@NonNull RetryPolicy.ExecutionState executionState) {
        return this.d.onRetryDecisionRequested(executionState);
    }
}
