package com.qcwireless.smart.ui.device.music.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.event.FinishMusicAddFirstEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.device.MusicRepository;
import com.qcwireless.smart.ui.device.music.bean.Song;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\rR(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\rR(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\rR\u001e\u0010\"\u001a\f\u0012\b\u0012\u00060\u001fR\u00020\u00000\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010&\u001a\f\u0012\b\u0012\u00060\u001fR\u00020\u00000#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/device/music/vm/MusicSelectViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "musicRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;)V", "", "selectMusic", "()V", "", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", "list", "addMusics", "(Ljava/util/List;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/device/MusicRepository;", "b", "Ljava/util/List;", "getSongList", "()Ljava/util/List;", "setSongList", "songList", "c", "getSongListBackUp", "setSongListBackUp", "songListBackUp", "d", "getAddList", "setAddList", "addList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/music/vm/MusicSelectViewModel$MusicUi;", "e", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "MusicUi", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MusicSelectViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public MusicRepository musicRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List songList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List songListBackUp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List addList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/vm/MusicSelectViewModel$MusicUi;", "", "<init>", "(Lcom/qcwireless/smart/ui/device/music/vm/MusicSelectViewModel;)V", "", "Lcom/qcwireless/smart/ui/device/music/bean/Song;", "a", "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MusicUi {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public List list = new ArrayList();

        public MusicUi() {
        }

        @NotNull
        public final List<Song> getList() {
            return this.list;
        }

        public final void setList(@NotNull List<Song> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.list = list;
        }
    }

    public MusicSelectViewModel(@NotNull MusicRepository musicRepository) {
        Intrinsics.checkNotNullParameter(musicRepository, "musicRepository");
        this.musicRepository = musicRepository;
        this.songList = new ArrayList();
        this.songListBackUp = new ArrayList();
        this.addList = new ArrayList();
        this._uiState = new MutableLiveData();
    }

    public final void addMusics(@NotNull final List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicSelectViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicSelectViewModel.addMusics.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MusicSelectViewModel musicSelectViewModel) {
                invoke2(musicSelectViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MusicSelectViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.musicRepository.addMusicList(list);
                EventBus.getDefault().post(new FinishMusicAddFirstEvent());
            }
        });
    }

    @NotNull
    public final List<Song> getAddList() {
        return this.addList;
    }

    @NotNull
    public final List<Song> getSongList() {
        return this.songList;
    }

    @NotNull
    public final List<Song> getSongListBackUp() {
        return this.songListBackUp;
    }

    @NotNull
    public final LiveData<MusicUi> getUiState() {
        return this._uiState;
    }

    public final void selectMusic() {
        try {
            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MusicSelectViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.music.vm.MusicSelectViewModel.selectMusic.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MusicSelectViewModel musicSelectViewModel) {
                    invoke2(musicSelectViewModel);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MusicSelectViewModel ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    List<Song> music = ktxRunOnBgSingle.musicRepository.getMusic();
                    XLog.i(Integer.valueOf(music.size()));
                    MusicUi musicUi = ktxRunOnBgSingle.new MusicUi();
                    musicUi.setList(music);
                    ktxRunOnBgSingle._uiState.postValue(musicUi);
                }
            });
        } catch (Exception unused) {
        }
    }

    public final void setAddList(@NotNull List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addList = list;
    }

    public final void setSongList(@NotNull List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.songList = list;
    }

    public final void setSongListBackUp(@NotNull List<Song> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.songListBackUp = list;
    }
}
