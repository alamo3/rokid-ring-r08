package com.qcwireless.smart.ui.device.record;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import androidx.annotation.RequiresApi;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ADAudioTrackPlayer {
    public Context a;
    public AudioTrack b;
    public int c;
    public boolean d;
    public Thread e;
    public InputStream f;
    public boolean g;
    public int h;
    public String i;

    public class AudioThread implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioThread start mMinBufferSize==> ");
            sb.append(ADAudioTrackPlayer.this.c);
            sb.append("----");
            sb.append(!ADAudioTrackPlayer.this.d);
            XLog.i(sb.toString());
            while (!ADAudioTrackPlayer.this.d) {
                try {
                    byte[] bArr = new byte[EqConstants.CodeIndex.REALTIME_EQ_2];
                    int i = ADAudioTrackPlayer.this.f.read(bArr);
                    if (ADAudioTrackPlayer.this.h == 4) {
                        float[] fArrBytesToFloats = ByteUtil.bytesToFloats(bArr, i, ADAudioTrackPlayer.this.g);
                        ADAudioTrackPlayer.this.b.write(fArrBytesToFloats, 0, fArrBytesToFloats.length, 0);
                    } else if (ADAudioTrackPlayer.this.h == 2) {
                        short[] sArrBytesToShorts = ByteUtil.bytesToShorts(bArr, i, ADAudioTrackPlayer.this.g);
                        if (sArrBytesToShorts.length == 0) {
                            ADAudioTrackPlayer.this.d = true;
                        }
                        ADAudioTrackPlayer.this.b.write(sArrBytesToShorts, 0, sArrBytesToShorts.length);
                    } else {
                        ADAudioTrackPlayer.this.b.write(bArr, 0, i);
                    }
                } catch (IOException unused) {
                }
            }
        }

        private AudioThread() {
        }
    }

    @RequiresApi(api = 23)
    public ADAudioTrackPlayer(Context context, String str, int i, int i2, int i3, boolean z) {
        this.a = context;
        this.h = i2;
        this.g = z;
        this.i = str;
        initAudioTrackByBuilder(i3, i, i2);
        initInputStream(str);
    }

    private void initAudioTrack(int i, int i2, int i3) {
        this.c = AudioTrack.getMinBufferSize(i2, i, i3);
        this.b = new AudioTrack(3, i2, i, i3, this.c, 1);
    }

    @RequiresApi(api = 23)
    private void initAudioTrackByBuilder(int i, int i2, int i3) {
        this.c = AudioTrack.getMinBufferSize(i2, i, i3);
        this.b = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(i3).setSampleRate(i2).setChannelMask(i).build()).setBufferSizeInBytes(this.c).build();
    }

    private void initInputStream(String str) {
        try {
            this.f = new FileInputStream(str);
        } catch (IOException unused) {
        }
    }

    private void startAudioThread() {
        if (this.e == null) {
            Thread thread = new Thread(new AudioThread());
            this.e = thread;
            thread.start();
        }
    }

    public void play() {
        this.d = false;
        initInputStream(this.i);
        XLog.i(Integer.valueOf(this.b.getState()));
        AudioTrack audioTrack = this.b;
        if (audioTrack == null || audioTrack.getState() == 0) {
            return;
        }
        XLog.i("start");
        this.b.play();
        startAudioThread();
    }

    public void release() {
        this.b.release();
        this.b = null;
    }

    public void stop() {
        this.d = true;
        AudioTrack audioTrack = this.b;
        if (audioTrack != null && audioTrack.getState() != 0) {
            this.b.stop();
        }
        Thread thread = this.e;
        if (thread != null) {
            try {
                thread.join();
                this.e = null;
            } catch (InterruptedException unused) {
            }
        }
        release();
    }
}
