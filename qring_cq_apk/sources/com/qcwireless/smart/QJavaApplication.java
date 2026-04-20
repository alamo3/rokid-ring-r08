package com.qcwireless.smart;

import android.app.Application;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.ui.base.bean.response.cs.SupportCsResp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class QJavaApplication {
    public static QJavaApplication n;
    public Application a;
    public int i;
    public String j;
    public List b = new ArrayList();
    public List c = new ArrayList();
    public Map d = new ConcurrentHashMap();
    public Map e = new HashMap();
    public String f = "";
    public int g = 0;
    public int h = 0;
    public String k = "";
    public String l = "";
    public String m = "";

    public static String getAppLogPath() {
        return getInstance().getApplication().getExternalFilesDir("") + "/log/" + new DateUtil().getY_M_D() + "app_log.txt";
    }

    public static QJavaApplication getInstance() {
        QJavaApplication qJavaApplication;
        QJavaApplication qJavaApplication2 = n;
        if (qJavaApplication2 != null) {
            return qJavaApplication2;
        }
        synchronized (QJavaApplication.class) {
            try {
                if (n == null) {
                    n = new QJavaApplication();
                }
                qJavaApplication = n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qJavaApplication;
    }

    public void cleanListCache() {
        this.b.clear();
        this.d.clear();
    }

    public int filterKeysSize() {
        return this.b.size();
    }

    public Application getApplication() {
        return this.a;
    }

    public int getCurrDial() {
        return this.g;
    }

    public List<String> getDeviceKeys() {
        if (this.b.size() == 0) {
            String sharedString = PreUtil.getSharedString("com.qc.app_scan_config", "O_");
            XLog.i(sharedString);
            for (String str : sharedString.split(",")) {
                this.b.add(str);
            }
        }
        return this.b;
    }

    public int getGpsType() {
        return this.h;
    }

    public Map<String, String> getKeysMap() {
        if (this.d.size() == 0) {
            String sharedString = PreUtil.getSharedString("com.qc.app_scan_config", "O_");
            XLog.i(sharedString);
            for (String str : sharedString.split(",")) {
                this.d.put(str, str);
            }
        }
        this.d.put("H59", "H59");
        return this.d;
    }

    public List<SupportCsResp> getListSupportCS() {
        return this.c;
    }

    public String getMoyKeys() {
        return this.f;
    }

    public String getShowWebUrl() {
        return this.j;
    }

    public int getTouchSleepTime() {
        return this.i;
    }

    public String getYMD() {
        return new DateUtil().getY_M_D_H_M_S();
    }

    public boolean hasKey(String str) {
        return this.e.get(str) != null;
    }

    public int localPlates() {
        return this.e.size();
    }

    public void putDeviceScanKeys(String str) {
        this.b.add(str);
    }

    public void putKeys(String str) {
        this.e.put(str, str);
    }

    public void putMoyKeys(String str) {
        this.f = str;
    }

    public void putScanKeysMap(String str) {
        this.d.put(str, str);
    }

    public void removeAllKeys() {
        this.e.clear();
    }

    public void removeKeys(String str) {
        this.e.remove(str);
    }

    public void setApplication(Application application) {
        this.a = application;
    }

    public void setCurrDial(int i) {
        this.g = i;
    }

    public void setGpsType(int i) {
        this.h = i;
    }

    public void setListSupportCS(List<SupportCsResp> list) {
        this.c = list;
    }

    public void setShowWebUrl(String str) {
        this.j = str;
    }

    public void setTouchSleepTime(int i) {
        this.i = i;
    }
}
