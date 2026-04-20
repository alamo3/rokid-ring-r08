package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.WatchFace;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J \u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH'J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H'J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H'¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcWatchFaceDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "queryAll", "", "version", "", "queryWatchFaceByHardwareVersion", "marketVersion", "", "queryWatchFaceByName", "name", "hdVersion", "queryWatchFaceByNameAndHdVersion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcWatchFaceDao extends BaseDao<WatchFace> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(WatchFace watchFace);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<WatchFace> list);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull WatchFace... watchFaceArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(WatchFace watchFace);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<WatchFace> list);

    @Query("select * from watch_face where hardware_version=:version")
    @NotNull
    List<WatchFace> queryAll(@NotNull String version);

    @Query("select * from watch_face where  hardware_version=:version and market_version =:marketVersion order by name asc")
    @Nullable
    List<WatchFace> queryWatchFaceByHardwareVersion(@NotNull String version, long marketVersion);

    @Query("select * from watch_face where  name=:name and hardware_version=:hdVersion ")
    @NotNull
    WatchFace queryWatchFaceByName(@NotNull String name, @NotNull String hdVersion);

    @Query("select * from watch_face where  name=:name and hardware_version=:hdVersion ")
    @Nullable
    WatchFace queryWatchFaceByNameAndHdVersion(@NotNull String name, @NotNull String hdVersion);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(WatchFace watchFace);
}
