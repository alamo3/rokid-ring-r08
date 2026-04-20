package com.king.camera.scan.config;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.Preview;
import androidx.camera.core.resolutionselector.AspectRatioStrategy;
import androidx.camera.core.resolutionselector.ResolutionFilter;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.camera.core.resolutionselector.ResolutionStrategy;
import com.king.logx.LogX;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AdaptiveCameraConfig extends CameraConfig {
    public AspectRatioStrategy a;
    public int b;
    public int c;
    public Size d;
    public Size e;

    public AdaptiveCameraConfig(Context context) {
        initAdaptiveCameraConfig(context);
    }

    private ResolutionSelector createAnalysisResolutionSelector() {
        return new ResolutionSelector.Builder().setAspectRatioStrategy(this.a).setResolutionStrategy(new ResolutionStrategy(this.e, 1)).setResolutionFilter(new ResolutionFilter() { // from class: com.realsil.sdk.bbpro.e4.a
            @Override // androidx.camera.core.resolutionselector.ResolutionFilter
            public final List filter(List list, int i) {
                return this.a.lambda$createAnalysisResolutionSelector$1(list, i);
            }
        }).build();
    }

    private ResolutionSelector createPreviewResolutionSelector() {
        return new ResolutionSelector.Builder().setAspectRatioStrategy(this.a).setResolutionStrategy(new ResolutionStrategy(this.d, 1)).setResolutionFilter(new ResolutionFilter() { // from class: com.realsil.sdk.bbpro.e4.b
            @Override // androidx.camera.core.resolutionselector.ResolutionFilter
            public final List filter(List list, int i) {
                return this.a.lambda$createPreviewResolutionSelector$0(list, i);
            }
        }).build();
    }

    private void initAdaptiveCameraConfig(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        LogX.d("displayMetrics: %dx%d", Integer.valueOf(i), Integer.valueOf(i2));
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        LogX.d("processors: %d", Integer.valueOf(iAvailableProcessors));
        if (i >= i2) {
            float f = i / i2;
            if (Math.abs(f - 1.3333334f) < Math.abs(f - 1.7777778f)) {
                this.a = AspectRatioStrategy.c;
            } else {
                this.a = AspectRatioStrategy.d;
            }
            if (i2 >= 1080) {
                this.b = 1080;
            } else {
                this.b = Math.max(i2, 720);
            }
            this.d = new Size(Math.round(this.b * f), this.b);
            if (i2 >= 1440 && iAvailableProcessors >= 8) {
                this.c = 1080;
            } else if (i2 > 720) {
                this.c = 720;
            } else {
                this.c = 480;
            }
            this.e = new Size(Math.round(this.c * f), this.c);
            return;
        }
        float f2 = i2 / i;
        if (Math.abs(f2 - 1.3333334f) < Math.abs(f2 - 1.7777778f)) {
            this.a = AspectRatioStrategy.c;
        } else {
            this.a = AspectRatioStrategy.d;
        }
        if (i >= 1080) {
            this.b = 1080;
        } else {
            this.b = Math.max(i, 720);
        }
        int i3 = this.b;
        this.d = new Size(i3, Math.round(i3 * f2));
        if (i >= 1440 && iAvailableProcessors >= 8) {
            this.c = 1080;
        } else if (i > 720) {
            this.c = 720;
        } else {
            this.c = 480;
        }
        int i4 = this.c;
        this.e = new Size(i4, Math.round(i4 * f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$createAnalysisResolutionSelector$1(List list, int i) {
        LogX.d("ImageAnalysis supportedSizes: " + list, new Object[0]);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (Math.min(size.getWidth(), size.getHeight()) <= this.c) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$createPreviewResolutionSelector$0(List list, int i) {
        LogX.d("Preview supportedSizes: " + list, new Object[0]);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (Math.min(size.getWidth(), size.getHeight()) <= this.b) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public CameraSelector options(@NonNull CameraSelector.Builder builder) {
        return super.options(builder);
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public Preview options(@NonNull Preview.Builder builder) {
        builder.setResolutionSelector(createPreviewResolutionSelector());
        return super.options(builder);
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public ImageAnalysis options(@NonNull ImageAnalysis.Builder builder) {
        builder.setResolutionSelector(createAnalysisResolutionSelector());
        return super.options(builder);
    }
}
