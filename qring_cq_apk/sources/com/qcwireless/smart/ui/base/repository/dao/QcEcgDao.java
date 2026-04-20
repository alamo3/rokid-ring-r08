package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.QcEcgEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH'J\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0006H'J \u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH'J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH'J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u0006H'¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcEcgDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "deleteAllByDevice", "", "deviceAddress", "", "deleteByDeviceAndDate", "unixTime", "", "queryAllEcg", "", "mac", "queryEcgByType", "type", "", "queryEcgByUnixTime", "queryLastEcg", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcEcgDao extends BaseDao<QcEcgEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(QcEcgEntity qcEcgEntity);

    @Query("DELETE FROM qc_ecg_entity WHERE device_address = :deviceAddress")
    void deleteAllByDevice(@NotNull String deviceAddress);

    @Query("DELETE FROM qc_ecg_entity WHERE device_address = :deviceAddress AND unix_time = :unixTime")
    void deleteByDeviceAndDate(@NotNull String deviceAddress, long unixTime);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<QcEcgEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull QcEcgEntity... qcEcgEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(QcEcgEntity qcEcgEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<QcEcgEntity> list);

    @Query("select * from qc_ecg_entity where device_address=:mac")
    @Nullable
    List<QcEcgEntity> queryAllEcg(@NotNull String mac);

    @Query("select * from qc_ecg_entity where device_address=:mac and type = :type")
    @Nullable
    List<QcEcgEntity> queryEcgByType(@NotNull String mac, int type);

    @Query("SELECT * FROM qc_ecg_entity WHERE device_address = :deviceAddress AND unix_time = :unixTime")
    @Nullable
    QcEcgEntity queryEcgByUnixTime(@NotNull String deviceAddress, long unixTime);

    @Query("select * from qc_ecg_entity where  device_address=:mac  order by  date_str desc limit 1")
    @Nullable
    QcEcgEntity queryLastEcg(@NotNull String mac);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(QcEcgEntity qcEcgEntity);
}
