package com.qcwireless.smart.ui.base.repository.device;

import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcEbookDao;
import com.qcwireless.smart.ui.base.repository.entity.EbookEntity;
import com.qcwireless.smart.ui.device.ebook.bean.Ebook;
import com.qcwireless.smart.ui.device.ebook.bean.EbookSortComparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;", "", "<init>", "()V", "", "Lcom/qcwireless/smart/ui/device/ebook/bean/Ebook;", "getAllBooks", "()Ljava/util/List;", "Lcom/qcwireless/smart/ui/base/repository/entity/EbookEntity;", "ebookEntity", "", "saveBook", "(Lcom/qcwireless/smart/ui/base/repository/entity/EbookEntity;)V", "", "name", "deleteBook", "(Ljava/lang/String;)V", "Lcom/qcwireless/smart/ui/base/repository/dao/QcEbookDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcEbookDao;", "qcEbookDao", "b", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEbookRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EbookRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/EbookRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1863#2,2:51\n*S KotlinDebug\n*F\n+ 1 EbookRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/EbookRepository\n*L\n26#1:51,2\n*E\n"})
public final class EbookRepository {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<EbookRepository>() { // from class: com.qcwireless.smart.ui.base.repository.device.EbookRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final EbookRepository invoke() {
            return new EbookRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcEbookDao qcEbookDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcEbookDao();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/device/EbookRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EbookRepository getGetInstance() {
            return (EbookRepository) EbookRepository.c.getValue();
        }

        private Companion() {
        }
    }

    public final void deleteBook(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.qcEbookDao.deleteBookName(name);
    }

    @NotNull
    public final List<Ebook> getAllBooks() {
        ArrayList arrayList = new ArrayList();
        for (EbookEntity ebookEntity : this.qcEbookDao.queryEbooks()) {
            Ebook ebook = new Ebook();
            ebook.setFirstName(ebookEntity.getFirstName());
            ebook.setName(ebookEntity.getBookName());
            ebook.setPath(ebookEntity.getFilePath());
            arrayList.add(ebook);
        }
        Collections.sort(arrayList, new EbookSortComparator());
        return arrayList;
    }

    public final void saveBook(@NotNull EbookEntity ebookEntity) {
        Intrinsics.checkNotNullParameter(ebookEntity, "ebookEntity");
        this.qcEbookDao.insert(ebookEntity);
    }
}
