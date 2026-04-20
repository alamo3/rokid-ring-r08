package com.qcwireless.smart.base.dialog.adapter;

import com.contrarywind.adapter.WheelAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ArrayWheelAdapter<T> implements WheelAdapter {
    public List a;
    public int b;

    public ArrayWheelAdapter(List<T> list, int i) {
        this.a = list;
        this.b = i;
    }

    @Override // com.contrarywind.adapter.WheelAdapter
    public Object getItem(int i) {
        return (i < 0 || i >= this.a.size()) ? "" : this.a.get(i);
    }

    @Override // com.contrarywind.adapter.WheelAdapter
    public int getItemsCount() {
        return this.a.size();
    }

    @Override // com.contrarywind.adapter.WheelAdapter
    public int indexOf(Object obj) {
        return this.a.indexOf(obj);
    }

    public ArrayWheelAdapter(List<T> list) {
        this(list, 4);
    }
}
