package com.hp.hpl.sparta;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
public class Sparta {
    public static Internment a = new Internment() { // from class: com.hp.hpl.sparta.Sparta.1
        public final Hashtable a = new Hashtable();

        @Override // com.hp.hpl.sparta.Sparta.Internment
        public String intern(String str) {
            String str2 = (String) this.a.get(str);
            if (str2 != null) {
                return str2;
            }
            this.a.put(str, str);
            return str;
        }
    };
    public static CacheFactory b = new CacheFactory() { // from class: com.hp.hpl.sparta.Sparta.2
        @Override // com.hp.hpl.sparta.Sparta.CacheFactory
        public Cache create() {
            return new HashtableCache();
        }
    };

    public interface Cache {
        Object get(Object obj);

        Object put(Object obj, Object obj2);

        int size();
    }

    public interface CacheFactory {
        Cache create();
    }

    public static class HashtableCache extends Hashtable implements Cache {
        private HashtableCache() {
        }
    }

    public interface Internment {
        String intern(String str);
    }

    public static String intern(String str) {
        return a.intern(str);
    }

    public static Cache newCache() {
        return b.create();
    }

    public static void setCacheFactory(CacheFactory cacheFactory) {
        b = cacheFactory;
    }

    public static void setInternment(Internment internment) {
        a = internment;
    }
}
