package com.oudmon.ble.base.bluetooth.spp.bean;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MySongInfo {
    public int a;
    public int b;
    public int c;
    public int d;
    public String e;
    public String f;
    public byte[] g;
    public List h;
    public boolean i;
    public boolean j;

    public List<Integer> getRelatePlayList() {
        return this.h;
    }

    public int getRelatePlayListIndex() {
        return this.d;
    }

    public int getSongIndexInFileList() {
        return this.c;
    }

    public String getSongName() {
        return this.e;
    }

    public byte[] getSongNameBuffer() {
        return this.g;
    }

    public int getSongNameLength() {
        return this.b;
    }

    public int getSongNameOffset() {
        return this.a;
    }

    public String getSongNameWithoutSuffix() {
        return this.f;
    }

    public boolean isChecked() {
        return this.i;
    }

    public boolean isDeleted() {
        return this.j;
    }

    public void setChecked(boolean z) {
        this.i = z;
    }

    public void setDeleted(boolean z) {
        this.j = z;
    }

    public void setRelatePlayList(List<Integer> list) {
        this.h = list;
    }

    public void setRelatePlayListIndex(int i) {
        this.d = i;
    }

    public void setSongIndexInFileList(int i) {
        this.c = i;
    }

    public void setSongName(String str) {
        this.e = str;
    }

    public void setSongNameBuffer(byte[] bArr) {
        this.g = bArr;
    }

    public void setSongNameLength(int i) {
        this.b = i;
    }

    public void setSongNameOffset(int i) {
        this.a = i;
    }

    public void setSongNameWithoutSuffix(String str) {
        this.f = str;
    }
}
