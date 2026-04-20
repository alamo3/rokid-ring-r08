package com.qcwireless.smart.ui.device.music;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class MusicUtils {

    public interface ProgressCallback {
        void onProgress(float f);
    }

    public static void convertMp3ToPcm(String str, String str2, ProgressCallback progressCallback) {
        ByteBuffer[] byteBufferArr;
        long j;
        int i;
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(str);
            int audioTrackIndex = getAudioTrackIndex(mediaExtractor);
            if (audioTrackIndex == -1) {
                return;
            }
            mediaExtractor.selectTrack(audioTrackIndex);
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(audioTrackIndex);
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType("audio/mpeg");
            int i2 = 0;
            mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
            mediaCodecCreateDecoderByType.start();
            ByteBuffer[] inputBuffers = mediaCodecCreateDecoderByType.getInputBuffers();
            ByteBuffer[] outputBuffers = mediaCodecCreateDecoderByType.getOutputBuffers();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
            long sampleTime = 0;
            while (true) {
                int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L);
                if (iDequeueInputBuffer >= 0) {
                    int sampleData = mediaExtractor.readSampleData(inputBuffers[iDequeueInputBuffer], i2);
                    if (sampleData < 0) {
                        mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, sampleTime, 4);
                        break;
                    }
                    byteBufferArr = inputBuffers;
                    j = 10000;
                    mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                    mediaExtractor.advance();
                    sampleTime = mediaExtractor.getSampleTime();
                } else {
                    byteBufferArr = inputBuffers;
                    j = 10000;
                }
                int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                if (iDequeueOutputBuffer >= 0) {
                    ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                    byte[] bArr = new byte[bufferInfo.size];
                    byteBuffer.get(bArr);
                    fileOutputStream.write(bArr);
                    i = 0;
                    mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    if (progressCallback != null) {
                        progressCallback.onProgress(bufferInfo.presentationTimeUs / trackFormat.getLong("durationUs"));
                    }
                    if ((bufferInfo.flags & 4) != 0) {
                        break;
                    }
                } else {
                    i = 0;
                }
                i2 = i;
                inputBuffers = byteBufferArr;
            }
            mediaExtractor.release();
            mediaCodecCreateDecoderByType.stop();
            mediaCodecCreateDecoderByType.release();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static int getAudioTrackIndex(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            if (mediaExtractor.getTrackFormat(i).getString("mime").startsWith("audio/")) {
                return i;
            }
        }
        return -1;
    }
}
