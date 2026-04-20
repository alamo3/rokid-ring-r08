package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.HeartRateDetail;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J(\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H'J\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0006H'J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H'J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0006H'J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H'¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcHeartRateDetailDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/HeartRateDetail;", "queryByDateRange", "", "mac", "", "startDate", "endDate", "queryBySync", "queryDaysSyncDate", "deviceAddress", "queryHeartByDate", "date", "queryLastSyncDate", "updateUploadStatus", "", "dateStr", "isUpload", "", "uploadServerUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcHeartRateDetailDao extends BaseDao<HeartRateDetail> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(HeartRateDetail heartRateDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<HeartRateDetail> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull HeartRateDetail... heartRateDetailArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(HeartRateDetail heartRateDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<HeartRateDetail> list);

    @Query("select * from heart_rate_detail where device_address= :mac and date_str >= :startDate and date_str <= :endDate order by date_str")
    @Nullable
    List<HeartRateDetail> queryByDateRange(@NotNull String mac, @NotNull String startDate, @NotNull String endDate);

    @Query("select * from heart_rate_detail where sync= 0 ")
    @NotNull
    List<HeartRateDetail> queryBySync();

    @Query("select * from heart_rate_detail where device_address=:deviceAddress order by date_str desc LIMIT 7 ")
    @Nullable
    List<HeartRateDetail> queryDaysSyncDate(@NotNull String deviceAddress);

    @Query("select * from heart_rate_detail where  device_address=:deviceAddress and date_str=:date order by date_str desc LIMIT 1 ")
    @Nullable
    HeartRateDetail queryHeartByDate(@NotNull String deviceAddress, @NotNull String date);

    @Query("select * from heart_rate_detail where device_address=:deviceAddress and index_str != '' order by date_str desc LIMIT 1 ")
    @Nullable
    HeartRateDetail queryLastSyncDate(@NotNull String deviceAddress);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(HeartRateDetail heartRateDetail);

    @Query("update heart_rate_detail set isUploadServer = :isUpload, upload_server_unit_time = :uploadServerUnixTime where device_address = :deviceAddress and date_str = :dateStr")
    int updateUploadStatus(@NotNull String deviceAddress, @NotNull String dateStr, boolean isUpload, int uploadServerUnixTime);
}
