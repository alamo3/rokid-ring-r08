package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.PressureManualEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH'J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/ManualPressureDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/PressureManualEntity;", "queryByDate", "mac", "", "date", "queryByTimestamp", "", "start", "", "end", "queryDataAll", "", "queryDataLimit", "queryDataLimitLast", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ManualPressureDao extends BaseDao<PressureManualEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(PressureManualEntity pressureManualEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<PressureManualEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull PressureManualEntity... pressureManualEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(PressureManualEntity pressureManualEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<PressureManualEntity> list);

    @Query("select * from pressure_manual where mac=:mac and date_str =:date LIMIT 1")
    @Nullable
    PressureManualEntity queryByDate(@NotNull String mac, @NotNull String date);

    @Query("select * from pressure_manual where mac=:mac and timestamp >=:start and timestamp <=:end")
    @NotNull
    List<PressureManualEntity> queryByTimestamp(@NotNull String mac, int start, int end);

    @Query("select * from pressure_manual where mac=:mac and date_str=:date order by timestamp desc ")
    @NotNull
    List<PressureManualEntity> queryDataAll(@NotNull String mac, @NotNull String date);

    @Query("select * from pressure_manual where mac=:mac and date_str=:date order by timestamp desc LIMIT 7 ")
    @NotNull
    List<PressureManualEntity> queryDataLimit(@NotNull String mac, @NotNull String date);

    @Query("select * from pressure_manual where mac=:mac order by timestamp desc LIMIT 1 ")
    @Nullable
    PressureManualEntity queryDataLimitLast(@NotNull String mac);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(PressureManualEntity pressureManualEntity);
}
