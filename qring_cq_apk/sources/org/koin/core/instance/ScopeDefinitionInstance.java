package org.koin.core.instance;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.BadScopeInstanceException;
import org.koin.core.error.InstanceCreationException;
import org.koin.core.error.ScopeNotCreatedException;
import org.koin.core.logger.Level;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00028\u00000\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lorg/koin/core/instance/ScopeDefinitionInstance;", "T", "Lorg/koin/core/instance/DefinitionInstance;", "Lorg/koin/core/definition/BeanDefinition;", "beanDefinition", "<init>", "(Lorg/koin/core/definition/BeanDefinition;)V", "definition", "Lorg/koin/core/scope/Scope;", "scope", "", "checkScopeResolution", "(Lorg/koin/core/definition/BeanDefinition;Lorg/koin/core/scope/Scope;)V", "Lorg/koin/core/instance/InstanceContext;", "context", "", "isCreated", "(Lorg/koin/core/instance/InstanceContext;)Z", "release", "(Lorg/koin/core/instance/InstanceContext;)V", "get", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "close", "()V", "", "", "c", "Ljava/util/Map;", "values", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class ScopeDefinitionInstance<T> extends DefinitionInstance<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map values;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScopeDefinitionInstance(@NotNull BeanDefinition<T> beanDefinition) {
        super(beanDefinition);
        Intrinsics.checkParameterIsNotNull(beanDefinition, "beanDefinition");
        this.values = new ConcurrentHashMap();
    }

    private final void checkScopeResolution(BeanDefinition<?> definition, Scope scope) throws BadScopeInstanceException {
        ScopeDefinition scopeDefinition = scope.getScopeDefinition();
        Qualifier qualifier = scopeDefinition != null ? scopeDefinition.getQualifier() : null;
        Qualifier scopeName = definition.getScopeName();
        if (Intrinsics.areEqual(scopeName, qualifier)) {
            return;
        }
        if (qualifier == null) {
            throw new BadScopeInstanceException("Can't use definition " + definition + " defined for scope '" + scopeName + "', with an open scope instance " + scope + ". Use a scope instance with scope '" + scopeName + '\'');
        }
        if (scopeName == null) {
            return;
        }
        throw new BadScopeInstanceException("Can't use definition " + definition + " defined for scope '" + scopeName + "' with scope instance " + scope + ". Use a scope instance with scope '" + scopeName + "'.");
    }

    @Override // org.koin.core.instance.DefinitionInstance
    public void close() {
        Function1<T, Unit> onClose = getBeanDefinition().getOnClose();
        if (onClose != null) {
            onClose.invoke(null);
        }
        this.values.clear();
    }

    @Override // org.koin.core.instance.DefinitionInstance
    public <T> T get(@NotNull InstanceContext context) throws BadScopeInstanceException, ScopeNotCreatedException, InstanceCreationException {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (context.getKoin() == null) {
            throw new IllegalStateException("ScopeDefinitionInstance has no registered Koin instance");
        }
        if (Intrinsics.areEqual(context.getScope(), context.getKoin().getRootScope())) {
            throw new ScopeNotCreatedException("No scope instance created to resolve " + getBeanDefinition());
        }
        Scope scope = context.getScope();
        if (scope == null) {
            throw new IllegalStateException("ScopeDefinitionInstance has no scope in context");
        }
        checkScopeResolution(getBeanDefinition(), scope);
        String id = scope.getId();
        T tCreate = (T) this.values.get(id);
        if (tCreate == null) {
            tCreate = create(context);
            Map map = this.values;
            if (tCreate == null) {
                throw new IllegalStateException(("Instance creation from " + getBeanDefinition() + " should not be null").toString());
            }
            map.put(id, tCreate);
        }
        return tCreate;
    }

    @Override // org.koin.core.instance.DefinitionInstance
    public boolean isCreated(@NotNull InstanceContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return (context.getScope() == null || this.values.get(context.getScope().getId()) == null) ? false : true;
    }

    @Override // org.koin.core.instance.DefinitionInstance
    public void release(@NotNull InstanceContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Scope scope = context.getScope();
        if (scope == null) {
            throw new IllegalStateException("ScopeDefinitionInstance has no scope in context");
        }
        KoinApplication.Companion companion = KoinApplication.INSTANCE;
        if (companion.getLogger().isAt(Level.DEBUG)) {
            companion.getLogger().debug("releasing '" + scope + "' ~ " + getBeanDefinition() + ' ');
        }
        Function1<T, Unit> onRelease = getBeanDefinition().getOnRelease();
        if (onRelease != null) {
        }
        this.values.remove(scope.getId());
    }
}
