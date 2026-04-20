package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.SleepTotalHistory;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H'¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepTotalDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/SleepTotalHistory;", "queryByAddressAndDate", "", "deviceAddress", "", "start", "end", "queryTotalSleepByAddressAndDate", "date", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcSleepTotalDao extends BaseDao<SleepTotalHistory> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(SleepTotalHistory sleepTotalHistory);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<SleepTotalHistory> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull SleepTotalHistory... sleepTotalHistoryArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(SleepTotalHistory sleepTotalHistory);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<SleepTotalHistory> list);

    @Query("select * from sleep_total where device_address=:deviceAddress and unix_time >= :start and unix_time<=:end order by unix_time asc")
    @NotNull
    List<SleepTotalHistory> queryByAddressAndDate(@NotNull String deviceAddress, @NotNull String start, @NotNull String end);

    @Query("select * from sleep_total where  device_address=:deviceAddress and date_str=:date order by date_str desc LIMIT 1 ")
    @Nullable
    SleepTotalHistory queryTotalSleepByAddressAndDate(@NotNull String deviceAddress, @NotNull String date);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(SleepTotalHistory sleepTotalHistory);
}
