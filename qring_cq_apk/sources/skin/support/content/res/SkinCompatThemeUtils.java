package skin.support.content.res;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import skin.support.graphics.ColorUtils;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatThemeUtils {
    public static final ThreadLocal a = new ThreadLocal();
    public static final int[] b = {-16842910};
    public static final int[] c = {R.attr.state_enabled};
    public static final int[] d = {R.attr.state_window_focused};
    public static final int[] e = {R.attr.state_focused};
    public static final int[] f = {R.attr.state_activated};
    public static final int[] g = {R.attr.state_accelerated};
    public static final int[] h = {R.attr.state_hovered};
    public static final int[] i = {R.attr.state_drag_can_accept};
    public static final int[] j = {R.attr.state_drag_hovered};
    public static final int[] k = {R.attr.state_pressed};
    public static final int[] l = {R.attr.state_checked};
    public static final int[] m = {R.attr.state_selected};
    public static final int[] n = {-16842919, -16842908};
    public static final int[] o = new int[0];
    public static final int[] p = new int[1];

    public static int getDisabledThemeAttrColor(Context context, int i2) {
        ColorStateList themeAttrColorStateList = getThemeAttrColorStateList(context, i2);
        if (themeAttrColorStateList != null && themeAttrColorStateList.isStateful()) {
            return themeAttrColorStateList.getColorForState(b, themeAttrColorStateList.getDefaultColor());
        }
        TypedValue typedValue = getTypedValue();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        return getThemeAttrColor(context, i2, typedValue.getFloat());
    }

    public static int getResId(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int getTextColorPrimaryResId(Context context) {
        return getResId(context, new int[]{R.attr.textColorPrimary});
    }

    public static int getThemeAttrColor(Context context, int i2) {
        int[] iArr = p;
        iArr[0] = i2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                return SkinCompatResources.getColor(context, resourceId);
            }
            return 0;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList getThemeAttrColorStateList(Context context, int i2) {
        int[] iArr = p;
        iArr[0] = i2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                return SkinCompatResources.getColorStateList(context, resourceId);
            }
            return null;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static TypedValue getTypedValue() {
        ThreadLocal threadLocal = a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static int getWindowBackgroundResId(Context context) {
        return getResId(context, new int[]{R.attr.windowBackground});
    }

    public static int getThemeAttrColor(Context context, int i2, float f2) {
        return ColorUtils.setAlphaComponent(getThemeAttrColor(context, i2), Math.round(Color.alpha(r0) * f2));
    }
}
