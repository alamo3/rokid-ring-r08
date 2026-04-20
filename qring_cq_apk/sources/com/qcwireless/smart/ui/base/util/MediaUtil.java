package com.qcwireless.smart.ui.base.util;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Vibrator;
import android.provider.MediaStore;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;

/* JADX INFO: loaded from: classes4.dex */
public class MediaUtil {
    public static MediaPlayer d = new MediaPlayer();
    public AudioManager a;
    public Vibrator b;
    public Application c;

    public MediaUtil(Application application) {
        this.c = application;
        this.a = (AudioManager) application.getSystemService("audio");
        this.b = (Vibrator) application.getSystemService("vibrator");
    }

    @SuppressLint({"Range"})
    public static Uri getMediaUriFromPath(Context context, String str) {
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorQuery = context.getContentResolver().query(uri, null, "_display_name= ?", new String[]{str.substring(str.lastIndexOf("/") + 1)}, null);
        Uri uriWithAppendedId = cursorQuery.moveToFirst() ? ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndex("_id"))) : null;
        cursorQuery.close();
        return uriWithAppendedId;
    }

    private void initMediaPlayer() {
        try {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this.c, R.raw.find);
            d = mediaPlayerCreate;
            mediaPlayerCreate.setLooping(true);
            d.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setMediaSourceMp3(Context context, final String str) {
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            d = mediaPlayer;
            mediaPlayer.setDataSource(str);
            XLog.i(str.toString());
            d.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.qcwireless.smart.ui.base.util.MediaUtil.1
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer2) {
                    MediaUtil.d.start();
                    XLog.i("-----start" + str);
                }
            });
            d.prepare();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopRing() {
        try {
            MediaPlayer mediaPlayer = d;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
                d.stop();
                d.release();
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public void vibrateAndPlayTone() {
        initMediaPlayer();
    }
}
