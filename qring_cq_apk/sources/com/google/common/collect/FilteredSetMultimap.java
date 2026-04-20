package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Predicate;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
interface FilteredSetMultimap<K, V> extends FilteredMultimap<K, V>, SetMultimap<K, V> {
    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* synthetic */ Map asMap();

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ void clear();

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ boolean containsEntry(@CheckForNull @CompatibleWith("K") Object obj, @CheckForNull @CompatibleWith("V") Object obj2);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ boolean containsKey(@CheckForNull @CompatibleWith("K") Object obj);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ boolean containsValue(@CheckForNull @CompatibleWith("V") Object obj);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* bridge */ /* synthetic */ default Collection entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ Set entries();

    @Override // com.google.common.collect.FilteredMultimap
    /* synthetic */ Predicate entryPredicate();

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* bridge */ /* synthetic */ default Collection get(@ParametricNullness Object obj) {
        return super.get(obj);
    }

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* synthetic */ Set get(@ParametricNullness Object obj);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ boolean isEmpty();

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ Set keySet();

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ Multiset keys();

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @CanIgnoreReturnValue
    /* synthetic */ boolean put(@ParametricNullness Object obj, @ParametricNullness Object obj2);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    @CanIgnoreReturnValue
    /* synthetic */ boolean putAll(Multimap multimap);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    @CanIgnoreReturnValue
    /* synthetic */ boolean putAll(@ParametricNullness Object obj, Iterable iterable);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    @CanIgnoreReturnValue
    /* synthetic */ boolean remove(@CheckForNull @CompatibleWith("K") Object obj, @CheckForNull @CompatibleWith("V") Object obj2);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @CanIgnoreReturnValue
    /* bridge */ /* synthetic */ default Collection removeAll(@CheckForNull Object obj) {
        return super.removeAll(obj);
    }

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @CanIgnoreReturnValue
    /* synthetic */ Set removeAll(@CheckForNull Object obj);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @CanIgnoreReturnValue
    /* bridge */ /* synthetic */ default Collection replaceValues(@ParametricNullness Object obj, Iterable iterable) {
        return super.replaceValues(obj, iterable);
    }

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @CanIgnoreReturnValue
    /* synthetic */ Set replaceValues(@ParametricNullness Object obj, Iterable iterable);

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ int size();

    @Override // com.google.common.collect.FilteredMultimap
    SetMultimap<K, V> unfiltered();

    @Override // com.google.common.collect.FilteredMultimap, com.google.common.collect.Multimap
    /* synthetic */ Collection values();
}
