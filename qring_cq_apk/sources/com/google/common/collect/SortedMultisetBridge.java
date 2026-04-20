package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
interface SortedMultisetBridge<E> extends Multiset<E> {
    @Override // com.google.common.collect.Multiset
    @CanIgnoreReturnValue
    /* synthetic */ int add(@ParametricNullness Object obj, int i);

    @Override // com.google.common.collect.Multiset, java.util.Collection
    @CanIgnoreReturnValue
    /* synthetic */ boolean add(@ParametricNullness Object obj);

    @Override // com.google.common.collect.Multiset, java.util.Collection
    /* synthetic */ boolean contains(@CheckForNull Object obj);

    @Override // com.google.common.collect.Multiset, java.util.Collection
    /* synthetic */ boolean containsAll(Collection collection);

    @Override // com.google.common.collect.Multiset
    /* synthetic */ int count(@CheckForNull @CompatibleWith("E") Object obj);

    @Override // com.google.common.collect.Multiset
    SortedSet<E> elementSet();

    @Override // com.google.common.collect.Multiset
    /* synthetic */ Set entrySet();

    @Override // com.google.common.collect.Multiset, java.util.Collection, java.lang.Iterable
    /* synthetic */ Iterator iterator();

    @Override // com.google.common.collect.Multiset
    @CanIgnoreReturnValue
    /* synthetic */ int remove(@CheckForNull @CompatibleWith("E") Object obj, int i);

    @Override // com.google.common.collect.Multiset, java.util.Collection
    @CanIgnoreReturnValue
    /* synthetic */ boolean remove(@CheckForNull Object obj);

    @Override // com.google.common.collect.Multiset, java.util.Collection
    @CanIgnoreReturnValue
    /* synthetic */ boolean removeAll(Collection collection);

    @Override // com.google.common.collect.Multiset, java.util.Collection
    @CanIgnoreReturnValue
    /* synthetic */ boolean retainAll(Collection collection);

    @Override // com.google.common.collect.Multiset
    @CanIgnoreReturnValue
    /* synthetic */ int setCount(@ParametricNullness Object obj, int i);

    @Override // com.google.common.collect.Multiset
    @CanIgnoreReturnValue
    /* synthetic */ boolean setCount(@ParametricNullness Object obj, int i, int i2);

    @Override // com.google.common.collect.Multiset, java.util.Collection
    /* synthetic */ int size();
}
