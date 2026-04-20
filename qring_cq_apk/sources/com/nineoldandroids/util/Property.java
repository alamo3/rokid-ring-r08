package com.nineoldandroids.util;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Property<T, V> {
    public final String a;
    public final Class b;

    public Property(Class<V> cls, String str) {
        this.a = str;
        this.b = cls;
    }

    public static <T, V> Property<T, V> of(Class<T> cls, Class<V> cls2, String str) {
        return new ReflectiveProperty(cls, cls2, str);
    }

    public abstract V get(T t);

    public String getName() {
        return this.a;
    }

    public Class<V> getType() {
        return this.b;
    }

    public boolean isReadOnly() {
        return false;
    }

    public void set(T t, V v) {
        throw new UnsupportedOperationException("Property " + getName() + " is read-only");
    }
}
