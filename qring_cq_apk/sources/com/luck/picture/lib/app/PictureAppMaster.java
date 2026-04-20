package com.luck.picture.lib.app;

import android.content.Context;
import com.luck.picture.lib.engine.PictureSelectorEngine;

/* JADX INFO: loaded from: classes4.dex */
public class PictureAppMaster implements IApp {
    public static PictureAppMaster b;
    public IApp a;

    private PictureAppMaster() {
    }

    public static PictureAppMaster getInstance() {
        if (b == null) {
            synchronized (PictureAppMaster.class) {
                try {
                    if (b == null) {
                        b = new PictureAppMaster();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public IApp getApp() {
        return this.a;
    }

    @Override // com.luck.picture.lib.app.IApp
    public Context getAppContext() {
        IApp iApp = this.a;
        if (iApp == null) {
            return null;
        }
        return iApp.getAppContext();
    }

    @Override // com.luck.picture.lib.app.IApp
    public PictureSelectorEngine getPictureSelectorEngine() {
        IApp iApp = this.a;
        if (iApp == null) {
            return null;
        }
        return iApp.getPictureSelectorEngine();
    }

    public void setApp(IApp iApp) {
        this.a = iApp;
    }
}
