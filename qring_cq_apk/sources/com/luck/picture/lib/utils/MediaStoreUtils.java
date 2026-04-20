package com.luck.picture.lib.utils;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.luck.picture.lib.config.SelectorConfig;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class MediaStoreUtils {
    public static ContentValues buildImageContentValues(String str, String str2) {
        String string = ValueOf.toString(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(".") == -1) {
            contentValues.put("_display_name", DateUtils.getCreateFileName("IMG_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(".")), ""));
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith("video")) {
            str2 = "image/jpeg";
        }
        contentValues.put("mime_type", str2);
        if (SdkVersionUtils.isQ()) {
            contentValues.put("datetaken", string);
            contentValues.put("relative_path", "DCIM/Camera");
        }
        return contentValues;
    }

    public static ContentValues buildVideoContentValues(String str, String str2) {
        String string = ValueOf.toString(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        if (TextUtils.isEmpty(str) || str.lastIndexOf(".") == -1) {
            contentValues.put("_display_name", DateUtils.getCreateFileName("VID_"));
        } else {
            contentValues.put("_display_name", str.replaceAll(str.substring(str.lastIndexOf(".")), ""));
        }
        if (TextUtils.isEmpty(str2) || str2.startsWith("image")) {
            str2 = "video/mp4";
        }
        contentValues.put("mime_type", str2);
        if (SdkVersionUtils.isQ()) {
            contentValues.put("datetaken", string);
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
        }
        return contentValues;
    }

    public static Uri createCameraOutImageUri(Context context, SelectorConfig selectorConfig) {
        String str;
        if (TextUtils.isEmpty(selectorConfig.T)) {
            str = "";
        } else if (selectorConfig.b) {
            str = selectorConfig.T;
        } else {
            str = System.currentTimeMillis() + "_" + selectorConfig.T;
        }
        if (SdkVersionUtils.isQ() && TextUtils.isEmpty(selectorConfig.W)) {
            Uri uriCreateImageUri = createImageUri(context, str, selectorConfig.f);
            selectorConfig.a0 = uriCreateImageUri != null ? uriCreateImageUri.toString() : "";
            return uriCreateImageUri;
        }
        File fileCreateCameraFile = PictureFileUtils.createCameraFile(context, 1, str, selectorConfig.d, selectorConfig.W);
        selectorConfig.a0 = fileCreateCameraFile.getAbsolutePath();
        return PictureFileUtils.parUri(context, fileCreateCameraFile);
    }

    public static Uri createCameraOutVideoUri(Context context, SelectorConfig selectorConfig) {
        String str;
        if (TextUtils.isEmpty(selectorConfig.U)) {
            str = "";
        } else if (selectorConfig.b) {
            str = selectorConfig.U;
        } else {
            str = System.currentTimeMillis() + "_" + selectorConfig.U;
        }
        if (SdkVersionUtils.isQ() && TextUtils.isEmpty(selectorConfig.W)) {
            Uri uriCreateVideoUri = createVideoUri(context, str, selectorConfig.g);
            selectorConfig.a0 = uriCreateVideoUri != null ? uriCreateVideoUri.toString() : "";
            return uriCreateVideoUri;
        }
        File fileCreateCameraFile = PictureFileUtils.createCameraFile(context, 2, str, selectorConfig.e, selectorConfig.W);
        selectorConfig.a0 = fileCreateCameraFile.getAbsolutePath();
        return PictureFileUtils.parUri(context, fileCreateCameraFile);
    }

    public static Uri createImageUri(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        ContentValues contentValuesBuildImageContentValues = buildImageContentValues(str, str2);
        if (externalStorageState.equals("mounted")) {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValuesBuildImageContentValues);
        } else {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Images.Media.INTERNAL_CONTENT_URI, contentValuesBuildImageContentValues);
        }
        return uriArr[0];
    }

    public static Uri createVideoUri(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        ContentValues contentValuesBuildVideoContentValues = buildVideoContentValues(str, str2);
        if (externalStorageState.equals("mounted")) {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValuesBuildVideoContentValues);
        } else {
            uriArr[0] = applicationContext.getContentResolver().insert(MediaStore.Video.Media.INTERNAL_CONTENT_URI, contentValuesBuildVideoContentValues);
        }
        return uriArr[0];
    }
}
