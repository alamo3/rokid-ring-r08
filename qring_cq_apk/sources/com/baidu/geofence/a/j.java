package com.baidu.geofence.a;

import android.text.TextUtils;
import com.baidu.location.Jni;
import com.baidu.location.b.al;
import com.baidu.location.h.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.baidu.location.h.h {
    public int a0;
    public List b0 = null;
    public boolean c0 = false;
    public boolean d0 = false;
    public ArrayList e0;
    public a f0;

    public interface a {
        void clear();
    }

    public j() {
        this.el = new HashMap();
        this.a0 = 0;
    }

    public void a(a aVar) {
        this.f0 = aVar;
    }

    @Override // com.baidu.location.h.h
    public void b() {
        Map<String, Object> map;
        Object obj;
        String string;
        this.el.clear();
        this.el.put("qt", "cltrw");
        this.eh = s.d();
        for (int i = 0; i < this.b0.size(); i++) {
            ArrayList arrayList = this.e0;
            if (arrayList == null || arrayList.isEmpty() || TextUtils.isEmpty(((StringBuilder) this.e0.get(i)).toString())) {
                map = this.el;
                StringBuilder sb = new StringBuilder();
                sb.append("cltr[");
                sb.append(i);
                sb.append("]");
                string = sb.toString();
                obj = this.b0.get(i);
                map.put(string, obj);
            } else {
                map = this.el;
                string = "cltr[" + i + "]";
                obj = ((String) this.b0.get(i)) + "&" + Jni.encode(((StringBuilder) this.e0.get(i)).toString());
                map.put(string, obj);
            }
        }
        this.el.put("info", Jni.encode(com.baidu.location.h.b.a().e() + "&isgeofence=1"));
        this.el.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        this.b0.clear();
    }

    public void a(ArrayList<StringBuilder> arrayList) {
        this.e0 = arrayList;
    }

    @Override // com.baidu.location.h.h
    public void a(boolean z) {
        String str;
        this.d0 = false;
        if (z && (str = this.ej) != null) {
            try {
                new JSONObject(str);
                a aVar = this.f0;
                if (aVar != null) {
                    aVar.clear();
                }
                this.d0 = true;
            } catch (Exception unused) {
            }
        }
        boolean z2 = this.d0;
        if (!z2) {
            this.a0++;
        }
        if (z2) {
            this.a0 = 0;
        }
        this.b0.clear();
        this.c0 = false;
    }

    public boolean a(String[] strArr) {
        if (!this.c0 && this.a0 < 10) {
            if (strArr != null) {
                for (String str : strArr) {
                    if (this.b0 == null) {
                        this.b0 = new ArrayList();
                    }
                    this.b0.add(Jni.encode(str));
                }
            }
            List list = this.b0;
            if (list != null && list.size() > 0) {
                this.c0 = true;
                ExecutorService executorServiceC = al.a().c();
                if (executorServiceC != null) {
                    a(executorServiceC, s.d());
                } else {
                    e(s.d());
                }
                return true;
            }
        }
        return false;
    }
}
