package com.oudmon.ble.base.bluetooth.spp;

import android.app.Application;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.spp.bean.MySongInfo;
import com.realsil.customer.audioconnect.localplayback.LocalPlaybackConfiguration;
import com.realsil.customer.audioconnect.localplayback.LocalPlaybackModelClient;
import com.realsil.customer.audioconnect.localplayback.LocalPlaybackTransferEngine;
import com.realsil.customer.audioconnect.localplayback.LocalPlaybackTransferEngineCallback;
import com.realsil.customer.audioconnect.localplayback.LocalPlaybackUtil;
import com.realsil.customer.audioconnect.localplayback.entity.SongInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RtkMusicSpp {
    public static RtkMusicSpp c;
    public LocalPlaybackModelClient a;
    public MyLocalPlaybackModelCallback b;

    public static RtkMusicSpp getInstance() {
        if (c == null) {
            synchronized (RtkMusicSpp.class) {
                try {
                    if (c == null) {
                        c = new RtkMusicSpp();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    private void registerModelCallback() {
    }

    private void unRegisterModelCallback() {
    }

    public File createNewHeaderFile(String str) {
        return LocalPlaybackUtil.createNewFile(str, "header.bin");
    }

    public File createNewNameFile(String str) {
        return LocalPlaybackUtil.createNewFile(str, "name.bin");
    }

    public int deleteSingleSongFromDevice(int i, byte[] bArr) {
        return 0;
    }

    public int enterTransferMode(File file) {
        return 0;
    }

    public int exitSongTransferMode() {
        return 0;
    }

    public String getCacheDirPath() {
        return LocalPlaybackConfiguration.getInstance().getCacheDirPath();
    }

    public boolean getConnectState() {
        if (this.a == null) {
            XLog.i("没有初始化");
        }
        return false;
    }

    public Integer getFileListData(int i) {
        if (this.a != null) {
            return 0;
        }
        XLog.i("spp 连接失败");
        return -1;
    }

    public List<MySongInfo> getSongInfoList(File file, File file2) throws Throwable {
        ArrayList arrayList = new ArrayList();
        List<SongInfo> songInfoList = LocalPlaybackUtil.getSongInfoList(file, file2);
        LocalPlaybackDataPool.getInstance().clear();
        LocalPlaybackDataPool.getInstance().setSongInfoList(songInfoList);
        for (SongInfo songInfo : LocalPlaybackDataPool.getInstance().getSongInfoList()) {
            MySongInfo mySongInfo = new MySongInfo();
            mySongInfo.setSongNameLength(songInfo.getSongNameLength());
            mySongInfo.setSongName(songInfo.getSongName());
            mySongInfo.setChecked(songInfo.isChecked());
            mySongInfo.setSongIndexInFileList(songInfo.getSongIndexInFileList());
            mySongInfo.setSongNameBuffer(songInfo.getSongNameBuffer());
            mySongInfo.setDeleted(songInfo.isDeleted());
            mySongInfo.setRelatePlayListIndex(songInfo.getRelatePlayListIndex());
            mySongInfo.setSongNameWithoutSuffix(songInfo.getSongNameWithoutSuffix());
            mySongInfo.setSongNameOffset(songInfo.getSongNameOffset());
            arrayList.add(mySongInfo);
        }
        return arrayList;
    }

    public void initLocalPlaybackModelClient(Application application) {
    }

    public void initModelClient() {
        if (this.a == null) {
            registerModelCallback();
        }
    }

    public int queryDeviceInfo() {
        return 0;
    }

    public void registerMyMusicCallback(MyLocalPlaybackModelCallback myLocalPlaybackModelCallback) {
        this.b = myLocalPlaybackModelCallback;
    }

    public void setCacheDirPath(String str) {
        LocalPlaybackConfiguration.getInstance().setCacheDirPath(str);
    }

    public void startTransfer(File file, final MyLocalPlaybackTransferEngineCallback myLocalPlaybackTransferEngineCallback) {
        LocalPlaybackTransferEngine.getInstance().startTransfer(file);
        LocalPlaybackTransferEngine.getInstance().setTransferCallback(new LocalPlaybackTransferEngineCallback() { // from class: com.oudmon.ble.base.bluetooth.spp.RtkMusicSpp.1
            @Override // com.realsil.customer.audioconnect.localplayback.LocalPlaybackTransferEngineCallback
            public void onTransferProgressChanged(int i) {
                MyLocalPlaybackTransferEngineCallback myLocalPlaybackTransferEngineCallback2 = myLocalPlaybackTransferEngineCallback;
                if (myLocalPlaybackTransferEngineCallback2 != null) {
                    myLocalPlaybackTransferEngineCallback2.onTransferProgressChanged(i);
                }
            }
        });
    }

    public void startTransferInit(int i, int i2) {
        LocalPlaybackTransferEngine.getInstance().init(i, i2);
    }

    public void updateTransferState(int i) {
        LocalPlaybackTransferEngine.getInstance().updateTransferState(i);
    }

    public void writeContentToFile(File file, byte[] bArr) {
        LocalPlaybackUtil.writeContentToFile(file, bArr);
    }
}
