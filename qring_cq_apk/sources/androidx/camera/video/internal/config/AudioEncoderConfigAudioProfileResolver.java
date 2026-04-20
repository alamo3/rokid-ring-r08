package androidx.camera.video.internal.config;

import androidx.annotation.NonNull;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.AudioSpec;
import androidx.camera.video.internal.audio.AudioSettings;
import androidx.camera.video.internal.encoder.AudioEncoderConfig;
import androidx.core.util.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final class AudioEncoderConfigAudioProfileResolver implements Supplier<AudioEncoderConfig> {
    public final String a;
    public final Timebase b;
    public final int c;
    public final AudioSpec d;
    public final AudioSettings e;
    public final EncoderProfilesProxy.AudioProfileProxy f;

    public AudioEncoderConfigAudioProfileResolver(@NonNull String str, int i, @NonNull Timebase timebase, @NonNull AudioSpec audioSpec, @NonNull AudioSettings audioSettings, @NonNull EncoderProfilesProxy.AudioProfileProxy audioProfileProxy) {
        this.a = str;
        this.c = i;
        this.b = timebase;
        this.d = audioSpec;
        this.e = audioSettings;
        this.f = audioProfileProxy;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.core.util.Supplier
    @NonNull
    public AudioEncoderConfig get() {
        Logger.d("AudioEncAdPrflRslvr", "Using resolved AUDIO bitrate from AudioProfile");
        return AudioEncoderConfig.builder().setMimeType(this.a).setProfile(this.c).setInputTimebase(this.b).setChannelCount(this.e.getChannelCount()).setSampleRate(this.e.getSampleRate()).setBitrate(AudioConfigUtil.scaleAndClampBitrate(this.f.getBitrate(), this.e.getChannelCount(), this.f.getChannels(), this.e.getSampleRate(), this.f.getSampleRate(), this.d.getBitrate())).build();
    }
}
