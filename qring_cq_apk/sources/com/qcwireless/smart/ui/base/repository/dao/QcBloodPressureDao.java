package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H'J\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u0005H'J(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H'J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005H'J \u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodPressureDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodPressureEntity;", "queryBloodPressureByDate", "mac", "", "startTime", "", "endTime", "queryBloodPressureList", "", "queryByUnixTime", "queryLastBpValue", "queryUploadToServer", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcBloodPressureDao extends BaseDao<BloodPressureEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(BloodPressureEntity bloodPressureEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<BloodPressureEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull BloodPressureEntity... bloodPressureEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(BloodPressureEntity bloodPressureEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<BloodPressureEntity> list);

    @Query("select * from blood_pressure where  device_address=:mac  and unix_time>= :startTime and unix_time<= :endTime limit 1")
    @Nullable
    BloodPressureEntity queryBloodPressureByDate(@NotNull String mac, long startTime, long endTime);

    @Query("select * from blood_pressure where  device_address=:mac ")
    @Nullable
    List<BloodPressureEntity> queryBloodPressureList(@NotNull String mac);

    @Query("select * from blood_pressure where device_address=:mac and unix_time>= :startTime and unix_time<= :endTime order by unix_time desc")
    @Nullable
    List<BloodPressureEntity> queryByUnixTime(@NotNull String mac, long startTime, long endTime);

    @Query("select * from blood_pressure where device_address=:mac order by unix_time desc limit 1")
    @Nullable
    BloodPressureEntity queryLastBpValue(@NotNull String mac);

    @Query("select * from blood_pressure where device_address=:mac and unix_time>= :startTime")
    @Nullable
    List<BloodPressureEntity> queryUploadToServer(@NotNull String mac, long startTime);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(BloodPressureEntity bloodPressureEntity);
}
