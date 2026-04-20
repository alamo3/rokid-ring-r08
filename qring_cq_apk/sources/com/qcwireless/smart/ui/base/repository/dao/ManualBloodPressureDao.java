package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH'J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H'J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H'J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodPressureDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodPressureManualEntity;", "queryByTimestamp", "", "mac", "", "start", "", "end", "queryDataAll", "", "date", "queryDataLimit", "queryDataLimitLast", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ManualBloodPressureDao extends BaseDao<BloodPressureManualEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(BloodPressureManualEntity bloodPressureManualEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<BloodPressureManualEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull BloodPressureManualEntity... bloodPressureManualEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(BloodPressureManualEntity bloodPressureManualEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<BloodPressureManualEntity> list);

    @Query("select * from blood_pressure_manual where mac=:mac and timestamp >=:start and timestamp <=:end")
    @NotNull
    List<BloodPressureManualEntity> queryByTimestamp(@NotNull String mac, int start, int end);

    @Query("select * from blood_pressure_manual where mac=:mac and date_str=:date order by timestamp desc ")
    @NotNull
    List<BloodPressureManualEntity> queryDataAll(@NotNull String mac, @NotNull String date);

    @Query("select * from blood_pressure_manual where mac=:mac and date_str=:date order by timestamp desc LIMIT 7 ")
    @NotNull
    List<BloodPressureManualEntity> queryDataLimit(@NotNull String mac, @NotNull String date);

    @Query("select * from blood_pressure_manual where mac=:mac order by timestamp desc LIMIT 1 ")
    @Nullable
    BloodPressureManualEntity queryDataLimitLast(@NotNull String mac);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(BloodPressureManualEntity bloodPressureManualEntity);
}
