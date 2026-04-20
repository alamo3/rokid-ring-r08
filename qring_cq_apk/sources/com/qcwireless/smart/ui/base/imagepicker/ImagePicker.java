package com.qcwireless.smart.ui.base.imagepicker;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImage;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ImagePicker {
    public Callback a;
    public boolean b = true;
    public CharSequence c;
    public Uri d;
    public Uri e;

    public static abstract class Callback {
        public void cropConfig(CropImage.ActivityBuilder activityBuilder) {
            activityBuilder.setMultiTouchEnabled(false).setCropShape(CropImageView.CropShape.OVAL).setRequestedSize(640, 640).setAspectRatio(5, 5);
        }

        public void onCropImage(Uri uri) {
        }

        public void onPermissionDenied(int i, String[] strArr, int[] iArr) {
        }

        public abstract void onPickImage(Uri uri);
    }

    private static String getRealPathFromUri(Context context, Uri uri) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(columnIndexOrThrow);
                cursorQuery.close();
                return string;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private void handleCropResult(Context context, CropImageView.CropResult cropResult) {
        if (cropResult.getError() != null) {
            Log.e("ImagePicker", "handleCropResult error", cropResult.getError());
            return;
        }
        Uri uri = cropResult.getUri();
        this.e = uri;
        Callback callback = this.a;
        if (callback != null) {
            callback.onCropImage(handleUri(context, uri));
        }
    }

    private void handlePickImage(Activity activity, Uri uri) {
        handlePickImageInner(activity, null, uri);
    }

    private void handlePickImageInner(Activity activity, Fragment fragment, Uri uri) {
        if (this.a != null) {
            this.a.onPickImage(handleUri(activity != null ? activity : fragment.getContext(), uri));
        }
        if (this.b) {
            CropImage.ActivityBuilder activityBuilderActivity = CropImage.activity(uri);
            this.a.cropConfig(activityBuilderActivity);
            if (activity != null) {
                activityBuilderActivity.start(activity);
            } else {
                activityBuilderActivity.start(fragment.getActivity(), fragment);
            }
        }
    }

    private Uri handleUri(Context context, Uri uri) {
        if ("content".equals(uri.getScheme())) {
            String realPathFromUri = getRealPathFromUri(context, uri);
            if (!TextUtils.isEmpty(realPathFromUri)) {
                return Uri.fromFile(new File(realPathFromUri));
            }
        }
        return uri;
    }

    private void onActivityResultInner(Activity activity, Fragment fragment, int i, int i2, Intent intent) {
        if (i2 == -1) {
            Activity activity2 = activity != null ? activity : fragment.getActivity();
            if (i != 200) {
                if (i == 203) {
                    handleCropResult(activity2, CropImage.getActivityResult(intent));
                    return;
                }
                return;
            }
            Uri pickImageResultUri = CropImage.getPickImageResultUri(activity2, intent);
            this.d = pickImageResultUri;
            if (CropImage.isReadExternalStoragePermissionsRequired(activity2, pickImageResultUri)) {
                if (activity != null) {
                    ActivityCompat.requestPermissions(activity, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                    return;
                } else {
                    fragment.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 201);
                    return;
                }
            }
            if (activity != null) {
                handlePickImage(activity, this.d);
            } else {
                handlePickImage(fragment, this.d);
            }
        }
    }

    private void onRequestPermissionsResultInner(Activity activity, Fragment fragment, int i, String[] strArr, int[] iArr) {
        if (i == 2011) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                Callback callback = this.a;
                if (callback != null) {
                    callback.onPermissionDenied(i, strArr, iArr);
                }
            } else if (activity != null) {
                CropImage.startPickImageActivity(activity);
            } else {
                CropImage.startPickImageActivity(fragment);
            }
        }
        if (i == 201) {
            Uri uri = this.e;
            if (uri == null || iArr.length <= 0 || iArr[0] != 0) {
                Callback callback2 = this.a;
                if (callback2 != null) {
                    callback2.onPermissionDenied(i, strArr, iArr);
                    return;
                }
                return;
            }
            if (activity != null) {
                handlePickImage(activity, uri);
            } else {
                handlePickImage(fragment, uri);
            }
        }
    }

    public Intent getGalleryIntent(Context context, boolean z) {
        Intent intent;
        PackageManager packageManager = context.getPackageManager();
        List<Intent> galleryIntents = CropImage.getGalleryIntents(packageManager, "android.intent.action.GET_CONTENT", z);
        if (galleryIntents.size() == 0) {
            galleryIntents = CropImage.getGalleryIntents(packageManager, "android.intent.action.PICK", z);
        }
        if (galleryIntents.isEmpty()) {
            intent = new Intent();
        } else {
            intent = galleryIntents.get(galleryIntents.size() - 1);
            galleryIntents.remove(galleryIntents.size() - 1);
        }
        Intent intentCreateChooser = Intent.createChooser(intent, getTitle(context));
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) galleryIntents.toArray(new Parcelable[galleryIntents.size()]));
        XLog.i(intentCreateChooser);
        return intentCreateChooser;
    }

    public CharSequence getTitle(Context context) {
        return TextUtils.isEmpty(this.c) ? context.getString(R.string.pick_image_intent_chooser_title) : this.c;
    }

    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        onActivityResultInner(activity, null, i, i2, intent);
    }

    public void onRequestPermissionsResult(Activity activity, int i, String[] strArr, int[] iArr) {
        onRequestPermissionsResultInner(activity, null, i, strArr, iArr);
    }

    public void setCropImage(boolean z) {
        this.b = z;
    }

    public void setTitle(CharSequence charSequence) {
        this.c = charSequence;
    }

    public void startCamera(Activity activity, @NonNull Callback callback) {
        this.a = callback;
        if (CropImage.isExplicitCameraPermissionRequired(activity)) {
            ActivityCompat.requestPermissions(activity, new String[]{"android.permission.CAMERA"}, 2011);
        } else {
            activity.startActivityForResult(CropImage.getCameraIntent(activity, null), 200);
        }
    }

    public void startChooser(Activity activity, @NonNull Callback callback) {
        this.a = callback;
        if (CropImage.isExplicitCameraPermissionRequired(activity)) {
            ActivityCompat.requestPermissions(activity, new String[]{"android.permission.CAMERA"}, 2011);
        } else {
            activity.startActivityForResult(CropImage.getPickImageChooserIntent(activity, getTitle(activity), false), 200);
        }
    }

    public void startGallery(Activity activity, @NonNull Callback callback) {
        this.a = callback;
        activity.startActivityForResult(getGalleryIntent(activity, false), 200);
    }

    private void handlePickImage(Fragment fragment, Uri uri) {
        handlePickImageInner(null, fragment, uri);
    }

    public void onActivityResult(Fragment fragment, int i, int i2, Intent intent) {
        onActivityResultInner(null, fragment, i, i2, intent);
    }

    public void onRequestPermissionsResult(Fragment fragment, int i, String[] strArr, int[] iArr) {
        onRequestPermissionsResultInner(null, fragment, i, strArr, iArr);
    }

    public void startGallery(Fragment fragment, @NonNull Callback callback) {
        this.a = callback;
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        fragment.startActivityForResult(intent, 200);
    }

    public void startCamera(Fragment fragment, @NonNull Callback callback) {
        this.a = callback;
        if (CropImage.isExplicitCameraPermissionRequired(fragment.getActivity())) {
            fragment.requestPermissions(new String[]{"android.permission.CAMERA"}, 2011);
        } else {
            fragment.startActivityForResult(CropImage.getCameraIntent(fragment.getActivity(), null), 200);
        }
    }

    public void startChooser(Fragment fragment, @NonNull Callback callback) {
        this.a = callback;
        if (CropImage.isExplicitCameraPermissionRequired(fragment.getActivity())) {
            fragment.requestPermissions(new String[]{"android.permission.CAMERA"}, 2011);
        } else {
            fragment.startActivityForResult(CropImage.getPickImageChooserIntent(fragment.getActivity(), getTitle(fragment.getActivity()), false), 200);
        }
    }
}
