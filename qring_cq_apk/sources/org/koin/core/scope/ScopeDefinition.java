package org.koin.core.scope;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.instance.DefinitionInstance;
import org.koin.core.instance.InstanceContext;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R/\u0010!\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001aj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b`\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\r¨\u0006%"}, d2 = {"Lorg/koin/core/scope/ScopeDefinition;", "", "Lorg/koin/core/qualifier/Qualifier;", "qualifier", "<init>", "(Lorg/koin/core/qualifier/Qualifier;)V", "Lorg/koin/core/scope/Scope;", "instance", "", "release$koin_core", "(Lorg/koin/core/scope/Scope;)V", "release", "component1", "()Lorg/koin/core/qualifier/Qualifier;", "copy", "(Lorg/koin/core/qualifier/Qualifier;)Lorg/koin/core/scope/ScopeDefinition;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/HashSet;", "Lorg/koin/core/definition/BeanDefinition;", "Lkotlin/collections/HashSet;", "a", "Ljava/util/HashSet;", "getDefinitions", "()Ljava/util/HashSet;", "definitions", "b", "Lorg/koin/core/qualifier/Qualifier;", "getQualifier", "koin-core"}, k = 1, mv = {1, 4, 0})
public final /* data */ class ScopeDefinition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashSet definitions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Qualifier qualifier;

    public ScopeDefinition(@NotNull Qualifier qualifier) {
        Intrinsics.checkParameterIsNotNull(qualifier, "qualifier");
        this.qualifier = qualifier;
        this.definitions = new HashSet();
    }

    @NotNull
    public static /* synthetic */ ScopeDefinition copy$default(ScopeDefinition scopeDefinition, Qualifier qualifier, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = scopeDefinition.qualifier;
        }
        return scopeDefinition.copy(qualifier);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Qualifier getQualifier() {
        return this.qualifier;
    }

    @NotNull
    public final ScopeDefinition copy(@NotNull Qualifier qualifier) {
        Intrinsics.checkParameterIsNotNull(qualifier, "qualifier");
        return new ScopeDefinition(qualifier);
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof ScopeDefinition) && Intrinsics.areEqual(this.qualifier, ((ScopeDefinition) other).qualifier);
        }
        return true;
    }

    @NotNull
    public final HashSet<BeanDefinition<?>> getDefinitions() {
        return this.definitions;
    }

    @NotNull
    public final Qualifier getQualifier() {
        return this.qualifier;
    }

    public int hashCode() {
        Qualifier qualifier = this.qualifier;
        if (qualifier != null) {
            return qualifier.hashCode();
        }
        return 0;
    }

    public final void release$koin_core(@NotNull Scope instance) {
        Intrinsics.checkParameterIsNotNull(instance, "instance");
        Iterator it = this.definitions.iterator();
        while (it.hasNext()) {
            DefinitionInstance beanDefinition = ((BeanDefinition) it.next()).getInstance();
            if (beanDefinition != null) {
                beanDefinition.release(new InstanceContext(null, instance, null, 5, null));
            }
        }
    }

    @NotNull
    public String toString() {
        return "ScopeDefinition(qualifier=" + this.qualifier + ")";
    }
}
