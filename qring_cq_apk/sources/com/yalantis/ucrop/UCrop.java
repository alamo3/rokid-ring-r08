package com.yalantis.ucrop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class UCrop {
    public Intent a = new Intent();
    public Bundle b;

    public static class Options {
        public final Bundle a = new Bundle();

        @NonNull
        public Bundle getOptionBundle() {
            return this.a;
        }

        public void isCropDragSmoothToCenter(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.DragSmoothToCenter", z);
        }

        public void isDarkStatusBarBlack(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.isDarkStatusBarBlack", z);
        }

        public void isDragCropImages(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.isDragImages", z);
        }

        public void isForbidCropGifWebp(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.ForbidCropGifWebp", z);
        }

        public void isForbidSkipMultipleCrop(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.ForbidSkipCrop", z);
        }

        public void isUseCustomLoaderBitmap(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.CustomLoaderCropBitmap", z);
        }

        public void setActiveControlsWidgetColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.UcropColorControlsWidgetActive", i);
        }

        public void setAllowedGestures(int i, int i2, int i3) {
            this.a.putIntArray("com.yalantis.ucrop.AllowedGestures", new int[]{i, i2, i3});
        }

        public void setAspectRatioOptions(int i, AspectRatio... aspectRatioArr) {
            if (i >= aspectRatioArr.length) {
                throw new IllegalArgumentException(String.format(Locale.US, "Index [selectedByDefault = %d] (0-based) cannot be higher or equal than aspect ratio options count [count = %d].", Integer.valueOf(i), Integer.valueOf(aspectRatioArr.length)));
            }
            this.a.putInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", i);
            this.a.putParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions", new ArrayList<>(Arrays.asList(aspectRatioArr)));
        }

        public void setCircleDimmedLayer(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.CircleDimmedLayer", z);
        }

        public void setCircleStrokeColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.CircleStrokeColor", i);
        }

        public void setCircleStrokeWidth(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
            this.a.putInt("com.yalantis.ucrop.CircleStrokeWidth", i);
        }

        public void setCompressionFormat(@NonNull Bitmap.CompressFormat compressFormat) {
            this.a.putString("com.yalantis.ucrop.CompressionFormatName", compressFormat.name());
        }

        public void setCompressionQuality(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
            this.a.putInt("com.yalantis.ucrop.CompressionQuality", i);
        }

        public void setCropFrameColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.CropFrameColor", i);
        }

        public void setCropFrameStrokeWidth(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
            this.a.putInt("com.yalantis.ucrop.CropFrameStrokeWidth", i);
        }

        public void setCropGalleryBarBackgroundResources(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.GalleryBarBackground", i);
        }

        public void setCropGridColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.CropGridColor", i);
        }

        public void setCropGridColumnCount(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
            this.a.putInt("com.yalantis.ucrop.CropGridColumnCount", i);
        }

        public void setCropGridRowCount(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
            this.a.putInt("com.yalantis.ucrop.CropGridRowCount", i);
        }

        public void setCropGridStrokeWidth(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
            this.a.putInt("com.yalantis.ucrop.CropGridStrokeWidth", i);
        }

        public void setCropOutputFileName(@NonNull String str) {
            this.a.putString("com.yalantis.ucrop.CropOutputFileName", str);
        }

        public void setCropOutputPathDir(@NonNull String str) {
            this.a.putString("com.yalantis.ucrop.CropOutputDir", str);
        }

        public void setDimmedLayerColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.DimmedLayerColor", i);
        }

        public void setFreeStyleCropEnabled(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.FreeStyleCrop", z);
        }

        public void setHideBottomControls(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.HideBottomControls", z);
        }

        public void setImageToCropBoundsAnimDuration(@IntRange(from = 10) int i) {
            this.a.putInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", i);
        }

        public void setLogoColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.UcropLogoColor", i);
        }

        public void setMaxBitmapSize(@IntRange(from = 10) int i) {
            this.a.putInt("com.yalantis.ucrop.MaxBitmapSize", i);
        }

        public void setMaxScaleMultiplier(@FloatRange(from = 1.0d, fromInclusive = false) float f) {
            this.a.putFloat("com.yalantis.ucrop.MaxScaleMultiplier", f);
        }

        public void setMultipleCropAspectRatio(AspectRatio... aspectRatioArr) {
            float f = this.a.getFloat("com.yalantis.ucrop.AspectRatioX", 0.0f);
            float f2 = this.a.getFloat("com.yalantis.ucrop.AspectRatioY", 0.0f);
            if (aspectRatioArr.length > 0 && f <= 0.0f && f2 <= 0.0f) {
                withAspectRatio(aspectRatioArr[0].getAspectRatioX(), aspectRatioArr[0].getAspectRatioY());
            }
            this.a.putParcelableArrayList("com.yalantis.ucrop.MultipleAspectRatio", new ArrayList<>(Arrays.asList(aspectRatioArr)));
        }

        public void setRootViewBackgroundColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", i);
        }

        public void setShowCropFrame(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.ShowCropFrame", z);
        }

        public void setShowCropGrid(boolean z) {
            this.a.putBoolean("com.yalantis.ucrop.ShowCropGrid", z);
        }

        public void setSkipCropMimeType(String... strArr) {
            if (strArr == null || strArr.length <= 0) {
                return;
            }
            this.a.putStringArrayList("com.yalantis.ucrop.SkipCropMimeType", new ArrayList<>(Arrays.asList(strArr)));
        }

        public void setStatusBarColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.StatusBarColor", i);
        }

        public void setToolbarCancelDrawable(@DrawableRes int i) {
            this.a.putInt("com.yalantis.ucrop.UcropToolbarCancelDrawable", i);
        }

        public void setToolbarColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.ToolbarColor", i);
        }

        public void setToolbarCropDrawable(@DrawableRes int i) {
            this.a.putInt("com.yalantis.ucrop.UcropToolbarCropDrawable", i);
        }

        public void setToolbarTitle(@Nullable String str) {
            this.a.putString("com.yalantis.ucrop.UcropToolbarTitleText", str);
        }

        public void setToolbarTitleSize(int i) {
            if (i > 0) {
                this.a.putInt("com.yalantis.ucrop.UcropToolbarTitleTextSize", i);
            }
        }

        public void setToolbarWidgetColor(@ColorInt int i) {
            this.a.putInt("com.yalantis.ucrop.UcropToolbarWidgetColor", i);
        }

        public void useSourceImageAspectRatio() {
            this.a.putFloat("com.yalantis.ucrop.AspectRatioX", 0.0f);
            this.a.putFloat("com.yalantis.ucrop.AspectRatioY", 0.0f);
        }

        public void withAspectRatio(float f, float f2) {
            this.a.putFloat("com.yalantis.ucrop.AspectRatioX", f);
            this.a.putFloat("com.yalantis.ucrop.AspectRatioY", f2);
        }

        public void withMaxResultSize(@IntRange(from = 10) int i, @IntRange(from = 10) int i2) {
            this.a.putInt("com.yalantis.ucrop.MaxSizeX", i);
            this.a.putInt("com.yalantis.ucrop.MaxSizeY", i2);
        }
    }

    private UCrop(@NonNull Uri uri, @NonNull Uri uri2) {
        Bundle bundle = new Bundle();
        this.b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    @Nullable
    public static Throwable getError(@NonNull Intent intent) {
        return (Throwable) intent.getSerializableExtra("com.yalantis.ucrop.Error");
    }

    @Nullable
    public static Uri getOutput(@NonNull Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    public static float getOutputCropAspectRatio(@NonNull Intent intent) {
        return intent.getFloatExtra("com.yalantis.ucrop.CropAspectRatio", 0.0f);
    }

    public static int getOutputImageHeight(@NonNull Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.ImageHeight", -1);
    }

    public static int getOutputImageOffsetX(@NonNull Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.OffsetX", 0);
    }

    public static int getOutputImageOffsetY(@NonNull Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.OffsetY", 0);
    }

    public static int getOutputImageWidth(@NonNull Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.ImageWidth", -1);
    }

    public static UCrop of(@NonNull Uri uri, @NonNull Uri uri2, ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            throw new IllegalArgumentException("Missing required parameters, count cannot be less than 1");
        }
        return arrayList.size() == 1 ? new UCrop(uri, uri2) : new UCrop(uri, uri2, arrayList);
    }

    public UCropFragment getFragment() {
        return UCropFragment.newInstance(this.b);
    }

    public Intent getIntent(@NonNull Context context) {
        ArrayList<String> stringArrayList = this.b.getStringArrayList("com.yalantis.ucrop.CropTotalDataSource");
        if (stringArrayList == null || stringArrayList.size() <= 1) {
            this.a.setClass(context, UCropActivity.class);
        } else {
            this.a.setClass(context, UCropMultipleActivity.class);
        }
        this.a.putExtras(this.b);
        return this.a;
    }

    public void setImageEngine(UCropImageEngine uCropImageEngine) {
        ArrayList<String> stringArrayList = this.b.getStringArrayList("com.yalantis.ucrop.CropTotalDataSource");
        boolean z = this.b.getBoolean("com.yalantis.ucrop.CustomLoaderCropBitmap", false);
        if (((stringArrayList != null && stringArrayList.size() > 1) || z) && uCropImageEngine == null) {
            throw new NullPointerException("Missing ImageEngine,please implement UCrop.setImageEngine");
        }
        UCropDevelopConfig.a = uCropImageEngine;
    }

    public void start(@NonNull Activity activity) {
        start(activity, 69);
    }

    public void startEdit(@NonNull Context context, @NonNull Fragment fragment, int i) {
        fragment.startActivityForResult(getIntent(context), i);
    }

    public UCrop useSourceImageAspectRatio() {
        this.b.putFloat("com.yalantis.ucrop.AspectRatioX", 0.0f);
        this.b.putFloat("com.yalantis.ucrop.AspectRatioY", 0.0f);
        return this;
    }

    public UCrop withAspectRatio(float f, float f2) {
        this.b.putFloat("com.yalantis.ucrop.AspectRatioX", f);
        this.b.putFloat("com.yalantis.ucrop.AspectRatioY", f2);
        return this;
    }

    public UCrop withMaxResultSize(@IntRange(from = 10) int i, @IntRange(from = 10) int i2) {
        if (i < 10) {
            i = 10;
        }
        if (i2 < 10) {
            i2 = 10;
        }
        this.b.putInt("com.yalantis.ucrop.MaxSizeX", i);
        this.b.putInt("com.yalantis.ucrop.MaxSizeY", i2);
        return this;
    }

    public UCrop withOptions(@NonNull Options options) {
        this.b.putAll(options.getOptionBundle());
        return this;
    }

    public UCropFragment getFragment(Bundle bundle) {
        this.b = bundle;
        return getFragment();
    }

    public void start(@NonNull Activity activity, int i) {
        activity.startActivityForResult(getIntent(activity), i);
    }

    public void start(@NonNull Context context, @NonNull Fragment fragment) {
        start(context, fragment, 69);
    }

    public void start(@NonNull Context context, @NonNull Fragment fragment, int i) {
        fragment.startActivityForResult(getIntent(context), i);
    }

    private UCrop(@NonNull Uri uri, @NonNull Uri uri2, ArrayList<String> arrayList) {
        Bundle bundle = new Bundle();
        this.b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
        this.b.putStringArrayList("com.yalantis.ucrop.CropTotalDataSource", arrayList);
    }

    public static <T> UCrop of(@NonNull Uri uri, @NonNull Uri uri2) {
        return new UCrop(uri, uri2);
    }
}
