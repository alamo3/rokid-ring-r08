package androidx.collection;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
abstract class IndexBasedArrayIterator<T> implements Iterator<T> {
    public int a;
    public int b;
    public boolean c;

    public IndexBasedArrayIterator(int i) {
        this.a = i;
    }

    public abstract T elementAt(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T tElementAt = elementAt(this.b);
        this.b++;
        this.c = true;
        return tElementAt;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.c) {
            throw new IllegalStateException();
        }
        int i = this.b - 1;
        this.b = i;
        removeAt(i);
        this.a--;
        this.c = false;
    }

    public abstract void removeAt(int i);
}
