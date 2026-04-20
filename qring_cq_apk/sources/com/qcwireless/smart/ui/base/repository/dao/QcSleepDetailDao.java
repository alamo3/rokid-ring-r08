package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.SleepDetail;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\bH'J\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H'¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepDetailDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;", "queryByDate", "dateStr", "", "deviceAddress", "queryBySync", "", "queryDaysHistoryDate", "queryLastSyncDate", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcSleepDetailDao extends BaseDao<SleepDetail> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(SleepDetail sleepDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<SleepDetail> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull SleepDetail... sleepDetailArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(SleepDetail sleepDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<SleepDetail> list);

    @Query("select * from sleep_detail where date_str=:dateStr and device_address=:deviceAddress order by date_str desc limit 1")
    @Nullable
    SleepDetail queryByDate(@NotNull String dateStr, @NotNull String deviceAddress);

    @Query("select * from sleep_detail where sync= 0 ")
    @NotNull
    List<SleepDetail> queryBySync();

    @Query("select * from sleep_detail where device_address=:deviceAddress order by date_str desc LIMIT 7 ")
    @Nullable
    List<SleepDetail> queryDaysHistoryDate(@NotNull String deviceAddress);

    @Query("select * from sleep_detail where  device_address=:deviceAddress order by date_str desc LIMIT 1 ")
    @Nullable
    SleepDetail queryLastSyncDate(@NotNull String deviceAddress);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(SleepDetail sleepDetail);
}
