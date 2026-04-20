package com.baidu.a;

import android.util.LruCache;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class f {
    public final String a;
    public final LruCache b = new LruCache(((int) Runtime.getRuntime().maxMemory()) / 16);
    public boolean c;

    public static class a {
        public ArrayList a;
        public ArrayList b;
        public long c;
        public long d;

        public void a(long j) {
            this.c = j;
        }

        public ArrayList<String> b() {
            return this.a;
        }

        public ArrayList<String> c() {
            return this.b;
        }

        public long d() {
            return this.c;
        }

        public long e() {
            return this.d;
        }

        public void a(ArrayList<String> arrayList) {
            this.a = arrayList;
        }

        public void b(long j) {
            this.d = j;
        }

        public boolean a() {
            return e() + this.c < System.currentTimeMillis() / 1000;
        }

        public void b(ArrayList<String> arrayList) {
            this.b = arrayList;
        }
    }

    public f(String str, boolean z) {
        this.c = false;
        this.a = str;
        this.c = z;
    }

    public a a(String str) {
        a aVar = (a) this.b.get(str);
        if (aVar == null || !aVar.a() || !this.c) {
            return aVar;
        }
        this.b.remove(str);
        j.a("Remove expired entry from %s cache while reading, host(%s)", this.a, str);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList<String> b() {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator it = this.b.snapshot().keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public void a() {
        this.b.evictAll();
        j.a("Clear %s cache", this.a);
    }

    public void b(String str) {
        a aVarA = a(str);
        if (aVarA == null || !aVarA.a()) {
            return;
        }
        this.b.remove(str);
        j.a("Remove expired entry from %s cache, host(%s)", this.a, str);
    }

    public void a(String str, a aVar) {
        ArrayList<String> arrayListB = aVar.b();
        ArrayList<String> arrayListC = aVar.c();
        if ((arrayListB == null || arrayListB.isEmpty()) && (arrayListC == null || arrayListC.isEmpty())) {
            return;
        }
        this.b.put(str, aVar);
        j.a("Set entry to %s cache, host(%s), ipv4List(%s), ipv6List(%s), ttl(%d)", this.a, str, arrayListB != null ? arrayListB.toString() : null, arrayListC != null ? arrayListC.toString() : null, Long.valueOf(aVar.d()));
    }

    public void a(boolean z) {
        this.c = z;
    }
}
