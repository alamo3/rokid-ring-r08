package skin.support.design;

import android.content.Context;
import skin.support.SkinCompatManager;
import skin.support.design.app.SkinMaterialViewInflater;

/* JADX INFO: loaded from: classes5.dex */
public class SkinMaterialManager {
    public static volatile SkinMaterialManager a;

    private SkinMaterialManager(Context context) {
        SkinCompatManager.init(context).addInflater(new SkinMaterialViewInflater());
    }

    public static SkinMaterialManager getInstance() {
        return a;
    }

    public static SkinMaterialManager init(Context context) {
        if (a == null) {
            synchronized (SkinMaterialManager.class) {
                try {
                    if (a == null) {
                        a = new SkinMaterialManager(context);
                    }
                } finally {
                }
            }
        }
        return a;
    }
}
