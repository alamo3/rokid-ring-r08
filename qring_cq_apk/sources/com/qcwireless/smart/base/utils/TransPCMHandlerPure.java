package com.qcwireless.smart.base.utils;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi(api = 16)
public class TransPCMHandlerPure {
    public String a;
    public String b;
    public long c;
    public long d;
    public OnProgressListener e;

    public static class DecodeTask implements Runnable {
        public MediaExtractor a;
        public String b;
        public MediaCodec c;
        public String d;
        public OnProgressListener e;
        public long f;
        public long g;
        public int h = 0;
        public OutputStream i;

        public DecodeTask(String str, String str2, OnProgressListener onProgressListener) {
            this.b = str;
            this.d = str2;
            this.e = onProgressListener;
        }

        private void output() {
            boolean z;
            long j;
            int iDequeueInputBuffer;
            ByteBuffer[] inputBuffers = this.c.getInputBuffers();
            ByteBuffer[] outputBuffers = this.c.getOutputBuffers();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            long j2 = this.f;
            long j3 = 1000;
            if (j2 > 0) {
                this.a.seekTo(j2 * 1000, 2);
            }
            ByteBuffer[] outputBuffers2 = outputBuffers;
            boolean z2 = false;
            while (true) {
                if (z2 || (iDequeueInputBuffer = this.c.dequeueInputBuffer(DeviceOrientationRequest.OUTPUT_PERIOD_FAST)) < 0) {
                    z = z2;
                    j = 0;
                } else {
                    int sampleData = this.a.readSampleData(inputBuffers[iDequeueInputBuffer], 0);
                    long sampleTime = this.a.getSampleTime();
                    long j4 = sampleTime / j3;
                    long j5 = this.g;
                    int i = (j5 <= 0 || j4 <= j5) ? sampleData : -1;
                    if (i <= 0) {
                        this.c.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                        z = true;
                    } else {
                        this.c.queueInputBuffer(iDequeueInputBuffer, 0, i, sampleTime, 0);
                        this.a.advance();
                        z = z2;
                    }
                    j = j4;
                }
                int iDequeueOutputBuffer = this.c.dequeueOutputBuffer(bufferInfo, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
                if (iDequeueOutputBuffer == -3) {
                    outputBuffers2 = this.c.getOutputBuffers();
                } else if (iDequeueOutputBuffer != -2 && iDequeueOutputBuffer != -1) {
                    ByteBuffer byteBuffer = outputBuffers2[iDequeueOutputBuffer];
                    int i2 = bufferInfo.size;
                    byte[] bArr = new byte[i2];
                    byteBuffer.get(bArr, 0, i2);
                    this.c.releaseOutputBuffer(iDequeueOutputBuffer, true);
                    try {
                        this.i.write(bArr);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    OnProgressListener onProgressListener = this.e;
                    if (onProgressListener != null) {
                        long j6 = this.g;
                        int i3 = j6 > 0 ? (int) j6 : this.h;
                        long j7 = this.f;
                        if (j7 > 0) {
                            j -= j7;
                        }
                        onProgressListener.onProgress(i3, (int) j);
                    }
                }
                z2 = z;
                j3 = 1000;
            }
        }

        private void prepare() throws IOException {
            MediaExtractor mediaExtractor = new MediaExtractor();
            this.a = mediaExtractor;
            mediaExtractor.setDataSource(this.b);
            int trackCount = this.a.getTrackCount();
            int i = 0;
            while (true) {
                if (i >= trackCount) {
                    break;
                }
                MediaFormat trackFormat = this.a.getTrackFormat(i);
                String string = trackFormat.getString("mime");
                if (!TextUtils.isEmpty(string) && string.startsWith("audio")) {
                    this.a.selectTrack(i);
                    try {
                        this.h = trackFormat.getInteger("durationUs") / 1000;
                    } catch (Exception e) {
                        e.printStackTrace();
                        MediaPlayer mediaPlayer = new MediaPlayer();
                        mediaPlayer.setDataSource(this.b);
                        mediaPlayer.prepare();
                        this.h = mediaPlayer.getDuration();
                        mediaPlayer.release();
                    }
                    MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
                    this.c = mediaCodecCreateDecoderByType;
                    mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                    this.c.start();
                    break;
                }
                i++;
            }
            TransPCMHandlerPure.createFile(this.d + ".pcm", true);
            this.i = new DataOutputStream(new FileOutputStream(this.d + ".pcm"));
        }

        private void release() {
            MediaExtractor mediaExtractor = this.a;
            if (mediaExtractor != null) {
                mediaExtractor.release();
                this.a = null;
            }
            MediaCodec mediaCodec = this.c;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.c.release();
                this.c = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            OnProgressListener onProgressListener;
            OnProgressListener onProgressListener2 = this.e;
            if (onProgressListener2 != null) {
                onProgressListener2.onStart();
            }
            try {
                prepare();
                z = true;
            } catch (IOException e) {
                e.printStackTrace();
                z = false;
            }
            if (z) {
                output();
            }
            release();
            if (z || (onProgressListener = this.e) == null) {
                return;
            }
            onProgressListener.onFail();
        }

        public void setRangeTime(long j, long j2) {
            this.f = j;
            this.g = j2;
        }
    }

    public interface OnProgressListener {
        void onFail();

        void onProgress(int i, int i2);

        void onStart();

        void onSuccess();
    }

    public TransPCMHandlerPure(String str, String str2) {
        this(str, str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean createFile(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                if (!z) {
                    return true;
                }
                file.delete();
                file.createNewFile();
                return true;
            }
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            file.createNewFile();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void setListener(OnProgressListener onProgressListener) {
        this.e = onProgressListener;
    }

    public void setRangeTime(long j, long j2) {
        this.c = j;
        this.d = j2;
    }

    public void start() {
        DecodeTask decodeTask = new DecodeTask(this.a, this.b, this.e);
        decodeTask.setRangeTime(this.c, this.d);
        new Thread(decodeTask).start();
    }

    public TransPCMHandlerPure(String str, String str2, OnProgressListener onProgressListener) {
        this(str, str2, -1L, -1L, onProgressListener);
    }

    public TransPCMHandlerPure(String str, String str2, long j, long j2, OnProgressListener onProgressListener) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = onProgressListener;
    }
}
