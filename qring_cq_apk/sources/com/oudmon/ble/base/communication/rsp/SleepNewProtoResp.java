package com.oudmon.ble.base.communication.rsp;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SleepNewProtoResp {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public List f;
    public List g;

    public static class DetailBean {
        public int a;
        public int b;

        public int getD() {
            return this.a;
        }

        public int getT() {
            return this.b;
        }

        public void setD(int i) {
            this.a = i;
        }

        public void setT(int i) {
            this.b = i;
        }

        public String toString() {
            return "DetailBean{d=" + this.a + ", t=" + this.b + '}';
        }
    }

    public static class LunchSleepBean {
        public int a;
        public int b;

        public int getEndTime() {
            return this.b;
        }

        public int getStartTime() {
            return this.a;
        }

        public void setEndTime(int i) {
            this.b = i;
        }

        public void setStartTime(int i) {
            this.a = i;
        }
    }

    public int getEt() {
        return this.b;
    }

    public List<DetailBean> getList() {
        return this.f;
    }

    public int getLunchEt() {
        return this.d;
    }

    public List<LunchSleepBean> getLunchList() {
        return this.g;
    }

    public int getLunchSt() {
        return this.c;
    }

    public int getSt() {
        return this.a;
    }

    public boolean isLunchBreak() {
        return this.e;
    }

    public void setEt(int i) {
        this.b = i;
    }

    public void setList(List<DetailBean> list) {
        this.f = list;
    }

    public void setLunchBreak(boolean z) {
        this.e = z;
    }

    public void setLunchEt(int i) {
        this.d = i;
    }

    public void setLunchList(List<LunchSleepBean> list) {
        this.g = list;
    }

    public void setLunchSt(int i) {
        this.c = i;
    }

    public void setSt(int i) {
        this.a = i;
    }

    public String toString() {
        return "SleepNewProtoResp{st=" + this.a + ", et=" + this.b + ", list=" + this.f + '}';
    }
}
