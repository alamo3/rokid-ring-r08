package com.qcwireless.smart.ui.home.step.bean;

import com.oudmon.qc_utils.date.DateUtil;

/* JADX INFO: loaded from: classes4.dex */
public class WeekDayTag {
    public String a;
    public String b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public DateUtil j;

    public int getActivity() {
        return this.f;
    }

    public DateUtil getDateUtil() {
        return this.j;
    }

    public int getStand() {
        return this.e;
    }

    public int getStep() {
        return this.d;
    }

    public String getTag() {
        return this.a;
    }

    public int getTargetActivity() {
        return this.i;
    }

    public int getTargetStand() {
        return this.h;
    }

    public int getTargetStep() {
        return this.g;
    }

    public String getWeekStr() {
        return this.b;
    }

    public boolean isCheck() {
        return this.c;
    }

    public void setActivity(int i) {
        this.f = i;
    }

    public void setCheck(boolean z) {
        this.c = z;
    }

    public void setDateUtil(DateUtil dateUtil) {
        this.j = dateUtil;
    }

    public void setStand(int i) {
        this.e = i;
    }

    public void setStep(int i) {
        this.d = i;
    }

    public void setTag(String str) {
        this.a = str;
    }

    public void setTargetActivity(int i) {
        this.i = i;
    }

    public void setTargetStand(int i) {
        this.h = i;
    }

    public void setTargetStep(int i) {
        this.g = i;
    }

    public void setWeekStr(String str) {
        this.b = str;
    }
}
