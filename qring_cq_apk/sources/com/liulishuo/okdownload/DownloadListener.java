package com.liulishuo.okdownload;

import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface DownloadListener {
    void connectEnd(@NonNull DownloadTask downloadTask, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, int i2, @NonNull Map<String, List<String>> map);

    void connectStart(@NonNull DownloadTask downloadTask, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, @NonNull Map<String, List<String>> map);

    void connectTrialEnd(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map);

    void connectTrialStart(@NonNull DownloadTask downloadTask, @NonNull Map<String, List<String>> map);

    void downloadFromBeginning(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull ResumeFailedCause resumeFailedCause);

    void downloadFromBreakpoint(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo);

    void fetchEnd(@NonNull DownloadTask downloadTask, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j);

    void fetchProgress(@NonNull DownloadTask downloadTask, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j);

    void fetchStart(@NonNull DownloadTask downloadTask, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j);

    void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc);

    void taskStart(@NonNull DownloadTask downloadTask);
}
