package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import skin.support.annotation.ColorRes;
import skin.support.exception.SkinCompatException;
import skin.support.utils.Slog;

/* JADX INFO: loaded from: classes5.dex */
public final class ColorState {
    public boolean a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    public static class ColorBuilder {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;

        public ColorBuilder() {
        }

        public ColorState build() {
            if (TextUtils.isEmpty(this.l)) {
                throw new SkinCompatException("Default color can not empty!");
            }
            return new ColorState(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }

        public ColorBuilder setColorAccelerated(String str) {
            if (ColorState.checkColorValid("colorAccelerated", str)) {
                this.h = str;
            }
            return this;
        }

        public ColorBuilder setColorActivated(String str) {
            if (ColorState.checkColorValid("colorActivated", str)) {
                this.g = str;
            }
            return this;
        }

        public ColorBuilder setColorChecked(String str) {
            if (ColorState.checkColorValid("colorChecked", str)) {
                this.f = str;
            }
            return this;
        }

        public ColorBuilder setColorDefault(String str) {
            if (ColorState.checkColorValid("colorDefault", str)) {
                this.l = str;
            }
            return this;
        }

        public ColorBuilder setColorDragCanAccept(String str) {
            if (ColorState.checkColorValid("colorDragCanAccept", str)) {
                this.j = str;
            }
            return this;
        }

        public ColorBuilder setColorDragHovered(String str) {
            if (ColorState.checkColorValid("colorDragHovered", str)) {
                this.k = str;
            }
            return this;
        }

        public ColorBuilder setColorEnabled(String str) {
            if (ColorState.checkColorValid("colorEnabled", str)) {
                this.d = str;
            }
            return this;
        }

        public ColorBuilder setColorFocused(String str) {
            if (ColorState.checkColorValid("colorFocused", str)) {
                this.c = str;
            }
            return this;
        }

        public ColorBuilder setColorHovered(String str) {
            if (ColorState.checkColorValid("colorHovered", str)) {
                this.i = str;
            }
            return this;
        }

        public ColorBuilder setColorPressed(String str) {
            if (ColorState.checkColorValid("colorPressed", str)) {
                this.e = str;
            }
            return this;
        }

        public ColorBuilder setColorSelected(String str) {
            if (ColorState.checkColorValid("colorSelected", str)) {
                this.b = str;
            }
            return this;
        }

        public ColorBuilder setColorWindowFocused(String str) {
            if (ColorState.checkColorValid("colorWindowFocused", str)) {
                this.a = str;
            }
            return this;
        }

        public ColorBuilder(ColorState colorState) {
            this.a = colorState.c;
            this.b = colorState.d;
            this.c = colorState.e;
            this.d = colorState.f;
            this.e = colorState.g;
            this.f = colorState.h;
            this.g = colorState.i;
            this.h = colorState.j;
            this.i = colorState.k;
            this.j = colorState.l;
            this.k = colorState.m;
            this.l = colorState.n;
        }

        public ColorBuilder setColorAccelerated(Context context, @ColorRes int i) {
            this.h = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorActivated(Context context, @ColorRes int i) {
            this.g = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorChecked(Context context, @ColorRes int i) {
            this.f = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorDefault(Context context, @ColorRes int i) {
            this.l = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorDragCanAccept(Context context, @ColorRes int i) {
            this.j = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorDragHovered(Context context, @ColorRes int i) {
            this.k = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorEnabled(Context context, @ColorRes int i) {
            this.d = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorFocused(Context context, @ColorRes int i) {
            this.c = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorHovered(Context context, @ColorRes int i) {
            this.i = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorPressed(Context context, @ColorRes int i) {
            this.e = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorSelected(Context context, @ColorRes int i) {
            this.b = context.getResources().getResourceEntryName(i);
            return this;
        }

        public ColorBuilder setColorWindowFocused(Context context, @ColorRes int i) {
            this.a = context.getResources().getResourceEntryName(i);
            return this;
        }
    }

    public ColorState(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = str10;
        this.m = str11;
        this.n = str12;
        boolean z = TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && TextUtils.isEmpty(str8) && TextUtils.isEmpty(str9) && TextUtils.isEmpty(str10) && TextUtils.isEmpty(str11);
        this.a = z;
        if (z && !str12.startsWith("#")) {
            throw new SkinCompatException("Default color cannot be a reference, when only default color is available!");
        }
    }

    public static boolean checkColorValid(String str, String str2) {
        boolean z = !TextUtils.isEmpty(str2) && (!str2.startsWith("#") || str2.length() == 7 || str2.length() == 9);
        if (Slog.a && !z) {
            Slog.i("ColorState", "Invalid color -> " + str + ": " + str2);
        }
        return z;
    }

    public static ColorState fromJSONObject(JSONObject jSONObject) {
        if (!jSONObject.has("colorName") || !jSONObject.has("colorDefault") || !jSONObject.has("onlyDefaultColor")) {
            return null;
        }
        try {
            boolean z = jSONObject.getBoolean("onlyDefaultColor");
            String string = jSONObject.getString("colorName");
            String string2 = jSONObject.getString("colorDefault");
            if (z) {
                return new ColorState(string, string2);
            }
            ColorBuilder colorBuilder = new ColorBuilder();
            colorBuilder.setColorDefault(string2);
            if (jSONObject.has("colorWindowFocused")) {
                colorBuilder.setColorWindowFocused(jSONObject.getString("colorWindowFocused"));
            }
            if (jSONObject.has("colorSelected")) {
                colorBuilder.setColorSelected(jSONObject.getString("colorSelected"));
            }
            if (jSONObject.has("colorFocused")) {
                colorBuilder.setColorFocused(jSONObject.getString("colorFocused"));
            }
            if (jSONObject.has("colorEnabled")) {
                colorBuilder.setColorEnabled(jSONObject.getString("colorEnabled"));
            }
            if (jSONObject.has("colorPressed")) {
                colorBuilder.setColorPressed(jSONObject.getString("colorPressed"));
            }
            if (jSONObject.has("colorChecked")) {
                colorBuilder.setColorChecked(jSONObject.getString("colorChecked"));
            }
            if (jSONObject.has("colorActivated")) {
                colorBuilder.setColorActivated(jSONObject.getString("colorActivated"));
            }
            if (jSONObject.has("colorAccelerated")) {
                colorBuilder.setColorAccelerated(jSONObject.getString("colorAccelerated"));
            }
            if (jSONObject.has("colorHovered")) {
                colorBuilder.setColorHovered(jSONObject.getString("colorHovered"));
            }
            if (jSONObject.has("colorDragCanAccept")) {
                colorBuilder.setColorDragCanAccept(jSONObject.getString("colorDragCanAccept"));
            }
            if (jSONObject.has("colorDragHovered")) {
                colorBuilder.setColorDragHovered(jSONObject.getString("colorDragHovered"));
            }
            ColorState colorStateBuild = colorBuilder.build();
            colorStateBuild.b = string;
            return colorStateBuild;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private String getColorStr(String str) {
        if (str.startsWith("#")) {
            return str;
        }
        ColorState colorState = SkinCompatUserThemeManager.get().getColorState(str);
        if (colorState == null) {
            return null;
        }
        if (colorState.isOnlyDefaultColor()) {
            return colorState.n;
        }
        if (!Slog.a) {
            return null;
        }
        Slog.i("ColorState", str + " cannot reference " + colorState.b);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.content.res.ColorStateList parseAll() {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: skin.support.content.res.ColorState.parseAll():android.content.res.ColorStateList");
    }

    public static JSONObject toJSONObject(ColorState colorState) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (colorState.a) {
            jSONObject.putOpt("colorName", colorState.b).putOpt("colorDefault", colorState.n).putOpt("onlyDefaultColor", Boolean.valueOf(colorState.a));
        } else {
            jSONObject.putOpt("colorName", colorState.b).putOpt("colorWindowFocused", colorState.c).putOpt("colorSelected", colorState.d).putOpt("colorFocused", colorState.e).putOpt("colorEnabled", colorState.f).putOpt("colorPressed", colorState.g).putOpt("colorChecked", colorState.h).putOpt("colorActivated", colorState.i).putOpt("colorAccelerated", colorState.j).putOpt("colorHovered", colorState.k).putOpt("colorDragCanAccept", colorState.l).putOpt("colorDragHovered", colorState.m).putOpt("colorDefault", colorState.n).putOpt("onlyDefaultColor", Boolean.valueOf(colorState.a));
        }
        return jSONObject;
    }

    public String getColorAccelerated() {
        return this.j;
    }

    public String getColorActivated() {
        return this.i;
    }

    public String getColorChecked() {
        return this.h;
    }

    public String getColorDefault() {
        return this.n;
    }

    public String getColorDragCanAccept() {
        return this.l;
    }

    public String getColorDragHovered() {
        return this.m;
    }

    public String getColorEnabled() {
        return this.f;
    }

    public String getColorFocused() {
        return this.e;
    }

    public String getColorHovered() {
        return this.k;
    }

    public String getColorName() {
        return this.b;
    }

    public String getColorPressed() {
        return this.g;
    }

    public String getColorSelected() {
        return this.d;
    }

    public String getColorWindowFocused() {
        return this.c;
    }

    public boolean isOnlyDefaultColor() {
        return this.a;
    }

    public ColorStateList parse() {
        return this.a ? ColorStateList.valueOf(Color.parseColor(this.n)) : parseAll();
    }

    public ColorState(String str, String str2) {
        this.b = str;
        this.n = str2;
        this.a = true;
        if (!str2.startsWith("#")) {
            throw new SkinCompatException("Default color cannot be a reference, when only default color is available!");
        }
    }
}
