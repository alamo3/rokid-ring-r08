package org.koin.core.registry;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.error.NoScopeDefinitionFoundException;
import org.koin.core.error.ScopeAlreadyCreatedException;
import org.koin.core.error.ScopeNotCreatedException;
import org.koin.core.logger.Level;
import org.koin.core.module.Module;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;
import org.koin.dsl.ScopeSet;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0000¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u0004\u0018\u00010\u000e2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J)\u0010-\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\n\u0010+\u001a\u00060&j\u0002`*2\u0006\u0010'\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00132\n\u0010+\u001a\u00060&j\u0002`*¢\u0006\u0004\b/\u00100J\u001b\u00101\u001a\u0004\u0018\u00010\u00132\n\u0010+\u001a\u00060&j\u0002`*¢\u0006\u0004\b1\u00100J\u0019\u00102\u001a\u00020\u00062\n\u0010+\u001a\u00060&j\u0002`*¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u0003R&\u0010:\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u000e058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R \u0010<\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0013058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00107¨\u0006="}, d2 = {"Lorg/koin/core/registry/ScopeRegistry;", "", "<init>", "()V", "Lorg/koin/core/module/Module;", "module", "", "unloadScopes", "(Lorg/koin/core/module/Module;)V", "declareScopes", "Lorg/koin/dsl/ScopeSet;", "scopeSet", "unloadDefinition", "(Lorg/koin/dsl/ScopeSet;)V", "Lorg/koin/core/scope/ScopeDefinition;", "originalSet", "closeRelatedScopes", "(Lorg/koin/core/scope/ScopeDefinition;)V", "saveDefinition", "Lorg/koin/core/scope/Scope;", "instance", "registerScopeInstance", "(Lorg/koin/core/scope/Scope;)V", "saveInstance", "", "getScopeSets", "()Ljava/util/Collection;", "", "modules", "loadScopes$koin_core", "(Ljava/lang/Iterable;)V", "loadScopes", "unloadScopedDefinitions$koin_core", "unloadScopedDefinitions", "Lorg/koin/core/Koin;", "koin", "loadDefaultScopes", "(Lorg/koin/core/Koin;)V", "", "scopeName", "getScopeDefinition", "(Ljava/lang/String;)Lorg/koin/core/scope/ScopeDefinition;", "Lorg/koin/core/scope/ScopeID;", "id", "Lorg/koin/core/qualifier/Qualifier;", "createScopeInstance", "(Lorg/koin/core/Koin;Ljava/lang/String;Lorg/koin/core/qualifier/Qualifier;)Lorg/koin/core/scope/Scope;", "getScopeInstance", "(Ljava/lang/String;)Lorg/koin/core/scope/Scope;", "getScopeInstanceOrNull", "deleteScopeInstance", "(Ljava/lang/String;)V", "close", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "getDefinitions$koin_core", "()Ljava/util/concurrent/ConcurrentHashMap;", "definitions", "b", "instances", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class ScopeRegistry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConcurrentHashMap definitions = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConcurrentHashMap instances = new ConcurrentHashMap();

    private final void closeRelatedScopes(ScopeDefinition originalSet) {
        Collection<Scope> collectionValues = this.instances.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "instances.values");
        for (Scope scope : collectionValues) {
            if (Intrinsics.areEqual(scope.getScopeDefinition(), originalSet)) {
                scope.close();
            }
        }
    }

    private final void declareScopes(Module module) {
        Iterator<T> it = module.getScopes$koin_core().iterator();
        while (it.hasNext()) {
            saveDefinition((ScopeSet) it.next());
        }
    }

    private final void registerScopeInstance(Scope instance) throws ScopeAlreadyCreatedException {
        if (this.instances.get(instance.getId()) == null) {
            saveInstance(instance);
            return;
        }
        throw new ScopeAlreadyCreatedException("A scope with id '" + instance.getId() + "' already exists. Reuse or close it.");
    }

    private final void saveDefinition(ScopeSet scopeSet) {
        ScopeDefinition scopeDefinition = (ScopeDefinition) this.definitions.get(scopeSet.getQualifier().toString());
        if (scopeDefinition == null) {
            this.definitions.put(scopeSet.getQualifier().toString(), scopeSet.createDefinition());
        } else {
            scopeDefinition.getDefinitions().addAll(scopeSet.getDefinitions());
        }
    }

    private final void saveInstance(Scope instance) {
        this.instances.put(instance.getId(), instance);
    }

    private final void unloadDefinition(ScopeSet scopeSet) {
        ScopeDefinition scopeDefinition = (ScopeDefinition) this.definitions.get(scopeSet.getQualifier().toString());
        if (scopeDefinition != null) {
            KoinApplication.Companion companion = KoinApplication.INSTANCE;
            if (companion.getLogger().isAt(Level.DEBUG)) {
                companion.getLogger().info("unbind scoped definitions: " + scopeSet.getDefinitions() + " from '" + scopeSet.getQualifier() + '\'');
            }
            Intrinsics.checkExpressionValueIsNotNull(scopeDefinition, "scopeDefinition");
            closeRelatedScopes(scopeDefinition);
            scopeDefinition.getDefinitions().removeAll(scopeSet.getDefinitions());
        }
    }

    private final void unloadScopes(Module module) {
        Iterator<T> it = module.getScopes$koin_core().iterator();
        while (it.hasNext()) {
            unloadDefinition((ScopeSet) it.next());
        }
    }

    public final void close() {
        Collection collectionValues = this.instances.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "instances.values");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((Scope) it.next()).close();
        }
        this.definitions.clear();
        this.instances.clear();
    }

    @NotNull
    public final Scope createScopeInstance(@NotNull Koin koin, @NotNull String id, @NotNull Qualifier scopeName) throws ScopeAlreadyCreatedException, NoScopeDefinitionFoundException {
        Intrinsics.checkParameterIsNotNull(koin, "koin");
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(scopeName, "scopeName");
        ScopeDefinition scopeDefinition = (ScopeDefinition) this.definitions.get(scopeName.toString());
        if (scopeDefinition == null) {
            throw new NoScopeDefinitionFoundException("No scope definition found for scopeName '" + scopeName + '\'');
        }
        Scope scope = new Scope(id, false, koin, 2, null);
        scope.setScopeDefinition(scopeDefinition);
        scope.declareDefinitionsFromScopeSet$koin_core();
        registerScopeInstance(scope);
        return scope;
    }

    public final void deleteScopeInstance(@NotNull String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        this.instances.remove(id);
    }

    @NotNull
    public final ConcurrentHashMap<String, ScopeDefinition> getDefinitions$koin_core() {
        return this.definitions;
    }

    @Nullable
    public final ScopeDefinition getScopeDefinition(@NotNull String scopeName) {
        Intrinsics.checkParameterIsNotNull(scopeName, "scopeName");
        return (ScopeDefinition) this.definitions.get(scopeName);
    }

    @NotNull
    public final Scope getScopeInstance(@NotNull String id) throws ScopeNotCreatedException {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Scope scope = (Scope) this.instances.get(id);
        if (scope != null) {
            return scope;
        }
        throw new ScopeNotCreatedException("ScopeInstance with id '" + id + "' not found. Create a scope instance with id '" + id + '\'');
    }

    @Nullable
    public final Scope getScopeInstanceOrNull(@NotNull String id) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        return (Scope) this.instances.get(id);
    }

    @NotNull
    public final Collection<ScopeDefinition> getScopeSets() {
        Collection<ScopeDefinition> collectionValues = this.definitions.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "definitions.values");
        return collectionValues;
    }

    public final void loadDefaultScopes(@NotNull Koin koin) {
        Intrinsics.checkParameterIsNotNull(koin, "koin");
        saveInstance(koin.getRootScope());
    }

    public final void loadScopes$koin_core(@NotNull Iterable<Module> modules) {
        Intrinsics.checkParameterIsNotNull(modules, "modules");
        Iterator<Module> it = modules.iterator();
        while (it.hasNext()) {
            declareScopes(it.next());
        }
    }

    public final void unloadScopedDefinitions$koin_core(@NotNull Iterable<Module> modules) {
        Intrinsics.checkParameterIsNotNull(modules, "modules");
        Iterator<Module> it = modules.iterator();
        while (it.hasNext()) {
            unloadScopes(it.next());
        }
    }
}
