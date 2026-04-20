package skin.support.constraint;

import android.content.Context;
import skin.support.SkinCompatManager;
import skin.support.constraint.app.SkinConstraintViewInflater;

/* JADX INFO: loaded from: classes5.dex */
public class SkinConstraintManager {
    public static volatile SkinConstraintManager a;

    private SkinConstraintManager(Context context) {
        SkinCompatManager.init(context).addInflater(new SkinConstraintViewInflater());
    }

    public static SkinConstraintManager getInstance() {
        return a;
    }

    public static SkinConstraintManager init(Context context) {
        if (a == null) {
            synchronized (SkinConstraintManager.class) {
                try {
                    if (a == null) {
                        a = new SkinConstraintManager(context);
                    }
                } finally {
                }
            }
        }
        return a;
    }
}
