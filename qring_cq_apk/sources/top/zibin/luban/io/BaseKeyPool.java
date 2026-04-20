package top.zibin.luban.io;

import java.util.ArrayDeque;
import java.util.Queue;
import top.zibin.luban.io.PoolAble;

/* JADX INFO: loaded from: classes5.dex */
abstract class BaseKeyPool<T extends PoolAble> {
    public final Queue a = createQueue(20);

    public static <T> Queue<T> createQueue(int i) {
        return new ArrayDeque(i);
    }

    public abstract T create();

    public T get() {
        T t = (T) this.a.poll();
        return t == null ? (T) create() : t;
    }

    public void offer(T t) {
        if (this.a.size() < 20) {
            this.a.offer(t);
        }
    }
}
