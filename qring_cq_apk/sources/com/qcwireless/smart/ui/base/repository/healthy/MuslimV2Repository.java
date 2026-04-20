package com.qcwireless.smart.ui.base.repository.healthy;

import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.ui.base.repository.dao.AnlaNameDao;
import com.qcwireless.smart.ui.base.repository.dao.QcCustomerPraiseDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcQuranDao;
import com.qcwireless.smart.ui.base.repository.dao.WorshipTimeDao;
import com.qcwireless.smart.ui.base.repository.entity.AnlaNameEntity;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import com.qcwireless.smart.ui.base.repository.entity.QuranEntity;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0007J\u0019\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0007J!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0014J#\u0010#\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b%\u0010\u0007J#\u0010'\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b'\u0010$J\u001b\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00042\u0006\u0010+\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b/\u0010\u0007J#\u00101\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u00100\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b1\u0010 J!\u00102\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020,0\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b2\u0010\u0014J\u0019\u00103\u001a\b\u0012\u0004\u0012\u00020,0\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b3\u0010\u0007J\u001d\u00104\u001a\u0004\u0018\u00010,2\u0006\u0010\u001d\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b4\u0010\u001cJ\u0019\u00105\u001a\b\u0012\u0004\u0012\u00020,0\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b5\u0010\u0007J!\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00042\u0006\u00106\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b8\u0010\u001cJ\u001b\u0010:\u001a\u00020\r2\u0006\u00109\u001a\u000207H\u0086@ø\u0001\u0000¢\u0006\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006N"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "", "<init>", "()V", "", "Lcom/qcwireless/smart/ui/base/repository/entity/AnlaNameEntity;", "queryAllAnlaName", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isCollected", "", "queryAllCollectionAnla", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "createTime", "", "updateAnlaCollectionStatus", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "items", "insertList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deleteAllItems", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "queryAllWorshipTime", "", "dateStr", "getWorshipTimesByDate", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uuid", "isRemind", "updateRemindStatus", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertWorshipList", "offsetTime", "updateOffsetTime", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllWorshipTime", "advanceTime", "updateAdvanceTime", "worshipTime", "updateWorshipTime", "(Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentType", "Lcom/qcwireless/smart/ui/base/repository/entity/QuranEntity;", "queryAllQuranByType", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAllQuran", "isCollection", "updateQuranCollectionStatus", "insertQuranList", "getCollectionsByTimeDesc", "queryQuranByUuid", "queryAllQuranCollectionList", "deviceAddress", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;", "getByDeviceAddressOrderedByTime", "element", "insertPraise", "(Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/repository/dao/AnlaNameDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/AnlaNameDao;", "anlaNameDao", "Lcom/qcwireless/smart/ui/base/repository/dao/WorshipTimeDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/WorshipTimeDao;", "worshipTimeDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcQuranDao;", "c", "Lcom/qcwireless/smart/ui/base/repository/dao/QcQuranDao;", "qcQuranDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcCustomerPraiseDao;", "d", "Lcom/qcwireless/smart/ui/base/repository/dao/QcCustomerPraiseDao;", "customerPraiseDao", "e", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MuslimV2Repository {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy f = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<MuslimV2Repository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MuslimV2Repository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MuslimV2Repository invoke() {
            return new MuslimV2Repository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AnlaNameDao anlaNameDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final WorshipTimeDao worshipTimeDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final QcQuranDao qcQuranDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final QcCustomerPraiseDao customerPraiseDao;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MuslimV2Repository getGetInstance() {
            return (MuslimV2Repository) MuslimV2Repository.f.getValue();
        }

        private Companion() {
        }
    }

    public MuslimV2Repository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.anlaNameDao = companion.getDatabase(companion2.getCONTEXT()).anlaNameDao();
        this.worshipTimeDao = companion.getDatabase(companion2.getCONTEXT()).worshipTimeDao();
        this.qcQuranDao = companion.getDatabase(companion2.getCONTEXT()).qcQuranDao();
        this.customerPraiseDao = companion.getDatabase(companion2.getCONTEXT()).customerPraiseDao();
    }

    @Nullable
    public final Object deleteAllItems(@NotNull Continuation<? super Integer> continuation) {
        return this.anlaNameDao.deleteAllItems(continuation);
    }

    @Nullable
    public final Object deleteAllWorshipTime(@NotNull Continuation<? super Integer> continuation) {
        return this.worshipTimeDao.deleteAllItems(continuation);
    }

    @Nullable
    public final Object getByDeviceAddressOrderedByTime(@NotNull String str, @NotNull Continuation<? super List<CustomerPraiseEntity>> continuation) {
        return this.customerPraiseDao.getByDeviceAddressOrderedByTime(str, continuation);
    }

    @Nullable
    public final Object getCollectionsByTimeDesc(@NotNull Continuation<? super List<QuranEntity>> continuation) {
        return this.qcQuranDao.getCollectionsByTimeDesc(continuation);
    }

    @Nullable
    public final Object getWorshipTimesByDate(@NotNull String str, @NotNull Continuation<? super List<WorshipTimeEntity>> continuation) {
        return this.worshipTimeDao.getWorshipTimesByDate(str, continuation);
    }

    @Nullable
    public final Object insertList(@NotNull List<AnlaNameEntity> list, @NotNull Continuation<? super Unit> continuation) {
        Object objInsertList = this.anlaNameDao.insertList(list, continuation);
        return objInsertList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertList : Unit.a;
    }

    @Nullable
    public final Object insertPraise(@NotNull CustomerPraiseEntity customerPraiseEntity, @NotNull Continuation<? super Long> continuation) {
        return this.customerPraiseDao.insertPraise(customerPraiseEntity, continuation);
    }

    @Nullable
    public final Object insertQuranList(@NotNull List<QuranEntity> list, @NotNull Continuation<? super Unit> continuation) {
        Object objInsertList = this.qcQuranDao.insertList(list, continuation);
        return objInsertList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertList : Unit.a;
    }

    @Nullable
    public final Object insertWorshipList(@NotNull List<WorshipTimeEntity> list, @NotNull Continuation<? super Unit> continuation) {
        Object objInsertList = this.worshipTimeDao.insertList(list, continuation);
        return objInsertList == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertList : Unit.a;
    }

    @Nullable
    public final Object queryAllAnlaName(@NotNull Continuation<? super List<AnlaNameEntity>> continuation) {
        return this.anlaNameDao.queryAllAnlaName(continuation);
    }

    @Nullable
    public final Object queryAllCollectionAnla(boolean z, @NotNull Continuation<? super List<AnlaNameEntity>> continuation) {
        return this.anlaNameDao.queryAllCollectionAnla(z, continuation);
    }

    @Nullable
    public final Object queryAllQuran(@NotNull Continuation<? super List<QuranEntity>> continuation) {
        return this.qcQuranDao.queryAllQuran(continuation);
    }

    @Nullable
    public final Object queryAllQuranByType(int i, @NotNull Continuation<? super List<QuranEntity>> continuation) {
        return this.qcQuranDao.queryAllQuranByType(i, continuation);
    }

    @Nullable
    public final Object queryAllQuranCollectionList(@NotNull Continuation<? super List<QuranEntity>> continuation) {
        return this.qcQuranDao.queryAllQuranCollectionList(continuation);
    }

    @Nullable
    public final Object queryAllWorshipTime(@NotNull Continuation<? super List<WorshipTimeEntity>> continuation) {
        return this.worshipTimeDao.queryAllWorshipTime(continuation);
    }

    @Nullable
    public final Object queryQuranByUuid(@NotNull String str, @NotNull Continuation<? super QuranEntity> continuation) {
        return this.qcQuranDao.queryQuranByUuid(str, continuation);
    }

    @Nullable
    public final Object updateAdvanceTime(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateAdvanceTime = this.worshipTimeDao.updateAdvanceTime(str, i, continuation);
        return objUpdateAdvanceTime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateAdvanceTime : Unit.a;
    }

    @Nullable
    public final Object updateAnlaCollectionStatus(long j, boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateCollectionStatus = this.anlaNameDao.updateCollectionStatus(j, z, continuation);
        return objUpdateCollectionStatus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateCollectionStatus : Unit.a;
    }

    @Nullable
    public final Object updateOffsetTime(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateOffsetTime = this.worshipTimeDao.updateOffsetTime(str, i, continuation);
        return objUpdateOffsetTime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateOffsetTime : Unit.a;
    }

    @Nullable
    public final Object updateQuranCollectionStatus(@NotNull String str, boolean z, @NotNull Continuation<? super Integer> continuation) {
        return this.qcQuranDao.updateQuranCollectionStatus(str, z, continuation);
    }

    @Nullable
    public final Object updateRemindStatus(@NotNull String str, boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateRemindStatus = this.worshipTimeDao.updateRemindStatus(str, z, continuation);
        return objUpdateRemindStatus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateRemindStatus : Unit.a;
    }

    @Nullable
    public final Object updateWorshipTime(@NotNull WorshipTimeEntity worshipTimeEntity, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateWorshipTime = this.worshipTimeDao.updateWorshipTime(worshipTimeEntity, continuation);
        return objUpdateWorshipTime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateWorshipTime : Unit.a;
    }
}
