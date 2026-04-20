package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualSugarDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/AppBloodSugarEntity;", "queryAllData", "", "mac", "", "queryByDate", "date", "queryDataDate", "queryDataLimit", "", "queryLastData", "queryLastDataTimesTamp", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcAppManualSugarDao extends BaseDao<AppBloodSugarEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(AppBloodSugarEntity appBloodSugarEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<AppBloodSugarEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull AppBloodSugarEntity... appBloodSugarEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(AppBloodSugarEntity appBloodSugarEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<AppBloodSugarEntity> list);

    @Query("select * from app_sugar where mac=:mac")
    @NotNull
    List<AppBloodSugarEntity> queryAllData(@NotNull String mac);

    @Query("select * from app_sugar where mac=:mac and date_str =:date order by timestamp desc")
    @NotNull
    List<AppBloodSugarEntity> queryByDate(@NotNull String mac, @NotNull String date);

    @Query("select * from app_sugar where mac=:mac  order by date_str desc LIMIT 1 ")
    @Nullable
    AppBloodSugarEntity queryDataDate(@NotNull String mac);

    @Query("select * from app_sugar where mac=:mac and date_str=:date order by timestamp desc LIMIT 7 ")
    @NotNull
    List<AppBloodSugarEntity> queryDataLimit(@NotNull String mac, @NotNull String date);

    @Query("select * from app_sugar where mac=:mac and date_str=:date order by timestamp desc LIMIT 1")
    @Nullable
    AppBloodSugarEntity queryLastData(@NotNull String mac, @NotNull String date);

    @Query("select * from app_sugar where mac=:mac  order by timestamp desc LIMIT 1 ")
    @Nullable
    AppBloodSugarEntity queryLastDataTimesTamp(@NotNull String mac);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(AppBloodSugarEntity appBloodSugarEntity);
}
