package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.MuslimDetail;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H'J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H'J\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H'J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H'¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcMuslimDetailDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/MuslimDetail;", "queryByAddressAndDate", "", "deviceAddress", "", "start", "end", "queryByDate", "dateStr", "queryBySync", "queryDaysSyncDate", "queryLastDate", "queryLastSyncDate", "content", "queryPressureByDate", "date", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcMuslimDetailDao extends BaseDao<MuslimDetail> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(MuslimDetail muslimDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<MuslimDetail> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull MuslimDetail... muslimDetailArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(MuslimDetail muslimDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<MuslimDetail> list);

    @Query("select * from muslim_detail where device_address=:deviceAddress and unix_time >= :start and unix_time<=:end order by unix_time asc")
    @NotNull
    List<MuslimDetail> queryByAddressAndDate(@NotNull String deviceAddress, @NotNull String start, @NotNull String end);

    @Query("select * from muslim_detail where device_address=:deviceAddress and date_str=:dateStr order by date_str desc limit 1")
    @Nullable
    MuslimDetail queryByDate(@NotNull String dateStr, @NotNull String deviceAddress);

    @Query("select * from muslim_detail where sync= 0 ")
    @NotNull
    List<MuslimDetail> queryBySync();

    @Query("select * from muslim_detail where device_address=:deviceAddress order by date_str desc LIMIT 7 ")
    @Nullable
    List<MuslimDetail> queryDaysSyncDate(@NotNull String deviceAddress);

    @Query("select * from muslim_detail where  device_address=:deviceAddress order by date_str desc LIMIT 1 ")
    @Nullable
    MuslimDetail queryLastDate(@NotNull String deviceAddress);

    @Query("select * from muslim_detail where device_address=:deviceAddress and index_str != :content and counts != '0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0'order by date_str desc LIMIT 1 ")
    @Nullable
    MuslimDetail queryLastSyncDate(@NotNull String deviceAddress, @NotNull String content);

    @Query("select * from muslim_detail where  device_address=:deviceAddress and date_str=:date order by date_str desc LIMIT 1 ")
    @Nullable
    MuslimDetail queryPressureByDate(@NotNull String deviceAddress, @NotNull String date);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(MuslimDetail muslimDetail);
}
