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
enum p extends m.b {
    public p(String str, int i, String str2, String str3, String str4, int i2, int i3) {
        super(str, i, str2, str3, str4, i2, i3);
    }

    @Override // com.baidu.location.e.m.b
    public List<String> a(JSONObject jSONObject, String str, int i) throws JSONException {
        JSONArray jSONArray;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Iterator<String> it;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String string;
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Double dValueOf4;
        String str12 = "y2";
        String str13 = "x2";
        String str14 = "y1";
        String str15 = "x1";
        String str16 = "st";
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
                        if (jSONObject2.has(str16)) {
                            str11 = str16;
                            string = jSONObject2.getString(str16);
                        } else {
                            str11 = str16;
                            string = null;
                        }
                        try {
                            if (jSONObject2.has(str15)) {
                                str10 = str15;
                                dValueOf = Double.valueOf(jSONObject2.getDouble(str15));
                            } else {
                                str10 = str15;
                                dValueOf = null;
                            }
                            try {
                                if (jSONObject2.has(str14)) {
                                    str9 = str14;
                                    dValueOf2 = Double.valueOf(jSONObject2.getDouble(str14));
                                } else {
                                    str9 = str14;
                                    dValueOf2 = null;
                                }
                                try {
                                    if (jSONObject2.has(str13)) {
                                        str8 = str13;
                                        dValueOf3 = Double.valueOf(jSONObject2.getDouble(str13));
                                    } else {
                                        str8 = str13;
                                        dValueOf3 = null;
                                    }
                                    try {
                                        dValueOf4 = jSONObject2.has(str12) ? Double.valueOf(jSONObject2.getDouble(str12)) : null;
                                    } catch (JSONException unused2) {
                                    }
                                    if (string == null || dValueOf == null || dValueOf2 == null || dValueOf3 == null || dValueOf4 == null) {
                                        str7 = str12;
                                    } else {
                                        str7 = str12;
                                        if (stringBuffer2.length() > 0) {
                                            try {
                                                stringBuffer2.append(",");
                                            } catch (JSONException unused3) {
                                            }
                                        }
                                        stringBuffer2.append("(NULL,\"");
                                        stringBuffer2.append(next);
                                        stringBuffer2.append("\",\"");
                                        stringBuffer2.append(string);
                                        stringBuffer2.append("\",");
                                        stringBuffer2.append(dValueOf);
                                        stringBuffer2.append(",");
                                        stringBuffer2.append(dValueOf2);
                                        stringBuffer2.append(",");
                                        stringBuffer2.append(dValueOf3);
                                        stringBuffer2.append(",");
                                        stringBuffer2.append(dValueOf4);
                                        stringBuffer2.append(")");
                                    }
                                } catch (JSONException unused4) {
                                    str7 = str12;
                                    str8 = str13;
                                }
                            } catch (JSONException unused5) {
                                str7 = str12;
                                str8 = str13;
                                str9 = str14;
                            }
                        } catch (JSONException unused6) {
                            str7 = str12;
                            str8 = str13;
                            str9 = str14;
                            str10 = str15;
                        }
                    } catch (JSONException unused7) {
                        str7 = str12;
                        str8 = str13;
                        str9 = str14;
                        str10 = str15;
                        str11 = str16;
                    }
                    if (i2 % 50 == 49 && stringBuffer2.length() > 0) {
                        arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCROAD", stringBuffer2.toString()));
                        stringBuffer2.setLength(0);
                    }
                    i2++;
                    itKeys = it;
                    str16 = str11;
                    str15 = str10;
                    str14 = str9;
                    str13 = str8;
                    str12 = str7;
                }
                str2 = str12;
                str3 = str13;
                str4 = str14;
                str5 = str15;
                str6 = str16;
                if (stringBuffer2.length() > 0) {
                    arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCROAD", stringBuffer2.toString()));
                }
            } else {
                str2 = str12;
                str3 = str13;
                str4 = str14;
                str5 = str15;
                str6 = str16;
                it = itKeys;
            }
            itKeys = it;
            str16 = str6;
            str15 = str5;
            str14 = str4;
            str13 = str3;
            str12 = str2;
        }
        if (stringBuffer.length() > 0) {
            arrayList.add(String.format(Locale.US, "INSERT OR REPLACE INTO %s VALUES %s", "RGCUPDATE", stringBuffer));
        }
        arrayList.add(String.format(Locale.US, "DELETE FROM RGCROAD WHERE _id NOT IN (SELECT _id FROM RGCROAD LIMIT %d);", Integer.valueOf(i)));
        return arrayList;
    }
}
