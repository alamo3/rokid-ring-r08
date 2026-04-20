package com.realsil.sdk.bbpro.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.realsil.sdk.core.utility.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public Context a;
    public SharedPreferences b;
    public String c;

    public a(Context context, String str) {
        this.a = context;
        this.c = str;
        this.b = context.getSharedPreferences(str, 0);
    }

    public final SharedPreferences.Editor a() {
        return b().edit();
    }

    public SharedPreferences b() {
        if (this.b == null) {
            if (StringUtils.isEmpty(this.c)) {
                this.b = PreferenceManager.getDefaultSharedPreferences(this.a);
            } else {
                this.b = this.a.getSharedPreferences(this.c, 0);
            }
        }
        return this.b;
    }

    public String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences == null ? str2 : sharedPreferences.getString(str, str2);
    }

    public void b(String str, String str2) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences.Editor editorA = a();
        editorA.putString(str, str2);
        editorA.commit();
    }
}
