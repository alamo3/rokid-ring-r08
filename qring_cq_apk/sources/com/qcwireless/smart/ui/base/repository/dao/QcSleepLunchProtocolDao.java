package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.SleepLunchProtocol;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J(\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H'J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H'J(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH'¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepLunchProtocolDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/SleepLunchProtocol;", "queryByDate", "dateStr", "", "deviceAddress", "queryByDateRange", "", "mac", "startDate", "endDate", "queryLastSyncDate", "updateUploadStatus", "", "isUpload", "", "uploadServerUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcSleepLunchProtocolDao extends BaseDao<SleepLunchProtocol> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(SleepLunchProtocol sleepLunchProtocol);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<SleepLunchProtocol> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull SleepLunchProtocol... sleepLunchProtocolArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(SleepLunchProtocol sleepLunchProtocol);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<SleepLunchProtocol> list);

    @Query("select * from sleep_lunch_protocol where date_str=:dateStr and device_address=:deviceAddress order by date_str desc limit 1")
    @Nullable
    SleepLunchProtocol queryByDate(@NotNull String dateStr, @NotNull String deviceAddress);

    @Query("select * from sleep_lunch_protocol where device_address = :mac and date_str >= :startDate and date_str <= :endDate order by date_str")
    @Nullable
    List<SleepLunchProtocol> queryByDateRange(@NotNull String mac, @NotNull String startDate, @NotNull String endDate);

    @Query("select * from sleep_lunch_protocol where  device_address=:deviceAddress order by date_str desc LIMIT 1 ")
    @Nullable
    SleepLunchProtocol queryLastSyncDate(@NotNull String deviceAddress);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(SleepLunchProtocol sleepLunchProtocol);

    @Query("update sleep_lunch_protocol set isUploadServer = :isUpload, upload_server_unit_time = :uploadServerUnixTime where device_address = :deviceAddress and date_str = :dateStr")
    int updateUploadStatus(@NotNull String deviceAddress, @NotNull String dateStr, boolean isUpload, int uploadServerUnixTime);
}
