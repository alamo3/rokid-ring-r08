package androidx.camera.video;

import android.content.Context;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.camera.core.impl.utils.ContextUtil;
import androidx.core.content.PermissionChecker;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class PendingRecording {
    public final Context a;
    public final Recorder b;
    public final OutputOptions c;
    public Consumer d;
    public Executor e;
    public boolean f = false;
    public boolean g = false;

    public PendingRecording(@NonNull Context context, @NonNull Recorder recorder, @NonNull OutputOptions outputOptions) {
        this.a = ContextUtil.getApplicationContext(context);
        this.b = recorder;
        this.c = outputOptions;
    }

    @NonNull
    @ExperimentalPersistentRecording
    public PendingRecording asPersistentRecording() {
        this.g = true;
        return this;
    }

    @NonNull
    public Context getApplicationContext() {
        return this.a;
    }

    @Nullable
    public Consumer<VideoRecordEvent> getEventListener() {
        return this.d;
    }

    @Nullable
    public Executor getListenerExecutor() {
        return this.e;
    }

    @NonNull
    public OutputOptions getOutputOptions() {
        return this.c;
    }

    @NonNull
    public Recorder getRecorder() {
        return this.b;
    }

    public boolean isAudioEnabled() {
        return this.f;
    }

    public boolean isPersistent() {
        return this.g;
    }

    @NonNull
    @CheckResult
    public Recording start(@NonNull Executor executor, @NonNull Consumer<VideoRecordEvent> consumer) {
        Preconditions.checkNotNull(executor, "Listener Executor can't be null.");
        Preconditions.checkNotNull(consumer, "Event listener can't be null");
        this.e = executor;
        this.d = consumer;
        return this.b.start(this);
    }

    @NonNull
    @RequiresPermission("android.permission.RECORD_AUDIO")
    public PendingRecording withAudioEnabled() {
        if (PermissionChecker.checkSelfPermission(this.a, "android.permission.RECORD_AUDIO") == -1) {
            throw new SecurityException("Attempted to enable audio for recording but application does not have RECORD_AUDIO permission granted.");
        }
        Preconditions.checkState(this.b.isAudioSupported(), "The Recorder this recording is associated to doesn't support audio.");
        this.f = true;
        return this;
    }
}
