package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.baidu.location.LocationConst;
import com.qcwireless.smart.ui.base.repository.entity.AppHeartEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H'J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH'J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J(\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eH'¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualHeartDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/AppHeartEntity;", "queryAllData", "", "mac", "", "queryByDate", "date", "queryByDateRange", "startDate", "endDate", "queryByTimestamp", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "queryDataDate", "queryDataLimit", "", "queryLastData", "updateUploadStatus", "deviceAddress", "dateStr", "isUpload", "", "uploadServerUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcAppManualHeartDao extends BaseDao<AppHeartEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(AppHeartEntity appHeartEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<AppHeartEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull AppHeartEntity... appHeartEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(AppHeartEntity appHeartEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<AppHeartEntity> list);

    @Query("select * from app_heart where mac=:mac")
    @NotNull
    List<AppHeartEntity> queryAllData(@NotNull String mac);

    @Query("select * from app_heart where mac=:mac and date_str =:date order by timestamp desc")
    @NotNull
    List<AppHeartEntity> queryByDate(@NotNull String mac, @NotNull String date);

    @Query("select * from app_heart where mac = :mac and date_str >= :startDate and date_str <= :endDate order by date_str")
    @Nullable
    List<AppHeartEntity> queryByDateRange(@NotNull String mac, @NotNull String startDate, @NotNull String endDate);

    @Query("select * from app_heart where mac=:mac and timestamp =:timestamp")
    @Nullable
    AppHeartEntity queryByTimestamp(@NotNull String mac, int timestamp);

    @Query("select * from app_heart where mac=:mac  order by timestamp desc LIMIT 1 ")
    @Nullable
    AppHeartEntity queryDataDate(@NotNull String mac);

    @Query("select * from app_heart where mac=:mac and date_str=:date order by timestamp desc LIMIT 7 ")
    @NotNull
    List<AppHeartEntity> queryDataLimit(@NotNull String mac, @NotNull String date);

    @Query("select * from app_heart where mac=:mac and date_str=:date order by timestamp desc LIMIT 1")
    @Nullable
    AppHeartEntity queryLastData(@NotNull String mac, @NotNull String date);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(AppHeartEntity appHeartEntity);

    @Query("update app_heart set isUploadServer = :isUpload, upload_server_unit_time = :uploadServerUnixTime where mac = :deviceAddress and date_str = :dateStr")
    int updateUploadStatus(@NotNull String deviceAddress, @NotNull String dateStr, boolean isUpload, int uploadServerUnixTime);
}
