package com.baidu.android.bbalbs.common.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.android.bbalbs.common.security.Base64;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.File;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class b {
    public static final String e = a(new byte[]{81, 72, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, 79, 75, 72, 69, Mmi.AU_MMAU_MMI_AV_FWD, 76, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_OUTPUT_INDICATION_1, Mmi.AU_MMI_DEV_SPK_MUTE}, new byte[]{82, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS, 65, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_PASS_THROUGH, 49, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_DEV_SPK_MUTE});
    public static final String f = a(new byte[]{76, 67, 77, Mmi.AU_MMI_AV_BWD, 77, 70, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, 73, 81, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_AUDIO_EQ_SWITCH, Mmi.AU_MMI_DEV_SPK_MUTE}, new byte[]{Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, Mmi.AU_MMI_RWS_SYNC_RINGTONE, 79, 68, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, 81, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, Mmi.AU_MMI_RWS_SYNC_RINGTONE, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, Mmi.AU_MMI_DEV_SPK_MUTE});
    public String a;
    public String b;
    public int c = 3;
    public int d;

    public static b a(Context context, String str) {
        return b(context, str);
    }

    public static b b(Context context) {
        File fileD = d(context);
        if (fileD.exists()) {
            return d(d.a(fileD));
        }
        return null;
    }

    public static b c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(i("ZmxhZw=="), "0");
            String string = jSONObject.getString(i("ZGV2aWNlaWQ="));
            int iOptInt = jSONObject.optInt(i("c2Rr"), 0);
            if (!TextUtils.isEmpty(string)) {
                b bVar = new b();
                bVar.a(string);
                bVar.b(strOptString);
                bVar.a(iOptInt);
                return bVar;
            }
        } catch (JSONException e2) {
            d.a(e2);
        }
        return null;
    }

    public static b d(String str) {
        return c(f(str));
    }

    private static String e(Context context) {
        return h(d.a(context, "XL5g0WZAHpIaKspIHIHYg5k"));
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(com.baidu.android.bbalbs.common.security.a.b(e, f, Base64.decode(str.getBytes())));
        } catch (Exception e2) {
            d.a(e2);
            return "";
        }
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Base64.encode(com.baidu.android.bbalbs.common.security.a.a(f, e, str.getBytes()), "utf-8");
        } catch (UnsupportedEncodingException | Exception e2) {
            d.a(e2);
            return "";
        }
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(com.baidu.android.bbalbs.common.security.a.b(f, e, Base64.decode(str.getBytes())));
        } catch (Exception e2) {
            d.a(e2);
            return "";
        }
    }

    public static String i(String str) {
        return new String(Base64.decode(str.getBytes()));
    }

    public static b a(a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("arg non-nullable is expected");
        }
        b bVar = new b();
        bVar.a(aVar.a());
        bVar.b(aVar.b());
        return bVar;
    }

    private static b b(Context context, String str) {
        b bVar = new b();
        int i = Build.VERSION.SDK_INT;
        bVar.a(com.baidu.android.bbalbs.common.security.b.a(("com.baidu" + d.a(context)).getBytes(), true));
        bVar.b(str);
        bVar.a(i);
        return bVar;
    }

    private static void c(Context context, String str) {
        if (TextUtils.isEmpty(d.a(context, "XL5g0WZAHpIaKspIHIHYg5k")) && d.b(context)) {
            d.a(context, "XL5g0WZAHpIaKspIHIHYg5k", g(str));
        }
    }

    private static File d(Context context) {
        return new File(context.getFilesDir(), "libcuid_v3.so");
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Base64.encode(com.baidu.android.bbalbs.common.security.a.a(e, f, str.getBytes()), "utf-8");
        } catch (UnsupportedEncodingException | Exception e2) {
            d.a(e2);
            return "";
        }
    }

    private String b() {
        try {
            JSONObject jSONObjectPut = new JSONObject().put(i("ZGV2aWNlaWQ="), this.a);
            String strI = i("ZmxhZw==");
            String str = this.b;
            if (str == null) {
                str = "0";
            }
            return jSONObjectPut.put(strI, str).put(i("dmVy"), this.c).put(i("c2Rr"), this.d).toString();
        } catch (JSONException e2) {
            d.a(e2);
            return null;
        }
    }

    private boolean c(Context context) {
        String strE = e(b());
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                fileOutputStreamOpenFileOutput = context.openFileOutput("libcuid_v3.so", 0);
                fileOutputStreamOpenFileOutput.write(strE.getBytes());
                fileOutputStreamOpenFileOutput.flush();
                try {
                    fileOutputStreamOpenFileOutput.close();
                    return true;
                } catch (Exception e2) {
                    d.a(e2);
                    return true;
                }
            } catch (Exception e3) {
                d.a(e3);
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e4) {
                        d.a(e4);
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception e5) {
                    d.a(e5);
                }
            }
            throw th;
        }
    }

    public String a() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = "0";
        }
        return this.a + "|" + this.b;
    }

    private static String a(byte[]... bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte[] bArr2 : bArr) {
            sb.append(new String(Base64.decode(bArr2)));
        }
        return sb.toString();
    }

    public void b(String str) {
        this.b = str;
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(String str) {
        this.a = str;
    }

    public boolean a(Context context) {
        return c(context);
    }
}
