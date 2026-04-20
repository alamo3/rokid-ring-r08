package com.oudmon.ble.base.communication.bigData.bean;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ManualBloodOxygen {
    public int a;
    public List b;

    public static class DetailBean {
        public int a;
        public int b;

        public int getM() {
            return this.a;
        }

        public int getV() {
            return this.b;
        }

        public void setM(int i) {
            this.a = i;
        }

        public void setV(int i) {
            this.b = i;
        }
    }

    public List<DetailBean> getData() {
        return this.b;
    }

    public int getIndex() {
        return this.a;
    }

    public void setData(List<DetailBean> list) {
        this.b = list;
    }

    public void setIndex(int i) {
        this.a = i;
    }
}
