package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.WatchFaceIndexEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H'J\"\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000bH'J \u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H'¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceIndexDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFaceIndexEntity;", "queryAllByHardVersion", "", "hdName", "", "queryWatchFaceByName", "name", "queryWatchFaceIndexByPosition", "typeId", "", "hdVersion", "position", "queryWatchFaceIndexOrderByPosition", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcWatchFaceIndexDao extends BaseDao<WatchFaceIndexEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(WatchFaceIndexEntity watchFaceIndexEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<WatchFaceIndexEntity> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull WatchFaceIndexEntity... watchFaceIndexEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(WatchFaceIndexEntity watchFaceIndexEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<WatchFaceIndexEntity> list);

    @Query("select * from watch_face_index where position>0 and hardware_version=:hdName")
    @Nullable
    List<WatchFaceIndexEntity> queryAllByHardVersion(@NotNull String hdName);

    @Query("select * from watch_face_index where name=:name")
    @Nullable
    WatchFaceIndexEntity queryWatchFaceByName(@NotNull String name);

    @Query("select * from watch_face_index where type_id=:typeId and hardware_version=:hdVersion and position=:position")
    @Nullable
    WatchFaceIndexEntity queryWatchFaceIndexByPosition(int typeId, @NotNull String hdVersion, int position);

    @Query("select * from watch_face_index where type_id=:typeId and hardware_version=:hdVersion order by position asc")
    @Nullable
    List<WatchFaceIndexEntity> queryWatchFaceIndexOrderByPosition(int typeId, @NotNull String hdVersion);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(WatchFaceIndexEntity watchFaceIndexEntity);
}
