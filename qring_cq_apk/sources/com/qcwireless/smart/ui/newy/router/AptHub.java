package com.qcwireless.smart.ui.newy.router;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.qcwireless.smart.ui.newy.router.template.ParamInjector;
import com.qcwireless.smart.ui.newy.router.util.RLog;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class AptHub {
    public static final Map a = new HashMap();
    public static final Map b = new HashMap();
    public static final Map c = new HashMap();
    public static final Map d = new HashMap();
    public static final Map e = new LinkedHashMap();

    public static void injectParams(Object obj) {
        Class<?> cls;
        if (!(obj instanceof Activity) && !(obj instanceof Fragment)) {
            RLog.e("The obj you passed must be an instance of Activity or Fragment.");
            return;
        }
        String canonicalName = obj.getClass().getCanonicalName();
        Map map = a;
        if (map.containsKey(canonicalName)) {
            cls = (Class) map.get(canonicalName);
        } else {
            try {
                cls = Class.forName(canonicalName + "$$Router$$ParamInjector");
                map.put(canonicalName, cls);
            } catch (ClassNotFoundException e2) {
                RLog.e("Inject params failed.", e2);
                return;
            }
        }
        try {
            ((ParamInjector) cls.newInstance()).inject(obj);
        } catch (Exception e3) {
            RLog.e("Inject params failed.", e3);
        }
    }
}
