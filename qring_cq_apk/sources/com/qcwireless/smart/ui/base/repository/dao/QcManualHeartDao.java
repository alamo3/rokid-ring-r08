package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.ManualHeartEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H'J\u0012\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H'J(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH'¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcManualHeartDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/ManualHeartEntity;", "queryAllData", "", "mac", "", "queryByDate", "date", "queryByDateRange", "startDate", "endDate", "queryDataDate", "updateUploadStatus", "", "deviceAddress", "dateStr", "isUpload", "", "uploadServerUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcManualHeartDao extends BaseDao<ManualHeartEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(ManualHeartEntity manualHeartEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<ManualHeartEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull ManualHeartEntity... manualHeartEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(ManualHeartEntity manualHeartEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<ManualHeartEntity> list);

    @Query("select * from manual_heart_entity where mac=:mac")
    @NotNull
    List<ManualHeartEntity> queryAllData(@NotNull String mac);

    @Query("select * from manual_heart_entity where mac=:mac and date_str =:date")
    @Nullable
    ManualHeartEntity queryByDate(@NotNull String mac, @NotNull String date);

    @Query("select * from manual_heart_entity where mac = :mac and date_str >= :startDate and date_str <= :endDate order by date_str")
    @Nullable
    List<ManualHeartEntity> queryByDateRange(@NotNull String mac, @NotNull String startDate, @NotNull String endDate);

    @Query("select * from manual_heart_entity where mac=:mac and content !='[]' order by date_str desc LIMIT 1 ")
    @Nullable
    ManualHeartEntity queryDataDate(@NotNull String mac);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(ManualHeartEntity manualHeartEntity);

    @Query("update manual_heart_entity set isUploadServer = :isUpload, upload_server_unit_time = :uploadServerUnixTime where mac = :deviceAddress and date_str = :dateStr")
    int updateUploadStatus(@NotNull String deviceAddress, @NotNull String dateStr, boolean isUpload, int uploadServerUnixTime);
}
