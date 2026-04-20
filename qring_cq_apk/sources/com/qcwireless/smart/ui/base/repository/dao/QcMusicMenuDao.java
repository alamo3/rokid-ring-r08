package com.qcwireless.smart.ui.base.repository.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.qcwireless.smart.ui.base.repository.entity.SongMenuEntity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\t\u001a\u00020\nH'J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\t\u001a\u00020\nH'J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H'J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH'J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/dao/QcMusicMenuDao;", "Lcom/qcwireless/smart/ui/base/repository/dao/BaseDao;", "Lcom/qcwireless/smart/ui/base/repository/entity/SongMenuEntity;", "deleteMenu", "", "menuId", "", "queryMenuList", "", "address", "", "queryMenusList", "queryMusicMenuByMenuId", "queryMusicMenuByMenuName", "menuName", "updateMenuName", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QcMusicMenuDao extends BaseDao<SongMenuEntity> {
    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void delete(SongMenuEntity songMenuEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteList(@NotNull List<SongMenuEntity> list);

    @Query("delete from  song_menu  where menu_id =  :menuId")
    void deleteMenu(long menuId);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Delete
    /* synthetic */ void deleteSome(@NotNull SongMenuEntity... songMenuEntityArr);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insert(SongMenuEntity songMenuEntity);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Insert(onConflict = 1)
    /* synthetic */ void insertAll(@NotNull List<SongMenuEntity> list);

    @Query("select * from song_menu where  device_address=:address and menu_id >0")
    @NotNull
    List<SongMenuEntity> queryMenuList(@NotNull String address);

    @Query("select * from song_menu where  device_address=:address")
    @NotNull
    List<SongMenuEntity> queryMenusList(@NotNull String address);

    @Query("select * from song_menu where  device_address=:address and menu_id =:menuId")
    @Nullable
    SongMenuEntity queryMusicMenuByMenuId(@NotNull String address, long menuId);

    @Query("select * from song_menu where  device_address=:address and menu_name =:menuName")
    @Nullable
    SongMenuEntity queryMusicMenuByMenuName(@NotNull String address, @NotNull String menuName);

    @Override // com.qcwireless.smart.ui.base.repository.dao.BaseDao
    @Update
    /* synthetic */ void update(SongMenuEntity songMenuEntity);

    @Query("update  song_menu set  menu_name= :menuName where menu_id =  :menuId")
    void updateMenuName(@NotNull String menuName, long menuId);
}
