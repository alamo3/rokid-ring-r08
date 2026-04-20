package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.camera.core.ExperimentalRetryPolicy;
import androidx.camera.core.RetryPolicy;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalRetryPolicy
public interface RetryPolicyInternal extends RetryPolicy {
    @NonNull
    RetryPolicy copy(long j);

    @Override // androidx.camera.core.RetryPolicy
    /* bridge */ /* synthetic */ default long getTimeoutInMillis() {
        return super.getTimeoutInMillis();
    }

    @Override // androidx.camera.core.RetryPolicy
    @NonNull
    /* synthetic */ RetryPolicy.RetryConfig onRetryDecisionRequested(@NonNull RetryPolicy.ExecutionState executionState);
}
