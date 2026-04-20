package com.google.common.hash;

import com.google.common.base.Supplier;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@ElementTypesAreNonnullByDefault
interface ImmutableSupplier<T> extends Supplier<T> {
    @Override // com.google.common.base.Supplier
    @CanIgnoreReturnValue
    @com.google.common.base.ParametricNullness
    /* synthetic */ Object get();
}
