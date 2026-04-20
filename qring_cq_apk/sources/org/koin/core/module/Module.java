package org.koin.core.module;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.DefinitionFactory;
import org.koin.core.definition.Kind;
import org.koin.core.definition.Options;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.dsl.ScopeSet;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006Ji\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0006\b\u0000\u0010\u0007\u0018\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022)\b\b\u0010\u0010\u001a#\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\u000bj\b\u0012\u0004\u0012\u00028\u0000`\u000e¢\u0006\u0002\b\u000fH\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u0016*\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J_\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0006\b\u0000\u0010\u0007\u0018\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00022)\b\b\u0010\u0010\u001a#\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\u000bj\b\u0012\u0004\u0012\u00028\u0000`\u000e¢\u0006\u0002\b\u000fH\u0086\b¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0018J\u0015\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ.\u0010\u001d\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\b2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00160!¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u001d\u0010#J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00000%2\u0006\u0010$\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b&\u0010'R2\u0010.\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110(j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011`)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R*\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u001c0(j\b\u0012\u0004\u0012\u00020\u001c`)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105¨\u00068"}, d2 = {"Lorg/koin/core/module/Module;", "", "", "isCreatedAtStart", "override", "<init>", "(ZZ)V", "T", "Lorg/koin/core/qualifier/Qualifier;", "qualifier", "createdAtStart", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "definition", "Lorg/koin/core/definition/BeanDefinition;", "single", "(Lorg/koin/core/qualifier/Qualifier;ZZLkotlin/jvm/functions/Function2;)Lorg/koin/core/definition/BeanDefinition;", "Lorg/koin/core/definition/Options;", "options", "", "updateOptions", "(Lorg/koin/core/definition/BeanDefinition;Lorg/koin/core/definition/Options;)V", "factory", "(Lorg/koin/core/qualifier/Qualifier;ZLkotlin/jvm/functions/Function2;)Lorg/koin/core/definition/BeanDefinition;", "declareDefinition", "Lorg/koin/dsl/ScopeSet;", "scope", "declareScope", "(Lorg/koin/dsl/ScopeSet;)V", "scopeName", "Lkotlin/Function1;", "scopeSet", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function1;)V", "module", "", "plus", "(Lorg/koin/core/module/Module;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "getDefinitions$koin_core", "()Ljava/util/ArrayList;", "definitions", "b", "getScopes$koin_core", "scopes", "c", "Z", "isCreatedAtStart$koin_core", "()Z", "d", "getOverride$koin_core", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class Module {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ArrayList definitions = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ArrayList scopes = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean isCreatedAtStart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean override;

    public Module(boolean z, boolean z2) {
        this.isCreatedAtStart = z;
        this.override = z2;
    }

    private final <T> BeanDefinition<T> factory(Qualifier qualifier, boolean override, Function2<? super Scope, ? super DefinitionParameters, ? extends T> definition) {
        DefinitionFactory definitionFactory = DefinitionFactory.a;
        Kind kind = Kind.Factory;
        Intrinsics.reifiedOperationMarker(4, "T");
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(qualifier, null, Reflection.getOrCreateKotlinClass(Object.class));
        beanDefinition.setDefinition(definition);
        beanDefinition.setKind(kind);
        declareDefinition(beanDefinition, new Options(false, override, 1, null));
        return beanDefinition;
    }

    public static /* synthetic */ BeanDefinition factory$default(Module module, Qualifier qualifier, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        DefinitionFactory definitionFactory = DefinitionFactory.a;
        Kind kind = Kind.Factory;
        Intrinsics.reifiedOperationMarker(4, "T");
        BeanDefinition beanDefinition = new BeanDefinition(qualifier, null, Reflection.getOrCreateKotlinClass(Object.class));
        beanDefinition.setDefinition(function2);
        beanDefinition.setKind(kind);
        module.declareDefinition(beanDefinition, new Options(false, z, 1, null));
        return beanDefinition;
    }

    private final <T> BeanDefinition<T> single(Qualifier qualifier, boolean createdAtStart, boolean override, Function2<? super Scope, ? super DefinitionParameters, ? extends T> definition) {
        DefinitionFactory definitionFactory = DefinitionFactory.a;
        Kind kind = Kind.Single;
        Intrinsics.reifiedOperationMarker(4, "T");
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(qualifier, null, Reflection.getOrCreateKotlinClass(Object.class));
        beanDefinition.setDefinition(definition);
        beanDefinition.setKind(kind);
        declareDefinition(beanDefinition, new Options(createdAtStart, override));
        return beanDefinition;
    }

    public static /* synthetic */ BeanDefinition single$default(Module module, Qualifier qualifier, boolean z, boolean z2, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        DefinitionFactory definitionFactory = DefinitionFactory.a;
        Kind kind = Kind.Single;
        Intrinsics.reifiedOperationMarker(4, "T");
        BeanDefinition beanDefinition = new BeanDefinition(qualifier, null, Reflection.getOrCreateKotlinClass(Object.class));
        beanDefinition.setDefinition(function2);
        beanDefinition.setKind(kind);
        module.declareDefinition(beanDefinition, new Options(z, z2));
        return beanDefinition;
    }

    private final void updateOptions(@NotNull BeanDefinition<?> beanDefinition, Options options) {
        boolean z = true;
        beanDefinition.getOptions().setCreatedAtStart(options.isCreatedAtStart() || this.isCreatedAtStart);
        Options options2 = beanDefinition.getOptions();
        if (!options.getOverride() && !this.override) {
            z = false;
        }
        options2.setOverride(z);
    }

    public final <T> void declareDefinition(@NotNull BeanDefinition<T> definition, @NotNull Options options) {
        Intrinsics.checkParameterIsNotNull(definition, "definition");
        Intrinsics.checkParameterIsNotNull(options, "options");
        updateOptions(definition, options);
        this.definitions.add(definition);
    }

    public final void declareScope(@NotNull ScopeSet scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        this.scopes.add(scope);
    }

    @NotNull
    public final ArrayList<BeanDefinition<?>> getDefinitions$koin_core() {
        return this.definitions;
    }

    /* JADX INFO: renamed from: getOverride$koin_core, reason: from getter */
    public final boolean getOverride() {
        return this.override;
    }

    @NotNull
    public final ArrayList<ScopeSet> getScopes$koin_core() {
        return this.scopes;
    }

    /* JADX INFO: renamed from: isCreatedAtStart$koin_core, reason: from getter */
    public final boolean getIsCreatedAtStart() {
        return this.isCreatedAtStart;
    }

    @NotNull
    public final List<Module> plus(@NotNull Module module) {
        Intrinsics.checkParameterIsNotNull(module, "module");
        return CollectionsKt.listOf((Object[]) new Module[]{this, module});
    }

    public final void scope(@NotNull Qualifier scopeName, @NotNull Function1<? super ScopeSet, Unit> scopeSet) {
        Intrinsics.checkParameterIsNotNull(scopeName, "scopeName");
        Intrinsics.checkParameterIsNotNull(scopeSet, "scopeSet");
        ScopeSet scopeSet2 = new ScopeSet(scopeName);
        scopeSet.invoke(scopeSet2);
        declareScope(scopeSet2);
    }
}
