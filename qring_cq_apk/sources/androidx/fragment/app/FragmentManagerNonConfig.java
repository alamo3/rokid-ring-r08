package androidx.fragment.app;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelStore;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FragmentManagerNonConfig {
    public final Collection a;
    public final Map b;
    public final Map c;

    public FragmentManagerNonConfig(@Nullable Collection<Fragment> collection, @Nullable Map<String, FragmentManagerNonConfig> map, @Nullable Map<String, ViewModelStore> map2) {
        this.a = collection;
        this.b = map;
        this.c = map2;
    }

    @Nullable
    public Map<String, FragmentManagerNonConfig> getChildNonConfigs() {
        return this.b;
    }

    @Nullable
    public Collection<Fragment> getFragments() {
        return this.a;
    }

    @Nullable
    public Map<String, ViewModelStore> getViewModelStores() {
        return this.c;
    }

    public boolean isRetaining(Fragment fragment) {
        Collection collection = this.a;
        if (collection == null) {
            return false;
        }
        return collection.contains(fragment);
    }
}
