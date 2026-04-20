package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.BodyTemperatureEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005H'J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H'J \u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H'J(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH'J \u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H'J \u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H'¨\u0006\u0011"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcTemperatureDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/BodyTemperatureEntity;", "queryTemperatureLast", "mac", "", "queryTemperatureLastByDate", "date", "queryTemperatureList", "", "queryTemperatureListByFlag", "flag", "", "queryTemperatureListDesc", "queryUploadToServer", "startTime", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcTemperatureDao extends BaseDao<BodyTemperatureEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(BodyTemperatureEntity bodyTemperatureEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<BodyTemperatureEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull BodyTemperatureEntity... bodyTemperatureEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(BodyTemperatureEntity bodyTemperatureEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<BodyTemperatureEntity> list);

    @Query("select * from temperature_entity where device_address=:mac order by date_str desc limit 1")
    @Nullable
    BodyTemperatureEntity queryTemperatureLast(@NotNull String mac);

    @Query("select * from temperature_entity where device_address=:mac and date_str=:date order by date_str desc limit 1")
    @Nullable
    BodyTemperatureEntity queryTemperatureLastByDate(@NotNull String mac, @NotNull String date);

    @Query("select * from temperature_entity  where device_address=:mac and date_str=:date order by min asc")
    @Nullable
    List<BodyTemperatureEntity> queryTemperatureList(@NotNull String mac, @NotNull String date);

    @Query("select * from temperature_entity  where device_address=:mac and date_str=:date  and manual_flag=:flag ")
    @Nullable
    List<BodyTemperatureEntity> queryTemperatureListByFlag(@NotNull String mac, @NotNull String date, int flag);

    @Query("select * from temperature_entity  where device_address=:mac and date_str=:date order by min desc")
    @Nullable
    List<BodyTemperatureEntity> queryTemperatureListDesc(@NotNull String mac, @NotNull String date);

    @Query("select * from temperature_entity where device_address=:mac and unix_time>= :startTime")
    @Nullable
    List<BodyTemperatureEntity> queryUploadToServer(@NotNull String mac, long startTime);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(BodyTemperatureEntity bodyTemperatureEntity);
}
