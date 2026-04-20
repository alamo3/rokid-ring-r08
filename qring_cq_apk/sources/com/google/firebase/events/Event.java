package com.google.firebase.events;

import com.google.firebase.components.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class Event<T> {
    public final Class a;
    public final Object b;

    public Event(Class<T> cls, T t) {
        this.a = (Class) Preconditions.checkNotNull(cls);
        this.b = Preconditions.checkNotNull(t);
    }

    public T getPayload() {
        return (T) this.b;
    }

    public Class<T> getType() {
        return this.a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.a, this.b);
    }
}
