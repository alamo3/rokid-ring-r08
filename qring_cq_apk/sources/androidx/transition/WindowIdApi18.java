package androidx.transition;

import android.view.View;
import android.view.WindowId;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(18)
class WindowIdApi18 implements WindowIdImpl {
    public final WindowId a;

    public WindowIdApi18(@NonNull View view) {
        this.a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi18) && ((WindowIdApi18) obj).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
