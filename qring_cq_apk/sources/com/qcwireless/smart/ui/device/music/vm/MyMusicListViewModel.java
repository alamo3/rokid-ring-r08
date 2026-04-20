package com.qcwireless.smart.ui.device.music.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.device.MusicRepository;
import com.qcwireless.smart.ui.base.repository.entity.MusicToDeviceEntity;
import com.qcwireless.smart.ui.device.music.bean.Song;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00130\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/vm/MyMusicListViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "musicRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;)V", "", "menuId", "", "queryMusicsByMenuId", "(J)V", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", "song", "deleteFromMenu", "(Lcom/qcwireless/smart/ui/device/music/bean/Song;J)V", "", "menuName", "updateMenuName", "(Ljava/lang/String;J)V", "", "songs", "removeMenu", "(JLjava/util/List;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "b", "Ljava/util/List;", "getMenuMusicList", "()Ljava/util/List;", "menuMusicList", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiMusicRefresh", "Landroidx/lifecycle/LiveData;", "getUiMusicRefresh", "()Landroidx/lifecycle/LiveData;", "uiMusicRefresh", "MusicUi", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MyMusicListViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public MusicRepository musicRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List menuMusicList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiMusicRefresh;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/vm/MyMusicListViewModel$MusicUi;", "", "(Lcom/qcwireless/smart/ui/device/music/vm/MyMusicListViewModel;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MusicUi {
        public MusicUi() {
        }
    }

    public MyMusicListViewModel(@NotNull MusicRepository musicRepository) {
        Intrinsics.checkNotNullParameter(musicRepository, "musicRepository");
        this.musicRepository = musicRepository;
        this.menuMusicList = new ArrayList();
        this._uiMusicRefresh = new MutableLiveData();
    }

    public final void deleteFromMenu(@NotNull final Song song, final long menuId) {
        Intrinsics.checkNotNullParameter(song, "song");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyMusicListViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MyMusicListViewModel.deleteFromMenu.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MyMusicListViewModel myMusicListViewModel) {
                invoke2(myMusicListViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MyMusicListViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                MusicToDeviceEntity musicToDeviceEntityQueryMusicByNameAndId = ktxRunOnBgSingle.musicRepository.queryMusicByNameAndId(song.getName());
                if (musicToDeviceEntityQueryMusicByNameAndId != null) {
                    musicToDeviceEntityQueryMusicByNameAndId.setSongMenuId(0L);
                    musicToDeviceEntityQueryMusicByNameAndId.setSongMenuName("");
                    ktxRunOnBgSingle.musicRepository.updateMusic(musicToDeviceEntityQueryMusicByNameAndId);
                }
                ktxRunOnBgSingle.queryMusicsByMenuId(menuId);
            }
        });
    }

    @NotNull
    public final List<Song> getMenuMusicList() {
        return this.menuMusicList;
    }

    @NotNull
    public final LiveData<List<Song>> getUiMusicRefresh() {
        return this._uiMusicRefresh;
    }

    public final void queryMusicsByMenuId(final long menuId) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyMusicListViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MyMusicListViewModel.queryMusicsByMenuId.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MyMusicListViewModel myMusicListViewModel) {
                invoke2(myMusicListViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MyMusicListViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList arrayList = new ArrayList();
                for (MusicToDeviceEntity musicToDeviceEntity : ktxRunOnBgSingle.musicRepository.queryMusicsByMenusId(menuId)) {
                    Song song = new Song();
                    song.setAlbumId(musicToDeviceEntity.getAlbumId());
                    song.setDuration(musicToDeviceEntity.getDuration());
                    song.setName(musicToDeviceEntity.getMusicName());
                    song.setPath(musicToDeviceEntity.getPath());
                    song.setSinger(musicToDeviceEntity.getSinger());
                    song.setSize(musicToDeviceEntity.getSize());
                    arrayList.add(song);
                }
                ktxRunOnBgSingle._uiMusicRefresh.postValue(arrayList);
            }
        });
    }

    public final void removeMenu(final long menuId, @NotNull final List<Song> songs) {
        Intrinsics.checkNotNullParameter(songs, "songs");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyMusicListViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MyMusicListViewModel.removeMenu.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MyMusicListViewModel myMusicListViewModel) {
                invoke2(myMusicListViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MyMusicListViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.musicRepository.removeMenu(menuId, songs);
            }
        });
    }

    public final void updateMenuName(@NotNull final String menuName, final long menuId) {
        Intrinsics.checkNotNullParameter(menuName, "menuName");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MyMusicListViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MyMusicListViewModel.updateMenuName.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MyMusicListViewModel myMusicListViewModel) {
                invoke2(myMusicListViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MyMusicListViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.musicRepository.updateMenuName(menuName, menuId);
            }
        });
    }
}
