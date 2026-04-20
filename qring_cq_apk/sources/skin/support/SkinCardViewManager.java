package skin.support;

import android.content.Context;
import skin.support.app.SkinCardViewInflater;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCardViewManager {
    public static volatile SkinCardViewManager a;

    private SkinCardViewManager(Context context) {
        SkinCompatManager.init(context).addInflater(new SkinCardViewInflater());
    }

    public static SkinCardViewManager getInstance() {
        return a;
    }

    public static SkinCardViewManager init(Context context) {
        if (a == null) {
            synchronized (SkinCardViewManager.class) {
                try {
                    if (a == null) {
                        a = new SkinCardViewManager(context);
                    }
                } finally {
                }
            }
        }
        return a;
    }
}
