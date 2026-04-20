package com.qcwireless.smart.base.pref;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArrayMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class PreUtil {
    public static Context a;

    public static void clear(String str) {
        getSharedPreferences(str).edit().clear().apply();
    }

    public static boolean contain(String str, String str2) {
        return getSharedPreferences(str).contains(str2);
    }

    public static Map<String, ?> getAll(String str) {
        return getSharedPreferences(str).getAll();
    }

    public static int getInt(String str, int i) {
        return getSharedPreferences("UserConfig_Preferences_Qc_1.0").getInt(str, i);
    }

    public static boolean getSharedBoolean(String str, String str2, boolean z) {
        return getSharedPreferences(str).getBoolean(str2, z);
    }

    public static SharedPreferences.Editor getSharedEditor(String str, Context context) {
        return context.getSharedPreferences(str, 0).edit();
    }

    public static float getSharedFloat(String str, String str2, float f) {
        return getSharedPreferences(str).getFloat(str2, f);
    }

    public static int getSharedInt(String str, String str2, int i) {
        return getSharedPreferences(str).getInt(str2, i);
    }

    public static long getSharedLong(String str, String str2, long j) {
        return getSharedPreferences(str).getLong(str2, j);
    }

    private static SharedPreferences getSharedPreferences(String str) {
        Context context = a;
        if (context != null) {
            return context.getSharedPreferences(str, 0);
        }
        throw new IllegalStateException("Please init PreUtil in Application");
    }

    public static Set<String> getSharedSet(String str, String str2, Set<String> set) {
        return getSharedPreferences(str).getStringSet(str2, set);
    }

    public static String getSharedString(String str, String str2, String str3) {
        return getSharedPreferences(str).getString(str2, str3);
    }

    public static void init(Context context) {
        a = context;
    }

    public static void putAll(String str, ArrayMap<String, Object> arrayMap) {
        SharedPreferences.Editor sharedEditor = getSharedEditor(str, a);
        for (Map.Entry<String, Object> entry : arrayMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (entry.getValue() instanceof Integer) {
                sharedEditor.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                sharedEditor.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Boolean) {
                sharedEditor.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                sharedEditor.putFloat(key, ((Float) value).floatValue());
            } else if (value instanceof Set) {
                sharedEditor.putStringSet(key, (Set) value);
            } else if (value instanceof String) {
                sharedEditor.putString(key, String.valueOf(value));
            }
        }
        sharedEditor.apply();
    }

    public static void putInt(String str, int i) {
        SharedPreferences.Editor editorEdit = getSharedPreferences("UserConfig_Preferences_Qc_1.0").edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public static void putSharedBoolean(String str, String str2, boolean z) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(str).edit();
        editorEdit.putBoolean(str2, z);
        editorEdit.apply();
    }

    public static void putSharedFloat(String str, String str2, float f) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(str).edit();
        editorEdit.putFloat(str2, f);
        editorEdit.apply();
    }

    public static void putSharedInt(String str, String str2, int i) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(str).edit();
        editorEdit.putInt(str2, i);
        editorEdit.apply();
    }

    public static void putSharedLong(String str, String str2, long j) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(str).edit();
        editorEdit.putLong(str2, j);
        editorEdit.apply();
    }

    public static void putSharedSet(String str, String str2, Set<String> set) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(str).edit();
        editorEdit.putStringSet(str2, set);
        editorEdit.apply();
    }

    public static void putSharedString(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(str).edit();
        editorEdit.putString(str2, str3);
        editorEdit.apply();
    }

    public static void putString(String str, String str2) {
        SharedPreferences.Editor editorEdit = getSharedPreferences("UserConfig_Preferences_Qc_1.0").edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static void remove(String str, String... strArr) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(str).edit();
        for (String str2 : strArr) {
            editorEdit.remove(str2);
        }
        editorEdit.apply();
    }

    public static String getSharedString(String str, String str2) {
        return getSharedPreferences("UserConfig_Preferences_Qc_1.0").getString(str, str2);
    }

    public static SharedPreferences getSharedPreferences(String str, Context context) {
        return context.getSharedPreferences(str, 0);
    }

    public static void putAll(String str, HashMap<String, Object> map) {
        SharedPreferences.Editor sharedEditor = getSharedEditor(str, a);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (entry.getValue() instanceof Integer) {
                sharedEditor.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                sharedEditor.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Boolean) {
                sharedEditor.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Float) {
                sharedEditor.putFloat(key, ((Float) value).floatValue());
            } else if (value instanceof Set) {
                sharedEditor.putStringSet(key, (Set) value);
            } else if (value instanceof String) {
                sharedEditor.putString(key, String.valueOf(value));
            }
        }
        sharedEditor.apply();
    }
}
