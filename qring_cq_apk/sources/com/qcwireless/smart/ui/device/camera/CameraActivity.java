package com.qcwireless.smart.ui.device.camera;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.CameraReq;
import com.oudmon.ble.base.communication.responseImpl.InnerCameraNotifyListener;
import com.oudmon.ble.base.communication.rsp.CameraNotifyRsp;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.lifecycle.QcLifeCycle;
import com.qcwireless.smart.base.utils.ClickUtilsKt;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityCameraBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import com.qcwireless.smart.ui.device.camera.Camera;
import com.qcwireless.smart.ui.device.camera.CameraActivity;
import com.qcwireless.smart.ui.plate.util.ImageUtils;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import io.fotoapparat.Fotoapparat;
import io.fotoapparat.capability.Capabilities;
import io.fotoapparat.characteristic.LensPosition;
import io.fotoapparat.configuration.CameraConfiguration;
import io.fotoapparat.configuration.UpdateConfiguration;
import io.fotoapparat.exception.camera.CameraException;
import io.fotoapparat.log.Logger;
import io.fotoapparat.log.LoggersKt;
import io.fotoapparat.parameter.Zoom;
import io.fotoapparat.result.BitmapPhoto;
import io.fotoapparat.result.PhotoResult;
import io.fotoapparat.result.transformer.ResolutionTransformersKt;
import io.fotoapparat.selector.FlashSelectorsKt;
import io.fotoapparat.selector.LensPositionSelectorsKt;
import io.fotoapparat.selector.SelectorsKt;
import io.fotoapparat.view.CameraView;
import io.fotoapparat.view.FocusView;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J!\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J/\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0014¢\u0006\u0004\b \u0010\u0003R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\u00060)R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00102R\u0016\u0010@\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/qcwireless/smart/ui/device/camera/CameraActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "takePicture", "changeCamera", "Lkotlin/Function2;", "Landroid/widget/CompoundButton;", "", "toggleFlash", "()Lkotlin/jvm/functions/Function2;", "adjustViewsVisibility", "synCameraState", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onStart", "onPause", "onStop", "onResume", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityCameraBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityCameraBinding;", "binding", "Ljava/util/Timer;", "b", "Ljava/util/Timer;", "timer", "Lcom/qcwireless/smart/ui/device/camera/CameraActivity$MyCameraListener;", "c", "Lcom/qcwireless/smart/ui/device/camera/CameraActivity$MyCameraListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/qcwireless/smart/ui/device/camera/PermissionsDelegate;", "d", "Lcom/qcwireless/smart/ui/device/camera/PermissionsDelegate;", "permissionsDelegate", "e", "Z", "permissionsGranted", "Lcom/qcwireless/smart/ui/device/camera/Camera;", "f", "Lcom/qcwireless/smart/ui/device/camera/Camera;", "activeCamera", "Lio/fotoapparat/Fotoapparat;", "g", "Lio/fotoapparat/Fotoapparat;", "fotoapparat", "h", "showToast", "i", "Ljava/lang/String;", "imageFilePath", "MyCameraListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CameraActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityCameraBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Timer timer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MyCameraListener listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean permissionsGranted;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Fotoapparat fotoapparat;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String imageFilePath;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PermissionsDelegate permissionsDelegate = new PermissionsDelegate(this);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Camera activeCamera = Camera.Back.c;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean showToast = true;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/device/camera/CameraActivity$MyCameraListener;", "Lcom/oudmon/ble/base/communication/responseImpl/InnerCameraNotifyListener;", "(Lcom/qcwireless/smart/ui/device/camera/CameraActivity;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/CameraNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyCameraListener extends InnerCameraNotifyListener {
        public MyCameraListener() {
            super(CameraActivity.this);
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.InnerCameraNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable CameraNotifyRsp resultEntity) {
            super.onDataResponse(resultEntity);
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0) {
                Log.i("CameraActivity", "onDataResponse: getAction=" + resultEntity.getAction());
                int action = resultEntity.getAction();
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                    CameraActivity.this.finish();
                    return;
                }
                ActivityCameraBinding activityCameraBinding = null;
                if (ClickUtilsKt.isNotFastClick()) {
                    ActivityCameraBinding activityCameraBinding2 = CameraActivity.this.binding;
                    if (activityCameraBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityCameraBinding = activityCameraBinding2;
                    }
                    activityCameraBinding.g.performClick();
                    return;
                }
                if (CameraActivity.this.showToast) {
                    CameraActivity.this.showToast = false;
                    String string = CameraActivity.this.getString(R.string.qc_text_78);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            }
        }
    }

    private final void adjustViewsVisibility() {
        Fotoapparat fotoapparat = this.fotoapparat;
        Fotoapparat fotoapparat2 = null;
        if (fotoapparat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fotoapparat");
            fotoapparat = null;
        }
        fotoapparat.getCapabilities().whenAvailable(new Function1<Capabilities, Unit>() { // from class: com.qcwireless.smart.ui.device.camera.CameraActivity.adjustViewsVisibility.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Capabilities capabilities) {
                invoke2(capabilities);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Capabilities capabilities) {
                if (capabilities != null) {
                    Zoom zoom = capabilities.getZoom();
                    if ((zoom instanceof Zoom.VariableZoom ? (Zoom.VariableZoom) zoom : null) != null) {
                        return;
                    }
                }
                Log.e("Fotoapparat Example", "Couldn't obtain capabilities.");
            }
        });
        ActivityCameraBinding activityCameraBinding = this.binding;
        if (activityCameraBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCameraBinding = null;
        }
        ImageView imageView = activityCameraBinding.f;
        Fotoapparat fotoapparat3 = this.fotoapparat;
        if (fotoapparat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fotoapparat");
        } else {
            fotoapparat2 = fotoapparat3;
        }
        imageView.setVisibility(fotoapparat2.isAvailable(LensPositionSelectorsKt.front()) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeCamera() {
        Camera camera = this.activeCamera;
        Camera camera2 = Camera.Front.c;
        if (Intrinsics.areEqual(camera, camera2)) {
            camera2 = Camera.Back.c;
        } else if (!Intrinsics.areEqual(camera, Camera.Back.c)) {
            throw new NoWhenBranchMatchedException();
        }
        this.activeCamera = camera2;
        Fotoapparat fotoapparat = this.fotoapparat;
        if (fotoapparat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fotoapparat");
            fotoapparat = null;
        }
        fotoapparat.switchTo(this.activeCamera.getLensPosition(), this.activeCamera.getConfiguration());
        adjustViewsVisibility();
        Log.i("Fotoapparat Example", "New camera position: " + (this.activeCamera instanceof Camera.Back ? "back" : "front"));
    }

    private final void synCameraState() {
        if (this.timer == null) {
            Timer timer = new Timer();
            this.timer = timer;
            Intrinsics.checkNotNull(timer);
            timer.scheduleAtFixedRate(new TimerTask() { // from class: com.qcwireless.smart.ui.device.camera.CameraActivity.synCameraState.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<C06841, Unit>() { // from class: com.qcwireless.smart.ui.device.camera.CameraActivity$synCameraState$1$run$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CameraActivity.C06841 c06841) {
                            invoke2(c06841);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull CameraActivity.C06841 ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            CommandHandle.getInstance().executeReqCmdNoCallback(new CameraReq((byte) 5));
                        }
                    });
                }
            }, 0L, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void takePicture() {
        File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_DCIM);
        String str = System.currentTimeMillis() + ".jpg";
        Intrinsics.checkNotNull(externalFilesDir);
        this.imageFilePath = externalFilesDir.getPath() + "/" + str;
        Fotoapparat fotoapparat = this.fotoapparat;
        String str2 = null;
        if (fotoapparat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fotoapparat");
            fotoapparat = null;
        }
        PhotoResult photoResultTakePicture = fotoapparat.autoFocus().takePicture();
        String str3 = this.imageFilePath;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageFilePath");
        } else {
            str2 = str3;
        }
        photoResultTakePicture.saveToFile(new File(str2));
        photoResultTakePicture.toBitmap(ResolutionTransformersKt.scaled(0.25f)).whenAvailable(new Function1<BitmapPhoto, Unit>() { // from class: com.qcwireless.smart.ui.device.camera.CameraActivity.takePicture.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BitmapPhoto bitmapPhoto) {
                invoke2(bitmapPhoto);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable final BitmapPhoto bitmapPhoto) {
                if (bitmapPhoto == null) {
                    Log.e("Fotoapparat Example", "Couldn't capture photo.");
                    return;
                }
                CameraActivity cameraActivity = CameraActivity.this;
                try {
                    ActivityCameraBinding activityCameraBinding = cameraActivity.binding;
                    if (activityCameraBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityCameraBinding = null;
                    }
                    ImageView imagePre = activityCameraBinding.e;
                    Intrinsics.checkNotNullExpressionValue(imagePre, "imagePre");
                    float f = -bitmapPhoto.rotationDegrees;
                    if (Intrinsics.areEqual(cameraActivity.activeCamera, Camera.Front.c)) {
                        Bitmap bitmapScaleBitmap = ImageUtils.scaleBitmap(bitmapPhoto.bitmap, 0.5f);
                        Matrix matrix = new Matrix();
                        matrix.postRotate(f);
                        matrix.postScale(-1.0f, 1.0f);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapScaleBitmap, 0, 0, bitmapScaleBitmap.getWidth(), bitmapScaleBitmap.getHeight(), matrix, true);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                        Glide.with(QCApplication.INSTANCE.getCONTEXT()).load(bitmapCreateBitmap).fitCenter().into(imagePre);
                    } else {
                        Glide.with(QCApplication.INSTANCE.getCONTEXT()).load(ImageUtils.scaleBitmap(bitmapPhoto.bitmap, 0.5f)).fitCenter().into(imagePre);
                        imagePre.setRotation(-bitmapPhoto.rotationDegrees);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                ThreadExtKt.ktxRunOnBgSingle(cameraActivity, new Function1<CameraActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.camera.CameraActivity$takePicture$1$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CameraActivity cameraActivity2) {
                        invoke2(cameraActivity2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull CameraActivity ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        try {
                            if (ktxRunOnBgSingle.imageFilePath != null) {
                                float f2 = -bitmapPhoto.rotationDegrees;
                                String str4 = null;
                                if (!Intrinsics.areEqual(ktxRunOnBgSingle.activeCamera, Camera.Front.c)) {
                                    String str5 = ktxRunOnBgSingle.imageFilePath;
                                    if (str5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("imageFilePath");
                                    } else {
                                        str4 = str5;
                                    }
                                    Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str4);
                                    Intrinsics.checkNotNullExpressionValue(bitmapDecodeFile, "decodeFile(...)");
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(f2);
                                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix2, true);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
                                    com.blankj.utilcode.util.ImageUtils.save2Album(bitmapCreateBitmap2, Bitmap.CompressFormat.JPEG);
                                    return;
                                }
                                String str6 = ktxRunOnBgSingle.imageFilePath;
                                if (str6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("imageFilePath");
                                } else {
                                    str4 = str6;
                                }
                                Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(str4);
                                Intrinsics.checkNotNullExpressionValue(bitmapDecodeFile2, "decodeFile(...)");
                                Matrix matrix3 = new Matrix();
                                matrix3.postRotate(f2);
                                matrix3.postScale(-1.0f, 1.0f);
                                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmapDecodeFile2, 0, 0, bitmapDecodeFile2.getWidth(), bitmapDecodeFile2.getHeight(), matrix3, true);
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap3, "createBitmap(...)");
                                com.blankj.utilcode.util.ImageUtils.save2Album(bitmapCreateBitmap3, Bitmap.CompressFormat.JPEG);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                });
            }
        });
    }

    private final Function2<CompoundButton, Boolean, Unit> toggleFlash() {
        return new Function2<CompoundButton, Boolean, Unit>() { // from class: com.qcwireless.smart.ui.device.camera.CameraActivity.toggleFlash.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(CompoundButton compoundButton, Boolean bool) {
                invoke(compoundButton, bool.booleanValue());
                return Unit.a;
            }

            public final void invoke(@NotNull CompoundButton compoundButton, boolean z) {
                Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
                Fotoapparat fotoapparat = CameraActivity.this.fotoapparat;
                if (fotoapparat == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fotoapparat");
                    fotoapparat = null;
                }
                fotoapparat.updateConfiguration(new UpdateConfiguration(z ? SelectorsKt.firstAvailable(FlashSelectorsKt.torch(), FlashSelectorsKt.off()) : FlashSelectorsKt.off(), null, null, null, null, null, null, null, null, null, 1022, null));
                Log.i("Fotoapparat Example", "Flash is now " + (z ? "on" : "off"));
            }
        };
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCameraBinding activityCameraBindingInflate = ActivityCameraBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityCameraBindingInflate, "inflate(...)");
        this.binding = activityCameraBindingInflate;
        if (activityCameraBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCameraBindingInflate = null;
        }
        ConstraintLayout root = activityCameraBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Timer timer = this.timer;
        if (timer != null) {
            Intrinsics.checkNotNull(timer);
            timer.cancel();
        }
        CommandHandle.getInstance().executeReqCmdNoCallback(new CameraReq((byte) 6));
        BleOperateManager.getInstance().removeOutCameraListener();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        XLog.i(Boolean.valueOf(QcLifeCycle.INSTANCE.isForeground()));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (this.permissionsDelegate.resultGranted(requestCode, permissions, grantResults)) {
            this.permissionsGranted = true;
            Fotoapparat fotoapparat = this.fotoapparat;
            ActivityCameraBinding activityCameraBinding = null;
            if (fotoapparat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fotoapparat");
                fotoapparat = null;
            }
            fotoapparat.start();
            adjustViewsVisibility();
            ActivityCameraBinding activityCameraBinding2 = this.binding;
            if (activityCameraBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCameraBinding = activityCameraBinding2;
            }
            activityCameraBinding.c.setVisibility(0);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        new NotificationUtils(QJavaApplication.getInstance().getApplication()).cancelNotification();
        boolean zHasCameraPermission = this.permissionsDelegate.hasCameraPermission();
        this.permissionsGranted = zHasCameraPermission;
        if (!zHasCameraPermission) {
            String string = getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            finish();
        }
        if (BleOperateManager.getInstance().isConnected()) {
            synCameraState();
        } else {
            finish();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.permissionsGranted) {
            Fotoapparat fotoapparat = this.fotoapparat;
            if (fotoapparat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fotoapparat");
                fotoapparat = null;
            }
            fotoapparat.start();
            adjustViewsVisibility();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.permissionsGranted) {
            Fotoapparat fotoapparat = this.fotoapparat;
            if (fotoapparat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fotoapparat");
                fotoapparat = null;
            }
            fotoapparat.stop();
        }
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        MyCameraListener myCameraListener;
        super.setupViews();
        boolean zHasCameraPermission = this.permissionsDelegate.hasCameraPermission();
        this.permissionsGranted = zHasCameraPermission;
        if (zHasCameraPermission) {
            ActivityCameraBinding activityCameraBinding = this.binding;
            if (activityCameraBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCameraBinding = null;
            }
            activityCameraBinding.c.setVisibility(0);
        } else {
            this.permissionsDelegate.requestCameraPermission();
        }
        ActivityCameraBinding activityCameraBinding2 = this.binding;
        if (activityCameraBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCameraBinding2 = null;
        }
        CameraView cameraView = activityCameraBinding2.c;
        ActivityCameraBinding activityCameraBinding3 = this.binding;
        if (activityCameraBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCameraBinding3 = null;
        }
        FocusView focusView = activityCameraBinding3.d;
        Logger loggerLogcat = LoggersKt.logcat();
        Function1<Iterable<? extends LensPosition>, LensPosition> lensPosition = this.activeCamera.getLensPosition();
        CameraConfiguration configuration = this.activeCamera.getConfiguration();
        Intrinsics.checkNotNull(cameraView);
        this.fotoapparat = new Fotoapparat(this, cameraView, focusView, lensPosition, null, configuration, new Function1<CameraException, Unit>() { // from class: com.qcwireless.smart.ui.device.camera.CameraActivity.setupViews.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CameraException cameraException) {
                invoke2(cameraException);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CameraException it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Log.e("Fotoapparat Example", "Camera error: ", it);
            }
        }, null, loggerLogcat, GattError.GATT_DUP_REG, null);
        ActivityCameraBinding activityCameraBinding4 = this.binding;
        if (activityCameraBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCameraBinding4 = null;
        }
        ImageView imageView = activityCameraBinding4.g;
        ActivityCameraBinding activityCameraBinding5 = this.binding;
        if (activityCameraBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCameraBinding5 = null;
        }
        ImageView imageView2 = activityCameraBinding5.f;
        ActivityCameraBinding activityCameraBinding6 = this.binding;
        if (activityCameraBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCameraBinding6 = null;
        }
        GlobalKt.setOnClickListener(new View[]{imageView, imageView2, activityCameraBinding6.e}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.camera.CameraActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                ActivityCameraBinding activityCameraBinding7 = CameraActivity.this.binding;
                String str = null;
                if (activityCameraBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCameraBinding7 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityCameraBinding7.g)) {
                    CameraActivity.this.takePicture();
                    return;
                }
                ActivityCameraBinding activityCameraBinding8 = CameraActivity.this.binding;
                if (activityCameraBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCameraBinding8 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityCameraBinding8.f)) {
                    CameraActivity.this.changeCamera();
                    return;
                }
                ActivityCameraBinding activityCameraBinding9 = CameraActivity.this.binding;
                if (activityCameraBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityCameraBinding9 = null;
                }
                if (!Intrinsics.areEqual(setOnClickListener, activityCameraBinding9.e) || CameraActivity.this.imageFilePath == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                String str2 = CameraActivity.this.imageFilePath;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageFilePath");
                    str2 = null;
                }
                bundle.putString("path", str2);
                String str3 = CameraActivity.this.imageFilePath;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageFilePath");
                    str3 = null;
                }
                XLog.i(str3);
                FileUtils fileUtils = FileUtils.a;
                String str4 = CameraActivity.this.imageFilePath;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageFilePath");
                } else {
                    str = str4;
                }
                if (fileUtils.fileExists(str)) {
                    CameraActivity cameraActivity = CameraActivity.this;
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(cameraActivity, (Class<?>) ImageRoomInActivity.class);
                    intent.setFlags(1);
                    intent.putExtras(bundle);
                    for (Pair pair : arrayList) {
                        if (pair != null) {
                            String str5 = (String) pair.getFirst();
                            Object second = pair.getSecond();
                            if (second instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, ((Number) second).intValue()), "putExtra(...)");
                            } else if (second instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, ((Number) second).byteValue()), "putExtra(...)");
                            } else if (second instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, ((Character) second).charValue()), "putExtra(...)");
                            } else if (second instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, ((Number) second).shortValue()), "putExtra(...)");
                            } else if (second instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, ((Boolean) second).booleanValue()), "putExtra(...)");
                            } else if (second instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, ((Number) second).longValue()), "putExtra(...)");
                            } else if (second instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, ((Number) second).floatValue()), "putExtra(...)");
                            } else if (second instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, ((Number) second).doubleValue()), "putExtra(...)");
                            } else if (second instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (String) second), "putExtra(...)");
                            } else if (second instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (CharSequence) second), "putExtra(...)");
                            } else if (second instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (Parcelable) second), "putExtra(...)");
                            } else if (second instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (Serializable) second), "putExtra(...)");
                            } else if (second instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (boolean[]) second), "putExtra(...)");
                            } else if (second instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (byte[]) second), "putExtra(...)");
                            } else if (second instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (short[]) second), "putExtra(...)");
                            } else if (second instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (char[]) second), "putExtra(...)");
                            } else if (second instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (int[]) second), "putExtra(...)");
                            } else if (second instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (long[]) second), "putExtra(...)");
                            } else if (second instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (float[]) second), "putExtra(...)");
                            } else if (second instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (double[]) second), "putExtra(...)");
                            } else if (second instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (Bundle) second), "putExtra(...)");
                            } else if (second instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent.putExtra(str5, (Parcelable) second), "putExtra(...)");
                            } else {
                                Unit unit = Unit.a;
                            }
                        }
                    }
                    cameraActivity.startActivity(intent);
                }
            }
        });
        this.listener = new MyCameraListener();
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        MyCameraListener myCameraListener2 = this.listener;
        if (myCameraListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            myCameraListener = null;
        } else {
            myCameraListener = myCameraListener2;
        }
        bleOperateManager.addOutCameraListener(myCameraListener);
        CommandHandle.getInstance().executeReqCmdNoCallback(new CameraReq((byte) 4));
    }
}
