package com.qcwireless.smart.ui.device.music.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.spp.RtkMusicSpp;
import com.oudmon.ble.base.bluetooth.spp.bean.MySongInfo;
import com.oudmon.ble.base.bluetooth.spp.jieli.BleMusicHandle;
import com.oudmon.ble.base.bluetooth.spp.jieli.SppHandle;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.dialog.bean.ListDataBean;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.device.MusicRepository;
import com.qcwireless.smart.ui.base.repository.entity.MusicToDeviceEntity;
import com.qcwireless.smart.ui.base.repository.entity.SongMenuEntity;
import com.qcwireless.smart.ui.device.contact.bean.PinYinStringHelper;
import com.qcwireless.smart.ui.device.music.bean.MenuSongBean;
import com.qcwireless.smart.ui.device.music.bean.MusicToDeviceBean;
import com.qcwireless.smart.ui.device.music.bean.Song;
import com.squareup.moshi.Json;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ+\u0010\u0015\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b!\u0010 J\u001b\u0010#\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\"0\u000f¢\u0006\u0004\b#\u0010\u001bJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\fJ\r\u0010%\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010/\u001a\b\u0012\u0004\u0012\u00020)0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u001bR(\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010\u001bR(\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010+\u001a\u0004\b5\u0010-\"\u0004\b6\u0010\u001bR(\u0010<\u001a\b\u0012\u0004\u0012\u0002080\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010+\u001a\u0004\b:\u0010-\"\u0004\b;\u0010\u001bR.\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010I\u001a\b\u0012\u0004\u0012\u00020E0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010+\u001a\u0004\bG\u0010-\"\u0004\bH\u0010\u001bR\u001e\u0010N\u001a\f\u0012\b\u0012\u00060KR\u00020\u00000J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020O0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010MR \u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000f0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010MR \u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010MR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00130J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010MR\u001b\u0010[\u001a\f\u0012\b\u0012\u00060KR\u00020\u00000X8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020O0X8F¢\u0006\u0006\u001a\u0004\b\\\u0010ZR\u001d\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u000f0X8F¢\u0006\u0006\u001a\u0004\b^\u0010ZR\u001d\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0X8F¢\u0006\u0006\u001a\u0004\b`\u0010ZR\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00130X8F¢\u0006\u0006\u001a\u0004\bb\u0010Z¨\u0006e"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/vm/MusicManagerViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "musicRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;)V", "", "name", "", "addSongMenu", "(Ljava/lang/String;)V", "queryAllMenus", "()V", "queryAllMusicNoMenus", "queryAddToDevice", "", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", "list", "menuName", "", "menuId", "addMusicToMenus", "(Ljava/util/List;Ljava/lang/String;I)V", "song", "addSingleMusicToMenus", "(Lcom/qcwireless/smart/ui/device/music/bean/Song;Ljava/lang/String;I)V", "deleteMusic", "(Ljava/util/List;)V", "deleteSingleMusic", "(Lcom/qcwireless/smart/ui/device/music/bean/Song;)V", "position", "deleteSingMusicJieLi", "(Lcom/qcwireless/smart/ui/device/music/bean/Song;I)V", "deleteSingMusicJieLiBle", "Lcom/oudmon/ble/base/bluetooth/spp/bean/MySongInfo;", "addMusics", "deleteMusicsByAddress", "existsMusic", "()I", "a", "Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "Lcom/qcwireless/smart/ui/device/music/bean/MenuSongBean;", "b", "Ljava/util/List;", "getMenusList", "()Ljava/util/List;", "setMenusList", "menusList", "c", "getDeviceMusicList", "setDeviceMusicList", "deviceMusicList", "d", "getAddList", "setAddList", "addList", "Lcom/qcwireless/smart/base/dialog/bean/ListDataBean;", "e", "getMenusDialogList", "setMenusDialogList", "menusDialogList", "", "f", "Ljava/util/Map;", "getDeviceMusicMap", "()Ljava/util/Map;", "setDeviceMusicMap", "(Ljava/util/Map;)V", "deviceMusicMap", "Lcom/qcwireless/smart/ui/device/music/bean/MusicToDeviceBean;", "g", "getBlockingQueue", "setBlockingQueue", "blockingQueue", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/music/vm/MusicManagerViewModel$MusicUi;", "h", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "", "i", "_uiAddMenuState", "j", "_uiRefresh", "k", "_uiMusicRefresh", "l", "_uiAddToDeviceRefresh", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getAddMusicState", "addMusicState", "getUiRefresh", "uiRefresh", "getUiMusicRefresh", "uiMusicRefresh", "getUiAddToDeviceRefresh", "uiAddToDeviceRefresh", "MusicUi", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MusicManagerViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public MusicRepository musicRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List menusList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List deviceMusicList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List addList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List menusDialogList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Map deviceMusicMap;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List blockingQueue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MutableLiveData _uiAddMenuState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MutableLiveData _uiRefresh;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final MutableLiveData _uiMusicRefresh;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final MutableLiveData _uiAddToDeviceRefresh;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/vm/MusicManagerViewModel$MusicUi;", "", "(Lcom/qcwireless/smart/ui/device/music/vm/MusicManagerViewModel;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MusicUi {
        public MusicUi() {
        }
    }

    public MusicManagerViewModel(@NotNull MusicRepository musicRepository) {
        Intrinsics.checkNotNullParameter(musicRepository, "musicRepository");
        this.musicRepository = musicRepository;
        this.menusList = new ArrayList();
        this.deviceMusicList = new ArrayList();
        this.addList = new ArrayList();
        this.menusDialogList = new ArrayList();
        this.deviceMusicMap = new LinkedHashMap();
        this.blockingQueue = new ArrayList();
        this._uiState = new MutableLiveData();
        this._uiAddMenuState = new MutableLiveData();
        this._uiRefresh = new MutableLiveData();
        this._uiMusicRefresh = new MutableLiveData();
        this._uiAddToDeviceRefresh = new MutableLiveData();
    }

    public final void addMusicToMenus(@NotNull final List<Song> list, @NotNull final String menuName, final int menuId) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(menuName, "menuName");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.addMusicToMenus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                Iterator<Song> it = list.iterator();
                while (it.hasNext()) {
                    MusicToDeviceEntity musicToDeviceEntityQueryMusicByNameAndId = ktxRunOnBgSingle.musicRepository.queryMusicByNameAndId(it.next().getName());
                    if (musicToDeviceEntityQueryMusicByNameAndId != null) {
                        musicToDeviceEntityQueryMusicByNameAndId.setSongMenuName(menuName);
                        musicToDeviceEntityQueryMusicByNameAndId.setSongMenuId(menuId);
                        ktxRunOnBgSingle.musicRepository.updateMusic(musicToDeviceEntityQueryMusicByNameAndId);
                    }
                }
                ktxRunOnBgSingle.queryAllMusicNoMenus();
            }
        });
    }

    public final void addMusics(@NotNull final List<MySongInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.addMusics.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                String songName;
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.getDeviceMusicMap().clear();
                ArrayList arrayList = new ArrayList();
                for (MySongInfo mySongInfo : list) {
                    Song song = new Song();
                    String songName2 = mySongInfo.e;
                    Intrinsics.checkNotNullExpressionValue(songName2, "songName");
                    if (songName2.length() > 0 && (songName = mySongInfo.e) != null) {
                        try {
                            Intrinsics.checkNotNullExpressionValue(songName, "songName");
                            song.setName(StringsKt.replace$default(songName, Json.UNSET_NAME, "", false, 4, (Object) null));
                            song.setSongIndexInFileList(mySongInfo.c);
                            byte[] songNameBuffer = mySongInfo.g;
                            Intrinsics.checkNotNullExpressionValue(songNameBuffer, "songNameBuffer");
                            song.setSongNameBuffer(songNameBuffer);
                            String headChar = PinYinStringHelper.getHeadChar(song.getName());
                            Intrinsics.checkNotNullExpressionValue(headChar, "getHeadChar(...)");
                            song.setFirstName(headChar);
                            arrayList.add(song);
                            ktxRunOnBgSingle.getDeviceMusicMap().put(song.getName(), mySongInfo);
                        } catch (Exception unused) {
                        }
                    }
                }
                List<Song> listQueryAllMusic = ktxRunOnBgSingle.musicRepository.queryAllMusic();
                final ArrayList arrayList2 = new ArrayList();
                for (Song song2 : listQueryAllMusic) {
                    if (ktxRunOnBgSingle.getDeviceMusicMap().get(song2.getName()) == null) {
                        arrayList2.add(song2);
                    }
                }
                if (arrayList2.size() > 0) {
                    ThreadExtKt.ktxRunOnBgSingle(ktxRunOnBgSingle, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.addMusics.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                            invoke2(musicManagerViewModel);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle2) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle2, "$this$ktxRunOnBgSingle");
                            Iterator<Song> it = arrayList2.iterator();
                            while (it.hasNext()) {
                                ktxRunOnBgSingle2.musicRepository.deleteMusicByName(it.next().getName());
                            }
                        }
                    });
                }
                ktxRunOnBgSingle.musicRepository.addMusicList(arrayList);
                if (list.size() == 0) {
                    XLog.i("delete music");
                    ktxRunOnBgSingle.musicRepository.deleteMusicByAddress(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                }
            }
        });
    }

    public final void addSingleMusicToMenus(@NotNull final Song song, @NotNull final String menuName, final int menuId) {
        Intrinsics.checkNotNullParameter(song, "song");
        Intrinsics.checkNotNullParameter(menuName, "menuName");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.addSingleMusicToMenus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                MusicToDeviceEntity musicToDeviceEntityQueryMusicByNameAndId = ktxRunOnBgSingle.musicRepository.queryMusicByNameAndId(song.getName());
                if (musicToDeviceEntityQueryMusicByNameAndId != null) {
                    musicToDeviceEntityQueryMusicByNameAndId.setSongMenuName(menuName);
                    musicToDeviceEntityQueryMusicByNameAndId.setSongMenuId(menuId);
                    ktxRunOnBgSingle.musicRepository.updateMusic(musicToDeviceEntityQueryMusicByNameAndId);
                }
                ktxRunOnBgSingle.queryAllMusicNoMenus();
            }
        });
    }

    public final void addSongMenu(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.addSongMenu.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                SongMenuEntity songMenuEntity = new SongMenuEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), new DateUtil().getUnixTimestamp(), name);
                XLog.i(songMenuEntity);
                if (ktxRunOnBgSingle.musicRepository.saveMusicMenu(songMenuEntity) > 0) {
                    ktxRunOnBgSingle._uiAddMenuState.postValue(Boolean.TRUE);
                } else {
                    ktxRunOnBgSingle._uiAddMenuState.postValue(Boolean.FALSE);
                }
            }
        });
    }

    public final void deleteMusic(@NotNull final List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.deleteMusic.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                for (Song song : list) {
                    MySongInfo mySongInfo = ktxRunOnBgSingle.getDeviceMusicMap().get(song.getName());
                    XLog.i(mySongInfo);
                    if (mySongInfo != null) {
                        RtkMusicSpp.getInstance().deleteSingleSongFromDevice(mySongInfo.c, mySongInfo.g);
                        XLog.i(mySongInfo.c + mySongInfo.e);
                    }
                    ktxRunOnBgSingle.musicRepository.deleteMusic(song.getName());
                }
                ktxRunOnBgSingle.queryAllMusicNoMenus();
            }
        });
    }

    public final void deleteMusicsByAddress() {
        this.musicRepository.deleteMusicByAddress(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    public final void deleteSingMusicJieLi(@NotNull Song song, int position) {
        Intrinsics.checkNotNullParameter(song, "song");
        if (StringsKt.endsWith$default(song.getName(), ".mp3", false, 2, (Object) null)) {
            SppHandle.getInstance().deleteMusic(position, song.getName());
        } else {
            SppHandle.getInstance().deleteMusic(position, song.getName() + ".mp3");
        }
        SppHandle.getInstance().deleteMusic(position, song.getName() + ".mp3");
    }

    public final void deleteSingMusicJieLiBle(@NotNull Song song, int position) {
        Intrinsics.checkNotNullParameter(song, "song");
        XLog.i(song.getName());
        if (StringsKt.endsWith$default(song.getName(), ".mp3", false, 2, (Object) null)) {
            XLog.i("1");
            BleMusicHandle.getInstance().deleteMusic(position, song.getName());
            return;
        }
        BleMusicHandle.getInstance().deleteMusic(position, song.getName() + ".mp3");
    }

    public final void deleteSingleMusic(@NotNull final Song song) {
        Intrinsics.checkNotNullParameter(song, "song");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.deleteSingleMusic.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.musicRepository.deleteMusic(song.getName());
                MySongInfo mySongInfo = ktxRunOnBgSingle.getDeviceMusicMap().get(song.getName());
                XLog.i(mySongInfo);
                if (mySongInfo != null) {
                    RtkMusicSpp.getInstance().deleteSingleSongFromDevice(mySongInfo.c, mySongInfo.g);
                    XLog.i(mySongInfo.c + "-" + mySongInfo.e);
                }
                ktxRunOnBgSingle.queryAllMusicNoMenus();
            }
        });
    }

    public final int existsMusic() {
        return this.musicRepository.queryExistsMusic();
    }

    @NotNull
    public final List<Song> getAddList() {
        return this.addList;
    }

    @NotNull
    public final LiveData<Boolean> getAddMusicState() {
        return this._uiAddMenuState;
    }

    @NotNull
    public final List<MusicToDeviceBean> getBlockingQueue() {
        return this.blockingQueue;
    }

    @NotNull
    public final List<Song> getDeviceMusicList() {
        return this.deviceMusicList;
    }

    @NotNull
    public final Map<String, MySongInfo> getDeviceMusicMap() {
        return this.deviceMusicMap;
    }

    @NotNull
    public final List<ListDataBean> getMenusDialogList() {
        return this.menusDialogList;
    }

    @NotNull
    public final List<MenuSongBean> getMenusList() {
        return this.menusList;
    }

    @NotNull
    public final LiveData<Integer> getUiAddToDeviceRefresh() {
        return this._uiAddToDeviceRefresh;
    }

    @NotNull
    public final LiveData<List<Song>> getUiMusicRefresh() {
        return this._uiMusicRefresh;
    }

    @NotNull
    public final LiveData<List<MenuSongBean>> getUiRefresh() {
        return this._uiRefresh;
    }

    @NotNull
    public final LiveData<MusicUi> getUiState() {
        return this._uiState;
    }

    public final void queryAddToDevice() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.queryAddToDevice.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                List<Song> listQueryAllMusic = ktxRunOnBgSingle.musicRepository.queryAllMusic();
                ktxRunOnBgSingle.getBlockingQueue().clear();
                XLog.i(Integer.valueOf(ktxRunOnBgSingle.getBlockingQueue().size()));
                for (Song song : listQueryAllMusic) {
                    if (ktxRunOnBgSingle.getDeviceMusicMap().get(song.getName()) == null) {
                        MusicToDeviceBean musicToDeviceBean = new MusicToDeviceBean();
                        if (song.getPath().length() != 0) {
                            musicToDeviceBean.setFilePath(song.getPath());
                            XLog.i(musicToDeviceBean);
                            ktxRunOnBgSingle.getBlockingQueue().add(musicToDeviceBean);
                        }
                    }
                }
                ktxRunOnBgSingle._uiAddToDeviceRefresh.postValue(1);
            }
        });
    }

    public final void queryAllMenus() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.queryAllMenus.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList arrayList = new ArrayList();
                for (SongMenuEntity songMenuEntity : ktxRunOnBgSingle.musicRepository.queryAllMenus()) {
                    List<MusicToDeviceEntity> listQueryMusicsByMenusId = ktxRunOnBgSingle.musicRepository.queryMusicsByMenusId(songMenuEntity.getMenuId());
                    MenuSongBean menuSongBean = new MenuSongBean();
                    menuSongBean.setMenuName(songMenuEntity.getMenuName());
                    menuSongBean.setMenuId((int) songMenuEntity.getMenuId());
                    menuSongBean.setSongCounts(listQueryMusicsByMenusId.size());
                    arrayList.add(menuSongBean);
                }
                ktxRunOnBgSingle._uiRefresh.postValue(arrayList);
            }
        });
    }

    public final void queryAllMusicNoMenus() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicManagerViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicManagerViewModel.queryAllMusicNoMenus.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicManagerViewModel musicManagerViewModel) {
                invoke2(musicManagerViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicManagerViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiMusicRefresh.postValue(ktxRunOnBgSingle.musicRepository.queryAllMusic());
            }
        });
    }

    public final void setAddList(@NotNull List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addList = list;
    }

    public final void setBlockingQueue(@NotNull List<MusicToDeviceBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.blockingQueue = list;
    }

    public final void setDeviceMusicList(@NotNull List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deviceMusicList = list;
    }

    public final void setDeviceMusicMap(@NotNull Map<String, MySongInfo> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.deviceMusicMap = map;
    }

    public final void setMenusDialogList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.menusDialogList = list;
    }

    public final void setMenusList(@NotNull List<MenuSongBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.menusList = list;
    }
}
