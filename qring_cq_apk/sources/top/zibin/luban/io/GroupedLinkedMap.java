package top.zibin.luban.io;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.zibin.luban.io.PoolAble;

/* JADX INFO: loaded from: classes5.dex */
class GroupedLinkedMap<K extends PoolAble, V> {
    public final LinkedEntry a = new LinkedEntry();
    public final Map b = new HashMap();

    public static class LinkedEntry<K, V> {
        public final Object a;
        public List b;
        public LinkedEntry c;
        public LinkedEntry d;

        public LinkedEntry() {
            this(null);
        }

        public void add(V v) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            this.b.add(v);
        }

        public V removeLast() {
            int size = size();
            if (size > 0) {
                return (V) this.b.remove(size - 1);
            }
            return null;
        }

        public int size() {
            List list = this.b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public LinkedEntry(K k) {
            this.d = this;
            this.c = this;
            this.a = k;
        }
    }

    private void makeHead(LinkedEntry<K, V> linkedEntry) {
        removeEntry(linkedEntry);
        LinkedEntry linkedEntry2 = this.a;
        linkedEntry.d = linkedEntry2;
        linkedEntry.c = linkedEntry2.c;
        updateEntry(linkedEntry);
    }

    private void makeTail(LinkedEntry<K, V> linkedEntry) {
        removeEntry(linkedEntry);
        LinkedEntry linkedEntry2 = this.a;
        linkedEntry.d = linkedEntry2.d;
        linkedEntry.c = linkedEntry2;
        updateEntry(linkedEntry);
    }

    private static <K, V> void removeEntry(LinkedEntry<K, V> linkedEntry) {
        LinkedEntry linkedEntry2 = linkedEntry.d;
        linkedEntry2.c = linkedEntry.c;
        linkedEntry.c.d = linkedEntry2;
    }

    private static <K, V> void updateEntry(LinkedEntry<K, V> linkedEntry) {
        linkedEntry.c.d = linkedEntry;
        linkedEntry.d.c = linkedEntry;
    }

    public V get(K k) {
        LinkedEntry<K, V> linkedEntry = (LinkedEntry) this.b.get(k);
        if (linkedEntry == null) {
            linkedEntry = new LinkedEntry<>(k);
            this.b.put(k, linkedEntry);
        } else {
            k.offer();
        }
        makeHead(linkedEntry);
        return linkedEntry.removeLast();
    }

    public void put(K k, V v) {
        LinkedEntry<K, V> linkedEntry = (LinkedEntry) this.b.get(k);
        if (linkedEntry == null) {
            linkedEntry = new LinkedEntry<>(k);
            makeTail(linkedEntry);
            this.b.put(k, linkedEntry);
        } else {
            k.offer();
        }
        linkedEntry.add(v);
    }

    public V removeLast() {
        for (LinkedEntry linkedEntry = this.a.d; !linkedEntry.equals(this.a); linkedEntry = linkedEntry.d) {
            V v = (V) linkedEntry.removeLast();
            if (v != null) {
                return v;
            }
            removeEntry(linkedEntry);
            this.b.remove(linkedEntry.a);
            ((PoolAble) linkedEntry.a).offer();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        LinkedEntry linkedEntry = this.a.c;
        boolean z = false;
        while (!linkedEntry.equals(this.a)) {
            sb.append('{');
            sb.append(linkedEntry.a);
            sb.append(':');
            sb.append(linkedEntry.size());
            sb.append("}, ");
            linkedEntry = linkedEntry.c;
            z = true;
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
