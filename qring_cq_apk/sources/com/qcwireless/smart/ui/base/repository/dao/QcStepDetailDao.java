package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.StepDetail;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\bH'J\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b2\u0006\u0010\u0006\u001a\u00020\u0005H'¨\u0006\n"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcStepDetailDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/StepDetail;", "queryByDate", "dateStr", "", "deviceAddress", "queryBySync", "", "queryLastSyncDate", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcStepDetailDao extends BaseDao<StepDetail> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(StepDetail stepDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<StepDetail> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull StepDetail... stepDetailArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(StepDetail stepDetail);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<StepDetail> list);

    @Query("select * from step_detail where device_address=:deviceAddress and date_str=:dateStr order by date_str desc limit 1")
    @Nullable
    StepDetail queryByDate(@NotNull String dateStr, @NotNull String deviceAddress);

    @Query("select * from step_detail where sync= 0 ")
    @NotNull
    List<StepDetail> queryBySync();

    @Query("select * from step_detail where  device_address=:deviceAddress order by date_str desc LIMIT 7 ")
    @Nullable
    List<StepDetail> queryLastSyncDate(@NotNull String deviceAddress);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(StepDetail stepDetail);
}
