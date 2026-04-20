package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import skin.support.SkinCompatManager;
import skin.support.annotation.ColorRes;
import skin.support.annotation.DrawableRes;
import skin.support.utils.ImageUtils;
import skin.support.utils.SkinPreference;
import skin.support.utils.Slog;

/* JADX INFO: loaded from: classes5.dex */
public class SkinCompatUserThemeManager {
    public static SkinCompatUserThemeManager i = new SkinCompatUserThemeManager();
    public boolean d;
    public boolean h;
    public final HashMap a = new HashMap();
    public final Object b = new Object();
    public final WeakHashMap c = new WeakHashMap();
    public final HashMap e = new HashMap();
    public final Object f = new Object();
    public final WeakHashMap g = new WeakHashMap();

    private SkinCompatUserThemeManager() {
        try {
            startLoadFromSharedPreferences();
        } catch (JSONException e) {
            this.a.clear();
            this.e.clear();
            if (Slog.a) {
                Slog.i("SkinCompatUserThemeManager", "startLoadFromSharedPreferences error: " + e);
            }
        }
    }

    private void addColorToCache(@ColorRes int i2, ColorStateList colorStateList) {
        if (colorStateList != null) {
            synchronized (this.b) {
                this.c.put(Integer.valueOf(i2), new WeakReference(colorStateList));
            }
        }
    }

    private void addDrawableToCache(@DrawableRes int i2, Drawable drawable) {
        if (drawable != null) {
            synchronized (this.f) {
                this.g.put(Integer.valueOf(i2), new WeakReference(drawable));
            }
        }
    }

    private static boolean checkPathValid(String str) {
        boolean z = !TextUtils.isEmpty(str) && new File(str).exists();
        if (Slog.a && !z) {
            Slog.i("SkinCompatUserThemeManager", "Invalid drawable path : " + str);
        }
        return z;
    }

    private void clearColorCaches() {
        synchronized (this.b) {
            this.c.clear();
        }
    }

    private void clearDrawableCaches() {
        synchronized (this.f) {
            this.g.clear();
        }
    }

    public static SkinCompatUserThemeManager get() {
        return i;
    }

    private ColorStateList getCachedColor(@ColorRes int i2) {
        synchronized (this.b) {
            try {
                WeakReference weakReference = (WeakReference) this.c.get(Integer.valueOf(i2));
                if (weakReference != null) {
                    ColorStateList colorStateList = (ColorStateList) weakReference.get();
                    if (colorStateList != null) {
                        return colorStateList;
                    }
                    this.c.remove(Integer.valueOf(i2));
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Drawable getCachedDrawable(@DrawableRes int i2) {
        synchronized (this.f) {
            try {
                WeakReference weakReference = (WeakReference) this.g.get(Integer.valueOf(i2));
                if (weakReference != null) {
                    Drawable drawable = (Drawable) weakReference.get();
                    if (drawable != null) {
                        return drawable;
                    }
                    this.g.remove(Integer.valueOf(i2));
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String getEntryName(int i2, String str) {
        Context context = SkinCompatManager.getInstance().getContext();
        if (str.equalsIgnoreCase(context.getResources().getResourceTypeName(i2))) {
            return context.getResources().getResourceEntryName(i2);
        }
        return null;
    }

    private void removeColorInCache(@ColorRes int i2) {
        synchronized (this.b) {
            this.c.remove(Integer.valueOf(i2));
        }
    }

    private void removeDrawableInCache(@DrawableRes int i2) {
        synchronized (this.f) {
            this.g.remove(Integer.valueOf(i2));
        }
    }

    private void startLoadFromSharedPreferences() throws JSONException {
        String userTheme = SkinPreference.getInstance().getUserTheme();
        if (!TextUtils.isEmpty(userTheme)) {
            JSONArray jSONArray = new JSONArray(userTheme);
            if (Slog.a) {
                Slog.i("SkinCompatUserThemeManager", "startLoadFromSharedPreferences: " + jSONArray.toString());
            }
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (jSONObject.has("type")) {
                    String string = jSONObject.getString("type");
                    if ("color".equals(string)) {
                        ColorState colorStateFromJSONObject = ColorState.fromJSONObject(jSONObject);
                        if (colorStateFromJSONObject != null) {
                            this.a.put(colorStateFromJSONObject.b, colorStateFromJSONObject);
                        }
                    } else if ("drawable".equals(string)) {
                        String string2 = jSONObject.getString("drawableName");
                        String string3 = jSONObject.getString("drawablePathAndAngle");
                        if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                            this.e.put(string2, string3);
                        }
                    }
                }
            }
        }
        this.d = this.a.isEmpty();
        this.h = this.e.isEmpty();
    }

    public void addColorState(@ColorRes int i2, ColorState colorState) {
        String entryName = getEntryName(i2, "color");
        if (TextUtils.isEmpty(entryName) || colorState == null) {
            return;
        }
        colorState.b = entryName;
        this.a.put(entryName, colorState);
        removeColorInCache(i2);
        this.d = false;
    }

    public void addDrawablePath(@DrawableRes int i2, String str) {
        if (checkPathValid(str)) {
            String entryName = getEntryName(i2, "drawable");
            if (TextUtils.isEmpty(entryName)) {
                return;
            }
            this.e.put(entryName, str + ":" + String.valueOf(ImageUtils.getImageRotateAngle(str)));
            removeDrawableInCache(i2);
            this.h = false;
        }
    }

    public void apply() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.a.keySet().iterator();
        while (it.hasNext()) {
            ColorState colorState = (ColorState) this.a.get((String) it.next());
            if (colorState != null) {
                try {
                    jSONArray.put(ColorState.toJSONObject(colorState).putOpt("type", "color"));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        for (String str : this.e.keySet()) {
            try {
                jSONArray.put(new JSONObject().putOpt("type", "drawable").putOpt("drawableName", str).putOpt("drawablePathAndAngle", this.e.get(str)));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        if (Slog.a) {
            Slog.i("SkinCompatUserThemeManager", "Apply user theme: " + jSONArray.toString());
        }
        SkinPreference.getInstance().setUserTheme(jSONArray.toString()).commitEditor();
        SkinCompatManager.getInstance().notifyUpdateSkin();
    }

    public void clearCaches() {
        clearColorCaches();
        clearDrawableCaches();
    }

    public void clearColors() {
        this.a.clear();
        clearColorCaches();
        this.d = true;
        apply();
    }

    public void clearDrawables() {
        this.e.clear();
        clearDrawableCaches();
        this.h = true;
        apply();
    }

    public ColorState getColorState(String str) {
        return (ColorState) this.a.get(str);
    }

    public ColorStateList getColorStateList(@ColorRes int i2) {
        ColorState colorState;
        ColorStateList cachedColor = getCachedColor(i2);
        if (cachedColor == null) {
            String entryName = getEntryName(i2, "color");
            if (!TextUtils.isEmpty(entryName) && (colorState = (ColorState) this.a.get(entryName)) != null && (cachedColor = colorState.parse()) != null) {
                addColorToCache(i2, cachedColor);
            }
        }
        return cachedColor;
    }

    public Drawable getDrawable(@DrawableRes int i2) {
        Drawable cachedDrawable = getCachedDrawable(i2);
        if (cachedDrawable == null) {
            String entryName = getEntryName(i2, "drawable");
            if (!TextUtils.isEmpty(entryName)) {
                String str = (String) this.e.get(entryName);
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split(":");
                    String str2 = strArrSplit[0];
                    int iIntValue = strArrSplit.length == 2 ? Integer.valueOf(strArrSplit[1]).intValue() : 0;
                    if (checkPathValid(str2)) {
                        if (iIntValue == 0) {
                            cachedDrawable = Drawable.createFromPath(str2);
                        } else {
                            Matrix matrix = new Matrix();
                            matrix.postRotate(iIntValue);
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str2);
                            cachedDrawable = new BitmapDrawable((Resources) null, Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true));
                        }
                        if (cachedDrawable != null) {
                            addDrawableToCache(i2, cachedDrawable);
                        }
                    }
                }
            }
        }
        return cachedDrawable;
    }

    public int getDrawableAngle(String str) {
        String str2 = (String) this.e.get(str);
        if (TextUtils.isEmpty(str2)) {
            return 0;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length == 2) {
            return Integer.valueOf(strArrSplit[1]).intValue();
        }
        return 0;
    }

    public String getDrawablePath(String str) {
        String str2 = (String) this.e.get(str);
        return !TextUtils.isEmpty(str2) ? str2.split(":")[0] : "";
    }

    public boolean isColorEmpty() {
        return this.d;
    }

    public boolean isDrawableEmpty() {
        return this.h;
    }

    public void removeColorState(@ColorRes int i2) {
        String entryName = getEntryName(i2, "color");
        if (TextUtils.isEmpty(entryName)) {
            return;
        }
        this.a.remove(entryName);
        removeColorInCache(i2);
        this.d = this.a.isEmpty();
    }

    public void removeDrawablePath(@DrawableRes int i2) {
        String entryName = getEntryName(i2, "drawable");
        if (TextUtils.isEmpty(entryName)) {
            return;
        }
        this.e.remove(entryName);
        removeDrawableInCache(i2);
        this.h = this.e.isEmpty();
    }

    public ColorState getColorState(@ColorRes int i2) {
        String entryName = getEntryName(i2, "color");
        if (TextUtils.isEmpty(entryName)) {
            return null;
        }
        return (ColorState) this.a.get(entryName);
    }

    public void removeColorState(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.a.remove(str);
        this.d = this.a.isEmpty();
    }

    public void addColorState(@ColorRes int i2, String str) {
        if (ColorState.checkColorValid("colorDefault", str)) {
            String entryName = getEntryName(i2, "color");
            if (TextUtils.isEmpty(entryName)) {
                return;
            }
            this.a.put(entryName, new ColorState(entryName, str));
            removeColorInCache(i2);
            this.d = false;
        }
    }

    public void addDrawablePath(@DrawableRes int i2, String str, int i3) {
        if (checkPathValid(str)) {
            String entryName = getEntryName(i2, "drawable");
            if (TextUtils.isEmpty(entryName)) {
                return;
            }
            this.e.put(entryName, str + ":" + String.valueOf(i3));
            removeDrawableInCache(i2);
            this.h = false;
        }
    }
}
