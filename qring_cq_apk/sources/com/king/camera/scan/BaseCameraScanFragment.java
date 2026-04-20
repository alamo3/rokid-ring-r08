package com.king.camera.scan;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.Fragment;
import com.king.camera.scan.CameraScan;
import com.king.camera.scan.analyze.Analyzer;
import com.king.camera.scan.util.PermissionUtils;
import com.king.logx.LogX;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseCameraScanFragment<T> extends Fragment implements CameraScan.OnScanResultCallback<T> {
    public View a;
    public PreviewView b;
    public View c;
    public CameraScan d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$0(View view) {
        onClickFlashlight();
    }

    private void releaseCamera() {
        CameraScan cameraScan = this.d;
        if (cameraScan != null) {
            cameraScan.release();
        }
    }

    @Nullable
    public abstract Analyzer<T> createAnalyzer();

    @NonNull
    public CameraScan<T> createCameraScan(PreviewView previewView) {
        return new BaseCameraScan(this, previewView);
    }

    @NonNull
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(getLayoutId(), viewGroup, false);
    }

    public CameraScan<T> getCameraScan() {
        return this.d;
    }

    public int getFlashlightId() {
        return R.id.ivFlashlight;
    }

    public int getLayoutId() {
        return R.layout.camera_scan;
    }

    public int getPreviewViewId() {
        return R.id.previewView;
    }

    public View getRootView() {
        return this.a;
    }

    public void initCameraScan(@NonNull CameraScan<T> cameraScan) {
        cameraScan.setAnalyzer(createAnalyzer()).bindFlashlightView(this.c).setOnScanResultCallback(this);
    }

    public void initUI() {
        this.b = (PreviewView) this.a.findViewById(getPreviewViewId());
        int flashlightId = getFlashlightId();
        if (flashlightId != -1 && flashlightId != 0) {
            View viewFindViewById = this.a.findViewById(flashlightId);
            this.c = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d4.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.lambda$initUI$0(view);
                    }
                });
            }
        }
        CameraScan<T> cameraScanCreateCameraScan = createCameraScan(this.b);
        this.d = cameraScanCreateCameraScan;
        initCameraScan(cameraScanCreateCameraScan);
        startCamera();
    }

    public boolean isContentView() {
        return true;
    }

    public void onClickFlashlight() {
        toggleTorchState();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (isContentView()) {
            this.a = createRootView(layoutInflater, viewGroup);
        }
        return this.a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        releaseCamera();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 134) {
            requestCameraPermissionResult(strArr, iArr);
        }
    }

    @Override // com.king.camera.scan.CameraScan.OnScanResultCallback
    public abstract /* synthetic */ void onScanResultCallback(@NonNull AnalyzeResult analyzeResult);

    @Override // com.king.camera.scan.CameraScan.OnScanResultCallback
    public /* bridge */ /* synthetic */ void onScanResultFailure() {
        super.onScanResultFailure();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initUI();
    }

    public void requestCameraPermissionResult(@NonNull String[] strArr, @NonNull int[] iArr) {
        if (PermissionUtils.requestPermissionsResult("android.permission.CAMERA", strArr, iArr)) {
            startCamera();
        } else {
            requireActivity().finish();
        }
    }

    public void startCamera() {
        if (this.d != null) {
            if (PermissionUtils.checkPermission(requireContext(), "android.permission.CAMERA")) {
                this.d.startCamera();
            } else {
                LogX.d("Camera permission not granted, requesting permission.", new Object[0]);
                PermissionUtils.requestPermission(this, "android.permission.CAMERA", GattError.GATT_CMD_STARTED);
            }
        }
    }

    public void toggleTorchState() {
        if (getCameraScan() != null) {
            boolean zIsTorchEnabled = getCameraScan().isTorchEnabled();
            getCameraScan().enableTorch(!zIsTorchEnabled);
            View view = this.c;
            if (view != null) {
                view.setSelected(!zIsTorchEnabled);
            }
        }
    }
}
