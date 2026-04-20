package com.qcwireless.smart.base.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import androidx.loader.content.CursorLoader;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import io.reactivex.annotations.SchedulerSupport;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0016\u0010\u000fJ\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0018J\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0018J\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0018J\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0018J\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\f¢\u0006\u0004\b)\u0010'J\u0017\u0010+\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b+\u0010\u000fJ\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010'J!\u0010.\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\f2\b\u0010-\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\f2\b\u0010-\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b0\u0010/J!\u00104\u001a\u0002032\b\u00101\u001a\u0004\u0018\u00010\f2\b\u00102\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b4\u00105J\u001d\u00104\u001a\u0002032\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208¢\u0006\u0004\b4\u0010:J\u0017\u0010;\u001a\u0002032\b\u0010*\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b;\u0010<J\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\f0=2\b\u0010*\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b>\u0010?J%\u0010B\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f¢\u0006\u0004\bB\u0010CJ%\u0010E\u001a\u00020\t2\u0006\u0010D\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\bE\u0010CJ%\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020F2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\bH\u0010IJ#\u0010L\u001a\u0004\u0018\u00010\u00042\b\u0010J\u001a\u0004\u0018\u00010F2\b\u0010K\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bL\u0010MJ#\u0010O\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010N\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bO\u0010PJ'\u0010R\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010Q\u001a\u0002032\b\u0010N\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bR\u0010SJ\u0019\u0010T\u001a\u0004\u0018\u00010F2\b\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\u00020V2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\bW\u0010XJ'\u0010[\u001a\u0004\u0018\u00010\u00042\u0006\u0010Y\u001a\u00020\u00102\u0006\u0010Z\u001a\u0002032\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b[\u0010\\J\u001d\u0010_\u001a\u00020\t2\u0006\u0010]\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\f¢\u0006\u0004\b_\u0010`¨\u0006b"}, d2 = {"Lcom/qcwireless/smart/base/utils/FileUtils;", "", "<init>", "()V", "Ljava/io/File;", "file", "", "deleteFile", "(Ljava/io/File;)Z", "", "deleteDirWithFile", "(Ljava/io/File;)V", "", "destParam", "createDestDirectoryIfNecessary", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "getAppRootFile", "(Landroid/content/Context;)Ljava/io/File;", "getAppCacheRootFile", "path", "deleteOverdueFile", "getCustomDialDirFile", "()Ljava/io/File;", "getWatchFaceDirFile", "getBinDirFile", "getGuideDirFile", "getMusicDirFile", "getLogDirFile", "getRecordDirFile", "getInternalPath", "()Ljava/lang/String;", "getInternalAppPath", "(Landroid/content/Context;)Ljava/lang/String;", "fileName", "createFile", "(Ljava/lang/String;Ljava/lang/String;)Z", "fileExists", "(Ljava/lang/String;)Z", "folder", "createDirs", "dir", "deleteDir", "oldPath", "newPath", "copyFile", "(Ljava/lang/String;Ljava/lang/String;)V", "moveFile", "src", "dest", "", "copy", "(Ljava/lang/String;Ljava/lang/String;)I", "Ljava/io/InputStream;", "from", "Ljava/io/OutputStream;", "to", "(Ljava/io/InputStream;Ljava/io/OutputStream;)I", "getFilesNumber", "(Ljava/lang/String;)I", "", "getFilesList", "(Ljava/lang/String;)[Ljava/lang/String;", "oldName", "newName", "changeFileDirName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "content", "writeToFile", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "writeToFile1", "([BLjava/lang/String;Ljava/lang/String;)V", "bytes", "outputFile", "getFileFromBytes", "([BLjava/lang/String;)Ljava/io/File;", "format", "readContents", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "id", "readResource", "(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;", "readBytes", "(Ljava/lang/String;)[B", "", "getFileLength", "(Ljava/lang/String;)J", "mContext", "drawableId", "drawableToFile", "(Landroid/content/Context;ILjava/lang/String;)Ljava/io/File;", "sourceFile", "destinationPath", "saveFileToPath", "(Ljava/io/File;Ljava/lang/String;)V", "UriUtil", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtils.kt\ncom/qcwireless/smart/base/utils/FileUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,626:1\n1#2:627\n*E\n"})
public final class FileUtils {
    public static final FileUtils a = new FileUtils();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J;\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0002J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/base/utils/FileUtils$UriUtil;", "", "()V", "getDataColumn", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "selection", "selectionArgs", "", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "getImagePath", "getRealPathApi11to18", "contentUri", "getRealPathApi19Above", "isDownloadsDocument", "", "isExternalStorageDocument", "isGooglePhotosUri", "isMediaDocument", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtils.kt\ncom/qcwireless/smart/base/utils/FileUtils$UriUtil\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,626:1\n37#2,2:627\n37#2,2:629\n*S KotlinDebug\n*F\n+ 1 FileUtils.kt\ncom/qcwireless/smart/base/utils/FileUtils$UriUtil\n*L\n487#1:627,2\n501#1:629,2\n*E\n"})
    public static final class UriUtil {
        public static final UriUtil a = new UriUtil();

        private UriUtil() {
        }

        private final String getDataColumn(Context context, Uri uri, String selection, String[] selectionArgs) throws Throwable {
            Cursor cursor = null;
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Intrinsics.checkNotNull(uri);
                Cursor cursorQuery = contentResolver.query(uri, new String[]{"_data"}, selection, selectionArgs, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            cursorQuery.close();
                            return string;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private final String getRealPathApi11to18(Context context, Uri contentUri) {
            try {
                Cursor cursorLoadInBackground = new CursorLoader(context, contentUri, new String[]{"_data"}, null, null, null).loadInBackground();
                if (cursorLoadInBackground == null) {
                    return null;
                }
                int columnIndexOrThrow = cursorLoadInBackground.getColumnIndexOrThrow("_data");
                cursorLoadInBackground.moveToFirst();
                return cursorLoadInBackground.getString(columnIndexOrThrow);
            } catch (Exception unused) {
                return null;
            }
        }

        private final String getRealPathApi19Above(Context context, Uri uri) {
            try {
                Uri uri2 = null;
                if (!DocumentsContract.isDocumentUri(context, uri)) {
                    return StringsKt.equals("content", uri.getScheme(), true) ? isGooglePhotosUri(uri) ? uri.getLastPathSegment() : getDataColumn(context, uri, null, null) : StringsKt.equals("file", uri.getScheme(), true) ? uri.getPath() : "";
                }
                if (isExternalStorageDocument(uri)) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    Intrinsics.checkNotNull(documentId);
                    String[] strArr = (String[]) StringsKt.split$default((CharSequence) documentId, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                    if (!StringsKt.equals("primary", strArr[0], true)) {
                        return "";
                    }
                    return Environment.getExternalStorageDirectory().toString() + "/" + strArr[1];
                }
                if (isDownloadsDocument(uri)) {
                    String documentId2 = DocumentsContract.getDocumentId(uri);
                    Uri uri3 = Uri.parse("content://downloads/public_downloads");
                    Long lValueOf = Long.valueOf(documentId2);
                    Intrinsics.checkNotNullExpressionValue(lValueOf, "valueOf(...)");
                    Uri uriWithAppendedId = ContentUris.withAppendedId(uri3, lValueOf.longValue());
                    Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                    return getDataColumn(context, uriWithAppendedId, null, null);
                }
                if (!isMediaDocument(uri)) {
                    return "";
                }
                String documentId3 = DocumentsContract.getDocumentId(uri);
                Intrinsics.checkNotNull(documentId3);
                String[] strArr2 = (String[]) StringsKt.split$default((CharSequence) documentId3, new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                String str = strArr2[0];
                if (Intrinsics.areEqual("image", str)) {
                    uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                } else if (Intrinsics.areEqual("video", str)) {
                    uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else if (Intrinsics.areEqual("audio", str)) {
                    uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                }
                return getDataColumn(context, uri2, "_id=?", new String[]{strArr2[1]});
            } catch (Exception unused) {
                return "";
            }
        }

        private final boolean isDownloadsDocument(Uri uri) {
            return Intrinsics.areEqual("com.android.providers.downloads.documents", uri.getAuthority());
        }

        private final boolean isExternalStorageDocument(Uri uri) {
            return Intrinsics.areEqual("com.android.externalstorage.documents", uri.getAuthority());
        }

        private final boolean isGooglePhotosUri(Uri uri) {
            return Intrinsics.areEqual("com.google.android.apps.photos.content", uri.getAuthority());
        }

        private final boolean isMediaDocument(Uri uri) {
            return Intrinsics.areEqual("com.android.providers.media.documents", uri.getAuthority());
        }

        @Nullable
        public final String getImagePath(@NotNull Context context, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            return getRealPathApi19Above(context, uri);
        }
    }

    private FileUtils() {
    }

    private final void createDestDirectoryIfNecessary(String destParam) {
        File file;
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (StringsKt.endsWith$default(destParam, separator, false, 2, (Object) null)) {
            file = new File(destParam);
        } else {
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            String strSubstring = destParam.substring(0, StringsKt.lastIndexOf$default((CharSequence) destParam, separator, 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            file = new File(strSubstring);
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    private final void deleteDirWithFile(File file) {
        if (file.isDirectory() && file.exists()) {
            String[] list = file.list();
            Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            if (!(list.length == 0)) {
                File[] fileArrListFiles = file.listFiles();
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        file2.delete();
                    } else if (file2.isDirectory()) {
                        Intrinsics.checkNotNull(file2);
                        deleteDirWithFile(file2);
                    }
                }
            }
            file.delete();
        }
    }

    private final boolean deleteFile(File file) {
        return file != null && file.delete();
    }

    public final void changeFileDirName(@NotNull String path, @NotNull String oldName, @NotNull String newName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(oldName, "oldName");
        Intrinsics.checkNotNullParameter(newName, "newName");
        new File(path + "/" + oldName).renameTo(new File(path + "/" + newName));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int copy(@org.jetbrains.annotations.Nullable java.lang.String r7, @org.jetbrains.annotations.Nullable java.lang.String r8) throws java.lang.Throwable {
        /*
            r6 = this;
            r0 = -1
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            r1 = 8192(0x2000, float:1.148E-41)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1e
        L10:
            int r3 = r2.read(r1)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1e
            r4 = 0
            if (r3 == r0) goto L20
            r7.write(r1, r4, r3)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1e
            goto L10
        L1b:
            r8 = move-exception
        L1c:
            r1 = r2
            goto L6b
        L1e:
            r1 = move-exception
            goto L41
        L20:
            r2.close()     // Catch: java.io.IOException -> L24
            goto L28
        L24:
            r0 = move-exception
            r0.printStackTrace()
        L28:
            r7.close()     // Catch: java.io.IOException -> L2c
            goto L30
        L2c:
            r7 = move-exception
            r7.printStackTrace()
        L30:
            r0 = r4
            goto L58
        L32:
            r8 = move-exception
            r7 = r1
            goto L1c
        L35:
            r7 = move-exception
            r5 = r1
            r1 = r7
            r7 = r5
            goto L41
        L3a:
            r8 = move-exception
            r7 = r1
            goto L6b
        L3d:
            r7 = move-exception
            r2 = r1
            r1 = r7
            r7 = r2
        L41:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L4e
            r2.close()     // Catch: java.io.IOException -> L4a
            goto L4e
        L4a:
            r1 = move-exception
            r1.printStackTrace()
        L4e:
            if (r7 == 0) goto L58
            r7.close()     // Catch: java.io.IOException -> L54
            goto L58
        L54:
            r7 = move-exception
            r7.printStackTrace()
        L58:
            java.io.File r7 = new java.io.File
            r7.<init>(r8)
            boolean r8 = r7.exists()
            if (r8 == 0) goto L6a
            long r1 = java.lang.System.currentTimeMillis()
            r7.setLastModified(r1)
        L6a:
            return r0
        L6b:
            if (r1 == 0) goto L75
            r1.close()     // Catch: java.io.IOException -> L71
            goto L75
        L71:
            r0 = move-exception
            r0.printStackTrace()
        L75:
            if (r7 == 0) goto L7f
            r7.close()     // Catch: java.io.IOException -> L7b
            goto L7f
        L7b:
            r7 = move-exception
            r7.printStackTrace()
        L7f:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.base.utils.FileUtils.copy(java.lang.String, java.lang.String):int");
    }

    public final void copyFile(@Nullable String oldPath, @Nullable String newPath) throws Throwable {
        getFileFromBytes(readBytes(oldPath), newPath);
    }

    public final boolean createDirs(@NotNull String folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        File file = new File(folder);
        if (file.exists()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    public final boolean createFile(@NotNull String path, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        File file = new File(path + "/" + fileName);
        if (file.exists()) {
            return false;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }

    public final void deleteDir(@Nullable String dir) {
        File file = new File(dir);
        if (file.exists()) {
            deleteDirWithFile(file);
        }
    }

    public final void deleteOverdueFile(@Nullable String path) {
        File[] fileArrListFiles;
        try {
            DateUtil dateUtil = new DateUtil();
            dateUtil.addDay(-3);
            File file = new File(path);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                int length = fileArrListFiles.length;
                for (int i = 0; i < length; i++) {
                    if (fileArrListFiles[i].lastModified() < dateUtil.getTimestamp()) {
                        deleteFile(fileArrListFiles[i]);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Nullable
    public final File drawableToFile(@NotNull Context mContext, int drawableId, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(mContext.getResources(), drawableId);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        String str = mContext.getFilesDir().getAbsolutePath() + "/feedback";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str + "/" + fileName);
        try {
            file2.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmapDecodeResource.compress(Bitmap.CompressFormat.PNG, 20, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file2;
    }

    public final boolean fileExists(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new File(path).exists();
    }

    @NotNull
    public final File getAppCacheRootFile(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getExternalCacheDir() != null) {
            File externalCacheDir = context.getExternalCacheDir();
            Intrinsics.checkNotNull(externalCacheDir);
            Intrinsics.checkNotNull(externalCacheDir);
            return externalCacheDir;
        }
        File externalCacheDir2 = context.getExternalCacheDir();
        File cacheDir = externalCacheDir2 == null ? context.getCacheDir() : externalCacheDir2;
        Intrinsics.checkNotNull(cacheDir);
        return cacheDir;
    }

    @NotNull
    public final File getAppRootFile(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getExternalFilesDir("") != null) {
            File externalFilesDir = context.getExternalFilesDir("");
            Intrinsics.checkNotNull(externalFilesDir);
            Intrinsics.checkNotNull(externalFilesDir);
            return externalFilesDir;
        }
        File externalCacheDir = context.getExternalCacheDir();
        File cacheDir = externalCacheDir == null ? context.getCacheDir() : externalCacheDir;
        Intrinsics.checkNotNull(cacheDir);
        return cacheDir;
    }

    @NotNull
    public final File getBinDirFile() {
        return new File(getAppRootFile(QCApplication.INSTANCE.getCONTEXT()), "dfu");
    }

    @NotNull
    public final File getCustomDialDirFile() {
        return new File(getAppRootFile(QCApplication.INSTANCE.getCONTEXT()), SchedulerSupport.CUSTOM);
    }

    @Nullable
    public final File getFileFromBytes(@Nullable byte[] bytes, @Nullable String outputFile) throws Throwable {
        File file;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                try {
                    file = new File(outputFile);
                    try {
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                        try {
                            bufferedOutputStream2.write(bytes);
                            bufferedOutputStream2.close();
                        } catch (Exception e) {
                            e = e;
                            bufferedOutputStream = bufferedOutputStream2;
                            e.printStackTrace();
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            return file;
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = bufferedOutputStream2;
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    file = null;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            return file;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final long getFileLength(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    @NotNull
    public final String[] getFilesList(@Nullable String dir) {
        String[] list = new File(dir).list();
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        return list;
    }

    public final int getFilesNumber(@Nullable String dir) {
        return new File(dir).listFiles().length;
    }

    @NotNull
    public final File getGuideDirFile() {
        return new File(getAppRootFile(QCApplication.INSTANCE.getCONTEXT()), "guide");
    }

    @NotNull
    public final String getInternalAppPath(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @NotNull
    public final String getInternalPath() {
        String absolutePath = Environment.getDataDirectory().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @NotNull
    public final File getLogDirFile() {
        return new File(getAppRootFile(QCApplication.INSTANCE.getCONTEXT()), "log");
    }

    @NotNull
    public final File getMusicDirFile() {
        return new File(getAppRootFile(QCApplication.INSTANCE.getCONTEXT()), "music");
    }

    @NotNull
    public final File getRecordDirFile() {
        return new File(getAppRootFile(QCApplication.INSTANCE.getCONTEXT()), "record");
    }

    @NotNull
    public final File getWatchFaceDirFile() {
        return new File(getAppRootFile(QCApplication.INSTANCE.getCONTEXT()), "face");
    }

    public final void moveFile(@Nullable String oldPath, @Nullable String newPath) throws Throwable {
        copyFile(oldPath, newPath);
        deleteFile(oldPath);
    }

    @Nullable
    public final byte[] readBytes(@Nullable String path) {
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            if (fileInputStream.getChannel().size() <= 0) {
                return null;
            }
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            return bArr;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final String readContents(@Nullable String path, @Nullable String format) {
        FileInputStream fileInputStream;
        if (format == null) {
            format = "utf-8";
        }
        File file = new File(path);
        InputStreamReader inputStreamReader = null;
        if (!file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            fileInputStream = null;
        }
        try {
            inputStreamReader = new InputStreamReader(fileInputStream, format);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        StringBuilder sb = new StringBuilder("");
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append("\n");
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        return sb.toString();
    }

    @NotNull
    public final String readResource(@NotNull Context context, int id, @Nullable String format) {
        InputStreamReader inputStreamReader;
        Intrinsics.checkNotNullParameter(context, "context");
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(id);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        try {
            inputStreamReader = new InputStreamReader(inputStreamOpenRawResource, format);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            inputStreamReader = null;
        }
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        StringBuilder sb = new StringBuilder("");
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append("\n");
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void saveFileToPath(@NotNull File sourceFile, @NotNull String destinationPath) {
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        Intrinsics.checkNotNullParameter(destinationPath, "destinationPath");
        try {
            File file = new File(destinationPath);
            FileInputStream fileInputStream = new FileInputStream(sourceFile);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            FileChannel channel = fileInputStream.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
            FileChannel channel2 = fileOutputStream.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel2, "getChannel(...)");
            channel2.transferFrom(channel, 0L, channel.size());
            channel.close();
            channel2.close();
            fileInputStream.close();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void writeToFile(@NotNull String content, @NotNull String path, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        File file = new File(path + "/" + fileName);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (!file.exists()) {
            createFile(path, fileName);
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(randomAccessFile.length());
            byte[] bytes = (content + "\n").getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            randomAccessFile.write(bytes);
            randomAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public final void writeToFile1(@NotNull byte[] data, @NotNull String path, @NotNull String fileName) throws Throwable {
        File parentFile;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        File file = new File(path + "/" + fileName);
        File parentFile2 = file.getParentFile();
        BufferedOutputStream bufferedOutputStream = null;
        Boolean boolValueOf = parentFile2 != null ? Boolean.valueOf(parentFile2.exists()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue() && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (!file.exists()) {
            createFile(path, fileName);
        }
        try {
            try {
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file, true));
                    try {
                        bufferedOutputStream2.write(data);
                        bufferedOutputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        bufferedOutputStream = bufferedOutputStream2;
                        e.printStackTrace();
                        if (bufferedOutputStream == null) {
                        } else {
                            bufferedOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean deleteFile(@Nullable String path) {
        File file = new File(path);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        file.delete();
        return true;
    }

    public final int copy(@NotNull InputStream from, @NotNull OutputStream to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = from.read(bArr);
                    if (i != -1) {
                        to.write(bArr, 0, i);
                    } else {
                        try {
                            break;
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                from.close();
                try {
                    to.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return 0;
            } catch (Throwable th) {
                try {
                    from.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                try {
                    to.close();
                    throw th;
                } catch (IOException e4) {
                    e4.printStackTrace();
                    throw th;
                }
            }
        } catch (Exception e5) {
            e5.printStackTrace();
            try {
                from.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            try {
                to.close();
                return -1;
            } catch (IOException e7) {
                e7.printStackTrace();
                return -1;
            }
        }
    }
}
