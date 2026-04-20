package com.oudmon.ble.base.communication.bigData;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CustomWatchFaceEntity {
    public List a;

    public static class CustomElement {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;

        public int getB() {
            return this.f;
        }

        public int getG() {
            return this.e;
        }

        public int getR() {
            return this.d;
        }

        public int getType() {
            return this.a;
        }

        public int getX() {
            return this.b;
        }

        public int getY() {
            return this.c;
        }

        public void setB(int i) {
            this.f = i;
        }

        public void setG(int i) {
            this.e = i;
        }

        public void setR(int i) {
            this.d = i;
        }

        public void setType(int i) {
            this.a = i;
        }

        public void setX(int i) {
            this.b = i;
        }

        public void setY(int i) {
            this.c = i;
        }
    }

    public List<CustomElement> getData() {
        return this.a;
    }

    public void setData(List<CustomElement> list) {
        this.a = list;
    }
}
