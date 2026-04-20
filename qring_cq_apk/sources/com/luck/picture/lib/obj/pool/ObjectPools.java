package com.luck.picture.lib.obj.pool;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public final class ObjectPools {

    public interface Pool<T> {
        T acquire();

        void destroy();

        boolean release(T t);
    }

    public static class SimpleObjectPool<T> implements Pool<T> {
        public final LinkedList a = new LinkedList();

        private boolean isInPool(T t) {
            return this.a.contains(t);
        }

        @Override // com.luck.picture.lib.obj.pool.ObjectPools.Pool
        public T acquire() {
            return (T) this.a.poll();
        }

        @Override // com.luck.picture.lib.obj.pool.ObjectPools.Pool
        public void destroy() {
            this.a.clear();
        }

        @Override // com.luck.picture.lib.obj.pool.ObjectPools.Pool
        public boolean release(T t) {
            if (isInPool(t)) {
                return false;
            }
            return this.a.add(t);
        }
    }

    public static class SynchronizedPool<T> extends SimpleObjectPool<T> {
        public final Object b = new Object();

        @Override // com.luck.picture.lib.obj.pool.ObjectPools.SimpleObjectPool, com.luck.picture.lib.obj.pool.ObjectPools.Pool
        public T acquire() {
            T t;
            synchronized (this.b) {
                t = (T) super.acquire();
            }
            return t;
        }

        @Override // com.luck.picture.lib.obj.pool.ObjectPools.SimpleObjectPool, com.luck.picture.lib.obj.pool.ObjectPools.Pool
        public void destroy() {
            synchronized (this.b) {
                super.destroy();
            }
        }

        @Override // com.luck.picture.lib.obj.pool.ObjectPools.SimpleObjectPool, com.luck.picture.lib.obj.pool.ObjectPools.Pool
        public boolean release(T t) {
            boolean zRelease;
            synchronized (this.b) {
                zRelease = super.release(t);
            }
            return zRelease;
        }
    }
}
