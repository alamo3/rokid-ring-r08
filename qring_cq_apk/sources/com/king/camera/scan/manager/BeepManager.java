package com.king.camera.scan.manager;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.king.camera.scan.R;
import com.king.logx.LogX;
import com.realsil.sdk.bbpro.f4.a;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public final class BeepManager implements MediaPlayer.OnErrorListener, Closeable {
    public final Context a;
    public MediaPlayer b = null;
    public Vibrator c;
    public boolean d;
    public boolean e;

    public BeepManager(Context context) {
        this.a = context;
        updatePrefs();
    }

    private MediaPlayer buildMediaPlayer(Context context) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(R.raw.camera_scan_beep);
            mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
            mediaPlayer.setOnErrorListener(this);
            mediaPlayer.setLooping(false);
            mediaPlayer.prepare();
            return mediaPlayer;
        } catch (Exception e) {
            LogX.w(e);
            mediaPlayer.release();
            return null;
        }
    }

    private synchronized void updatePrefs() {
        try {
            if (this.b == null) {
                this.b = buildMediaPlayer(this.a);
            }
            if (this.c == null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    this.c = a.a(this.a.getSystemService("vibrator_manager")).getDefaultVibrator();
                } else {
                    this.c = (Vibrator) this.a.getSystemService("vibrator");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            MediaPlayer mediaPlayer = this.b;
            if (mediaPlayer != null) {
                mediaPlayer.release();
                this.b = null;
            }
        } catch (Exception e) {
            LogX.w(e);
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public synchronized boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        close();
        updatePrefs();
        return true;
    }

    public synchronized void playBeepSoundAndVibrate() {
        Vibrator vibrator;
        MediaPlayer mediaPlayer;
        try {
            if (this.d && (mediaPlayer = this.b) != null) {
                mediaPlayer.start();
            }
            if (this.e && (vibrator = this.c) != null && vibrator.hasVibrator()) {
                this.c.vibrate(VibrationEffect.createOneShot(100L, -1));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setPlayBeep(boolean z) {
        this.d = z;
    }

    public void setVibrate(boolean z) {
        this.e = z;
    }
}
