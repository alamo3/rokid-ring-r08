package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
class TileList<T> {
    public final int a;
    public final SparseArray b = new SparseArray(10);
    public Tile c;

    public static class Tile<T> {
        public final Object[] a;
        public int b;
        public int c;
        public Tile d;

        public Tile(Class<T> cls, int i) {
            this.a = (Object[]) Array.newInstance((Class<?>) cls, i);
        }

        public boolean containsPosition(int i) {
            int i2 = this.b;
            return i2 <= i && i < i2 + this.c;
        }

        public T getByPosition(int i) {
            return (T) this.a[i - this.b];
        }
    }

    public TileList(int i) {
        this.a = i;
    }

    public Tile<T> addOrReplace(Tile<T> tile) {
        int iIndexOfKey = this.b.indexOfKey(tile.b);
        if (iIndexOfKey < 0) {
            this.b.put(tile.b, tile);
            return null;
        }
        Tile<T> tile2 = (Tile) this.b.valueAt(iIndexOfKey);
        this.b.setValueAt(iIndexOfKey, tile);
        if (this.c == tile2) {
            this.c = tile;
        }
        return tile2;
    }

    public void clear() {
        this.b.clear();
    }

    public Tile<T> getAtIndex(int i) {
        if (i < 0 || i >= this.b.size()) {
            return null;
        }
        return (Tile) this.b.valueAt(i);
    }

    public T getItemAt(int i) {
        Tile tile = this.c;
        if (tile == null || !tile.containsPosition(i)) {
            int iIndexOfKey = this.b.indexOfKey(i - (i % this.a));
            if (iIndexOfKey < 0) {
                return null;
            }
            this.c = (Tile) this.b.valueAt(iIndexOfKey);
        }
        return (T) this.c.getByPosition(i);
    }

    public Tile<T> removeAtPos(int i) {
        Tile<T> tile = (Tile) this.b.get(i);
        if (this.c == tile) {
            this.c = null;
        }
        this.b.delete(i);
        return tile;
    }

    public int size() {
        return this.b.size();
    }
}
