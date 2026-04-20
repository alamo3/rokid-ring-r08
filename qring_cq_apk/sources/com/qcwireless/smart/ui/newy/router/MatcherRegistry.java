package com.qcwireless.smart.ui.newy.router;

import com.qcwireless.smart.ui.newy.router.matcher.AbsExplicitMatcher;
import com.qcwireless.smart.ui.newy.router.matcher.AbsImplicitMatcher;
import com.qcwireless.smart.ui.newy.router.matcher.AbsMatcher;
import com.qcwireless.smart.ui.newy.router.matcher.BrowserMatcher;
import com.qcwireless.smart.ui.newy.router.matcher.DirectMatcher;
import com.qcwireless.smart.ui.newy.router.matcher.ImplicitMatcher;
import com.qcwireless.smart.ui.newy.router.matcher.SchemeMatcher;
import com.qcwireless.smart.ui.newy.router.util.RLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MatcherRegistry {
    public static final List a;
    public static final List b;
    public static final List c;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        b = new ArrayList();
        c = new ArrayList();
        arrayList.add(new DirectMatcher(4096));
        arrayList.add(new SchemeMatcher(256));
        arrayList.add(new ImplicitMatcher(16));
        arrayList.add(new BrowserMatcher(0));
        Collections.sort(arrayList);
        classifyMatcher();
    }

    private static void classifyMatcher() {
        b.clear();
        c.clear();
        for (AbsMatcher absMatcher : a) {
            if (absMatcher instanceof AbsExplicitMatcher) {
                b.add((AbsExplicitMatcher) absMatcher);
            } else if (absMatcher instanceof AbsImplicitMatcher) {
                c.add((AbsImplicitMatcher) absMatcher);
            }
        }
    }

    public static void clear() {
        a.clear();
        b.clear();
        c.clear();
    }

    public static List<AbsExplicitMatcher> getExplicitMatcher() {
        return b;
    }

    public static List<AbsImplicitMatcher> getImplicitMatcher() {
        return c;
    }

    public static List<AbsMatcher> getMatcher() {
        return a;
    }

    public static void register(AbsMatcher absMatcher) {
        if (!(absMatcher instanceof AbsExplicitMatcher) && !(absMatcher instanceof AbsImplicitMatcher)) {
            RLog.e(String.format("%s must be a subclass of AbsExplicitMatcher or AbsImplicitMatcher", absMatcher.getClass().getSimpleName()));
            return;
        }
        List list = a;
        list.add(absMatcher);
        Collections.sort(list);
        classifyMatcher();
    }
}
