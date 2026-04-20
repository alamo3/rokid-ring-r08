package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005H'J(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H'J \u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH'J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H'¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodOxygenDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenEntity;", "queryBloodOxygenByDate", "mac", "", "dateStr", "queryBloodOxygenByDateDesc", "queryByDateRange", "", "startDate", "endDate", "queryUploadToServer", "startTime", "", "updateUploadStatus", "", "deviceAddress", "isUpload", "", "uploadServerUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcBloodOxygenDao extends BaseDao<BloodOxygenEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(BloodOxygenEntity bloodOxygenEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<BloodOxygenEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull BloodOxygenEntity... bloodOxygenEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(BloodOxygenEntity bloodOxygenEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<BloodOxygenEntity> list);

    @Query("select * from blood_oxygen where  device_address=:mac  and date_str=:dateStr limit 1")
    @Nullable
    BloodOxygenEntity queryBloodOxygenByDate(@NotNull String mac, @NotNull String dateStr);

    @Query("select * from blood_oxygen where  device_address=:mac  order by  date_str desc limit 1")
    @Nullable
    BloodOxygenEntity queryBloodOxygenByDateDesc(@NotNull String mac);

    @Query("select * from blood_oxygen where device_address= :mac and date_str >= :startDate and date_str <= :endDate order by date_str")
    @Nullable
    List<BloodOxygenEntity> queryByDateRange(@NotNull String mac, @NotNull String startDate, @NotNull String endDate);

    @Query("select * from blood_oxygen where device_address=:mac and unix_time>= :startTime")
    @Nullable
    List<BloodOxygenEntity> queryUploadToServer(@NotNull String mac, long startTime);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(BloodOxygenEntity bloodOxygenEntity);

    @Query("update blood_oxygen set isUploadServer = :isUpload, upload_server_unit_time = :uploadServerUnixTime where device_address = :deviceAddress and date_str = :dateStr")
    int updateUploadStatus(@NotNull String deviceAddress, @NotNull String dateStr, boolean isUpload, int uploadServerUnixTime);
}
