package com.baidu.location.e;

import com.baidu.location.e.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
enum q extends m.b {
    public q(String str, int i, String str2, String str3, String str4, int i2, int i3) {
        super(str, i, str2, str3, str4, i2, i3);
    }

    @Override // com.baidu.location.e.m.b
    public List<String> a(JSONObject jSONObject, String str, int i) throws JSONException {
        JSONArray jSONArray;
        String str2;
        String str3;
        String str4;
        String str5;
        Iterator<String> it;
        String str6;
        String str7;
        String str8;
        String str9;
        String string;
        String string2;
        Double dValueOf;
        String str10 = "y";
        String str11 = "x";
        String str12 = "stn";
        String str13 = "st";
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        while (itKeys.hasNext()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            String next = itKeys.next();
            m.b.b(stringBuffer, next, str, 0);
            try {
                jSONArray = jSONObject.getJSONArray(next);
            } catch (JSONException unused) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                int i2 = 0;
                while (true) {
                    it = itKeys;
                    if (i2 >= jSONArray.length()) {
                        break;
                    }
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        if (jSONObject2.has(str13)) {
                            str9 = str13;
                            string = jSONObject2.getString(str13);
                        } else {
                            str9 = str13;
                            string = null;
                        }
                        try {
                            if (jSONObject2.has(str12)) {
                                str8 = str12;
                                string2 = jSONObject2.getString(str12);
                            } else {
                                str8 = str12;
                                string2 = null;
                            }
                            try {
                                if (jSONObject2.has(str11)) {
                                    str7 = str11;
                                    dValueOf = Double.valueOf(jSONObject2.getDouble(str11));
                                } else {
                                    str7 = str11;
                                    dValueOf = null;
                                }
                                try {
                                    Double dValueOf2 = jSONObject2.has(str10) ? Double.valueOf(jSONObject2.getDouble(str10)) : null;
                                    str6 = str10;
                                    if (stringBuffer2.length() > 0) {
                                        try {
                                            stringBuffer2.append(",");
                                        } catch (JSONException unused2) {
                                        }
                                    }
                                    stringBuffer2.append("(NULL,\"");
                                    stringBuffer2.append(next);
                                    stringBuffer2.append("\",\"");
                                    stringBuffer2.append(string);
                                    stringBuffer2.append("\",\"");
                                    stringBuffer2.append(string2);
                                    stringBuffer2.append("\",");
                                    stringBuffer2.append(dValueOf);
                                    stringBuffer2.append(",");
                                    stringBuffer2.append(dValueOf2);
                                    stringBuffer2.append(")");
                                } catch (JSONException unused3) {
                                    str6 = str10;
                                }
                            } catch (JSONException unused4) {
                                str6 = str10;
                                str7 = str11;
                            }
                        } catch (JSONException unused5) {
                            str6 = str10;
                            str7 = str11;
                            str8 = str12;
                        }
                    } catch (JSONException unused6) {
                        str6 = str10;
                        str7 = str11;
                        str8 = str12;
                        str9 = str13;
                    }
                    if (i2 % 50 == 49 && stringBuffer2.length() > 0) {
                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCSITE", stringBuffer2.toString()));
                        stringBuffer2.setLength(0);
                    }
                    i2++;
                    itKeys = it;
                    str13 = str9;
                    str12 = str8;
                    str11 = str7;
                    str10 = str6;
                }
                str2 = str10;
                str3 = str11;
                str4 = str12;
                str5 = str13;
                if (stringBuffer2.length() > 0) {
                    arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCSITE", stringBuffer2.toString()));
                }
            } else {
                str2 = str10;
                str3 = str11;
                str4 = str12;
                str5 = str13;
                it = itKeys;
            }
            itKeys = it;
            str13 = str5;
            str12 = str4;
            str11 = str3;
            str10 = str2;
        }
        if (stringBuffer.length() > 0) {
            arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer));
        }
        arrayList.add(String.format(Locale.US, "DELETE FROM RGCSITE WHERE _id NOT IN (SELECT _id FROM RGCSITE LIMIT %d);", Integer.valueOf(i)));
        return arrayList;
    }
}
