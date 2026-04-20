package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.MusicToDeviceEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H'J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\b\u001a\u00020\u0006H'J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\b\u001a\u00020\u0006H'J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0006H'J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H'J \u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H'J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H'¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcMusicManagerDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/MusicToDeviceEntity;", "deleteByMusicName", "", "musicName", "", "deleteMusics", "address", "queryAll", "", "queryAllMusicNoMenuId", "queryMusicByName", "queryMusicNoSongList", "", "queryMusicsByMenuId", "menuId", "", "updateMenuName", "menuName", "updateMusicMenu", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcMusicManagerDao extends BaseDao<MusicToDeviceEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(MusicToDeviceEntity musicToDeviceEntity);

    @Query("delete from music_to_device where music_name=:musicName")
    void deleteByMusicName(@NotNull String musicName);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<MusicToDeviceEntity> list);

    @Query("delete from  music_to_device  where device_address =:address")
    void deleteMusics(@NotNull String address);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull MusicToDeviceEntity... musicToDeviceEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(MusicToDeviceEntity musicToDeviceEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<MusicToDeviceEntity> list);

    @Query("select * from music_to_device where device_address=:address")
    @NotNull
    List<MusicToDeviceEntity> queryAll(@NotNull String address);

    @Query("select * from music_to_device where device_address=:address and song_menu_id<=0")
    @NotNull
    List<MusicToDeviceEntity> queryAllMusicNoMenuId(@NotNull String address);

    @Query("select * from music_to_device where music_name=:musicName and device_address=:address")
    @Nullable
    MusicToDeviceEntity queryMusicByName(@NotNull String address, @NotNull String musicName);

    @Query("select * from music_to_device where  device_address=:address and song_menu_id >0")
    @NotNull
    List<MusicToDeviceEntity> queryMusicNoSongList(@NotNull String address);

    @Query("select * from music_to_device where device_address=:address and  song_menu_id =:menuId")
    @NotNull
    List<MusicToDeviceEntity> queryMusicsByMenuId(@NotNull String address, long menuId);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(MusicToDeviceEntity musicToDeviceEntity);

    @Query("update  music_to_device set  song_menu_name= :menuName where song_menu_id = :menuId and device_address=:address")
    void updateMenuName(@NotNull String address, @NotNull String menuName, long menuId);

    @Query("update  music_to_device set  song_menu_id=0 ,song_menu_name=:menuName where music_name = :musicName and device_address=:address")
    void updateMusicMenu(@NotNull String address, @NotNull String musicName, @NotNull String menuName);
}
