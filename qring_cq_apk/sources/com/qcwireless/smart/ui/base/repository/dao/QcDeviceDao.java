package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ)\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J!\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000fH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;", "getAllDevicesOrderByUpdateTimeDesc", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceByAddress", "deviceAddress", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDevice", "", "element", "(Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceImageUrls", "", "localUrl", "remoteUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceTime", "", "newTime", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcDeviceDao extends BaseDao<QcDeviceEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(QcDeviceEntity qcDeviceEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<QcDeviceEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull QcDeviceEntity... qcDeviceEntityArr);

    @Query("SELECT * FROM device_entity ORDER BY update_time DESC")
    @Nullable
    Object getAllDevicesOrderByUpdateTimeDesc(@NotNull Continuation<? super List<QcDeviceEntity>> continuation);

    @Query("SELECT * FROM device_entity WHERE device_address = :deviceAddress")
    @Nullable
    Object getDeviceByAddress(@NotNull String str, @NotNull Continuation<? super QcDeviceEntity> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(QcDeviceEntity qcDeviceEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<QcDeviceEntity> list);

    @Insert(onConflict = 1)
    @Nullable
    Object insertDevice(@NotNull QcDeviceEntity qcDeviceEntity, @NotNull Continuation<? super Long> continuation);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(QcDeviceEntity qcDeviceEntity);

    @Query("\n        UPDATE device_entity \n        SET img_local_url = :localUrl, \n            img_url = :remoteUrl\n        WHERE device_address = :deviceAddress\n    ")
    @Nullable
    Object updateDeviceImageUrls(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Integer> continuation);

    @Query("UPDATE device_entity SET update_time = :newTime WHERE device_address = :deviceAddress")
    @Nullable
    Object updateDeviceTime(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation);
}
