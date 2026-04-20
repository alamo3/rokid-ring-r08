package androidx.health.platform.client.impl.sdkservice;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public final class HealthDataSdkService extends Service {
    public static final String a = "HealthDataSdkService";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String action = intent.getAction();
        if ("androidx.health.platform.client.ACTION_BIND_SDK_SERVICE".equals(action)) {
            return new HealthDataSdkServiceStubImpl(getApplicationContext(), Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("HealthData-HealthDataSdkService-%d").build()));
        }
        Log.i(a, String.format("Bind request with an invalid action [%s]", action));
        return null;
    }
}
