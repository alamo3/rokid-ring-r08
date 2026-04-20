package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarContinuousEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H'J\"\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH'¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualSugarContinuousDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/AppBloodSugarContinuousEntity;", "queryBloodSugarByDate", "", "mac", "", "dateStr", "queryDataDate", "hour", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcAppManualSugarContinuousDao extends BaseDao<AppBloodSugarContinuousEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(AppBloodSugarContinuousEntity appBloodSugarContinuousEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<AppBloodSugarContinuousEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull AppBloodSugarContinuousEntity... appBloodSugarContinuousEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(AppBloodSugarContinuousEntity appBloodSugarContinuousEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<AppBloodSugarContinuousEntity> list);

    @Query("select * from app_continuous_sugar where  mac=:mac  and date_str=:dateStr")
    @Nullable
    List<AppBloodSugarContinuousEntity> queryBloodSugarByDate(@NotNull String mac, @NotNull String dateStr);

    @Query("select * from app_continuous_sugar where mac=:mac  and date_str=:dateStr and hour=:hour")
    @Nullable
    AppBloodSugarContinuousEntity queryDataDate(@NotNull String mac, @NotNull String dateStr, int hour);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(AppBloodSugarContinuousEntity appBloodSugarContinuousEntity);
}
