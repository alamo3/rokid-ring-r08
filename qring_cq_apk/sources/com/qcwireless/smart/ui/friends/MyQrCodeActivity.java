package com.qcwireless.smart.ui.friends;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.hjq.permissions.OnPermissionCallback;
import com.king.zxing.util.CodeUtils;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityMyQrCodeBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.friends.MyQrCodeActivity;
import com.qcwireless.smart.ui.friends.ext.ImageExtKt;
import com.qcwireless.smart.ui.friends.vm.LoverSpaceVM;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0015J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0003J\b\u0010 \u001a\u00020\u000eH\u0014J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/friends/MyQrCodeActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "()V", "REQUEST_CODE_WRITE_EXTERNAL_STORAGE", "", "binding", "Lcom/qcwireless/smart/databinding/ActivityMyQrCodeBinding;", "mViewModel", "Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "getMViewModel", "()Lcom/qcwireless/smart/ui/friends/vm/LoverSpaceVM;", "mViewModel$delegate", "Lkotlin/Lazy;", "checkStoragePermission", "", "imageView", "Landroid/widget/ImageView;", "isFullScreen", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "saveBitmapToGallery", "bitmap", "Landroid/graphics/Bitmap;", "saveImageToExternalStorage", "fileName", "", "saveImageToGallery", "view", "Landroid/view/View;", "saveImageToMediaStore", "setupViews", "viewToBitmapWithRoundCorner", "WritePermissionCallback", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyQrCodeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyQrCodeActivity.kt\ncom/qcwireless/smart/ui/friends/MyQrCodeActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,210:1\n54#2,3:211\n*S KotlinDebug\n*F\n+ 1 MyQrCodeActivity.kt\ncom/qcwireless/smart/ui/friends/MyQrCodeActivity\n*L\n32#1:211,3\n*E\n"})
public final class MyQrCodeActivity extends BaseActivity {
    private final int REQUEST_CODE_WRITE_EXTERNAL_STORAGE;
    private ActivityMyQrCodeBinding binding;

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mViewModel;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/friends/MyQrCodeActivity$WritePermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/friends/MyQrCodeActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class WritePermissionCallback implements OnPermissionCallback {
        public WritePermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            XLog.i(permissions);
            XLog.i(Boolean.valueOf(never));
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            MyQrCodeActivity myQrCodeActivity = MyQrCodeActivity.this;
            ActivityMyQrCodeBinding activityMyQrCodeBinding = myQrCodeActivity.binding;
            if (activityMyQrCodeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMyQrCodeBinding = null;
            }
            ConstraintLayout clsQrCode = activityMyQrCodeBinding.b;
            Intrinsics.checkNotNullExpressionValue(clsQrCode, "clsQrCode");
            myQrCodeActivity.saveImageToGallery(clsQrCode);
        }
    }

    public MyQrCodeActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<LoverSpaceVM>() { // from class: com.qcwireless.smart.ui.friends.MyQrCodeActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.friends.vm.LoverSpaceVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LoverSpaceVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LoverSpaceVM.class), qualifier, b);
            }
        });
        this.REQUEST_CODE_WRITE_EXTERNAL_STORAGE = 1001;
    }

    private final void checkStoragePermission(ImageView imageView) {
        if (Build.VERSION.SDK_INT < 29) {
            PermissionUtilKt.requestExternalStorage(this, new WritePermissionCallback());
            return;
        }
        ActivityMyQrCodeBinding activityMyQrCodeBinding = this.binding;
        if (activityMyQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMyQrCodeBinding = null;
        }
        ConstraintLayout clsQrCode = activityMyQrCodeBinding.b;
        Intrinsics.checkNotNullExpressionValue(clsQrCode, "clsQrCode");
        saveImageToGallery(clsQrCode);
    }

    private final LoverSpaceVM getMViewModel() {
        return (LoverSpaceVM) this.mViewModel.getValue();
    }

    private final void saveBitmapToGallery(Bitmap bitmap) {
        String str = "QRCode_" + System.currentTimeMillis() + ".jpg";
        if (Build.VERSION.SDK_INT >= 29 ? saveImageToMediaStore(bitmap, str) : saveImageToExternalStorage(bitmap, str)) {
            String string = getString(R.string.lover_text_31);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        } else {
            String string2 = getString(R.string.lover_text_32);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
        }
    }

    private final boolean saveImageToExternalStorage(Bitmap bitmap, String fileName) {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        if (!externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        File file = new File(externalStoragePublicDirectory, fileName);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                MediaScannerConnection.scanFile(this, new String[]{file.getAbsolutePath()}, new String[]{"image/jpeg"}, null);
                return true;
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @RequiresApi(VendorConstants.Operation.SET_MMI)
    private final boolean saveImageToMediaStore(Bitmap bitmap, String fileName) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", fileName);
        contentValues.put("mime_type", "image/jpeg");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        boolean z = false;
        try {
            ContentResolver contentResolver = getContentResolver();
            Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert != null) {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                        z = true;
                        Unit unit = Unit.a;
                    } finally {
                    }
                }
                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(MyQrCodeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityMyQrCodeBinding activityMyQrCodeBinding = this$0.binding;
        if (activityMyQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMyQrCodeBinding = null;
        }
        ImageView ivMyQrcode = activityMyQrCodeBinding.d;
        Intrinsics.checkNotNullExpressionValue(ivMyQrcode, "ivMyQrcode");
        this$0.checkStoragePermission(ivMyQrcode);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public boolean isFullScreen() {
        return false;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetTextI18n"})
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMyQrCodeBinding activityMyQrCodeBindingInflate = ActivityMyQrCodeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMyQrCodeBindingInflate, "inflate(...)");
        this.binding = activityMyQrCodeBindingInflate;
        if (activityMyQrCodeBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMyQrCodeBindingInflate = null;
        }
        ConstraintLayout root = activityMyQrCodeBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    public final void saveImageToGallery(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapViewToBitmapWithRoundCorner = viewToBitmapWithRoundCorner(view);
        if (bitmapViewToBitmapWithRoundCorner != null) {
            saveBitmapToGallery(bitmapViewToBitmapWithRoundCorner);
            return;
        }
        String string = getString(R.string.lover_text_32);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        Bitmap bitmapCreateQRCode;
        super.setupViews();
        ActivityMyQrCodeBinding activityMyQrCodeBinding = this.binding;
        ActivityMyQrCodeBinding activityMyQrCodeBinding2 = null;
        if (activityMyQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMyQrCodeBinding = null;
        }
        activityMyQrCodeBinding.e.h.setText("");
        String string = UserConfig.INSTANCE.getInstance().getUserEmail().toString();
        if (string.length() > 0 && (bitmapCreateQRCode = CodeUtils.createQRCode(string, 400, (Bitmap) null)) != null) {
            ActivityMyQrCodeBinding activityMyQrCodeBinding3 = this.binding;
            if (activityMyQrCodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMyQrCodeBinding3 = null;
            }
            activityMyQrCodeBinding3.d.setImageBitmap(bitmapCreateQRCode);
        }
        getMViewModel().getLocalUserInfo();
        MutableLiveData<UserEntity> userLD = getMViewModel().getUserLD();
        final Function1<UserEntity, Unit> function1 = new Function1<UserEntity, Unit>() { // from class: com.qcwireless.smart.ui.friends.MyQrCodeActivity$setupViews$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserEntity userEntity) {
                invoke2(userEntity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UserEntity userEntity) {
                Bitmap bitmapCreateQRCode2;
                ActivityMyQrCodeBinding activityMyQrCodeBinding4 = this.this$0.binding;
                ActivityMyQrCodeBinding activityMyQrCodeBinding5 = null;
                if (activityMyQrCodeBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityMyQrCodeBinding4 = null;
                }
                ImageFilterView ivMyAvatar = activityMyQrCodeBinding4.c;
                Intrinsics.checkNotNullExpressionValue(ivMyAvatar, "ivMyAvatar");
                ImageExtKt.displayImage(ivMyAvatar, userEntity.getAvatarUrl(), (254 & 2) != 0 ? false : false, (254 & 4) != 0 ? null : null, (254 & 8) != 0 ? null : null, (254 & 16) != 0 ? null : null, (254 & 32) != 0 ? null : null, (254 & 64) != 0 ? null : null, (254 & 128) == 0 ? null : null);
                if (userEntity.getEmail().length() <= 0 || (bitmapCreateQRCode2 = CodeUtils.createQRCode(userEntity.getEmail(), 400, (Bitmap) null)) == null) {
                    return;
                }
                ActivityMyQrCodeBinding activityMyQrCodeBinding6 = this.this$0.binding;
                if (activityMyQrCodeBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityMyQrCodeBinding5 = activityMyQrCodeBinding6;
                }
                activityMyQrCodeBinding5.d.setImageBitmap(bitmapCreateQRCode2);
            }
        };
        userLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f6.a3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MyQrCodeActivity.setupViews$lambda$1$lambda$0(function1, obj);
            }
        });
        ActivityMyQrCodeBinding activityMyQrCodeBinding4 = this.binding;
        if (activityMyQrCodeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMyQrCodeBinding2 = activityMyQrCodeBinding4;
        }
        activityMyQrCodeBinding2.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f6.b3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyQrCodeActivity.setupViews$lambda$2(this.a, view);
            }
        });
    }

    @NotNull
    public final Bitmap viewToBitmapWithRoundCorner(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.setLayerType(1, null);
        view.draw(canvas);
        view.setLayerType(2, null);
        return bitmapCreateBitmap;
    }
}
