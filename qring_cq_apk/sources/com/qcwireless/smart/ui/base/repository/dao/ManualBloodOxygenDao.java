package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.baidu.location.LocationConst;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J(\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H'J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH'J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH'J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005H'J(\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rH'¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodOxygenDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenManualEntity;", "queryByDate", "mac", "", "date", "queryByDateRange", "", "startDate", "endDate", "queryByTimestamp", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "start", "end", "queryDataAll", "", "queryDataLimit", "queryDataLimitLast", "updateUploadStatus", "deviceAddress", "dateStr", "isUpload", "", "uploadServerUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ManualBloodOxygenDao extends BaseDao<BloodOxygenManualEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(BloodOxygenManualEntity bloodOxygenManualEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<BloodOxygenManualEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull BloodOxygenManualEntity... bloodOxygenManualEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(BloodOxygenManualEntity bloodOxygenManualEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<BloodOxygenManualEntity> list);

    @Query("select * from blood_oxygen_manual where mac=:mac and date_str =:date LIMIT 1")
    @Nullable
    BloodOxygenManualEntity queryByDate(@NotNull String mac, @NotNull String date);

    @Query("select * from blood_oxygen_manual where mac= :mac and date_str >= :startDate and date_str <= :endDate order by date_str")
    @Nullable
    List<BloodOxygenManualEntity> queryByDateRange(@NotNull String mac, @NotNull String startDate, @NotNull String endDate);

    @Query("select * from blood_oxygen_manual where mac=:mac and timestamp =:timestamp")
    @Nullable
    BloodOxygenManualEntity queryByTimestamp(@NotNull String mac, int timestamp);

    @Query("select * from blood_oxygen_manual where mac=:mac and timestamp >=:start and timestamp <=:end")
    @NotNull
    List<BloodOxygenManualEntity> queryByTimestamp(@NotNull String mac, int start, int end);

    @Query("select * from blood_oxygen_manual where mac=:mac and date_str=:date order by timestamp desc ")
    @NotNull
    List<BloodOxygenManualEntity> queryDataAll(@NotNull String mac, @NotNull String date);

    @Query("select * from blood_oxygen_manual where mac=:mac and date_str=:date order by timestamp desc LIMIT 7 ")
    @NotNull
    List<BloodOxygenManualEntity> queryDataLimit(@NotNull String mac, @NotNull String date);

    @Query("select * from blood_oxygen_manual where mac=:mac order by timestamp desc LIMIT 1 ")
    @Nullable
    BloodOxygenManualEntity queryDataLimitLast(@NotNull String mac);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(BloodOxygenManualEntity bloodOxygenManualEntity);

    @Query("update blood_oxygen_manual set isUploadServer = :isUpload, upload_server_unit_time = :uploadServerUnixTime where mac = :deviceAddress and date_str = :dateStr")
    int updateUploadStatus(@NotNull String deviceAddress, @NotNull String dateStr, boolean isUpload, int uploadServerUnixTime);
}
