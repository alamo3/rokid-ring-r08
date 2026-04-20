package com.qcwireless.smart.ui.device.record;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.MediaStore;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityPlayFileBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.util.MediaUtil;
import com.qcwireless.smart.ui.device.record.PlayFileActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0015¢\u0006\u0004\b\u000e\u0010\u0003J\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001a\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u0010$R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/qcwireless/smart/ui/device/record/PlayFileActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "path", "", "hasStoragePermission", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Landroid/content/Context;", "context", "filePath", "Landroid/net/Uri;", "getUriFromFilePath", "(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri;", "doTime", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityPlayFileBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityPlayFileBinding;", "binding", "b", "Z", "playFlag", "", "c", "I", "seconds", "Lcom/qcwireless/smart/ui/device/record/ADAudioTrackPlayer;", "d", "Lcom/qcwireless/smart/ui/device/record/ADAudioTrackPlayer;", "mPlayer", "e", "fileSize", "f", "Ljava/lang/String;", "fileName", "Lcom/qcwireless/smart/ui/base/util/MediaUtil;", "g", "Lcom/qcwireless/smart/ui/base/util/MediaUtil;", "mediaUtil", "h", "PERMISSION_REQUEST_CODE", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "timeoutRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlayFileActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityPlayFileBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean playFlag;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int seconds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ADAudioTrackPlayer mPlayer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int fileSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public MediaUtil mediaUtil;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Runnable timeoutRunnable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String fileName = "";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int PERMISSION_REQUEST_CODE = 123;

    public PlayFileActivity() {
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.record.PlayFileActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.timeoutRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.x5.c
            @Override // java.lang.Runnable
            public final void run() {
                PlayFileActivity.timeoutRunnable$lambda$4(this.a);
            }
        };
    }

    private final boolean hasStoragePermission(String path) {
        if (Build.VERSION.SDK_INT < 30) {
            return ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") == 0;
        }
        Cursor cursorQuery = getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=?", new String[]{path}, null);
        if (cursorQuery != null) {
            do {
                try {
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorQuery, th);
                        throw th2;
                    }
                }
            } while (cursorQuery.moveToNext());
            Unit unit = Unit.a;
            CloseableKt.closeFinally(cursorQuery, null);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(PlayFileActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.handler.removeCallbacks(this$0.timeoutRunnable);
        FileUtils fileUtils = FileUtils.a;
        String str = fileUtils.getRecordDirFile().getAbsolutePath() + "/" + this$0.fileName;
        XLog.i(str);
        if (fileUtils.fileExists(fileUtils.getRecordDirFile().getAbsolutePath() + "/" + this$0.fileName)) {
            this$0.seconds = this$0.fileSize / 32000;
            boolean z = false;
            MediaUtil mediaUtil = null;
            MediaUtil mediaUtil2 = null;
            ADAudioTrackPlayer aDAudioTrackPlayer = null;
            if (this$0.playFlag) {
                ActivityPlayFileBinding activityPlayFileBinding = this$0.binding;
                if (activityPlayFileBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPlayFileBinding = null;
                }
                activityPlayFileBinding.b.setImageDrawable(SkinCompatResources.getDrawable(this$0, R.mipmap.audio_start));
                if (StringsKt.endsWith$default(str, ".mp3", false, 2, (Object) null)) {
                    MediaUtil mediaUtil3 = this$0.mediaUtil;
                    if (mediaUtil3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaUtil");
                    } else {
                        mediaUtil2 = mediaUtil3;
                    }
                    mediaUtil2.stopRing();
                } else {
                    ADAudioTrackPlayer aDAudioTrackPlayer2 = this$0.mPlayer;
                    if (aDAudioTrackPlayer2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPlayer");
                    } else {
                        aDAudioTrackPlayer = aDAudioTrackPlayer2;
                    }
                    aDAudioTrackPlayer.stop();
                }
            } else {
                ActivityPlayFileBinding activityPlayFileBinding2 = this$0.binding;
                if (activityPlayFileBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPlayFileBinding2 = null;
                }
                activityPlayFileBinding2.f.setText(DateUtil.secondToStr(this$0.seconds));
                ActivityPlayFileBinding activityPlayFileBinding3 = this$0.binding;
                if (activityPlayFileBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityPlayFileBinding3 = null;
                }
                activityPlayFileBinding3.b.setImageDrawable(SkinCompatResources.getDrawable(this$0, R.mipmap.audio_stop));
                this$0.handler.postDelayed(this$0.timeoutRunnable, 1000L);
                if (StringsKt.endsWith$default(str, ".mp3", false, 2, (Object) null)) {
                    MediaUtil mediaUtil4 = this$0.mediaUtil;
                    if (mediaUtil4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediaUtil");
                    } else {
                        mediaUtil = mediaUtil4;
                    }
                    mediaUtil.setMediaSourceMp3(this$0, str);
                } else {
                    ADAudioTrackPlayer aDAudioTrackPlayer3 = new ADAudioTrackPlayer(this$0, fileUtils.getRecordDirFile().getAbsolutePath() + "/" + this$0.fileName, 16000, 2, 4, false);
                    this$0.mPlayer = aDAudioTrackPlayer3;
                    aDAudioTrackPlayer3.play();
                }
                z = true;
            }
            this$0.playFlag = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void timeoutRunnable$lambda$4(PlayFileActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = this$0.seconds;
        ActivityPlayFileBinding activityPlayFileBinding = null;
        if (i > 0) {
            this$0.seconds = i - 1;
            ActivityPlayFileBinding activityPlayFileBinding2 = this$0.binding;
            if (activityPlayFileBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPlayFileBinding = activityPlayFileBinding2;
            }
            activityPlayFileBinding.f.setText(DateUtil.secondToStr(this$0.seconds));
            this$0.doTime();
            return;
        }
        this$0.playFlag = false;
        ActivityPlayFileBinding activityPlayFileBinding3 = this$0.binding;
        if (activityPlayFileBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPlayFileBinding3 = null;
        }
        activityPlayFileBinding3.b.setImageDrawable(SkinCompatResources.getDrawable(this$0, R.mipmap.audio_start));
        ActivityPlayFileBinding activityPlayFileBinding4 = this$0.binding;
        if (activityPlayFileBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPlayFileBinding = activityPlayFileBinding4;
        }
        activityPlayFileBinding.f.setText(DateUtil.secondToStr(this$0.fileSize / 32000));
    }

    public final void doTime() {
        this.handler.postDelayed(this.timeoutRunnable, 1000L);
    }

    @NotNull
    public final Uri getUriFromFilePath(@NotNull Context context, @NotNull String filePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_id"}, "_data=?", new String[]{filePath}, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    Uri uriWithAppendedPath = Uri.withAppendedPath(uri, String.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"))));
                    Intrinsics.checkNotNullExpressionValue(uriWithAppendedPath, "withAppendedPath(...)");
                    CloseableKt.closeFinally(cursorQuery, null);
                    return uriWithAppendedPath;
                }
                Unit unit = Unit.a;
                CloseableKt.closeFinally(cursorQuery, null);
            } finally {
            }
        }
        Uri uri2 = Uri.parse(filePath);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        return uri2;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPlayFileBinding activityPlayFileBindingInflate = ActivityPlayFileBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityPlayFileBindingInflate, "inflate(...)");
        this.binding = activityPlayFileBindingInflate;
        if (activityPlayFileBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPlayFileBindingInflate = null;
        }
        ConstraintLayout root = activityPlayFileBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            MediaUtil mediaUtil = this.mediaUtil;
            ADAudioTrackPlayer aDAudioTrackPlayer = null;
            if (mediaUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaUtil");
                mediaUtil = null;
            }
            mediaUtil.stopRing();
            ADAudioTrackPlayer aDAudioTrackPlayer2 = this.mPlayer;
            if (aDAudioTrackPlayer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlayer");
            } else {
                aDAudioTrackPlayer = aDAudioTrackPlayer2;
            }
            aDAudioTrackPlayer.stop();
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        } catch (Exception unused) {
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ec  */
    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @androidx.annotation.RequiresApi(23)
    @android.annotation.SuppressLint({"Range"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setupViews() {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.record.PlayFileActivity.setupViews():void");
    }
}
