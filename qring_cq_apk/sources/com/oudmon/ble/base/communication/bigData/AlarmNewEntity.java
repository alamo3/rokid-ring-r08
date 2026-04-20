package com.oudmon.ble.base.communication.bigData;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AlarmNewEntity {
    public int a;
    public List b;

    public static class AlarmBean {
        public int a;
        public int b;
        public int c;
        public String d;

        public int getAlarmLength() {
            return this.a;
        }

        public String getContent() {
            return this.d;
        }

        public int getMin() {
            return this.c;
        }

        public int getRepeatAndEnable() {
            return this.b;
        }

        public void setAlarmLength(int i) {
            this.a = i;
        }

        public void setContent(String str) {
            this.d = str;
        }

        public void setMin(int i) {
            this.c = i;
        }

        public void setRepeatAndEnable(int i) {
            this.b = i;
        }
    }

    public List<AlarmBean> getData() {
        return this.b;
    }

    public int getTotal() {
        return this.a;
    }

    public void setData(List<AlarmBean> list) {
        this.b = list;
    }

    public void setTotal(int i) {
        this.a = i;
    }
}
