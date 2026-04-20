package com.king.camera.scan;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.core.ResolutionInfo;
import androidx.camera.core.ZoomState;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.common.util.concurrent.ListenableFuture;
import com.king.camera.scan.AnalyzeResult;
import com.king.camera.scan.CameraScan;
import com.king.camera.scan.analyze.Analyzer;
import com.king.camera.scan.config.CameraConfig;
import com.king.camera.scan.config.CameraConfigFactory;
import com.king.camera.scan.internal.ZoomGestureDetector;
import com.king.camera.scan.manager.AmbientLightManager;
import com.king.camera.scan.manager.BeepManager;
import com.king.logx.LogX;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class BaseCameraScan<T> extends CameraScan<T> {
    public final Context d;
    public final LifecycleOwner e;
    public final PreviewView f;
    public ExecutorService g;
    public ZoomGestureDetector h;
    public ListenableFuture i;
    public Camera j;
    public CameraConfig k;
    public Analyzer l;
    public volatile boolean m;
    public volatile boolean n;
    public volatile boolean o;
    public View p;
    public MutableLiveData q;
    public CameraScan.OnScanResultCallback r;
    public Analyzer.OnAnalyzeListener s;
    public BeepManager t;
    public AmbientLightManager u;
    public long v;
    public boolean w;
    public float x;
    public float y;

    public BaseCameraScan(@NonNull ComponentActivity componentActivity, @NonNull PreviewView previewView) {
        this(componentActivity, componentActivity, previewView);
    }

    private float distance(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    @Nullable
    private ZoomState getZoomState() {
        Camera camera = this.j;
        if (camera != null) {
            return camera.getCameraInfo().getZoomState().getValue();
        }
        return null;
    }

    private synchronized void handleAnalyzeResult(AnalyzeResult<T> analyzeResult) {
        try {
            if (!this.o && this.m) {
                this.o = true;
                if (this.n) {
                    this.m = false;
                }
                BeepManager beepManager = this.t;
                if (beepManager != null) {
                    beepManager.playBeepSoundAndVibrate();
                }
                CameraScan.OnScanResultCallback onScanResultCallback = this.r;
                if (onScanResultCallback != null) {
                    onScanResultCallback.onScanResultCallback(analyzeResult);
                }
                this.o = false;
            }
        } finally {
        }
    }

    private void handlePreviewViewClickTap(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.w = true;
                this.x = motionEvent.getX();
                this.y = motionEvent.getY();
                this.v = System.currentTimeMillis();
                return;
            }
            if (action != 1) {
                if (action != 2) {
                    return;
                }
                this.w = distance(this.x, this.y, motionEvent.getX(), motionEvent.getY()) < 20.0f;
            } else {
                if (!this.w || this.v + 150 <= System.currentTimeMillis()) {
                    return;
                }
                startFocusAndMetering(motionEvent.getX(), motionEvent.getY());
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initData() {
        this.g = Executors.newSingleThreadExecutor();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.q = mutableLiveData;
        mutableLiveData.observe(this.e, new Observer() { // from class: com.realsil.sdk.bbpro.d4.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.a.lambda$initData$0((AnalyzeResult) obj);
            }
        });
        this.s = new Analyzer.OnAnalyzeListener<T>() { // from class: com.king.camera.scan.BaseCameraScan.1
            @Override // com.king.camera.scan.analyze.Analyzer.OnAnalyzeListener
            public void onFailure(@Nullable Exception exc) {
                BaseCameraScan.this.q.postValue(null);
            }

            @Override // com.king.camera.scan.analyze.Analyzer.OnAnalyzeListener
            public void onSuccess(@NonNull AnalyzeResult<T> analyzeResult) {
                BaseCameraScan.this.q.postValue(analyzeResult);
            }
        };
        this.h = new ZoomGestureDetector(this.d, new ZoomGestureDetector.OnZoomGestureListener() { // from class: com.realsil.sdk.bbpro.d4.c
            @Override // com.king.camera.scan.internal.ZoomGestureDetector.OnZoomGestureListener
            public final boolean onZoomEvent(ZoomGestureDetector.ZoomEvent zoomEvent) {
                return this.a.lambda$initData$1(zoomEvent);
            }
        });
        this.f.setOnTouchListener(new View.OnTouchListener() { // from class: com.realsil.sdk.bbpro.d4.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.lambda$initData$2(view, motionEvent);
            }
        });
        this.t = new BeepManager(this.d.getApplicationContext());
        AmbientLightManager ambientLightManager = new AmbientLightManager(this.d.getApplicationContext());
        this.u = ambientLightManager;
        ambientLightManager.register();
        this.u.setOnLightSensorEventListener(new AmbientLightManager.OnLightSensorEventListener() { // from class: com.realsil.sdk.bbpro.d4.e
            @Override // com.king.camera.scan.manager.AmbientLightManager.OnLightSensorEventListener
            public final void onSensorChanged(boolean z, float f) {
                this.a.lambda$initData$3(z, f);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$0(AnalyzeResult analyzeResult) {
        if (analyzeResult != null) {
            handleAnalyzeResult(analyzeResult);
            return;
        }
        CameraScan.OnScanResultCallback onScanResultCallback = this.r;
        if (onScanResultCallback != null) {
            onScanResultCallback.onScanResultFailure();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initData$1(ZoomGestureDetector.ZoomEvent zoomEvent) {
        if (!(zoomEvent instanceof ZoomGestureDetector.ZoomEvent.Move)) {
            return true;
        }
        float incrementalScaleFactor = ((ZoomGestureDetector.ZoomEvent.Move) zoomEvent).getIncrementalScaleFactor();
        ZoomState zoomState = getZoomState();
        if (zoomState == null) {
            return true;
        }
        zoomTo(zoomState.getZoomRatio() * incrementalScaleFactor);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initData$2(View view, MotionEvent motionEvent) {
        handlePreviewViewClickTap(motionEvent);
        if (isNeedTouchZoom()) {
            return this.h.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$3(boolean z, float f) {
        View view = this.p;
        if (view != null) {
            if (z) {
                if (view.getVisibility() != 0) {
                    this.p.setVisibility(0);
                    this.p.setSelected(isTorchEnabled());
                    return;
                }
                return;
            }
            if (view.getVisibility() != 0 || isTorchEnabled()) {
                return;
            }
            this.p.setVisibility(4);
            this.p.setSelected(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startCamera$4(ImageProxy imageProxy) {
        Analyzer analyzer;
        if (this.m && !this.o && (analyzer = this.l) != null) {
            analyzer.analyze(imageProxy, this.s);
        }
        imageProxy.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$startCamera$5() {
        try {
            CameraSelector cameraSelectorOptions = this.k.options(new CameraSelector.Builder());
            Preview previewOptions = this.k.options(new Preview.Builder());
            previewOptions.setSurfaceProvider(this.f.getSurfaceProvider());
            ImageAnalysis imageAnalysisOptions = this.k.options(new ImageAnalysis.Builder().setOutputImageFormat(1).setBackpressureStrategy(0));
            imageAnalysisOptions.setAnalyzer(this.g, new ImageAnalysis.Analyzer() { // from class: com.realsil.sdk.bbpro.d4.f
                @Override // androidx.camera.core.ImageAnalysis.Analyzer
                public final void analyze(ImageProxy imageProxy) {
                    this.a.lambda$startCamera$4(imageProxy);
                }
            });
            if (this.j != null) {
                ((ProcessCameraProvider) this.i.get()).unbindAll();
            }
            this.j = ((ProcessCameraProvider) this.i.get()).bindToLifecycle(this.e, cameraSelectorOptions, previewOptions, imageAnalysisOptions);
            ResolutionInfo resolutionInfo = previewOptions.getResolutionInfo();
            if (resolutionInfo != null) {
                LogX.d("Preview resolution: " + resolutionInfo.getResolution(), new Object[0]);
            }
            ResolutionInfo resolutionInfo2 = imageAnalysisOptions.getResolutionInfo();
            if (resolutionInfo2 != null) {
                LogX.d("ImageAnalysis resolution: " + resolutionInfo2.getResolution(), new Object[0]);
            }
        } catch (Exception e) {
            LogX.e(e);
        }
    }

    private void startFocusAndMetering(float f, float f2) {
        if (this.j != null) {
            FocusMeteringAction focusMeteringActionBuild = new FocusMeteringAction.Builder(this.f.getMeteringPointFactory().createPoint(f, f2)).build();
            if (this.j.getCameraInfo().isFocusMeteringSupported(focusMeteringActionBuild)) {
                this.j.getCameraControl().startFocusAndMetering(focusMeteringActionBuild);
                LogX.d("startFocusAndMetering: %f, %f", Float.valueOf(f), Float.valueOf(f2));
            }
        }
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> bindFlashlightView(@Nullable View view) {
        this.p = view;
        AmbientLightManager ambientLightManager = this.u;
        if (ambientLightManager != null) {
            ambientLightManager.setLightSensorEnabled(view != null);
        }
        return this;
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public void enableTorch(boolean z) {
        if (this.j == null || !hasFlashUnit()) {
            return;
        }
        this.j.getCameraControl().enableTorch(z);
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICamera
    @Nullable
    public Camera getCamera() {
        return this.j;
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public boolean hasFlashUnit() {
        Camera camera = this.j;
        return camera != null ? camera.getCameraInfo().hasFlashUnit() : this.d.getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public boolean isTorchEnabled() {
        Integer value;
        Camera camera = this.j;
        return (camera == null || (value = camera.getCameraInfo().getTorchState().getValue()) == null || value.intValue() != 1) ? false : true;
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public void lineZoomIn() {
        ZoomState zoomState = getZoomState();
        if (zoomState != null) {
            float linearZoom = zoomState.getLinearZoom() + 0.1f;
            if (linearZoom <= 1.0f) {
                this.j.getCameraControl().setLinearZoom(linearZoom);
            }
        }
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public void lineZoomOut() {
        ZoomState zoomState = getZoomState();
        if (zoomState != null) {
            float linearZoom = zoomState.getLinearZoom() - 0.1f;
            if (linearZoom >= 0.0f) {
                this.j.getCameraControl().setLinearZoom(linearZoom);
            }
        }
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public void lineZoomTo(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        Camera camera = this.j;
        if (camera != null) {
            camera.getCameraControl().setLinearZoom(f);
        }
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICamera
    public void release() {
        this.m = false;
        this.p = null;
        AmbientLightManager ambientLightManager = this.u;
        if (ambientLightManager != null) {
            ambientLightManager.unregister();
        }
        BeepManager beepManager = this.t;
        if (beepManager != null) {
            beepManager.close();
        }
        ExecutorService executorService = this.g;
        if (executorService != null) {
            executorService.shutdown();
        }
        stopCamera();
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setAnalyzeImage(boolean z) {
        this.m = z;
        return this;
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setAnalyzer(Analyzer<T> analyzer) {
        this.l = analyzer;
        return this;
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setAutoStopAnalyze(boolean z) {
        this.n = z;
        return this;
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setBrightLightLux(float f) {
        AmbientLightManager ambientLightManager = this.u;
        if (ambientLightManager != null) {
            ambientLightManager.setBrightLightLux(f);
        }
        return this;
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setCameraConfig(CameraConfig cameraConfig) {
        if (cameraConfig != null) {
            this.k = cameraConfig;
        }
        return this;
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setDarkLightLux(float f) {
        AmbientLightManager ambientLightManager = this.u;
        if (ambientLightManager != null) {
            ambientLightManager.setDarkLightLux(f);
        }
        return this;
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setOnScanResultCallback(CameraScan.OnScanResultCallback<T> onScanResultCallback) {
        this.r = onScanResultCallback;
        return this;
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setPlayBeep(boolean z) {
        BeepManager beepManager = this.t;
        if (beepManager != null) {
            beepManager.setPlayBeep(z);
        }
        return this;
    }

    @Override // com.king.camera.scan.CameraScan
    public CameraScan<T> setVibrate(boolean z) {
        BeepManager beepManager = this.t;
        if (beepManager != null) {
            beepManager.setVibrate(z);
        }
        return this;
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICamera
    public void startCamera() {
        if (this.k == null) {
            this.k = CameraConfigFactory.createDefaultCameraConfig(this.d, -1);
        }
        ListenableFuture<ProcessCameraProvider> processCameraProvider = ProcessCameraProvider.getInstance(this.d);
        this.i = processCameraProvider;
        processCameraProvider.addListener(new Runnable() { // from class: com.realsil.sdk.bbpro.d4.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startCamera$5();
            }
        }, ContextCompat.getMainExecutor(this.d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICamera
    public void stopCamera() {
        ListenableFuture listenableFuture = this.i;
        if (listenableFuture != null) {
            try {
                ((ProcessCameraProvider) listenableFuture.get()).unbindAll();
            } catch (Exception e) {
                LogX.e(e);
            }
        }
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public void zoomIn() {
        ZoomState zoomState = getZoomState();
        if (zoomState != null) {
            float zoomRatio = zoomState.getZoomRatio() + 0.1f;
            if (zoomRatio <= zoomState.getMaxZoomRatio()) {
                this.j.getCameraControl().setZoomRatio(zoomRatio);
            }
        }
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public void zoomOut() {
        ZoomState zoomState = getZoomState();
        if (zoomState != null) {
            float zoomRatio = zoomState.getZoomRatio() - 0.1f;
            if (zoomRatio >= zoomState.getMinZoomRatio()) {
                this.j.getCameraControl().setZoomRatio(zoomRatio);
            }
        }
    }

    @Override // com.king.camera.scan.CameraScan, com.king.camera.scan.ICameraControl
    public void zoomTo(float f) {
        ZoomState zoomState = getZoomState();
        if (zoomState != null) {
            float maxZoomRatio = zoomState.getMaxZoomRatio();
            this.j.getCameraControl().setZoomRatio(Math.max(Math.min(f, maxZoomRatio), zoomState.getMinZoomRatio()));
        }
    }

    public BaseCameraScan(@NonNull Fragment fragment, @NonNull PreviewView previewView) {
        this(fragment.requireContext(), fragment.getViewLifecycleOwner(), previewView);
    }

    public BaseCameraScan(@NonNull Context context, @NonNull LifecycleOwner lifecycleOwner, @NonNull PreviewView previewView) {
        this.m = true;
        this.n = true;
        this.d = context;
        this.e = lifecycleOwner;
        this.f = previewView;
        initData();
    }
}
