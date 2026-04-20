package com.qcwireless.smart.base.dialog.adapter;

import com.contrarywind.adapter.WheelAdapter;
import com.oudmon.qc_utils.date.LanguageUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MonthArrayWheelAdapter<T> implements WheelAdapter {
    public Map a;
    public List b;
    public int c;

    public MonthArrayWheelAdapter(List<T> list, int i) {
        this.a = new HashMap();
        this.b = list;
        this.c = i;
    }

    @Override // com.contrarywind.adapter.WheelAdapter
    public Object getItem(int i) {
        return (i < 0 || i >= this.b.size()) ? "" : LanguageUtil.changeDateFormat() ? this.a.get(Integer.valueOf(i + 1)) : this.b.get(i);
    }

    @Override // com.contrarywind.adapter.WheelAdapter
    public int getItemsCount() {
        return this.b.size();
    }

    @Override // com.contrarywind.adapter.WheelAdapter
    public int indexOf(Object obj) {
        return this.b.indexOf(obj);
    }

    public MonthArrayWheelAdapter(List<T> list, Map<Integer, String> map) {
        this(list, 4);
        this.a = map;
    }
}
