package com.qcwireless.smart.ui.device.ebook.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.event.FinishEbookAddFirstEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.device.EbookRepository;
import com.qcwireless.smart.ui.base.repository.entity.EbookEntity;
import com.qcwireless.smart.ui.device.ebook.bean.Ebook;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001e\u0010+\u001a\f\u0012\b\u0012\u00060(R\u00020\u00000'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u0010/\u001a\f\u0012\b\u0012\u00060(R\u00020\u00000,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/qcwireless/smart/ui/device/ebook/vm/EbookSelectViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;", "ebookRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;)V", "", "selectEbook", "()V", "Lcom/qcwireless/smart/ui/device/ebook/bean/Ebook;", "bean", "addEbooks", "(Lcom/qcwireless/smart/ui/device/ebook/bean/Ebook;)V", "Lcom/qcwireless/smart/ui/base/repository/entity/EbookEntity;", "ebookEntity", "saveBook", "(Lcom/qcwireless/smart/ui/base/repository/entity/EbookEntity;)V", "", "name", "deleteBook", "(Ljava/lang/String;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;", "", "b", "Ljava/util/List;", "getSongList", "()Ljava/util/List;", "setSongList", "(Ljava/util/List;)V", "songList", "c", "getSongListBackUp", "setSongListBackUp", "songListBackUp", "d", "getAddList", "setAddList", "addList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/ebook/vm/EbookSelectViewModel$EbookUi;", "e", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "EbookUi", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EbookSelectViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public EbookRepository ebookRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List songList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List songListBackUp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List addList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/device/ebook/vm/EbookSelectViewModel$EbookUi;", "", "<init>", "(Lcom/qcwireless/smart/ui/device/ebook/vm/EbookSelectViewModel;)V", "", "Lcom/qcwireless/smart/ui/device/ebook/bean/Ebook;", "a", "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "list", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class EbookUi {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public List list = new ArrayList();

        public EbookUi() {
        }

        @NotNull
        public final List<Ebook> getList() {
            return this.list;
        }

        public final void setList(@NotNull List<Ebook> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.list = list;
        }
    }

    public EbookSelectViewModel(@NotNull EbookRepository ebookRepository) {
        Intrinsics.checkNotNullParameter(ebookRepository, "ebookRepository");
        this.ebookRepository = ebookRepository;
        this.songList = new ArrayList();
        this.songListBackUp = new ArrayList();
        this.addList = new ArrayList();
        this._uiState = new MutableLiveData();
    }

    public final void addEbooks(@NotNull final Ebook bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<EbookSelectViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.vm.EbookSelectViewModel.addEbooks.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EbookSelectViewModel ebookSelectViewModel) {
                invoke2(ebookSelectViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull EbookSelectViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                XLog.i(bean);
                EventBus.getDefault().post(new FinishEbookAddFirstEvent(bean.getName(), bean.getPath()));
            }
        });
    }

    public final void deleteBook(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<EbookSelectViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.vm.EbookSelectViewModel.deleteBook.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EbookSelectViewModel ebookSelectViewModel) {
                invoke2(ebookSelectViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull EbookSelectViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.ebookRepository.deleteBook(name);
            }
        });
    }

    @NotNull
    public final List<Ebook> getAddList() {
        return this.addList;
    }

    @NotNull
    public final List<Ebook> getSongList() {
        return this.songList;
    }

    @NotNull
    public final List<Ebook> getSongListBackUp() {
        return this.songListBackUp;
    }

    @NotNull
    public final LiveData<EbookUi> getUiState() {
        return this._uiState;
    }

    public final void saveBook(@NotNull EbookEntity ebookEntity) {
        Intrinsics.checkNotNullParameter(ebookEntity, "ebookEntity");
        this.ebookRepository.saveBook(ebookEntity);
    }

    public final void selectEbook() {
        try {
            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<EbookSelectViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.ebook.vm.EbookSelectViewModel.selectEbook.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EbookSelectViewModel ebookSelectViewModel) {
                    invoke2(ebookSelectViewModel);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull EbookSelectViewModel ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    List<Ebook> allBooks = ktxRunOnBgSingle.ebookRepository.getAllBooks();
                    XLog.i(Integer.valueOf(allBooks.size()));
                    EbookUi ebookUi = ktxRunOnBgSingle.new EbookUi();
                    Intrinsics.checkNotNull(allBooks, "null cannot be cast to non-null type kotlin.collections.MutableList<com.qcwireless.smart.ui.device.ebook.bean.Ebook>");
                    ebookUi.setList(TypeIntrinsics.asMutableList(allBooks));
                    ktxRunOnBgSingle._uiState.postValue(ebookUi);
                }
            });
        } catch (Exception unused) {
        }
    }

    public final void setAddList(@NotNull List<Ebook> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addList = list;
    }

    public final void setSongList(@NotNull List<Ebook> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.songList = list;
    }

    public final void setSongListBackUp(@NotNull List<Ebook> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.songListBackUp = list;
    }
}
