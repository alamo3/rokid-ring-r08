package androidx.camera.video.internal.config;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.DynamicRange;
import androidx.camera.core.Logger;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.VideoSpec;
import androidx.camera.video.internal.encoder.VideoEncoderConfig;
import androidx.camera.video.internal.utils.DynamicRangeUtil;
import androidx.core.util.Supplier;
import com.realsil.sdk.core.bluetooth.compat.BluetoothClassCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class VideoEncoderConfigDefaultResolver implements Supplier<VideoEncoderConfig> {
    public static final Size g = new Size(BluetoothClassCompat.Device.PERIPHERAL_NON_KEYBOARD_NON_POINTING, 720);
    public static final Range h = new Range(1, 60);
    public final String a;
    public final Timebase b;
    public final VideoSpec c;
    public final Size d;
    public final DynamicRange e;
    public final Range f;

    public VideoEncoderConfigDefaultResolver(@NonNull String str, @NonNull Timebase timebase, @NonNull VideoSpec videoSpec, @NonNull Size size, @NonNull DynamicRange dynamicRange, @NonNull Range<Integer> range) {
        this.a = str;
        this.b = timebase;
        this.c = videoSpec;
        this.d = size;
        this.e = dynamicRange;
        this.f = range;
    }

    private int resolveFrameRate() {
        Range range = this.f;
        Range range2 = SurfaceRequest.p;
        int iIntValue = !Objects.equals(range, range2) ? ((Integer) h.clamp((Integer) this.f.getUpper())).intValue() : 30;
        Logger.d("VidEncCfgDefaultRslvr", String.format("Default resolved frame rate: %dfps. [Expected operating range: %s]", Integer.valueOf(iIntValue), Objects.equals(this.f, range2) ? this.f : "<UNSPECIFIED>"));
        return iIntValue;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.core.util.Supplier
    @NonNull
    public VideoEncoderConfig get() {
        int iResolveFrameRate = resolveFrameRate();
        Logger.d("VidEncCfgDefaultRslvr", "Resolved VIDEO frame rate: " + iResolveFrameRate + "fps");
        Range<Integer> bitrate = this.c.getBitrate();
        Logger.d("VidEncCfgDefaultRslvr", "Using fallback VIDEO bitrate");
        int bitDepth = this.e.getBitDepth();
        int width = this.d.getWidth();
        Size size = g;
        int iScaleAndClampBitrate = VideoConfigUtil.scaleAndClampBitrate(14000000, bitDepth, 8, iResolveFrameRate, 30, width, size.getWidth(), this.d.getHeight(), size.getHeight(), bitrate);
        int iDynamicRangeToCodecProfileLevelForMime = DynamicRangeUtil.dynamicRangeToCodecProfileLevelForMime(this.a, this.e);
        return VideoEncoderConfig.builder().setMimeType(this.a).setInputTimebase(this.b).setResolution(this.d).setBitrate(iScaleAndClampBitrate).setFrameRate(iResolveFrameRate).setProfile(iDynamicRangeToCodecProfileLevelForMime).setDataSpace(VideoConfigUtil.mimeAndProfileToEncoderDataSpace(this.a, iDynamicRangeToCodecProfileLevelForMime)).build();
    }
}
