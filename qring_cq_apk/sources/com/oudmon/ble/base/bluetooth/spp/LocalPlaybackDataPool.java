package com.oudmon.ble.base.bluetooth.spp;

import com.realsil.customer.audioconnect.localplayback.entity.PlaylistInfo;
import com.realsil.customer.audioconnect.localplayback.entity.SongInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class LocalPlaybackDataPool {
    public static volatile LocalPlaybackDataPool d;
    public boolean a = true;
    public List b;
    public List c;

    private LocalPlaybackDataPool() {
    }

    public static LocalPlaybackDataPool getInstance() {
        if (d == null) {
            synchronized (LocalPlaybackDataPool.class) {
                try {
                    if (d == null) {
                        d = new LocalPlaybackDataPool();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public synchronized void clear() {
        try {
            List list = this.b;
            if (list != null) {
                list.clear();
                this.b = null;
            }
            List list2 = this.c;
            if (list2 != null) {
                list2.clear();
                this.c = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public List<PlaylistInfo> getPlaylistInfoList() {
        return this.c;
    }

    public List<SongInfo> getSongInfoList() {
        return this.b;
    }

    public boolean isWhetherNeedToUpdatePlaylist() {
        return this.a;
    }

    public synchronized void setPlaylistInfoList(List<PlaylistInfo> list) {
        this.c = list;
    }

    public synchronized void setSongInfoList(List<SongInfo> list) {
        this.b = list;
    }

    public synchronized void setWhetherNeedToUpdatePlaylist(boolean z) {
        this.a = z;
    }
}
