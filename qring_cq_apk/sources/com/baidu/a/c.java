package com.baidu.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class c extends BroadcastReceiver {
    public static boolean f = true;
    public static boolean g = true;
    public boolean a = false;
    public boolean b = true;
    public boolean c = true;
    public String d = "";
    public ExecutorService e = Executors.newFixedThreadPool(1);

    public class a implements Callable<Object> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            DatagramSocket datagramSocket;
            DatagramSocket datagramSocket2;
            InetSocketAddress inetSocketAddress = new InetSocketAddress("2001:4860:4860::8888", 443);
            InetSocketAddress inetSocketAddress2 = new InetSocketAddress("180.76.76.76", 80);
            try {
                datagramSocket = new DatagramSocket();
                try {
                    datagramSocket.connect(inetSocketAddress2);
                    boolean unused = c.g = true;
                } catch (SocketException unused2) {
                    boolean unused3 = c.g = false;
                }
            } catch (SocketException unused4) {
                datagramSocket = null;
            }
            if (datagramSocket != null) {
                try {
                    datagramSocket.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            try {
                datagramSocket2 = new DatagramSocket();
            } catch (SocketException unused5) {
            }
            try {
                datagramSocket2.connect(inetSocketAddress);
                boolean unused6 = c.f = true;
            } catch (SocketException unused7) {
                datagramSocket = datagramSocket2;
                boolean unused8 = c.f = false;
                datagramSocket2 = datagramSocket;
            }
            if (datagramSocket2 != null) {
                try {
                    datagramSocket2.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            j.a("isIPv4Reachable(%s), isIPv6Reachable(%s)", Boolean.valueOf(c.g), Boolean.valueOf(c.f));
            return null;
        }
    }

    public static boolean c() {
        return f;
    }

    public void a() {
        this.e.submit(new a());
    }

    public void b(boolean z) {
        this.c = z;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:12|(1:(6:23|42|24|(1:27)|37|38)(1:21))(1:16)|17|42|24|(1:27)|37|38) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        r4 = r0;
        r0 = r7;
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0068, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
    
        r6.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
    
        r0 = r7;
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r6, android.content.Intent r7) {
        /*
            r5 = this;
            java.lang.String r7 = ""
            boolean r0 = r5.a
            r1 = 1
            if (r0 != 0) goto La
            r5.a = r1
            return
        La:
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r6.getSystemService(r0)     // Catch: java.lang.RuntimeException -> L18
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.RuntimeException -> L18
            if (r0 != 0) goto L1a
            r5.a(r6)     // Catch: java.lang.RuntimeException -> L18
            return
        L18:
            r0 = move-exception
            goto L61
        L1a:
            android.net.NetworkInfo r1 = r0.getNetworkInfo(r1)     // Catch: java.lang.RuntimeException -> L18
            r2 = 0
            android.net.NetworkInfo r0 = r0.getNetworkInfo(r2)     // Catch: java.lang.RuntimeException -> L18
            if (r1 == 0) goto L36
            android.net.NetworkInfo$State r2 = r1.getState()     // Catch: java.lang.RuntimeException -> L18
            android.net.NetworkInfo$State r3 = android.net.NetworkInfo.State.CONNECTED     // Catch: java.lang.RuntimeException -> L18
            if (r2 != r3) goto L36
            java.lang.String r0 = r1.getExtraInfo()     // Catch: java.lang.RuntimeException -> L18
        L31:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.RuntimeException -> L18
            goto L46
        L36:
            if (r0 == 0) goto L45
            android.net.NetworkInfo$State r1 = r0.getState()     // Catch: java.lang.RuntimeException -> L18
            android.net.NetworkInfo$State r2 = android.net.NetworkInfo.State.CONNECTED     // Catch: java.lang.RuntimeException -> L18
            if (r1 != r2) goto L45
            java.lang.String r0 = r0.getExtraInfo()     // Catch: java.lang.RuntimeException -> L18
            goto L31
        L45:
            r0 = r7
        L46:
            java.lang.String r1 = r5.d     // Catch: java.lang.RuntimeException -> L5d
            boolean r1 = r1.equals(r0)     // Catch: java.lang.RuntimeException -> L5d
            if (r1 != 0) goto L6d
            if (r0 == r7) goto L6d
            java.lang.String r7 = "Current net type: %s."
            java.lang.Object[] r1 = new java.lang.Object[]{r0}     // Catch: java.lang.RuntimeException -> L5d
            com.baidu.a.j.a(r7, r1)     // Catch: java.lang.RuntimeException -> L5d
            r5.a(r6)     // Catch: java.lang.RuntimeException -> L5d
            goto L6d
        L5d:
            r7 = move-exception
            r4 = r0
            r0 = r7
            r7 = r4
        L61:
            r0.printStackTrace()
            r5.a(r6)     // Catch: java.lang.Exception -> L68
            goto L6c
        L68:
            r6 = move-exception
            r6.printStackTrace()
        L6c:
            r0 = r7
        L6d:
            r5.d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.a.c.onReceive(android.content.Context, android.content.Intent):void");
    }

    private void a(Context context) {
        j.a("Network change, clearCache(%b) httpDnsPrefetch(%b)", Boolean.valueOf(this.b), Boolean.valueOf(this.c));
        g gVarA = g.a();
        gVarA.b();
        com.baidu.a.a aVarA = com.baidu.a.a.a(context);
        a();
        ArrayList<String> arrayListB = aVarA.a().b();
        if (this.b) {
            aVarA.a().a();
            aVarA.b().a();
        }
        if (!this.c || arrayListB == null || arrayListB.isEmpty()) {
            return;
        }
        gVarA.a(arrayListB, new i(context));
    }

    public static boolean b() {
        return g;
    }

    public void a(boolean z) {
        this.b = z;
    }
}
