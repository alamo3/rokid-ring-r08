package com.qcwireless.smart.ui.base.repository.device;

import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.FinishMusicAddFirstEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcMusicManagerDao;
import com.qcwireless.smart.ui.base.repository.dao.QcMusicMenuDao;
import com.qcwireless.smart.ui.base.repository.entity.MusicToDeviceEntity;
import com.qcwireless.smart.ui.base.repository.entity.SongMenuEntity;
import com.qcwireless.smart.ui.device.contact.bean.PinYinStringHelper;
import com.qcwireless.smart.ui.device.music.bean.MusicSortComparator;
import com.qcwireless.smart.ui.device.music.bean.Song;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 k2\u00020\u0001:\u0001lB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u0004\u0018\u00010\u001d2\u0006\u0010!\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0$¢\u0006\u0004\b%\u0010\u000fJ\u001b\u0010(\u001a\b\u0012\u0004\u0012\u00020'0$2\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u001b\u0010,\u001a\u00020+2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020+2\u0006\u0010.\u001a\u00020'¢\u0006\u0004\b/\u00100J\u0013\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b1\u0010\u000fJ\r\u00102\u001a\u00020\u0010¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0004\u0018\u00010'2\u0006\u00104\u001a\u00020\u0012¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020+2\u0006\u00104\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020+2\u0006\u00109\u001a\u00020\u0012¢\u0006\u0004\b:\u00108J\u001d\u0010<\u001a\u00020+2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=J#\u0010?\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00062\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020+2\u0006\u00104\u001a\u00020\u0012¢\u0006\u0004\bA\u00108R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR(\u0010N\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010\u000f\"\u0004\bM\u0010-R$\u0010U\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010WR\u0016\u0010\\\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010WR\u0016\u0010_\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010aR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "songid", "albumid", "Landroid/graphics/Bitmap;", "getArtworkFromFile", "(Landroid/content/Context;JJ)Landroid/graphics/Bitmap;", "", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", "getMusic", "()Ljava/util/List;", "", "time", "", "formatTime", "(I)Ljava/lang/String;", "Landroid/graphics/BitmapFactory$Options;", "options", "target", "computeSampleSize", "(Landroid/graphics/BitmapFactory$Options;I)I", "album_id", "getAlbumArt", "(Landroid/content/Context;J)Ljava/lang/String;", "Lcom/qcwireless/smart/ui/base/repository/entity/SongMenuEntity;", "musicMenu", "saveMusicMenu", "(Lcom/qcwireless/smart/ui/base/repository/entity/SongMenuEntity;)I", "menuName", "queryMenByName", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/SongMenuEntity;", "", "queryAllMenus", "menusId", "Lcom/qcwireless/smart/ui/base/repository/entity/MusicToDeviceEntity;", "queryMusicsByMenusId", "(J)Ljava/util/List;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "addMusicList", "(Ljava/util/List;)V", "entity", "updateMusic", "(Lcom/qcwireless/smart/ui/base/repository/entity/MusicToDeviceEntity;)V", "queryAllMusic", "queryExistsMusic", "()I", "musicName", "queryMusicByNameAndId", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/MusicToDeviceEntity;", "deleteMusic", "(Ljava/lang/String;)V", "address", "deleteMusicByAddress", "menuId", "updateMenuName", "(Ljava/lang/String;J)V", "songs", "removeMenu", "(JLjava/util/List;)V", "deleteMusicByName", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMusicManagerDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMusicManagerDao;", "qcMusicManagerDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMusicMenuDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMusicMenuDao;", "qcMusicMenuDao", "c", "Ljava/util/List;", "getList", "setList", "list", "d", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", "getSong", "()Lcom/qcwireless/smart/ui/device/music/bean/Song;", "setSong", "(Lcom/qcwireless/smart/ui/device/music/bean/Song;)V", "song", "e", "Ljava/lang/String;", "name", "f", "singer", "g", "path", "h", "I", "duration", "i", "J", "size", "j", "albumId", "k", "id", "Landroid/net/Uri;", "l", "Landroid/net/Uri;", "albumArtUri", "m", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MusicRepository {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static List n = new ArrayList();
    public static final Lazy o = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<MusicRepository>() { // from class: com.qcwireless.smart.ui.base.repository.device.MusicRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MusicRepository invoke() {
            return new MusicRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcMusicManagerDao qcMusicManagerDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcMusicMenuDao qcMusicMenuDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List list;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Song song;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String singer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String path;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int duration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long size;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public long albumId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long id;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Uri albumArtUri;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "songName", "", "", "getSongName", "()Ljava/util/List;", "setSongName", "(Ljava/util/List;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MusicRepository getGetInstance() {
            return (MusicRepository) MusicRepository.o.getValue();
        }

        @NotNull
        public final List<String> getSongName() {
            return MusicRepository.n;
        }

        public final void setSongName(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            MusicRepository.n = list;
        }

        private Companion() {
        }
    }

    public MusicRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.qcMusicManagerDao = companion.getDatabase(companion2.getCONTEXT()).qcMusicManagerDao();
        this.qcMusicMenuDao = companion.getDatabase(companion2.getCONTEXT()).qcMusicMenuDao();
        this.list = new ArrayList();
        this.name = "";
        this.singer = "";
        this.path = "";
        Uri uri = Uri.parse("content://media/external/audio/albumart");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.albumArtUri = uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.graphics.Bitmap getArtworkFromFile(android.content.Context r5, long r6, long r8) {
        /*
            r4 = this;
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 >= 0) goto L13
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto Lb
            goto L13
        Lb:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Must specify an album or a song id"
            r5.<init>(r6)
            throw r5
        L13:
            r0 = 0
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.io.FileNotFoundException -> L4b
            r1.<init>()     // Catch: java.io.FileNotFoundException -> L4b
            java.lang.String r3 = "r"
            if (r2 >= 0) goto L4d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> L4b
            r8.<init>()     // Catch: java.io.FileNotFoundException -> L4b
            java.lang.String r9 = "content://media/external/audio/media/"
            r8.append(r9)     // Catch: java.io.FileNotFoundException -> L4b
            r8.append(r6)     // Catch: java.io.FileNotFoundException -> L4b
            java.lang.String r6 = "/albumart"
            r8.append(r6)     // Catch: java.io.FileNotFoundException -> L4b
            java.lang.String r6 = r8.toString()     // Catch: java.io.FileNotFoundException -> L4b
            android.net.Uri r6 = android.net.Uri.parse(r6)     // Catch: java.io.FileNotFoundException -> L4b
            java.lang.String r7 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)     // Catch: java.io.FileNotFoundException -> L4b
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: java.io.FileNotFoundException -> L4b
            android.os.ParcelFileDescriptor r5 = r5.openFileDescriptor(r6, r3)     // Catch: java.io.FileNotFoundException -> L4b
            if (r5 == 0) goto L67
            java.io.FileDescriptor r5 = r5.getFileDescriptor()     // Catch: java.io.FileNotFoundException -> L4b
            goto L68
        L4b:
            r5 = move-exception
            goto L82
        L4d:
            android.net.Uri r6 = r4.albumArtUri     // Catch: java.io.FileNotFoundException -> L4b
            android.net.Uri r6 = android.content.ContentUris.withAppendedId(r6, r8)     // Catch: java.io.FileNotFoundException -> L4b
            java.lang.String r7 = "withAppendedId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)     // Catch: java.io.FileNotFoundException -> L4b
            android.content.ContentResolver r5 = r5.getContentResolver()     // Catch: java.io.FileNotFoundException -> L4b
            android.os.ParcelFileDescriptor r5 = r5.openFileDescriptor(r6, r3)     // Catch: java.io.FileNotFoundException -> L4b
            if (r5 == 0) goto L67
            java.io.FileDescriptor r5 = r5.getFileDescriptor()     // Catch: java.io.FileNotFoundException -> L4b
            goto L68
        L67:
            r5 = r0
        L68:
            r6 = 1
            r1.inSampleSize = r6     // Catch: java.io.FileNotFoundException -> L4b
            r1.inJustDecodeBounds = r6     // Catch: java.io.FileNotFoundException -> L4b
            android.graphics.BitmapFactory.decodeFileDescriptor(r5, r0, r1)     // Catch: java.io.FileNotFoundException -> L4b
            r6 = 100
            r1.inSampleSize = r6     // Catch: java.io.FileNotFoundException -> L4b
            r6 = 0
            r1.inJustDecodeBounds = r6     // Catch: java.io.FileNotFoundException -> L4b
            r1.inDither = r6     // Catch: java.io.FileNotFoundException -> L4b
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.io.FileNotFoundException -> L4b
            r1.inPreferredConfig = r6     // Catch: java.io.FileNotFoundException -> L4b
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeFileDescriptor(r5, r0, r1)     // Catch: java.io.FileNotFoundException -> L4b
            goto L85
        L82:
            r5.printStackTrace()
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.MusicRepository.getArtworkFromFile(android.content.Context, long, long):android.graphics.Bitmap");
    }

    public final void addMusicList(@NotNull List<Song> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        for (Song song : data) {
            MusicToDeviceEntity musicToDeviceEntity = new MusicToDeviceEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), song.getName(), song.getSinger(), song.getSize(), song.getDuration(), song.getPath(), song.getAlbumId(), "", 0L);
            XLog.i(musicToDeviceEntity);
            this.qcMusicManagerDao.insert(musicToDeviceEntity);
        }
        EventBus.getDefault().post(new FinishMusicAddFirstEvent());
    }

    public final int computeSampleSize(@NotNull BitmapFactory.Options options, int target) {
        Intrinsics.checkNotNullParameter(options, "options");
        int i = options.outWidth;
        int i2 = options.outHeight;
        int iMax = Math.max(i / target, i2 / target);
        if (iMax == 0) {
            return 1;
        }
        if (iMax > 1 && i > target && i / iMax < target) {
            iMax--;
        }
        return (iMax <= 1 || i2 <= target || i2 / iMax >= target) ? iMax : iMax - 1;
    }

    public final void deleteMusic(@NotNull String musicName) {
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        MusicToDeviceEntity musicToDeviceEntityQueryMusicByNameAndId = queryMusicByNameAndId(musicName);
        if (musicToDeviceEntityQueryMusicByNameAndId != null) {
            this.qcMusicManagerDao.delete(musicToDeviceEntityQueryMusicByNameAndId);
        }
    }

    public final void deleteMusicByAddress(@NotNull String address) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.qcMusicManagerDao.deleteMusics(address);
    }

    public final void deleteMusicByName(@NotNull String musicName) {
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        this.qcMusicManagerDao.deleteByMusicName(musicName);
    }

    @NotNull
    public final String formatTime(int time) {
        int i = time / 1000;
        int i2 = i % 60;
        if (i2 < 10) {
            return (i / 60) + ":0" + i2;
        }
        return (i / 60) + ":" + i2;
    }

    @Nullable
    public final String getAlbumArt(@NotNull Context context, long album_id) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://media/external/audio/albums/" + album_id), new String[]{"album_art"}, null, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0 || cursorQuery.getColumnCount() <= 0) {
            string = null;
        } else {
            cursorQuery.moveToNext();
            string = cursorQuery.getString(0);
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (string != null) {
            return string;
        }
        return null;
    }

    @NotNull
    public final List<Song> getList() {
        return this.list;
    }

    @NotNull
    public final List<Song> getMusic() {
        try {
            this.list.clear();
            StringBuffer stringBuffer = new StringBuffer();
            XLog.i(n);
            Iterator it = n.iterator();
            while (it.hasNext()) {
                stringBuffer.append((String) it.next());
            }
            Intrinsics.checkNotNullExpressionValue(stringBuffer.toString(), "toString(...)");
            Cursor cursorQuery = QCApplication.INSTANCE.getCONTEXT().getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, "title_key");
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    this.song = new Song();
                    this.name = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                    this.id = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    this.path = string;
                    this.duration = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("duration"));
                    this.size = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_size"));
                    this.albumId = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("album_id"));
                    Song song = this.song;
                    Intrinsics.checkNotNull(song);
                    song.setSinger("");
                    Song song2 = this.song;
                    Intrinsics.checkNotNull(song2);
                    song2.setPath(this.path);
                    Song song3 = this.song;
                    Intrinsics.checkNotNull(song3);
                    song3.setDuration(this.duration);
                    Song song4 = this.song;
                    Intrinsics.checkNotNull(song4);
                    song4.setSize(this.size);
                    Song song5 = this.song;
                    Intrinsics.checkNotNull(song5);
                    song5.setAlbumId(this.albumId);
                    Song song6 = this.song;
                    Intrinsics.checkNotNull(song6);
                    song6.setName(String.valueOf(this.name));
                    if (String.valueOf(this.name).length() != 0) {
                        Song song7 = this.song;
                        Intrinsics.checkNotNull(song7);
                        if (StringsKt.endsWith$default(song7.getName(), ".mp3", false, 2, (Object) null)) {
                            Song song8 = this.song;
                            Intrinsics.checkNotNull(song8);
                            String name = song8.getName();
                            Intrinsics.checkNotNull(this.song);
                            String strSubstring = name.substring(0, r4.getName().length() - 4);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            String strReplace$default = StringsKt.replace$default(strSubstring, " ", "", false, 4, (Object) null);
                            if (strReplace$default.length() > 15) {
                                strReplace$default = strReplace$default.substring(0, 15);
                                Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
                            }
                            Song song9 = this.song;
                            Intrinsics.checkNotNull(song9);
                            song9.setName(strReplace$default + ".mp3");
                            Song song10 = this.song;
                            Intrinsics.checkNotNull(song10);
                            XLog.i(song10.getName());
                            Song song11 = this.song;
                            Intrinsics.checkNotNull(song11);
                            if (song11.getPath().length() != 0) {
                                Song song12 = this.song;
                                Intrinsics.checkNotNull(song12);
                                Song song13 = this.song;
                                Intrinsics.checkNotNull(song13);
                                String headChar = PinYinStringHelper.getHeadChar(StringsKt.replace$default(song13.getName(), " ", "", false, 4, (Object) null));
                                Intrinsics.checkNotNullExpressionValue(headChar, "getHeadChar(...)");
                                song12.setFirstName(headChar);
                                Song song14 = this.song;
                                Intrinsics.checkNotNull(song14);
                                if (!PinYinStringHelper.isLetter(song14.getFirstName())) {
                                    Song song15 = this.song;
                                    Intrinsics.checkNotNull(song15);
                                    song15.setFirstName("#");
                                }
                                Song song16 = this.song;
                                Intrinsics.checkNotNull(song16);
                                XLog.i(song16.getName());
                                Song song17 = this.song;
                                Intrinsics.checkNotNull(song17);
                                if (queryMusicByNameAndId(song17.getName()) == null) {
                                    List list = this.list;
                                    Song song18 = this.song;
                                    Intrinsics.checkNotNull(song18);
                                    list.add(song18);
                                }
                            }
                        }
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Collections.sort(this.list, new MusicSortComparator());
        return this.list;
    }

    @Nullable
    public final Song getSong() {
        return this.song;
    }

    @NotNull
    public final List<SongMenuEntity> queryAllMenus() {
        return this.qcMusicMenuDao.queryMenusList(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final List<Song> queryAllMusic() {
        ArrayList arrayList = new ArrayList();
        for (MusicToDeviceEntity musicToDeviceEntity : this.qcMusicManagerDao.queryAllMusicNoMenuId(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear())) {
            Song song = new Song();
            song.setSize(musicToDeviceEntity.getSize());
            song.setName(musicToDeviceEntity.getMusicName());
            song.setSinger(musicToDeviceEntity.getSinger());
            song.setDuration(musicToDeviceEntity.getDuration());
            song.setPath(musicToDeviceEntity.getPath());
            song.setAlbumId(musicToDeviceEntity.getAlbumId());
            song.setSelect(false);
            arrayList.add(song);
        }
        return arrayList;
    }

    public final int queryExistsMusic() {
        return this.qcMusicManagerDao.queryAll(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear()).size();
    }

    @Nullable
    public final SongMenuEntity queryMenByName(@NotNull String menuName) {
        Intrinsics.checkNotNullParameter(menuName, "menuName");
        return this.qcMusicMenuDao.queryMusicMenuByMenuName(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), menuName);
    }

    @Nullable
    public final MusicToDeviceEntity queryMusicByNameAndId(@NotNull String musicName) {
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        return this.qcMusicManagerDao.queryMusicByName(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), musicName);
    }

    @NotNull
    public final List<MusicToDeviceEntity> queryMusicsByMenusId(long menusId) {
        return this.qcMusicManagerDao.queryMusicsByMenuId(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), menusId);
    }

    public final void removeMenu(long menusId, @NotNull List<Song> songs) {
        Intrinsics.checkNotNullParameter(songs, "songs");
        this.qcMusicMenuDao.deleteMenu(menusId);
        Iterator<Song> it = songs.iterator();
        while (it.hasNext()) {
            this.qcMusicManagerDao.updateMusicMenu(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), it.next().getName(), "");
        }
    }

    public final int saveMusicMenu(@NotNull SongMenuEntity musicMenu) {
        Intrinsics.checkNotNullParameter(musicMenu, "musicMenu");
        if (queryMenByName(musicMenu.getMenuName()) != null) {
            return -1;
        }
        this.qcMusicMenuDao.insert(musicMenu);
        return 1;
    }

    public final void setList(@NotNull List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }

    public final void setSong(@Nullable Song song) {
        this.song = song;
    }

    public final void updateMenuName(@NotNull String menuName, long menuId) {
        Intrinsics.checkNotNullParameter(menuName, "menuName");
        this.qcMusicMenuDao.updateMenuName(menuName, menuId);
        this.qcMusicManagerDao.updateMenuName(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), menuName, menuId);
    }

    public final void updateMusic(@NotNull MusicToDeviceEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.qcMusicManagerDao.insert(entity);
    }
}
