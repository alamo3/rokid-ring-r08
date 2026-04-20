package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.StepTotal;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H'J(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H'J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H'J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H'J(\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013H'\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcStepTotalDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;", "queryAllStep", "", "deviceAddress", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryByAddressAndDate", "start", "end", "queryByDateRange", "mac", "startDate", "endDate", "queryTotalStepByAddressAndDate", "date", "queryTotalStepByAddressAndDateCount", "updateUploadStatus", "", "dateStr", "isUpload", "", "uploadServerUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcStepTotalDao extends BaseDao<StepTotal> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(StepTotal stepTotal);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<StepTotal> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull StepTotal... stepTotalArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(StepTotal stepTotal);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<StepTotal> list);

    @Query("select * from step_total where device_address=:deviceAddress order by unix_time asc")
    @Nullable
    Object queryAllStep(@NotNull String str, @NotNull Continuation<? super List<StepTotal>> continuation);

    @Query("select * from step_total where device_address=:deviceAddress and unix_time >= :start and unix_time<=:end order by unix_time asc")
    @NotNull
    List<StepTotal> queryByAddressAndDate(@NotNull String deviceAddress, @NotNull String start, @NotNull String end);

    @Query("select * from step_total where device_address = :mac and date_str >= :startDate and date_str <= :endDate order by date_str")
    @Nullable
    List<StepTotal> queryByDateRange(@NotNull String mac, @NotNull String startDate, @NotNull String endDate);

    @Query("select * from step_total where  device_address=:deviceAddress and date_str=:date order by date_str desc LIMIT 1 ")
    @Nullable
    StepTotal queryTotalStepByAddressAndDate(@NotNull String deviceAddress, @NotNull String date);

    @Query("select * from step_total where  device_address=:deviceAddress and date_str=:date and step>0 order by date_str desc LIMIT 1 ")
    @Nullable
    StepTotal queryTotalStepByAddressAndDateCount(@NotNull String deviceAddress, @NotNull String date);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(StepTotal stepTotal);

    @Query("update step_total set isUploadServer = :isUpload, upload_server_unit_time = :uploadServerUnixTime where device_address = :deviceAddress and date_str = :dateStr")
    int updateUploadStatus(@NotNull String deviceAddress, @NotNull String dateStr, boolean isUpload, int uploadServerUnixTime);
}
