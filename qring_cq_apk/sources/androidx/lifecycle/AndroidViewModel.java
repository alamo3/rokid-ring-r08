package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class AndroidViewModel extends ViewModel {
    public Application a;

    public AndroidViewModel(@NonNull Application application) {
        this.a = application;
    }

    @NonNull
    public <T extends Application> T getApplication() {
        return (T) this.a;
    }
}
