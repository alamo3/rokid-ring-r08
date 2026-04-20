package com.luck.picture.lib.loader;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.entity.MediaData;
import com.luck.picture.lib.interfaces.OnQueryAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryAllAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;
import com.luck.picture.lib.interfaces.OnQueryFilterListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.utils.MediaUtils;
import com.luck.picture.lib.utils.PictureFileUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.SortUtils;
import com.luck.picture.lib.utils.ValueOf;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalMediaPageLoader extends IBridgeMediaLoader {
    public LocalMediaPageLoader(Context context, SelectorConfig selectorConfig) {
        super(context, selectorConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFirstCoverMimeType(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFirstUri(Cursor cursor) {
        return MediaUtils.getRealPathUri(cursor.getLong(cursor.getColumnIndexOrThrow("_id")), cursor.getString(cursor.getColumnIndexOrThrow("mime_type")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFirstUrl(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("_data"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPageSelection(long j) {
        String durationCondition = getDurationCondition();
        String fileSizeCondition = getFileSizeCondition();
        String queryMimeCondition = getQueryMimeCondition();
        int i = getConfig().a;
        if (i == 0) {
            return getPageSelectionArgsForAllMediaCondition(j, queryMimeCondition, durationCondition, fileSizeCondition);
        }
        if (i == 1) {
            return getPageSelectionArgsForImageMediaCondition(j, queryMimeCondition, fileSizeCondition);
        }
        if (i == 2) {
            return getPageSelectionArgsForVideoMediaCondition(j, queryMimeCondition, durationCondition, fileSizeCondition);
        }
        if (i != 3) {
            return null;
        }
        return getPageSelectionArgsForAudioMediaCondition(j, queryMimeCondition, durationCondition, fileSizeCondition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] getPageSelectionArgs(long j) {
        int i = getConfig().a;
        if (i == 0) {
            return j == -1 ? new String[]{String.valueOf(1), String.valueOf(3)} : new String[]{String.valueOf(1), String.valueOf(3), ValueOf.toString(Long.valueOf(j))};
        }
        if (i == 1) {
            return getSelectionArgsForPageSingleMediaType(1, j);
        }
        if (i == 2) {
            return getSelectionArgsForPageSingleMediaType(3, j);
        }
        if (i != 3) {
            return null;
        }
        return getSelectionArgsForPageSingleMediaType(2, j);
    }

    private static String getPageSelectionArgsForAllMediaCondition(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=? AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    private static String getPageSelectionArgsForAudioMediaCondition(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    private static String getPageSelectionArgsForImageMediaCondition(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        if (j == -1) {
            sb.append(str);
            sb.append(") AND ");
            sb.append(str2);
            return sb.toString();
        }
        sb.append(str);
        sb.append(") AND ");
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str2);
        return sb.toString();
    }

    private static String getPageSelectionArgsForVideoMediaCondition(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    private String getSelectionArgsForAllMediaCondition(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str3);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=? AND ");
        sb.append(str);
        sb.append(") AND ");
        sb.append(str2);
        if (isWithAllQuery()) {
            return sb.toString();
        }
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    private String getSelectionArgsForAudioMediaCondition(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (isWithAllQuery()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    private String getSelectionArgsForImageMediaCondition(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (isWithAllQuery()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    private static String[] getSelectionArgsForPageSingleMediaType(int i, long j) {
        return j == -1 ? new String[]{String.valueOf(i)} : new String[]{String.valueOf(i), ValueOf.toString(Long.valueOf(j))};
    }

    private String getSelectionArgsForVideoMediaCondition(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (isWithAllQuery()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isWithAllQuery() {
        if (SdkVersionUtils.isQ()) {
            return true;
        }
        return getConfig().E0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void synchronousFirstCover(List<LocalMediaFolder> list) throws Throwable {
        for (int i = 0; i < list.size(); i++) {
            LocalMediaFolder localMediaFolder = list.get(i);
            if (localMediaFolder != null) {
                String albumFirstCover = getAlbumFirstCover(localMediaFolder.getBucketId());
                if (!TextUtils.isEmpty(albumFirstCover)) {
                    localMediaFolder.setFirstImagePath(albumFirstCover);
                }
            }
        }
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public String getAlbumFirstCover(long j) throws Throwable {
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        try {
            if (SdkVersionUtils.isR()) {
                cursorQuery = getContext().getContentResolver().query(IBridgeMediaLoader.d, new String[]{"_id", "mime_type", "_data"}, MediaUtils.createQueryArgsBundle(getPageSelection(j), getPageSelectionArgs(j), 1, 0, getSortOrder()), null);
            } else {
                cursorQuery = getContext().getContentResolver().query(IBridgeMediaLoader.d, new String[]{"_id", "mime_type", "_data"}, getPageSelection(j), getPageSelectionArgs(j), getSortOrder() + " limit 1 offset 0");
            }
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        if (!cursorQuery.moveToFirst()) {
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                        String realPathUri = SdkVersionUtils.isQ() ? MediaUtils.getRealPathUri(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"))) : cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return realPathUri;
                    }
                } catch (Exception e) {
                    cursor = cursorQuery;
                    e = e;
                    try {
                        e.printStackTrace();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        if (cursor2 != null && !cursor2.isClosed()) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    cursor2 = cursorQuery;
                    th = th2;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        return null;
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public String getSelection() {
        String durationCondition = getDurationCondition();
        String fileSizeCondition = getFileSizeCondition();
        String queryMimeCondition = getQueryMimeCondition();
        int i = getConfig().a;
        if (i == 0) {
            return getSelectionArgsForAllMediaCondition(durationCondition, fileSizeCondition, queryMimeCondition);
        }
        if (i == 1) {
            return getSelectionArgsForImageMediaCondition(fileSizeCondition, queryMimeCondition);
        }
        if (i == 2) {
            return getSelectionArgsForVideoMediaCondition(durationCondition, queryMimeCondition);
        }
        if (i != 3) {
            return null;
        }
        return getSelectionArgsForAudioMediaCondition(durationCondition, queryMimeCondition);
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public String[] getSelectionArgs() {
        int i = getConfig().a;
        if (i == 0) {
            return new String[]{String.valueOf(1), String.valueOf(3)};
        }
        if (i == 1) {
            return new String[]{String.valueOf(1)};
        }
        if (i == 2) {
            return new String[]{String.valueOf(3)};
        }
        if (i != 3) {
            return null;
        }
        return new String[]{String.valueOf(2)};
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public String getSortOrder() {
        return TextUtils.isEmpty(getConfig().b0) ? "date_modified DESC" : getConfig().b0;
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public void loadAllAlbum(final OnQueryAllAlbumListener<LocalMediaFolder> onQueryAllAlbumListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<List<LocalMediaFolder>>() { // from class: com.luck.picture.lib.loader.LocalMediaPageLoader.3
            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public List<LocalMediaFolder> doInBackground() {
                int count;
                ArrayList<LocalMediaFolder> arrayList;
                int folderTotalNum;
                String string;
                Context context;
                int i;
                Cursor cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.d, LocalMediaPageLoader.this.isWithAllQuery() ? IBridgeMediaLoader.e : IBridgeMediaLoader.f, LocalMediaPageLoader.this.getSelection(), LocalMediaPageLoader.this.getSelectionArgs(), LocalMediaPageLoader.this.getSortOrder());
                try {
                    if (cursorQuery != null) {
                        try {
                            count = cursorQuery.getCount();
                            arrayList = new ArrayList();
                        } catch (Exception e) {
                            e.printStackTrace();
                            Log.i(IBridgeMediaLoader.c, "loadAllMedia Data Error: " + e.getMessage());
                            if (!cursorQuery.isClosed()) {
                            }
                            return new ArrayList();
                        }
                        if (count > 0) {
                            if (LocalMediaPageLoader.this.isWithAllQuery()) {
                                HashMap map = new HashMap();
                                HashSet hashSet = new HashSet();
                                while (cursorQuery.moveToNext()) {
                                    if (LocalMediaPageLoader.this.getConfig().E0) {
                                        LocalMedia localMedia = LocalMediaPageLoader.this.parseLocalMedia(cursorQuery, true);
                                        if (localMedia != null) {
                                            localMedia.recycle();
                                        }
                                    }
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("bucket_id"));
                                    Long l = (Long) map.get(Long.valueOf(j));
                                    map.put(Long.valueOf(j), l == null ? 1L : Long.valueOf(l.longValue() + 1));
                                    if (!hashSet.contains(Long.valueOf(j))) {
                                        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                                        localMediaFolder.setBucketId(j);
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                        if (map.containsKey(Long.valueOf(j))) {
                                            Long l2 = (Long) map.get(Long.valueOf(j));
                                            l2.longValue();
                                            long j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                                            localMediaFolder.setFolderName(string2);
                                            localMediaFolder.setFolderTotalNum(ValueOf.toInt(l2));
                                            localMediaFolder.setFirstImagePath(MediaUtils.getRealPathUri(j2, string3));
                                            localMediaFolder.setFirstMimeType(string3);
                                            arrayList.add(localMediaFolder);
                                            hashSet = hashSet;
                                            hashSet.add(Long.valueOf(j));
                                        }
                                    }
                                }
                                folderTotalNum = 0;
                                for (LocalMediaFolder localMediaFolder2 : arrayList) {
                                    int i2 = ValueOf.toInt(map.get(Long.valueOf(localMediaFolder2.getBucketId())));
                                    localMediaFolder2.setFolderTotalNum(i2);
                                    folderTotalNum += i2;
                                }
                            } else {
                                cursorQuery.moveToFirst();
                                int i3 = 0;
                                do {
                                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                    String string6 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                    long j3 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("bucket_id"));
                                    int i4 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("count"));
                                    LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                                    localMediaFolder3.setBucketId(j3);
                                    localMediaFolder3.setFirstImagePath(string4);
                                    localMediaFolder3.setFolderName(string5);
                                    localMediaFolder3.setFirstMimeType(string6);
                                    localMediaFolder3.setFolderTotalNum(i4);
                                    arrayList.add(localMediaFolder3);
                                    i3 += i4;
                                } while (cursorQuery.moveToNext());
                                folderTotalNum = i3;
                            }
                            LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                            LocalMediaFolder localMediaFolderLoadInAppSandboxFolderFile = SandboxFileLoader.loadInAppSandboxFolderFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().Y);
                            if (localMediaFolderLoadInAppSandboxFolderFile != null) {
                                arrayList.add(localMediaFolderLoadInAppSandboxFolderFile);
                                long jLastModified = new File(localMediaFolderLoadInAppSandboxFolderFile.getFirstImagePath()).lastModified();
                                folderTotalNum += localMediaFolderLoadInAppSandboxFolderFile.getFolderTotalNum();
                                localMediaFolder4.setData(new ArrayList<>());
                                if (cursorQuery.moveToFirst()) {
                                    localMediaFolder4.setFirstImagePath(SdkVersionUtils.isQ() ? LocalMediaPageLoader.getFirstUri(cursorQuery) : LocalMediaPageLoader.getFirstUrl(cursorQuery));
                                    localMediaFolder4.setFirstMimeType(LocalMediaPageLoader.getFirstCoverMimeType(cursorQuery));
                                    if (jLastModified > (PictureMimeType.isContent(localMediaFolder4.getFirstImagePath()) ? new File(PictureFileUtils.getPath(LocalMediaPageLoader.this.getContext(), Uri.parse(localMediaFolder4.getFirstImagePath()))).lastModified() : new File(localMediaFolder4.getFirstImagePath()).lastModified())) {
                                        localMediaFolder4.setFirstImagePath(localMediaFolderLoadInAppSandboxFolderFile.getFirstImagePath());
                                        localMediaFolder4.setFirstMimeType(localMediaFolderLoadInAppSandboxFolderFile.getFirstMimeType());
                                    }
                                }
                            } else if (cursorQuery.moveToFirst()) {
                                localMediaFolder4.setFirstImagePath(SdkVersionUtils.isQ() ? LocalMediaPageLoader.getFirstUri(cursorQuery) : LocalMediaPageLoader.getFirstUrl(cursorQuery));
                                localMediaFolder4.setFirstMimeType(LocalMediaPageLoader.getFirstCoverMimeType(cursorQuery));
                            }
                            if (folderTotalNum == 0) {
                                if (!cursorQuery.isClosed()) {
                                    cursorQuery.close();
                                }
                                return arrayList;
                            }
                            SortUtils.sortFolder(arrayList);
                            localMediaFolder4.setFolderTotalNum(folderTotalNum);
                            localMediaFolder4.setBucketId(-1L);
                            if (TextUtils.isEmpty(LocalMediaPageLoader.this.getConfig().c0)) {
                                if (LocalMediaPageLoader.this.getConfig().a == SelectMimeType.ofAudio()) {
                                    context = LocalMediaPageLoader.this.getContext();
                                    i = R.string.ps_all_audio;
                                } else {
                                    context = LocalMediaPageLoader.this.getContext();
                                    i = R.string.ps_camera_roll;
                                }
                                string = context.getString(i);
                            } else {
                                string = LocalMediaPageLoader.this.getConfig().c0;
                            }
                            localMediaFolder4.setFolderName(string);
                            arrayList.add(0, localMediaFolder4);
                            if (LocalMediaPageLoader.this.getConfig().m0 && LocalMediaPageLoader.this.getConfig().a == SelectMimeType.ofAll()) {
                                LocalMediaPageLoader.this.synchronousFirstCover(arrayList);
                            }
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return arrayList;
                            cursorQuery.close();
                        }
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } else if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return new ArrayList();
                } catch (Throwable th) {
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public void onSuccess(List<LocalMediaFolder> list) {
                PictureThreadUtils.cancel(this);
                LocalMedia.destroyPool();
                OnQueryAllAlbumListener onQueryAllAlbumListener2 = onQueryAllAlbumListener;
                if (onQueryAllAlbumListener2 != null) {
                    onQueryAllAlbumListener2.onComplete(list);
                }
            }
        });
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public void loadOnlyInAppDirAllMedia(final OnQueryAlbumListener<LocalMediaFolder> onQueryAlbumListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<LocalMediaFolder>() { // from class: com.luck.picture.lib.loader.LocalMediaPageLoader.2
            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public LocalMediaFolder doInBackground() {
                return SandboxFileLoader.loadInAppSandboxFolderFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().Y);
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public void onSuccess(LocalMediaFolder localMediaFolder) {
                PictureThreadUtils.cancel(this);
                OnQueryAlbumListener onQueryAlbumListener2 = onQueryAlbumListener;
                if (onQueryAlbumListener2 != null) {
                    onQueryAlbumListener2.onComplete(localMediaFolder);
                }
            }
        });
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public void loadPageMediaData(final long j, final int i, final int i2, final OnQueryDataResultListener<LocalMedia> onQueryDataResultListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<MediaData>() { // from class: com.luck.picture.lib.loader.LocalMediaPageLoader.1
            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public MediaData doInBackground() {
                String sortOrder;
                ArrayList<LocalMedia> arrayListLoadInAppSandboxFile;
                Cursor cursorQuery = null;
                try {
                    try {
                        boolean z = true;
                        if (SdkVersionUtils.isR()) {
                            String pageSelection = LocalMediaPageLoader.this.getPageSelection(j);
                            String[] pageSelectionArgs = LocalMediaPageLoader.this.getPageSelectionArgs(j);
                            int i3 = i2;
                            cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.d, IBridgeMediaLoader.e, MediaUtils.createQueryArgsBundle(pageSelection, pageSelectionArgs, i3, (i - 1) * i3, LocalMediaPageLoader.this.getSortOrder()), null);
                        } else {
                            if (i == -1) {
                                sortOrder = LocalMediaPageLoader.this.getSortOrder();
                            } else {
                                sortOrder = LocalMediaPageLoader.this.getSortOrder() + " limit " + i2 + " offset " + ((i - 1) * i2);
                            }
                            cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.d, IBridgeMediaLoader.e, LocalMediaPageLoader.this.getPageSelection(j), LocalMediaPageLoader.this.getPageSelectionArgs(j), sortOrder);
                        }
                        if (cursorQuery == null) {
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return new MediaData();
                        }
                        ArrayList arrayList = new ArrayList();
                        if (cursorQuery.getCount() > 0) {
                            cursorQuery.moveToFirst();
                            do {
                                LocalMedia localMedia = LocalMediaPageLoader.this.parseLocalMedia(cursorQuery, false);
                                if (localMedia != null) {
                                    arrayList.add(localMedia);
                                }
                            } while (cursorQuery.moveToNext());
                        }
                        if (j == -1 && i == 1 && (arrayListLoadInAppSandboxFile = SandboxFileLoader.loadInAppSandboxFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().Y)) != null) {
                            arrayList.addAll(arrayListLoadInAppSandboxFile);
                            SortUtils.sortLocalMediaAddedTime(arrayList);
                        }
                        if (cursorQuery.getCount() <= 0) {
                            z = false;
                        }
                        MediaData mediaData = new MediaData(z, arrayList);
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return mediaData;
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(IBridgeMediaLoader.c, "loadMedia Page Data Error: " + e.getMessage());
                        MediaData mediaData2 = new MediaData();
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return mediaData2;
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                throw th;
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public void onSuccess(MediaData mediaData) {
                PictureThreadUtils.cancel(this);
                OnQueryDataResultListener onQueryDataResultListener2 = onQueryDataResultListener;
                if (onQueryDataResultListener2 != null) {
                    ArrayList<LocalMedia> arrayList = mediaData.data;
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    onQueryDataResultListener2.onComplete(arrayList, mediaData.isHasNextMore);
                }
            }
        });
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public LocalMedia parseLocalMedia(Cursor cursor, boolean z) {
        String str;
        int i;
        long j;
        String[] strArr = IBridgeMediaLoader.e;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(strArr[0]);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(strArr[1]);
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(strArr[2]);
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow(strArr[3]);
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(strArr[4]);
        int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(strArr[5]);
        int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(strArr[6]);
        int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow(strArr[7]);
        int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow(strArr[8]);
        int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(strArr[9]);
        int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow(strArr[10]);
        int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow(strArr[11]);
        long j2 = cursor.getLong(columnIndexOrThrow);
        String string = cursor.getString(columnIndexOrThrow3);
        String string2 = cursor.getString(columnIndexOrThrow2);
        String realPathUri = SdkVersionUtils.isQ() ? MediaUtils.getRealPathUri(j2, string) : string2;
        if (TextUtils.isEmpty(string)) {
            string = PictureMimeType.ofJPEG();
        }
        if (getConfig().f0) {
            if (PictureMimeType.isHasImage(string)) {
                if (!TextUtils.isEmpty(string2) && !PictureFileUtils.isImageFileExists(string2)) {
                    return null;
                }
            } else if (!PictureFileUtils.isFileExists(string2)) {
                return null;
            }
        }
        if (string.endsWith("image/*")) {
            string = MediaUtils.getMimeTypeFromMediaUrl(string2);
            str = realPathUri;
            if (!getConfig().E && PictureMimeType.isHasGif(string)) {
                return null;
            }
        } else {
            str = realPathUri;
        }
        if (string.endsWith("image/*")) {
            return null;
        }
        if (!getConfig().F && string.startsWith(PictureMimeType.ofWEBP())) {
            return null;
        }
        if (!getConfig().G && PictureMimeType.isHasBmp(string)) {
            return null;
        }
        int i2 = cursor.getInt(columnIndexOrThrow4);
        int i3 = cursor.getInt(columnIndexOrThrow5);
        int i4 = cursor.getInt(columnIndexOrThrow12);
        if (i4 == 90 || i4 == 270) {
            i = cursor.getInt(columnIndexOrThrow5);
            i3 = cursor.getInt(columnIndexOrThrow4);
        } else {
            i = i2;
        }
        long j3 = cursor.getLong(columnIndexOrThrow6);
        long j4 = cursor.getLong(columnIndexOrThrow7);
        String string3 = cursor.getString(columnIndexOrThrow8);
        String string4 = cursor.getString(columnIndexOrThrow9);
        long j5 = cursor.getLong(columnIndexOrThrow10);
        long j6 = cursor.getLong(columnIndexOrThrow11);
        if (TextUtils.isEmpty(string4)) {
            string4 = PictureMimeType.getUrlToFileName(string2);
        }
        if (getConfig().D0 && j4 > 0 && j4 < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return null;
        }
        if (PictureMimeType.isHasVideo(string) || PictureMimeType.isHasAudio(string)) {
            if (getConfig().r > 0) {
                j = j6;
                if (j3 < getConfig().r) {
                    return null;
                }
            } else {
                j = j6;
            }
            if (getConfig().q > 0 && j3 > getConfig().q) {
                return null;
            }
            if (getConfig().D0 && j3 <= 0) {
                return null;
            }
        } else {
            j = j6;
        }
        LocalMedia localMediaObtain = z ? LocalMedia.obtain() : LocalMedia.create();
        localMediaObtain.setId(j2);
        localMediaObtain.setBucketId(j5);
        localMediaObtain.setPath(str);
        localMediaObtain.setRealPath(string2);
        localMediaObtain.setFileName(string4);
        localMediaObtain.setParentFolderName(string3);
        localMediaObtain.setDuration(j3);
        localMediaObtain.setChooseModel(getConfig().a);
        localMediaObtain.setMimeType(string);
        localMediaObtain.setWidth(i);
        localMediaObtain.setHeight(i3);
        localMediaObtain.setSize(j4);
        localMediaObtain.setDateAddedTime(j);
        OnQueryFilterListener onQueryFilterListener = this.b.k1;
        if (onQueryFilterListener == null || !onQueryFilterListener.onFilter(localMediaObtain)) {
            return localMediaObtain;
        }
        return null;
    }
}
