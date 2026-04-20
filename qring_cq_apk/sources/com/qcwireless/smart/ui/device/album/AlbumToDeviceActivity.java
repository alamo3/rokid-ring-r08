package com.qcwireless.smart.ui.device.album;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.file.EbookHandle;
import com.oudmon.ble.base.communication.file.IEbookCallback;
import com.oudmon.ble.base.communication.req.SetTimeReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.SetTimeRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.databinding.ActivityAlbumToDeviceBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.imagepicker.ImagePicker;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImage;
import com.qcwireless.smart.ui.device.album.AlbumToDeviceActivity;
import com.qcwireless.smart.ui.plate.util.ImageUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J)\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/qcwireless/smart/ui/device/album/AlbumToDeviceActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "toAlbum", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/databinding/ActivityAlbumToDeviceBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityAlbumToDeviceBinding;", "binding", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "b", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker;", "imagePicker", "c", "I", "width", "d", "height", "", "e", "Ljava/lang/String;", "imagePath", "f", "imageName", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "g", "Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "getCallback", "()Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;", "setCallback", "(Lcom/qcwireless/smart/ui/base/imagepicker/ImagePicker$Callback;)V", "callback", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlbumToDeviceActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityAlbumToDeviceBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ImagePicker imagePicker = new ImagePicker();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int width = 360;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int height = 360;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String imagePath = "";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String imageName = "";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ImagePicker.Callback callback = new ImagePicker.Callback() { // from class: com.qcwireless.smart.ui.device.album.AlbumToDeviceActivity$callback$1
        @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
        public void cropConfig(@NotNull CropImage.ActivityBuilder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
        }

        @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
        public void onCropImage(@Nullable Uri imageUri) {
            if (imageUri != null) {
                XLog.i(String.valueOf(imageUri.getPath()));
            }
        }

        @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
        public void onPermissionDenied(int requestCode, @Nullable String[] permissions, @Nullable int[] grantResults) {
            super.onPermissionDenied(requestCode, permissions, grantResults);
            XLog.i((Object[]) permissions);
            XLog.i(grantResults);
        }

        @Override // com.qcwireless.smart.ui.base.imagepicker.ImagePicker.Callback
        public void onPickImage(@Nullable Uri imageUri) {
            if (imageUri != null) {
                XLog.i(String.valueOf(imageUri.getPath()));
                RequestBuilder<Bitmap> requestBuilderLoad = Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load(imageUri);
                final AlbumToDeviceActivity albumToDeviceActivity = this.a;
                requestBuilderLoad.into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.device.album.AlbumToDeviceActivity$callback$1$onPickImage$1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) throws Throwable {
                        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                    }

                    public void onResourceReady(@NotNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) throws Throwable {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        albumToDeviceActivity.imageName = new DateUtil().getUnixTimestamp() + ".jpg";
                        Bitmap bitmapScaleBitmap = ImageUtils.scaleBitmap(bitmap, albumToDeviceActivity.width, albumToDeviceActivity.height);
                        bitmapScaleBitmap.compress(Bitmap.CompressFormat.JPEG, 50, new ByteArrayOutputStream());
                        ActivityAlbumToDeviceBinding activityAlbumToDeviceBinding = albumToDeviceActivity.binding;
                        if (activityAlbumToDeviceBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityAlbumToDeviceBinding = null;
                        }
                        activityAlbumToDeviceBinding.b.setImageBitmap(bitmapScaleBitmap);
                        albumToDeviceActivity.imagePath = FileUtils.a.getGuideDirFile().getPath() + "/" + albumToDeviceActivity.imageName;
                        ImageUtils.saveImage(albumToDeviceActivity.imagePath, bitmapScaleBitmap);
                    }
                });
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(AlbumToDeviceActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toAlbum();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(AlbumToDeviceActivity this$0, SetTimeRsp setTimeRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = setTimeRsp.y;
        this$0.width = i;
        int i2 = setTimeRsp.z;
        this$0.height = i2;
        XLog.i(i + "----" + i2);
    }

    private final void toAlbum() {
        this.imagePicker.startGallery(this, this.callback);
    }

    @NotNull
    public final ImagePicker.Callback getCallback() {
        return this.callback;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        this.imagePicker.onActivityResult(this, requestCode, resultCode, data);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAlbumToDeviceBinding activityAlbumToDeviceBindingInflate = ActivityAlbumToDeviceBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityAlbumToDeviceBindingInflate, "inflate(...)");
        this.binding = activityAlbumToDeviceBindingInflate;
        if (activityAlbumToDeviceBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAlbumToDeviceBindingInflate = null;
        }
        ConstraintLayout root = activityAlbumToDeviceBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void setCallback(@NotNull ImagePicker.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.callback = callback;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        this.imagePicker.setCropImage(false);
        EbookHandle.getInstance().initRegister();
        EbookHandle.getInstance().clearCallback();
        ActivityAlbumToDeviceBinding activityAlbumToDeviceBinding = this.binding;
        if (activityAlbumToDeviceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAlbumToDeviceBinding = null;
        }
        activityAlbumToDeviceBinding.e.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h5.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumToDeviceActivity.setupViews$lambda$0(this.a, view);
            }
        });
        EbookHandle.getInstance().registerCallback(new IEbookCallback() { // from class: com.qcwireless.smart.ui.device.album.AlbumToDeviceActivity.setupViews.2
            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onActionResult(int errCode) {
                XLog.i(Integer.valueOf(errCode));
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onComplete() {
                XLog.i("写成功");
                EbookHandle.getInstance().start(0);
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onDeleteSuccess(int code) {
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onFileNames(@NotNull ArrayList<String> fileNames) {
                Intrinsics.checkNotNullParameter(fileNames, "fileNames");
                XLog.i(fileNames);
            }

            @Override // com.oudmon.ble.base.communication.file.IEbookCallback
            public void onProgress(final float percent) {
                XLog.i(Float.valueOf(percent));
                final AlbumToDeviceActivity albumToDeviceActivity = AlbumToDeviceActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass2, Unit>() { // from class: com.qcwireless.smart.ui.device.album.AlbumToDeviceActivity$setupViews$2$onProgress$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AlbumToDeviceActivity.AnonymousClass2 anonymousClass2) {
                        invoke2(anonymousClass2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull AlbumToDeviceActivity.AnonymousClass2 ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ActivityAlbumToDeviceBinding activityAlbumToDeviceBinding2 = albumToDeviceActivity.binding;
                        if (activityAlbumToDeviceBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityAlbumToDeviceBinding2 = null;
                        }
                        activityAlbumToDeviceBinding2.d.setText(percent + "%");
                    }
                });
            }
        });
        CommandHandle.getInstance().executeReqCmd(new SetTimeReq(1), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.h5.d
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                AlbumToDeviceActivity.setupViews$lambda$1(this.a, (SetTimeRsp) baseRspCmd);
            }
        });
    }
}
