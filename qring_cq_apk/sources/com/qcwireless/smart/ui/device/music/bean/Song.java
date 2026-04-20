package com.qcwireless.smart.ui.device.music.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\u0012\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010#R\"\u0010(\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010\u0011R\"\u0010,\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR\"\u00103\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00107\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\r\u001a\u0004\b5\u0010\u000f\"\u0004\b6\u0010\u0011R\"\u0010;\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u00100\"\u0004\b:\u00102R\"\u0010?\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010 \u001a\u0004\b=\u0010\n\"\u0004\b>\u0010#R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/bean/Song;", "", "<init>", "()V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name", "b", "getSinger", "setSinger", "singer", "", "c", "J", "getSize", "()J", "setSize", "(J)V", "size", "d", "I", "getDuration", "setDuration", "(I)V", "duration", "e", "getPath", "setPath", "path", "f", "getAlbumId", "setAlbumId", "albumId", "g", "Z", "getSelect", "()Z", "setSelect", "(Z)V", "select", "h", "getFirstName", "setFirstName", "firstName", "i", "getEditMusic", "setEditMusic", "editMusic", "j", "getSongIndexInFileList", "setSongIndexInFileList", "songIndexInFileList", "", "k", "[B", "getSongNameBuffer", "()[B", "setSongNameBuffer", "([B)V", "songNameBuffer", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Song {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long size;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int duration;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long albumId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean select;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean editMusic;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int songIndexInFileList;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String name = "";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String singer = "";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String path = "";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String firstName = "";

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public byte[] songNameBuffer = new byte[0];

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(Song.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.device.music.bean.Song");
        Song song = (Song) other;
        return Intrinsics.areEqual(this.name, song.name) && Intrinsics.areEqual(this.singer, song.singer) && this.size == song.size && this.duration == song.duration && Intrinsics.areEqual(this.path, song.path) && this.albumId == song.albumId && Intrinsics.areEqual(this.firstName, song.firstName);
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final boolean getEditMusic() {
        return this.editMusic;
    }

    @NotNull
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    public final boolean getSelect() {
        return this.select;
    }

    @NotNull
    public final String getSinger() {
        return this.singer;
    }

    public final long getSize() {
        return this.size;
    }

    public final int getSongIndexInFileList() {
        return this.songIndexInFileList;
    }

    @NotNull
    public final byte[] getSongNameBuffer() {
        return this.songNameBuffer;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.singer;
        int iHashCode2 = (((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.size)) * 31) + this.duration) * 31;
        String str3 = this.path;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.albumId)) * 31) + this.firstName.hashCode();
    }

    public final void setAlbumId(long j) {
        this.albumId = j;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setEditMusic(boolean z) {
        this.editMusic = z;
    }

    public final void setFirstName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void setSelect(boolean z) {
        this.select = z;
    }

    public final void setSinger(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.singer = str;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setSongIndexInFileList(int i) {
        this.songIndexInFileList = i;
    }

    public final void setSongNameBuffer(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.songNameBuffer = bArr;
    }
}
