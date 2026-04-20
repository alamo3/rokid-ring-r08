package com.qcwireless.smart.ui.base.repository.healthy;

import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcEcgDao;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgEntity;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/EcgRepository;", "", "<init>", "()V", "", "mac", "Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "queryLastEcg", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "", "unixTime", "queryEcgByUnixTime", "(Ljava/lang/String;J)Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "", "type", "", "queryEcgByType", "(Ljava/lang/String;I)Ljava/util/List;", "queryAllEcg", "(Ljava/lang/String;)Ljava/util/List;", "", "deleteByDeviceAndDate", "(Ljava/lang/String;J)V", "Lcom/qcwireless/smart/ui/base/repository/dao/QcEcgDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcEcgDao;", "ecgDao", "b", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EcgRepository {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<EcgRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.EcgRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final EcgRepository invoke() {
            return new EcgRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcEcgDao ecgDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcEcgDao();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/EcgRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/EcgRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/EcgRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EcgRepository getGetInstance() {
            return (EcgRepository) EcgRepository.c.getValue();
        }

        private Companion() {
        }
    }

    public final void deleteByDeviceAndDate(@NotNull String mac, long unixTime) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.ecgDao.deleteByDeviceAndDate(mac, unixTime);
    }

    @Nullable
    public final List<QcEcgEntity> queryAllEcg(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return this.ecgDao.queryAllEcg(mac);
    }

    @Nullable
    public final List<QcEcgEntity> queryEcgByType(@NotNull String mac, int type) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return this.ecgDao.queryEcgByType(mac, type);
    }

    @Nullable
    public final QcEcgEntity queryEcgByUnixTime(@NotNull String mac, long unixTime) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return this.ecgDao.queryEcgByUnixTime(mac, unixTime);
    }

    @Nullable
    public final QcEcgEntity queryLastEcg(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return this.ecgDao.queryLastEcg(mac);
    }
}
