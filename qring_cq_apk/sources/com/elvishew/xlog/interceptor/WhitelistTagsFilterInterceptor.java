package com.elvishew.xlog.interceptor;

import com.elvishew.xlog.LogItem;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class WhitelistTagsFilterInterceptor extends AbstractFilterInterceptor {
    public Iterable a;

    public WhitelistTagsFilterInterceptor(String... strArr) {
        this(Arrays.asList(strArr));
    }

    @Override // com.elvishew.xlog.interceptor.AbstractFilterInterceptor
    public boolean reject(LogItem logItem) {
        Iterable iterable = this.a;
        if (iterable == null) {
            return true;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (logItem.b.equals((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    public WhitelistTagsFilterInterceptor(Iterable<String> iterable) {
        iterable.getClass();
        this.a = iterable;
    }
}
