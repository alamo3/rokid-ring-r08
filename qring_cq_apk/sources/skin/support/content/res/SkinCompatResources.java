package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import skin.support.SkinCompatManager;
import skin.support.annotation.AnyRes;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatResources {
    public static volatile SkinCompatResources g;
    public Resources a;
    public SkinCompatManager.SkinLoaderStrategy d;
    public String b = "";
    public String c = "";
    public boolean e = true;
    public List f = new ArrayList();

    private SkinCompatResources() {
    }

    public static SkinCompatResources getInstance() {
        if (g == null) {
            synchronized (SkinCompatResources.class) {
                try {
                    if (g == null) {
                        g = new SkinCompatResources();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    private int getSkinColor(Context context, int i) {
        int targetResId;
        ColorStateList color;
        ColorStateList colorStateList;
        if (!SkinCompatUserThemeManager.get().isColorEmpty() && (colorStateList = SkinCompatUserThemeManager.get().getColorStateList(i)) != null) {
            return colorStateList.getDefaultColor();
        }
        SkinCompatManager.SkinLoaderStrategy skinLoaderStrategy = this.d;
        return (skinLoaderStrategy == null || (color = skinLoaderStrategy.getColor(context, this.c, i)) == null) ? (this.e || (targetResId = getTargetResId(context, i)) == 0) ? context.getResources().getColor(i, context.getTheme()) : this.a.getColor(targetResId) : color.getDefaultColor();
    }

    private ColorStateList getSkinColorStateList(Context context, int i) {
        int targetResId;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        if (!SkinCompatUserThemeManager.get().isColorEmpty() && (colorStateList2 = SkinCompatUserThemeManager.get().getColorStateList(i)) != null) {
            return colorStateList2;
        }
        SkinCompatManager.SkinLoaderStrategy skinLoaderStrategy = this.d;
        return (skinLoaderStrategy == null || (colorStateList = skinLoaderStrategy.getColorStateList(context, this.c, i)) == null) ? (this.e || (targetResId = getTargetResId(context, i)) == 0) ? context.getResources().getColorStateList(i, context.getTheme()) : this.a.getColorStateList(targetResId) : colorStateList;
    }

    private Drawable getSkinDrawable(Context context, int i) {
        int targetResId;
        Drawable drawable;
        Drawable drawable2;
        ColorStateList colorStateList;
        if (!SkinCompatUserThemeManager.get().isColorEmpty() && (colorStateList = SkinCompatUserThemeManager.get().getColorStateList(i)) != null) {
            return new ColorDrawable(colorStateList.getDefaultColor());
        }
        if (!SkinCompatUserThemeManager.get().isDrawableEmpty() && (drawable2 = SkinCompatUserThemeManager.get().getDrawable(i)) != null) {
            return drawable2;
        }
        SkinCompatManager.SkinLoaderStrategy skinLoaderStrategy = this.d;
        return (skinLoaderStrategy == null || (drawable = skinLoaderStrategy.getDrawable(context, this.c, i)) == null) ? (this.e || (targetResId = getTargetResId(context, i)) == 0) ? context.getResources().getDrawable(i, context.getTheme()) : this.a.getDrawable(targetResId) : drawable;
    }

    private void getSkinValue(Context context, @AnyRes int i, TypedValue typedValue, boolean z) {
        int targetResId;
        if (this.e || (targetResId = getTargetResId(context, i)) == 0) {
            context.getResources().getValue(i, typedValue, z);
        } else {
            this.a.getValue(targetResId, typedValue, z);
        }
    }

    private XmlResourceParser getSkinXml(Context context, int i) {
        int targetResId;
        return (this.e || (targetResId = getTargetResId(context, i)) == 0) ? context.getResources().getXml(i) : this.a.getXml(targetResId);
    }

    public static void getValue(Context context, @AnyRes int i, TypedValue typedValue, boolean z) {
        getInstance().getSkinValue(context, i, typedValue, z);
    }

    public static XmlResourceParser getXml(Context context, int i) {
        return getInstance().getSkinXml(context, i);
    }

    public void addSkinResources(SkinResources skinResources) {
        this.f.add(skinResources);
    }

    @Deprecated
    public int getColor(int i) {
        return getColor(SkinCompatManager.getInstance().getContext(), i);
    }

    @Deprecated
    public ColorStateList getColorStateList(int i) {
        return getColorStateList(SkinCompatManager.getInstance().getContext(), i);
    }

    @Deprecated
    public Drawable getDrawable(int i) {
        return getDrawable(SkinCompatManager.getInstance().getContext(), i);
    }

    public String getSkinPkgName() {
        return this.b;
    }

    public Resources getSkinResources() {
        return this.a;
    }

    public SkinCompatManager.SkinLoaderStrategy getStrategy() {
        return this.d;
    }

    public Drawable getStrategyDrawable(Context context, int i) {
        SkinCompatManager.SkinLoaderStrategy skinLoaderStrategy = this.d;
        if (skinLoaderStrategy != null) {
            return skinLoaderStrategy.getDrawable(context, this.c, i);
        }
        return null;
    }

    public int getTargetResId(Context context, int i) {
        try {
            SkinCompatManager.SkinLoaderStrategy skinLoaderStrategy = this.d;
            String targetResourceEntryName = skinLoaderStrategy != null ? skinLoaderStrategy.getTargetResourceEntryName(context, this.c, i) : null;
            if (TextUtils.isEmpty(targetResourceEntryName)) {
                targetResourceEntryName = context.getResources().getResourceEntryName(i);
            }
            return this.a.getIdentifier(targetResourceEntryName, context.getResources().getResourceTypeName(i), this.b);
        } catch (Exception unused) {
            return 0;
        }
    }

    public boolean isDefaultSkin() {
        return this.e;
    }

    public void reset() {
        reset(SkinCompatManager.getInstance().getStrategies().get(-1));
    }

    public void setupSkin(Resources resources, String str, String str2, SkinCompatManager.SkinLoaderStrategy skinLoaderStrategy) {
        if (resources == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            reset(skinLoaderStrategy);
            return;
        }
        this.a = resources;
        this.b = str;
        this.c = str2;
        this.d = skinLoaderStrategy;
        this.e = false;
        SkinCompatUserThemeManager.get().clearCaches();
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((SkinResources) it.next()).clear();
        }
    }

    public static int getColor(Context context, int i) {
        return getInstance().getSkinColor(context, i);
    }

    public static ColorStateList getColorStateList(Context context, int i) {
        return getInstance().getSkinColorStateList(context, i);
    }

    public static Drawable getDrawable(Context context, int i) {
        return getInstance().getSkinDrawable(context, i);
    }

    public void reset(SkinCompatManager.SkinLoaderStrategy skinLoaderStrategy) {
        this.a = SkinCompatManager.getInstance().getContext().getResources();
        this.b = "";
        this.c = "";
        this.d = skinLoaderStrategy;
        this.e = true;
        SkinCompatUserThemeManager.get().clearCaches();
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((SkinResources) it.next()).clear();
        }
    }
}
