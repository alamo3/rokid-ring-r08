package androidx.health.platform.client.impl.ipc;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ClientConfiguration {
    public final String a;
    public final String b;
    public final String c;

    public ClientConfiguration(String str, String str2, String str3) {
        this.a = str2;
        this.b = str3;
        this.c = str;
    }

    public String getApiClientName() {
        return this.c;
    }

    public String getBindAction() {
        return this.b;
    }

    public String getServicePackageName() {
        return this.a;
    }
}
