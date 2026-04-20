package skin.support.content.res;

import android.content.Context;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatV7ThemeUtils {
    public static final int[] a = {R.attr.colorPrimary};
    public static final int[] b = {R.attr.colorPrimaryDark};
    public static final int[] c = {R.attr.colorAccent};

    public static int getColorAccentResId(Context context) {
        return SkinCompatThemeUtils.getResId(context, c);
    }

    public static int getColorPrimaryDarkResId(Context context) {
        return SkinCompatThemeUtils.getResId(context, b);
    }

    public static int getColorPrimaryResId(Context context) {
        return SkinCompatThemeUtils.getResId(context, a);
    }
}
