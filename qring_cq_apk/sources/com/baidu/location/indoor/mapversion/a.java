package com.baidu.location.indoor.mapversion;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static Lock a = new ReentrantLock();

    public static synchronized String a(int i, float[] fArr, long j) {
        String strPhs;
        Lock lock;
        a.lock();
        strPhs = null;
        try {
            if (c() && fArr != null && fArr.length >= 3) {
                strPhs = IndoorJni.phs(i, fArr[0], fArr[1], fArr[2], j);
            }
            lock = a;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                lock = a;
            } catch (Throwable th2) {
                a.unlock();
                throw th2;
            }
        }
        lock.unlock();
        return strPhs;
    }

    public static void b() {
        a.lock();
        try {
            IndoorJni.stopPdr();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static boolean c() {
        return IndoorJni.a;
    }

    public static float d() {
        a.lock();
        try {
            return IndoorJni.pgo();
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                a.unlock();
                return -1.0f;
            } finally {
                a.unlock();
            }
        }
    }

    public static void a() {
        a.lock();
        try {
            IndoorJni.startPdr();
        } finally {
            try {
            } finally {
            }
        }
    }
}
