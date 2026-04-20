package com.qcwireless.smart.ui.base.thread;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Queue<E> {
    public final Object a = new Object();
    public final LinkedList b = new LinkedList();

    public void addAllTail(List<E> list) {
        synchronized (this.b) {
            this.b.addAll(list);
        }
        synchronized (this.a) {
            this.a.notifyAll();
        }
    }

    public void addFirst(E e) {
        synchronized (this.b) {
            this.b.addFirst(e);
        }
        synchronized (this.a) {
            this.a.notifyAll();
        }
    }

    public void addTail(E e) {
        synchronized (this.b) {
            this.b.add(e);
        }
        synchronized (this.a) {
            this.a.notifyAll();
        }
    }

    public void clear() {
        synchronized (this.b) {
            this.b.clear();
        }
    }

    public boolean contains(E e) {
        if (this.b.size() == 0) {
            return false;
        }
        synchronized (this.b) {
            try {
                if (this.b.size() <= 0) {
                    return false;
                }
                return this.b.contains(e);
            } finally {
            }
        }
    }

    public E get() {
        if (this.b.size() == 0) {
            try {
                synchronized (this.a) {
                    this.a.wait();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
                return null;
            }
        }
        synchronized (this.b) {
            try {
                if (this.b.size() <= 0) {
                    return null;
                }
                return (E) this.b.getFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public LinkedList<E> getAllTask() {
        return this.b;
    }

    public E getLast() {
        if (this.b.size() == 0) {
            try {
                synchronized (this.a) {
                    this.a.wait();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
                return null;
            }
        }
        synchronized (this.b) {
            try {
                if (this.b.size() <= 0) {
                    return null;
                }
                return (E) this.b.getLast();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public E getNewNotWait() {
        synchronized (this.b) {
            try {
                if (this.b.size() <= 0) {
                    return null;
                }
                return (E) this.b.getFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isEmpty() {
        boolean z;
        synchronized (this.b) {
            z = this.b.size() == 0;
        }
        return z;
    }

    public E remove() {
        if (this.b.size() == 0) {
            return null;
        }
        synchronized (this.b) {
            try {
                if (this.b.size() <= 0) {
                    return null;
                }
                return (E) this.b.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int size() {
        return this.b.size();
    }

    public void remove(E e) {
        if (this.b.size() != 0) {
            synchronized (this.b) {
                try {
                    if (this.b.size() > 0) {
                        this.b.remove(e);
                    }
                } finally {
                }
            }
        }
    }
}
