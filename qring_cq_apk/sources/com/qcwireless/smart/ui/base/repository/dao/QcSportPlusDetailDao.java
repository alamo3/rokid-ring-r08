package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.SportPlusDetail;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005H'J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H'J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H'J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005H'J\"\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH'J&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH'¨\u0006\u0014"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcSportPlusDetailDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/SportPlusDetail;", "queryByAddressOrderByStartTime", "deviceAddress", "", "queryByDate", "", "dateStr", "queryBySync", "queryLastSyncDate", "querySportByStartTimeAndType", "type", "", "startTime", "", "querySportPlusByStartTime", "device", "start", "end", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcSportPlusDetailDao extends BaseDao<SportPlusDetail> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(SportPlusDetail sportPlusDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<SportPlusDetail> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull SportPlusDetail... sportPlusDetailArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(SportPlusDetail sportPlusDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<SportPlusDetail> list);

    @Query("select * from sport_plus_detail where device_address=:deviceAddress order by start_time desc LIMIT 1 ")
    @Nullable
    SportPlusDetail queryByAddressOrderByStartTime(@NotNull String deviceAddress);

    @Query("select * from sport_plus_detail where date_str=:dateStr and device_address=:deviceAddress ")
    @NotNull
    List<SportPlusDetail> queryByDate(@NotNull String dateStr, @NotNull String deviceAddress);

    @Query("select * from sport_plus_detail where sync= 0 ")
    @NotNull
    List<SportPlusDetail> queryBySync();

    @Query("select * from sport_plus_detail where device_address=:deviceAddress order by date_str desc LIMIT 1 ")
    @Nullable
    SportPlusDetail queryLastSyncDate(@NotNull String deviceAddress);

    @Query("select * from sport_plus_detail where device_address=:deviceAddress and sport_type=:type and start_time=:startTime  LIMIT 1 ")
    @Nullable
    SportPlusDetail querySportByStartTimeAndType(@NotNull String deviceAddress, int type, long startTime);

    @Query("select * from sport_plus_detail where device_address=:device and start_time>=:start and start_time <=:end order by start_time desc")
    @NotNull
    List<SportPlusDetail> querySportPlusByStartTime(@NotNull String device, long start, long end);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(SportPlusDetail sportPlusDetail);
}
