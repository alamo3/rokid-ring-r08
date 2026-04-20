package com.qcwireless.smart.ui.home.sport.bean;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DataListTree<K, V> {
    public Object a;
    public List b;

    public DataListTree(K k, List<V> list) {
        this.a = k;
        this.b = list;
    }

    public K getGroupItem() {
        return (K) this.a;
    }

    public List<V> getSubItem() {
        return this.b;
    }
}
