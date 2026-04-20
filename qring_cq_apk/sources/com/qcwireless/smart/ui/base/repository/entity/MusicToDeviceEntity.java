package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"music_name"}, tableName = "music_to_device")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003Jc\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\tHÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001e\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016¨\u00066"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/MusicToDeviceEntity;", "", "deviceAddress", "", "musicName", "singer", "size", "", "duration", "", "path", "albumId", "songMenuName", "songMenuId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;JLjava/lang/String;J)V", "getAlbumId", "()J", "setAlbumId", "(J)V", "getDeviceAddress", "()Ljava/lang/String;", "setDeviceAddress", "(Ljava/lang/String;)V", "getDuration", "()I", "setDuration", "(I)V", "getMusicName", "setMusicName", "getPath", "setPath", "getSinger", "setSinger", "getSize", "setSize", "getSongMenuId", "setSongMenuId", "getSongMenuName", "setSongMenuName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MusicToDeviceEntity {

    @ColumnInfo(name = "album_id")
    private long albumId;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "duration")
    private int duration;

    @ColumnInfo(name = "music_name")
    @NotNull
    private String musicName;

    @ColumnInfo(name = "path")
    @NotNull
    private String path;

    @ColumnInfo(name = "singer")
    @NotNull
    private String singer;

    @ColumnInfo(name = "size")
    private long size;

    @ColumnInfo(name = "song_menu_id")
    private long songMenuId;

    @ColumnInfo(name = "song_menu_name")
    @NotNull
    private String songMenuName;

    public MusicToDeviceEntity(@NotNull String deviceAddress, @NotNull String musicName, @NotNull String singer, long j, int i, @NotNull String path, long j2, @NotNull String songMenuName, long j3) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        Intrinsics.checkNotNullParameter(singer, "singer");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(songMenuName, "songMenuName");
        this.deviceAddress = deviceAddress;
        this.musicName = musicName;
        this.singer = singer;
        this.size = j;
        this.duration = i;
        this.path = path;
        this.albumId = j2;
        this.songMenuName = songMenuName;
        this.songMenuId = j3;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMusicName() {
        return this.musicName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSinger() {
        return this.singer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getAlbumId() {
        return this.albumId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSongMenuName() {
        return this.songMenuName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getSongMenuId() {
        return this.songMenuId;
    }

    @NotNull
    public final MusicToDeviceEntity copy(@NotNull String deviceAddress, @NotNull String musicName, @NotNull String singer, long size, int duration, @NotNull String path, long albumId, @NotNull String songMenuName, long songMenuId) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        Intrinsics.checkNotNullParameter(singer, "singer");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(songMenuName, "songMenuName");
        return new MusicToDeviceEntity(deviceAddress, musicName, singer, size, duration, path, albumId, songMenuName, songMenuId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusicToDeviceEntity)) {
            return false;
        }
        MusicToDeviceEntity musicToDeviceEntity = (MusicToDeviceEntity) other;
        return Intrinsics.areEqual(this.deviceAddress, musicToDeviceEntity.deviceAddress) && Intrinsics.areEqual(this.musicName, musicToDeviceEntity.musicName) && Intrinsics.areEqual(this.singer, musicToDeviceEntity.singer) && this.size == musicToDeviceEntity.size && this.duration == musicToDeviceEntity.duration && Intrinsics.areEqual(this.path, musicToDeviceEntity.path) && this.albumId == musicToDeviceEntity.albumId && Intrinsics.areEqual(this.songMenuName, musicToDeviceEntity.songMenuName) && this.songMenuId == musicToDeviceEntity.songMenuId;
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getMusicName() {
        return this.musicName;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final String getSinger() {
        return this.singer;
    }

    public final long getSize() {
        return this.size;
    }

    public final long getSongMenuId() {
        return this.songMenuId;
    }

    @NotNull
    public final String getSongMenuName() {
        return this.songMenuName;
    }

    public int hashCode() {
        return (((((((((((((((this.deviceAddress.hashCode() * 31) + this.musicName.hashCode()) * 31) + this.singer.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + Integer.hashCode(this.duration)) * 31) + this.path.hashCode()) * 31) + Long.hashCode(this.albumId)) * 31) + this.songMenuName.hashCode()) * 31) + Long.hashCode(this.songMenuId);
    }

    public final void setAlbumId(long j) {
        this.albumId = j;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setMusicName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicName = str;
    }

    public final void setPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void setSinger(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.singer = str;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setSongMenuId(long j) {
        this.songMenuId = j;
    }

    public final void setSongMenuName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.songMenuName = str;
    }

    @NotNull
    public String toString() {
        return "MusicToDeviceEntity(deviceAddress=" + this.deviceAddress + ", musicName=" + this.musicName + ", singer=" + this.singer + ", size=" + this.size + ", duration=" + this.duration + ", path=" + this.path + ", albumId=" + this.albumId + ", songMenuName=" + this.songMenuName + ", songMenuId=" + this.songMenuId + ")";
    }

    public /* synthetic */ MusicToDeviceEntity(String str, String str2, String str3, long j, int i, String str4, long j2, String str5, long j3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, i, str4, j2, str5, (i2 & 256) != 0 ? 0L : j3);
    }
}
