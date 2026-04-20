package androidx.core.app;

import android.content.res.Configuration;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.realsil.sdk.bbpro.vendor.VendorConstants;

/* JADX INFO: loaded from: classes.dex */
public final class MultiWindowModeChangedInfo {
    public final boolean a;
    public final Configuration b;

    public MultiWindowModeChangedInfo(boolean z) {
        this.a = z;
        this.b = null;
    }

    @NonNull
    @RequiresApi(VendorConstants.Operation.SET_CONFIGURATION)
    public Configuration getNewConfig() {
        Configuration configuration = this.b;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalStateException("MultiWindowModeChangedInfo must be constructed with the constructor that takes a Configuration to call getNewConfig(). Are you running on an API 26 or higher device that makes this information available?");
    }

    public boolean isInMultiWindowMode() {
        return this.a;
    }

    @RequiresApi(VendorConstants.Operation.SET_CONFIGURATION)
    public MultiWindowModeChangedInfo(boolean z, @NonNull Configuration configuration) {
        this.a = z;
        this.b = configuration;
    }
}
