package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import java.util.Collection;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class BaseImmutableMultimap<K, V> extends AbstractMultimap<K, V> {
    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public abstract /* synthetic */ void clear();

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public abstract /* synthetic */ boolean containsKey(@CheckForNull @CompatibleWith("K") Object obj);

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public abstract /* synthetic */ Collection get(@ParametricNullness Object obj);

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @CanIgnoreReturnValue
    public abstract /* synthetic */ Collection removeAll(@CheckForNull @CompatibleWith("K") Object obj);

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public abstract /* synthetic */ int size();
}
