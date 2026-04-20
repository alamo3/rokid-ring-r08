package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class ViewModelStore {
    public final HashMap a = new HashMap();

    public final void clear() {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((ViewModel) it.next()).clear();
        }
        this.a.clear();
    }

    public final ViewModel get(String str) {
        return (ViewModel) this.a.get(str);
    }

    public Set<String> keys() {
        return new HashSet(this.a.keySet());
    }

    public final void put(String str, ViewModel viewModel) {
        ViewModel viewModel2 = (ViewModel) this.a.put(str, viewModel);
        if (viewModel2 != null) {
            viewModel2.onCleared();
        }
    }
}
