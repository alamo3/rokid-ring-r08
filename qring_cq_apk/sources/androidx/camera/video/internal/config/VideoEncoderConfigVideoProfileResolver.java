package androidx.camera.video.internal.config;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.Logger;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.EncoderProfilesProxy;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.VideoSpec;
import androidx.camera.video.internal.encoder.VideoEncoderConfig;
import androidx.core.util.Supplier;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class VideoEncoderConfigVideoProfileResolver implements Supplier<VideoEncoderConfig> {
    public final String a;
    public final Timebase b;
    public final VideoSpec c;
    public final Size d;
    public final EncoderProfilesProxy.VideoProfileProxy e;
    public final DynamicRange f;
    public final Range g;

    public VideoEncoderConfigVideoProfileResolver(@NonNull String str, @NonNull Timebase timebase, @NonNull VideoSpec videoSpec, @NonNull Size size, @NonNull EncoderProfilesProxy.VideoProfileProxy videoProfileProxy, @NonNull DynamicRange dynamicRange, @NonNull Range<Integer> range) {
        this.a = str;
        this.b = timebase;
        this.c = videoSpec;
        this.d = size;
        this.e = videoProfileProxy;
        this.f = dynamicRange;
        this.g = range;
    }

    private int resolveFrameRate() {
        int frameRate = this.e.getFrameRate();
        Range range = this.g;
        Range range2 = SurfaceRequest.p;
        int iIntValue = !Objects.equals(range, range2) ? ((Integer) this.g.clamp(Integer.valueOf(frameRate))).intValue() : frameRate;
        Logger.d("VidEncVdPrflRslvr", String.format("Resolved frame rate %dfps [Video profile frame rate: %dfps, Expected operating range: %s]", Integer.valueOf(iIntValue), Integer.valueOf(frameRate), Objects.equals(this.g, range2) ? this.g : "<UNSPECIFIED>"));
        return iIntValue;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.core.util.Supplier
    @NonNull
    public VideoEncoderConfig get() {
        int iResolveFrameRate = resolveFrameRate();
        Logger.d("VidEncVdPrflRslvr", "Resolved VIDEO frame rate: " + iResolveFrameRate + "fps");
        Range<Integer> bitrate = this.c.getBitrate();
        Logger.d("VidEncVdPrflRslvr", "Using resolved VIDEO bitrate from EncoderProfiles");
        int iScaleAndClampBitrate = VideoConfigUtil.scaleAndClampBitrate(this.e.getBitrate(), this.f.getBitDepth(), this.e.getBitDepth(), iResolveFrameRate, this.e.getFrameRate(), this.d.getWidth(), this.e.getWidth(), this.d.getHeight(), this.e.getHeight(), bitrate);
        int profile = this.e.getProfile();
        return VideoEncoderConfig.builder().setMimeType(this.a).setInputTimebase(this.b).setResolution(this.d).setBitrate(iScaleAndClampBitrate).setFrameRate(iResolveFrameRate).setProfile(profile).setDataSpace(VideoConfigUtil.mimeAndProfileToEncoderDataSpace(this.a, profile)).build();
    }
}
