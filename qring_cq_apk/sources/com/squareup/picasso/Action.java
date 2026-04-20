package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.Picasso;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
abstract class Action<T> {
    public final Picasso a;
    public final Request b;
    public final WeakReference c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final Drawable h;
    public final String i;
    public final Object j;
    public boolean k;
    public boolean l;

    public static class RequestWeakReference<M> extends WeakReference<M> {
        public final Action a;

        public RequestWeakReference(Action action, M m, ReferenceQueue<? super M> referenceQueue) {
            super(m, referenceQueue);
            this.a = action;
        }
    }

    public Action(Picasso picasso, T t, Request request, int i, int i2, int i3, Drawable drawable, String str, Object obj, boolean z) {
        this.a = picasso;
        this.b = request;
        this.c = t == null ? null : new RequestWeakReference(this, t, picasso.k);
        this.e = i;
        this.f = i2;
        this.d = z;
        this.g = i3;
        this.h = drawable;
        this.i = str;
        this.j = obj == null ? this : obj;
    }

    public void cancel() {
        this.l = true;
    }

    public abstract void complete(Bitmap bitmap, Picasso.LoadedFrom loadedFrom);

    public abstract void error(Exception exc);

    public String getKey() {
        return this.i;
    }

    public int getMemoryPolicy() {
        return this.e;
    }

    public int getNetworkPolicy() {
        return this.f;
    }

    public Picasso getPicasso() {
        return this.a;
    }

    public Picasso.Priority getPriority() {
        return this.b.t;
    }

    public Request getRequest() {
        return this.b;
    }

    public Object getTag() {
        return this.j;
    }

    public T getTarget() {
        WeakReference weakReference = this.c;
        if (weakReference == null) {
            return null;
        }
        return (T) weakReference.get();
    }

    public boolean isCancelled() {
        return this.l;
    }

    public boolean willReplay() {
        return this.k;
    }
}
