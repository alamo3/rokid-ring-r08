package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import com.king.logx.logger.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TransitionValues {
    public View b;
    public final Map a = new HashMap();
    public final ArrayList c = new ArrayList();

    @Deprecated
    public TransitionValues() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        return this.b == transitionValues.b && this.a.equals(transitionValues.a);
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.b + "\n") + "    values:";
        for (String str2 : this.a.keySet()) {
            str = str + Logger.INDENT + str2 + ": " + this.a.get(str2) + "\n";
        }
        return str;
    }

    public TransitionValues(@NonNull View view) {
        this.b = view;
    }
}
