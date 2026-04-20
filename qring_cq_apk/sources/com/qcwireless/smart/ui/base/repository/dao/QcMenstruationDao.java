package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.MenstruationEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H'J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H'J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0002H'J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH'¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcMenstruationDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/MenstruationEntity;", "deleteAll", "", "queryAll", "", "queryMaxByStartTime", "queryMenstruationByYearAndMonth", "year", "", "month", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcMenstruationDao extends BaseDao<MenstruationEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(MenstruationEntity menstruationEntity);

    @Query("delete from menstruation")
    void deleteAll();

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<MenstruationEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull MenstruationEntity... menstruationEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(MenstruationEntity menstruationEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<MenstruationEntity> list);

    @Query("select * from menstruation")
    @NotNull
    List<MenstruationEntity> queryAll();

    @Query("select * from menstruation order by start_time desc LIMIT 1 ")
    @Nullable
    MenstruationEntity queryMaxByStartTime();

    @Query("select * from menstruation where year=:year and month=:month order by start_time  asc ")
    @NotNull
    List<MenstruationEntity> queryMenstruationByYearAndMonth(int year, int month);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(MenstruationEntity menstruationEntity);
}
