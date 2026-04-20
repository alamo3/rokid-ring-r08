package com.qcwireless.smart.ui.base.bean.response.healthy;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SleepDetailNewProtocolResp {
    public List<SleepDetail> datas;
    public String date;
    public String deviceAddress;
    public String deviceName;
    public int et;
    public int lunchEt;
    public int lunchSt;
    public int st;
    public long uid;
    public long updateTime;

    public static class SleepDetail {
        public int d;
        public int t;
    }
}
