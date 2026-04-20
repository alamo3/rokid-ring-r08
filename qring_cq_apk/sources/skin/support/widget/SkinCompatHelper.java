package skin.support.widget;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SkinCompatHelper {
    public static final int checkResourceId(int i) {
        if (Integer.toHexString(i).startsWith("1")) {
            return 0;
        }
        return i;
    }

    public abstract void applySkin();
}
