package com.luck.picture.lib.basic;

import android.app.Activity;
import android.content.Intent;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.PictureSelectorFragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.config.SelectorProviders;
import com.luck.picture.lib.engine.CompressEngine;
import com.luck.picture.lib.engine.CompressFileEngine;
import com.luck.picture.lib.engine.CropEngine;
import com.luck.picture.lib.engine.CropFileEngine;
import com.luck.picture.lib.engine.ExtendLoaderEngine;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.engine.SandboxFileEngine;
import com.luck.picture.lib.engine.UriToFileTransformEngine;
import com.luck.picture.lib.engine.VideoPlayerEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnBitmapWatermarkEventListener;
import com.luck.picture.lib.interfaces.OnCameraInterceptListener;
import com.luck.picture.lib.interfaces.OnCustomLoadingListener;
import com.luck.picture.lib.interfaces.OnGridItemSelectAnimListener;
import com.luck.picture.lib.interfaces.OnInjectLayoutResourceListener;
import com.luck.picture.lib.interfaces.OnMediaEditInterceptListener;
import com.luck.picture.lib.interfaces.OnPermissionDeniedListener;
import com.luck.picture.lib.interfaces.OnPermissionDescriptionListener;
import com.luck.picture.lib.interfaces.OnPermissionsInterceptListener;
import com.luck.picture.lib.interfaces.OnPreviewInterceptListener;
import com.luck.picture.lib.interfaces.OnQueryFilterListener;
import com.luck.picture.lib.interfaces.OnRecordAudioInterceptListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.luck.picture.lib.interfaces.OnSelectAnimListener;
import com.luck.picture.lib.interfaces.OnSelectFilterListener;
import com.luck.picture.lib.interfaces.OnSelectLimitTipsListener;
import com.luck.picture.lib.interfaces.OnVideoThumbnailEventListener;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.utils.DoubleUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PictureSelectionModel {
    public final SelectorConfig a;
    public final PictureSelector b;

    public PictureSelectionModel(PictureSelector pictureSelector, int i) {
        this.b = pictureSelector;
        SelectorConfig selectorConfig = new SelectorConfig();
        this.a = selectorConfig;
        SelectorProviders.getInstance().addSelectorConfigQueue(selectorConfig);
        selectorConfig.a = i;
        setMaxVideoSelectNum(selectorConfig.m);
    }

    public PictureSelectorFragment build() {
        Activity activity = this.b.getActivity();
        if (activity == null) {
            throw new NullPointerException("Activity cannot be null");
        }
        if (!(activity instanceof IBridgePictureBehavior)) {
            throw new NullPointerException("Use only build PictureSelectorFragment,Activity or Fragment interface needs to be implemented " + IBridgePictureBehavior.class);
        }
        SelectorConfig selectorConfig = this.a;
        selectorConfig.q0 = false;
        selectorConfig.s0 = true;
        selectorConfig.Z0 = null;
        return new PictureSelectorFragment();
    }

    public PictureSelectorFragment buildLaunch(int i, OnResultCallbackListener<LocalMedia> onResultCallbackListener) {
        Activity activity = this.b.getActivity();
        if (activity == null) {
            throw new NullPointerException("Activity cannot be null");
        }
        if (onResultCallbackListener == null) {
            throw new NullPointerException("OnResultCallbackListener cannot be null");
        }
        SelectorConfig selectorConfig = this.a;
        selectorConfig.q0 = true;
        selectorConfig.s0 = false;
        selectorConfig.Z0 = onResultCallbackListener;
        FragmentManager supportFragmentManager = activity instanceof FragmentActivity ? ((FragmentActivity) activity).getSupportFragmentManager() : null;
        if (supportFragmentManager == null) {
            throw new NullPointerException("FragmentManager cannot be null");
        }
        PictureSelectorFragment pictureSelectorFragment = new PictureSelectorFragment();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(pictureSelectorFragment.getFragmentTag());
        if (fragmentFindFragmentByTag != null) {
            supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        supportFragmentManager.beginTransaction().add(i, pictureSelectorFragment, pictureSelectorFragment.getFragmentTag()).addToBackStack(pictureSelectorFragment.getFragmentTag()).commitAllowingStateLoss();
        return pictureSelectorFragment;
    }

    public void forResult(OnResultCallbackListener<LocalMedia> onResultCallbackListener) {
        if (DoubleUtils.isFastDoubleClick()) {
            return;
        }
        Activity activity = this.b.getActivity();
        if (activity == null) {
            throw new NullPointerException("Activity cannot be null");
        }
        if (onResultCallbackListener == null) {
            throw new NullPointerException("OnResultCallbackListener cannot be null");
        }
        SelectorConfig selectorConfig = this.a;
        selectorConfig.q0 = true;
        selectorConfig.s0 = false;
        selectorConfig.Z0 = onResultCallbackListener;
        if (selectorConfig.L0 == null && selectorConfig.a != SelectMimeType.ofAudio()) {
            throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
        }
        activity.startActivity(new Intent(activity, (Class<?>) PictureSelectorSupporterActivity.class));
        activity.overridePendingTransition(this.a.K0.getWindowAnimationStyle().a, R.anim.ps_anim_fade_in);
    }

    public PictureSelectionModel isAutoVideoPlay(boolean z) {
        this.a.B0 = z;
        return this;
    }

    public PictureSelectionModel isAutomaticTitleRecyclerTop(boolean z) {
        this.a.i0 = z;
        return this;
    }

    public PictureSelectionModel isBmp(boolean z) {
        this.a.G = z;
        return this;
    }

    public PictureSelectionModel isCameraAroundState(boolean z) {
        this.a.i = z;
        return this;
    }

    public PictureSelectionModel isCameraForegroundService(boolean z) {
        this.a.p0 = z;
        return this;
    }

    public PictureSelectionModel isCameraRotateImage(boolean z) {
        this.a.k0 = z;
        return this;
    }

    public PictureSelectionModel isDirectReturnSingle(boolean z) {
        boolean z2 = false;
        if (z) {
            this.a.z0 = false;
        }
        SelectorConfig selectorConfig = this.a;
        if (selectorConfig.j == 1 && z) {
            z2 = true;
        }
        selectorConfig.c = z2;
        return this;
    }

    public PictureSelectionModel isDisplayCamera(boolean z) {
        this.a.D = z;
        return this;
    }

    public PictureSelectionModel isDisplayTimeAxis(boolean z) {
        this.a.y0 = z;
        return this;
    }

    public PictureSelectionModel isEmptyResultReturn(boolean z) {
        this.a.N = z;
        return this;
    }

    @Deprecated
    public PictureSelectionModel isEnableVideoSize(boolean z) {
        this.a.G0 = z;
        return this;
    }

    public PictureSelectionModel isFastSlidingSelect(boolean z) {
        SelectorConfig selectorConfig = this.a;
        if (selectorConfig.c) {
            selectorConfig.z0 = false;
        } else {
            selectorConfig.z0 = z;
        }
        return this;
    }

    public PictureSelectionModel isFilterSizeDuration(boolean z) {
        this.a.D0 = z;
        return this;
    }

    public PictureSelectionModel isGif(boolean z) {
        this.a.E = z;
        return this;
    }

    public PictureSelectionModel isLoopAutoVideoPlay(boolean z) {
        this.a.C0 = z;
        return this;
    }

    public PictureSelectionModel isMaxSelectEnabledMask(boolean z) {
        this.a.g0 = z;
        return this;
    }

    public PictureSelectionModel isOnlyObtainSandboxDir(boolean z) {
        this.a.o0 = z;
        return this;
    }

    public PictureSelectionModel isOpenClickSound(boolean z) {
        this.a.M = z;
        return this;
    }

    public PictureSelectionModel isOriginalControl(boolean z) {
        this.a.x0 = z;
        return this;
    }

    public PictureSelectionModel isOriginalSkipCompress(boolean z) {
        this.a.H0 = z;
        return this;
    }

    public PictureSelectionModel isPageStrategy(boolean z) {
        this.a.e0 = z;
        return this;
    }

    public PictureSelectionModel isPageSyncAlbumCount(boolean z) {
        this.a.E0 = z;
        return this;
    }

    public PictureSelectionModel isPreloadFirst(boolean z) {
        this.a.I0 = z;
        return this;
    }

    public PictureSelectionModel isPreviewAudio(boolean z) {
        this.a.J = z;
        return this;
    }

    public PictureSelectionModel isPreviewFullScreenMode(boolean z) {
        this.a.K = z;
        return this;
    }

    public PictureSelectionModel isPreviewImage(boolean z) {
        this.a.H = z;
        return this;
    }

    public PictureSelectionModel isPreviewVideo(boolean z) {
        this.a.I = z;
        return this;
    }

    public PictureSelectionModel isPreviewZoomEffect(boolean z) {
        if (this.a.a == SelectMimeType.ofAudio()) {
            this.a.L = false;
        } else {
            this.a.L = z;
        }
        return this;
    }

    public PictureSelectionModel isQuickCapture(boolean z) {
        this.a.j0 = z;
        return this;
    }

    public PictureSelectionModel isSelectZoomAnim(boolean z) {
        this.a.A0 = z;
        return this;
    }

    public PictureSelectionModel isSyncCover(boolean z) {
        this.a.m0 = z;
        return this;
    }

    public PictureSelectionModel isSyncWidthAndHeight(boolean z) {
        this.a.G0 = z;
        return this;
    }

    public PictureSelectionModel isUseSystemVideoPlayer(boolean z) {
        this.a.J0 = z;
        return this;
    }

    public PictureSelectionModel isVideoPauseResumePlay(boolean z) {
        this.a.F0 = z;
        return this;
    }

    public PictureSelectionModel isWebp(boolean z) {
        this.a.F = z;
        return this;
    }

    public PictureSelectionModel isWithSelectVideoImage(boolean z) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.P = selectorConfig.a == SelectMimeType.ofAll() && z;
        return this;
    }

    public PictureSelectionModel setAddBitmapWatermarkListener(OnBitmapWatermarkEventListener onBitmapWatermarkEventListener) {
        if (this.a.a != SelectMimeType.ofAudio()) {
            this.a.l1 = onBitmapWatermarkEventListener;
        }
        return this;
    }

    public PictureSelectionModel setAttachViewLifecycle(IBridgeViewLifecycle iBridgeViewLifecycle) {
        this.a.U0 = iBridgeViewLifecycle;
        return this;
    }

    public PictureSelectionModel setCameraImageFormat(String str) {
        this.a.d = str;
        return this;
    }

    public PictureSelectionModel setCameraImageFormatForQ(String str) {
        this.a.f = str;
        return this;
    }

    public PictureSelectionModel setCameraInterceptListener(OnCameraInterceptListener onCameraInterceptListener) {
        this.a.X0 = onCameraInterceptListener;
        return this;
    }

    public PictureSelectionModel setCameraVideoFormat(String str) {
        this.a.e = str;
        return this;
    }

    public PictureSelectionModel setCameraVideoFormatForQ(String str) {
        this.a.g = str;
        return this;
    }

    @Deprecated
    public PictureSelectionModel setCompressEngine(CompressEngine compressEngine) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.M0 = compressEngine;
        selectorConfig.t0 = true;
        return this;
    }

    @Deprecated
    public PictureSelectionModel setCropEngine(CropEngine cropEngine) {
        this.a.O0 = cropEngine;
        return this;
    }

    public PictureSelectionModel setCustomLoadingListener(OnCustomLoadingListener onCustomLoadingListener) {
        this.a.p1 = onCustomLoadingListener;
        return this;
    }

    public PictureSelectionModel setDefaultAlbumName(String str) {
        this.a.c0 = str;
        return this;
    }

    public PictureSelectionModel setDefaultLanguage(int i) {
        this.a.C = i;
        return this;
    }

    public PictureSelectionModel setEditMediaInterceptListener(OnMediaEditInterceptListener onMediaEditInterceptListener) {
        this.a.c1 = onMediaEditInterceptListener;
        return this;
    }

    @Deprecated
    public PictureSelectionModel setExtendLoaderEngine(ExtendLoaderEngine extendLoaderEngine) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.S0 = extendLoaderEngine;
        selectorConfig.u0 = true;
        return this;
    }

    public PictureSelectionModel setFilterMaxFileSize(long j) {
        if (j >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            this.a.x = j;
        } else {
            this.a.x = j * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return this;
    }

    public PictureSelectionModel setFilterMinFileSize(long j) {
        if (j >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            this.a.y = j;
        } else {
            this.a.y = j * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return this;
    }

    public PictureSelectionModel setFilterVideoMaxSecond(int i) {
        this.a.q = i * 1000;
        return this;
    }

    public PictureSelectionModel setFilterVideoMinSecond(int i) {
        this.a.r = i * 1000;
        return this;
    }

    public PictureSelectionModel setGridItemSelectAnimListener(OnGridItemSelectAnimListener onGridItemSelectAnimListener) {
        this.a.n1 = onGridItemSelectAnimListener;
        return this;
    }

    public PictureSelectionModel setImageEngine(ImageEngine imageEngine) {
        this.a.L0 = imageEngine;
        return this;
    }

    public PictureSelectionModel setImageSpanCount(int i) {
        this.a.w = i;
        return this;
    }

    public PictureSelectionModel setInjectLayoutResourceListener(OnInjectLayoutResourceListener onInjectLayoutResourceListener) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.r0 = onInjectLayoutResourceListener != null;
        selectorConfig.e1 = onInjectLayoutResourceListener;
        return this;
    }

    public PictureSelectionModel setLanguage(int i) {
        this.a.B = i;
        return this;
    }

    public PictureSelectionModel setLoaderFactoryEngine(IBridgeLoaderFactory iBridgeLoaderFactory) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.V0 = iBridgeLoaderFactory;
        selectorConfig.v0 = true;
        return this;
    }

    public PictureSelectionModel setMagicalEffectInterpolator(InterpolatorFactory interpolatorFactory) {
        this.a.W0 = interpolatorFactory;
        return this;
    }

    public PictureSelectionModel setMaxSelectNum(int i) {
        SelectorConfig selectorConfig = this.a;
        if (selectorConfig.j == 1) {
            i = 1;
        }
        selectorConfig.k = i;
        return this;
    }

    public PictureSelectionModel setMaxVideoSelectNum(int i) {
        SelectorConfig selectorConfig = this.a;
        if (selectorConfig.a == SelectMimeType.ofVideo()) {
            i = 0;
        }
        selectorConfig.m = i;
        return this;
    }

    public PictureSelectionModel setMinAudioSelectNum(int i) {
        this.a.o = i;
        return this;
    }

    public PictureSelectionModel setMinSelectNum(int i) {
        this.a.l = i;
        return this;
    }

    public PictureSelectionModel setMinVideoSelectNum(int i) {
        this.a.n = i;
        return this;
    }

    public PictureSelectionModel setOfAllCameraType(int i) {
        this.a.n0 = i;
        return this;
    }

    public PictureSelectionModel setOutputAudioDir(String str) {
        this.a.X = str;
        return this;
    }

    public PictureSelectionModel setOutputAudioFileName(String str) {
        this.a.V = str;
        return this;
    }

    public PictureSelectionModel setOutputCameraDir(String str) {
        this.a.W = str;
        return this;
    }

    public PictureSelectionModel setOutputCameraImageFileName(String str) {
        this.a.T = str;
        return this;
    }

    public PictureSelectionModel setOutputCameraVideoFileName(String str) {
        this.a.U = str;
        return this;
    }

    public PictureSelectionModel setPermissionDeniedListener(OnPermissionDeniedListener onPermissionDeniedListener) {
        this.a.i1 = onPermissionDeniedListener;
        return this;
    }

    public PictureSelectionModel setPermissionDescriptionListener(OnPermissionDescriptionListener onPermissionDescriptionListener) {
        this.a.h1 = onPermissionDescriptionListener;
        return this;
    }

    public PictureSelectionModel setPermissionsInterceptListener(OnPermissionsInterceptListener onPermissionsInterceptListener) {
        this.a.d1 = onPermissionsInterceptListener;
        return this;
    }

    public PictureSelectionModel setPreviewInterceptListener(OnPreviewInterceptListener onPreviewInterceptListener) {
        this.a.f1 = onPreviewInterceptListener;
        return this;
    }

    public PictureSelectionModel setQueryFilterListener(OnQueryFilterListener onQueryFilterListener) {
        this.a.k1 = onQueryFilterListener;
        return this;
    }

    public PictureSelectionModel setQueryOnlyMimeType(String... strArr) {
        if (strArr != null && strArr.length > 0) {
            this.a.Q.addAll(Arrays.asList(strArr));
        }
        return this;
    }

    public PictureSelectionModel setQuerySandboxDir(String str) {
        this.a.Y = str;
        return this;
    }

    public PictureSelectionModel setQuerySortOrder(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.b0 = str;
        }
        return this;
    }

    public PictureSelectionModel setRecordAudioInterceptListener(OnRecordAudioInterceptListener onRecordAudioInterceptListener) {
        this.a.j1 = onRecordAudioInterceptListener;
        return this;
    }

    public PictureSelectionModel setRecordVideoMaxSecond(int i) {
        this.a.u = i;
        return this;
    }

    public PictureSelectionModel setRecordVideoMinSecond(int i) {
        this.a.v = i;
        return this;
    }

    public PictureSelectionModel setRecyclerAnimationMode(int i) {
        this.a.h0 = i;
        return this;
    }

    public PictureSelectionModel setRequestedOrientation(int i) {
        this.a.h = i;
        return this;
    }

    @Deprecated
    public PictureSelectionModel setSandboxFileEngine(SandboxFileEngine sandboxFileEngine) {
        if (SdkVersionUtils.isQ()) {
            SelectorConfig selectorConfig = this.a;
            selectorConfig.Q0 = sandboxFileEngine;
            selectorConfig.w0 = true;
        } else {
            this.a.w0 = false;
        }
        return this;
    }

    public PictureSelectionModel setSelectAnimListener(OnSelectAnimListener onSelectAnimListener) {
        this.a.o1 = onSelectAnimListener;
        return this;
    }

    public PictureSelectionModel setSelectFilterListener(OnSelectFilterListener onSelectFilterListener) {
        this.a.g1 = onSelectFilterListener;
        return this;
    }

    public PictureSelectionModel setSelectLimitTipsListener(OnSelectLimitTipsListener onSelectLimitTipsListener) {
        this.a.Y0 = onSelectLimitTipsListener;
        return this;
    }

    public PictureSelectionModel setSelectMaxDurationSecond(int i) {
        this.a.s = i * 1000;
        return this;
    }

    public PictureSelectionModel setSelectMaxFileSize(long j) {
        if (j >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            this.a.z = j;
        } else {
            this.a.z = j * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return this;
    }

    public PictureSelectionModel setSelectMinDurationSecond(int i) {
        this.a.t = i * 1000;
        return this;
    }

    public PictureSelectionModel setSelectMinFileSize(long j) {
        if (j >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            this.a.A = j;
        } else {
            this.a.A = j * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return this;
    }

    public PictureSelectionModel setSelectedData(List<LocalMedia> list) {
        if (list == null) {
            return this;
        }
        SelectorConfig selectorConfig = this.a;
        if (selectorConfig.j == 1 && selectorConfig.c) {
            selectorConfig.r1.clear();
        } else {
            selectorConfig.addAllSelectResult(new ArrayList<>(list));
        }
        return this;
    }

    public PictureSelectionModel setSelectionMode(int i) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.j = i;
        selectorConfig.k = i != 1 ? selectorConfig.k : 1;
        return this;
    }

    public PictureSelectionModel setSelectorUIStyle(PictureSelectorStyle pictureSelectorStyle) {
        if (pictureSelectorStyle != null) {
            this.a.K0 = pictureSelectorStyle;
        }
        return this;
    }

    public PictureSelectionModel setSkipCropMimeType(String... strArr) {
        if (strArr != null && strArr.length > 0) {
            this.a.R.addAll(Arrays.asList(strArr));
        }
        return this;
    }

    public PictureSelectionModel setVideoPlayerEngine(VideoPlayerEngine videoPlayerEngine) {
        this.a.T0 = videoPlayerEngine;
        return this;
    }

    @Deprecated
    public PictureSelectionModel setVideoQuality(int i) {
        this.a.p = i;
        return this;
    }

    public PictureSelectionModel setVideoThumbnailListener(OnVideoThumbnailEventListener onVideoThumbnailEventListener) {
        if (this.a.a != SelectMimeType.ofAudio()) {
            this.a.m1 = onVideoThumbnailEventListener;
        }
        return this;
    }

    public PictureSelectionModel isPageStrategy(boolean z, int i) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.e0 = z;
        if (i < 10) {
            i = 60;
        }
        selectorConfig.d0 = i;
        return this;
    }

    public PictureSelectionModel setCropEngine(CropFileEngine cropFileEngine) {
        this.a.P0 = cropFileEngine;
        return this;
    }

    public PictureSelectionModel setCompressEngine(CompressFileEngine compressFileEngine) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.N0 = compressFileEngine;
        selectorConfig.t0 = true;
        return this;
    }

    @Deprecated
    public PictureSelectionModel isPageStrategy(boolean z, boolean z2) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.e0 = z;
        selectorConfig.f0 = z2;
        return this;
    }

    public PictureSelectionModel setSandboxFileEngine(UriToFileTransformEngine uriToFileTransformEngine) {
        if (SdkVersionUtils.isQ()) {
            SelectorConfig selectorConfig = this.a;
            selectorConfig.R0 = uriToFileTransformEngine;
            selectorConfig.w0 = true;
        } else {
            this.a.w0 = false;
        }
        return this;
    }

    @Deprecated
    public PictureSelectionModel isPageStrategy(boolean z, int i, boolean z2) {
        SelectorConfig selectorConfig = this.a;
        selectorConfig.e0 = z;
        if (i < 10) {
            i = 60;
        }
        selectorConfig.d0 = i;
        selectorConfig.f0 = z2;
        return this;
    }

    public void forResult(int i) {
        if (DoubleUtils.isFastDoubleClick()) {
            return;
        }
        Activity activity = this.b.getActivity();
        if (activity != null) {
            SelectorConfig selectorConfig = this.a;
            selectorConfig.q0 = false;
            selectorConfig.s0 = true;
            if (selectorConfig.L0 == null && selectorConfig.a != SelectMimeType.ofAudio()) {
                throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
            }
            Intent intent = new Intent(activity, (Class<?>) PictureSelectorSupporterActivity.class);
            Fragment fragment = this.b.getFragment();
            if (fragment != null) {
                fragment.startActivityForResult(intent, i);
            } else {
                activity.startActivityForResult(intent, i);
            }
            activity.overridePendingTransition(this.a.K0.getWindowAnimationStyle().a, R.anim.ps_anim_fade_in);
            return;
        }
        throw new NullPointerException("Activity cannot be null");
    }

    public void forResult(ActivityResultLauncher<Intent> activityResultLauncher) {
        if (DoubleUtils.isFastDoubleClick()) {
            return;
        }
        Activity activity = this.b.getActivity();
        if (activity == null) {
            throw new NullPointerException("Activity cannot be null");
        }
        if (activityResultLauncher != null) {
            SelectorConfig selectorConfig = this.a;
            selectorConfig.q0 = false;
            selectorConfig.s0 = true;
            if (selectorConfig.L0 == null && selectorConfig.a != SelectMimeType.ofAudio()) {
                throw new NullPointerException("imageEngine is null,Please implement ImageEngine");
            }
            activityResultLauncher.launch(new Intent(activity, (Class<?>) PictureSelectorSupporterActivity.class));
            activity.overridePendingTransition(this.a.K0.getWindowAnimationStyle().a, R.anim.ps_anim_fade_in);
            return;
        }
        throw new NullPointerException("ActivityResultLauncher cannot be null");
    }
}
