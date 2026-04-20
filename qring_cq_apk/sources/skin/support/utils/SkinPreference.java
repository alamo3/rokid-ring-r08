package skin.support.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class SkinPreference {
    public static SkinPreference d;
    public final Context a;
    public final SharedPreferences b;
    public final SharedPreferences.Editor c;

    private SkinPreference(Context context) {
        this.a = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("meta-data", 0);
        this.b = sharedPreferences;
        this.c = sharedPreferences.edit();
    }

    public static SkinPreference getInstance() {
        return d;
    }

    public static void init(Context context) {
        if (d == null) {
            synchronized (SkinPreference.class) {
                try {
                    if (d == null) {
                        d = new SkinPreference(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
    }

    public void commitEditor() {
        this.c.apply();
    }

    public String getSkinName() {
        return this.b.getString("skin-name", "");
    }

    public int getSkinStrategy() {
        return this.b.getInt("skin-strategy", -1);
    }

    public String getUserTheme() {
        return this.b.getString("skin-user-theme-json", "");
    }

    public SkinPreference setSkinName(String str) {
        this.c.putString("skin-name", str);
        return this;
    }

    public SkinPreference setSkinStrategy(int i) {
        this.c.putInt("skin-strategy", i);
        return this;
    }

    public SkinPreference setUserTheme(String str) {
        this.c.putString("skin-user-theme-json", str);
        return this;
    }
}
