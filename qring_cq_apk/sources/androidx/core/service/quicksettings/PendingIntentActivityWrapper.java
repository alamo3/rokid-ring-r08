package androidx.core.service.quicksettings;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.PendingIntentCompat;

/* JADX INFO: loaded from: classes.dex */
public class PendingIntentActivityWrapper {
    public final Context a;
    public final int b;
    public final Intent c;
    public final int d;
    public final Bundle e;
    public final PendingIntent f;
    public final boolean g;

    public PendingIntentActivityWrapper(@NonNull Context context, int i, @NonNull Intent intent, int i2, boolean z) {
        this(context, i, intent, i2, null, z);
    }

    @Nullable
    private PendingIntent createPendingIntent() {
        Bundle bundle = this.e;
        return bundle == null ? PendingIntentCompat.getActivity(this.a, this.b, this.c, this.d, this.g) : PendingIntentCompat.getActivity(this.a, this.b, this.c, this.d, bundle, this.g);
    }

    @NonNull
    public Context getContext() {
        return this.a;
    }

    public int getFlags() {
        return this.d;
    }

    @NonNull
    public Intent getIntent() {
        return this.c;
    }

    @NonNull
    public Bundle getOptions() {
        return this.e;
    }

    @Nullable
    public PendingIntent getPendingIntent() {
        return this.f;
    }

    public int getRequestCode() {
        return this.b;
    }

    public boolean isMutable() {
        return this.g;
    }

    public PendingIntentActivityWrapper(@NonNull Context context, int i, @NonNull Intent intent, int i2, @Nullable Bundle bundle, boolean z) {
        this.a = context;
        this.b = i;
        this.c = intent;
        this.d = i2;
        this.e = bundle;
        this.g = z;
        this.f = createPendingIntent();
    }
}
