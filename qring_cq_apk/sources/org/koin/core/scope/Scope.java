package org.koin.core.scope;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.DefinitionFactory;
import org.koin.core.definition.Kind;
import org.koin.core.error.MissingPropertyException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.instance.DefinitionInstance;
import org.koin.core.instance.InstanceContext;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.BeanRegistry;
import org.koin.core.time.MeasureKt;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJB\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0006\b\u0000\u0010\u000b\u0018\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\n\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0012\"\u0006\b\u0000\u0010\u000b\u0018\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\n\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0014J<\u0010\u0016\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u000b\u0018\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\n\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0087\b¢\u0006\u0004\b\u0016\u0010\u0017J>\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u000b\u0018\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\n\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0087\b¢\u0006\u0004\b\u0018\u0010\u0017JA\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJB\u0010$\u001a\u00020#\"\u0006\b\u0000\u0010\u000b\u0018\u00012\u0006\u0010 \u001a\u00028\u00002\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0014\b\u0002\u0010\"\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0018\u00010!H\u0086\b¢\u0006\u0004\b$\u0010%J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000!\"\u0006\b\u0000\u0010\u000b\u0018\u0001H\u0086\b¢\u0006\u0004\b&\u0010'J8\u0010*\u001a\u00028\u0000\"\u0006\b\u0000\u0010(\u0018\u0001\"\u0006\b\u0001\u0010)\u0018\u00012\u0016\b\n\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0086\b¢\u0006\u0004\b*\u0010+J?\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010¢\u0006\u0004\b\u0016\u0010,JE\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030-2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0007¢\u0006\u0004\b\u0016\u0010.J\u000f\u00101\u001a\u00020#H\u0000¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u00020\u00002\n\u00104\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020#2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J%\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000!\"\u0004\b\u0000\u0010\u000b2\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019¢\u0006\u0004\b&\u0010;JA\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010(2\n\u0010<\u001a\u0006\u0012\u0002\b\u00030\u00192\n\u0010=\u001a\u0006\u0012\u0002\b\u00030\u00192\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010¢\u0006\u0004\b*\u0010>J#\u0010A\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00028\u0000¢\u0006\u0004\bA\u0010BJ\u001d\u0010C\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010?\u001a\u00020\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010A\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010?\u001a\u00020\u0002¢\u0006\u0004\bA\u0010DJ\u000f\u0010F\u001a\u00020#H\u0000¢\u0006\u0004\bE\u00100J\r\u0010G\u001a\u00020#¢\u0006\u0004\bG\u00100J\u000f\u0010H\u001a\u00020\u0002H\u0016¢\u0006\u0004\bH\u0010IJ\u0014\u0010J\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\bJ\u0010IJ\u0010\u0010K\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0010\u0010N\u001a\u00020\u0007HÀ\u0003¢\u0006\u0004\bM\u00103J2\u0010O\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\bO\u0010PJ\u0010\u0010R\u001a\u00020QHÖ\u0001¢\u0006\u0004\bR\u0010SJ\u001a\u0010U\u001a\u00020\u00052\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bU\u0010VR\u0017\u0010\\\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010i\u001a\u0012\u0012\u0004\u0012\u0002070ej\b\u0012\u0004\u0012\u000207`f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010IR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\b\u0006\u0010LR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u00103¨\u0006r"}, d2 = {"Lorg/koin/core/scope/Scope;", "", "", "Lorg/koin/core/scope/ScopeID;", "id", "", "isRoot", "Lorg/koin/core/Koin;", "_koin", "<init>", "(Ljava/lang/String;ZLorg/koin/core/Koin;)V", "T", "Lorg/koin/core/qualifier/Qualifier;", "qualifier", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "Lkotlin/Lazy;", "inject", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "injectOrNull", "get", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getOrNull", "Lkotlin/reflect/KClass;", "clazz", "resolveInstance", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lorg/koin/core/definition/BeanDefinition;", "findDefinition", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;)Lorg/koin/core/definition/BeanDefinition;", "instance", "", "secondaryTypes", "", "declare", "(Ljava/lang/Object;Lorg/koin/core/qualifier/Qualifier;Ljava/util/List;)V", "getAll", "()Ljava/util/List;", "S", "P", "bind", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/lang/Class;", "(Ljava/lang/Class;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "createEagerInstances$koin_core", "()V", "createEagerInstances", "getKoin", "()Lorg/koin/core/Koin;", "scopeID", "getScope", "(Ljava/lang/String;)Lorg/koin/core/scope/Scope;", "Lorg/koin/core/scope/ScopeCallback;", "callback", "registerCallback", "(Lorg/koin/core/scope/ScopeCallback;)V", "(Lkotlin/reflect/KClass;)Ljava/util/List;", "primaryType", "secondaryType", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "key", "defaultValue", "getProperty", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getPropertyOrNull", "(Ljava/lang/String;)Ljava/lang/Object;", "declareDefinitionsFromScopeSet$koin_core", "declareDefinitionsFromScopeSet", "close", "toString", "()Ljava/lang/String;", "component1", "component2", "()Z", "component3$koin_core", "component3", "copy", "(Ljava/lang/String;ZLorg/koin/core/Koin;)Lorg/koin/core/scope/Scope;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lorg/koin/core/registry/BeanRegistry;", "a", "Lorg/koin/core/registry/BeanRegistry;", "getBeanRegistry", "()Lorg/koin/core/registry/BeanRegistry;", "beanRegistry", "Lorg/koin/core/scope/ScopeDefinition;", "b", "Lorg/koin/core/scope/ScopeDefinition;", "getScopeDefinition", "()Lorg/koin/core/scope/ScopeDefinition;", "setScopeDefinition", "(Lorg/koin/core/scope/ScopeDefinition;)V", "scopeDefinition", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "callbacks", "d", "Ljava/lang/String;", "getId", "e", "Z", "f", "Lorg/koin/core/Koin;", "get_koin$koin_core", "koin-core"}, k = 1, mv = {1, 4, 0})
public final /* data */ class Scope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BeanRegistry beanRegistry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ScopeDefinition scopeDefinition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ArrayList callbacks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String id;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean isRoot;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Koin _koin;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: org.koin.core.scope.Scope$inject$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    public static final class AnonymousClass1<T> extends Lambda implements Function0<T> {
        final /* synthetic */ Function0 $parameters;
        final /* synthetic */ Qualifier $qualifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Qualifier qualifier, Function0 function0) {
            super(0);
            this.$qualifier = qualifier;
            this.$parameters = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            Scope scope = Scope.this;
            Qualifier qualifier = this.$qualifier;
            Function0<DefinitionParameters> function0 = this.$parameters;
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) scope.get(Reflection.getOrCreateKotlinClass(Object.class), qualifier, function0);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: org.koin.core.scope.Scope$injectOrNull$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    public static final class C12351<T> extends Lambda implements Function0<T> {
        final /* synthetic */ Function0 $parameters;
        final /* synthetic */ Qualifier $qualifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12351(Qualifier qualifier, Function0 function0) {
            super(0);
            this.$qualifier = qualifier;
            this.$parameters = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final T invoke() {
            Scope scope = Scope.this;
            Qualifier qualifier = this.$qualifier;
            Function0<DefinitionParameters> function0 = this.$parameters;
            try {
                Intrinsics.reifiedOperationMarker(4, "T");
                return (T) scope.get(Reflection.getOrCreateKotlinClass(Object.class), qualifier, function0);
            } catch (Exception unused) {
                Logger logger = KoinApplication.INSTANCE.getLogger();
                StringBuilder sb = new StringBuilder();
                sb.append("Can't get instance for ");
                Intrinsics.reifiedOperationMarker(4, "T");
                sb.append(KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Object.class)));
                logger.error(sb.toString());
                return null;
            }
        }
    }

    public Scope(@NotNull String id, boolean z, @NotNull Koin _koin) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(_koin, "_koin");
        this.id = id;
        this.isRoot = z;
        this._koin = _koin;
        this.beanRegistry = new BeanRegistry();
        this.callbacks = new ArrayList();
    }

    private final <S, P> S bind(Function0<DefinitionParameters> parameters) {
        Intrinsics.reifiedOperationMarker(4, "S");
        KClass<?> orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(4, "P");
        return (S) bind(Reflection.getOrCreateKotlinClass(Object.class), orCreateKotlinClass, parameters);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object bind$default(Scope scope, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        Intrinsics.reifiedOperationMarker(4, "S");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        Intrinsics.reifiedOperationMarker(4, "P");
        return scope.bind(Reflection.getOrCreateKotlinClass(Object.class), orCreateKotlinClass, function0);
    }

    @NotNull
    public static /* synthetic */ Scope copy$default(Scope scope, String str, boolean z, Koin koin, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scope.id;
        }
        if ((i & 2) != 0) {
            z = scope.isRoot;
        }
        if ((i & 4) != 0) {
            koin = scope._koin;
        }
        return scope.copy(str, z, koin);
    }

    private final <T> void declare(T instance, Qualifier qualifier, List<? extends KClass<?>> secondaryTypes) {
        BeanDefinition<?> beanDefinition;
        if (isRoot()) {
            DefinitionFactory definitionFactory = DefinitionFactory.a;
            Scope$declare$definition$1 scope$declare$definition$1 = new Scope$declare$definition$1(instance);
            Kind kind = Kind.Single;
            Intrinsics.reifiedOperationMarker(4, "T");
            beanDefinition = new BeanDefinition<>(qualifier, null, Reflection.getOrCreateKotlinClass(Object.class));
            beanDefinition.setDefinition(scope$declare$definition$1);
            beanDefinition.setKind(kind);
        } else {
            DefinitionFactory definitionFactory2 = DefinitionFactory.a;
            ScopeDefinition scopeDefinition = getScopeDefinition();
            Qualifier qualifier2 = scopeDefinition != null ? scopeDefinition.getQualifier() : null;
            Scope$declare$definition$2 scope$declare$definition$2 = new Scope$declare$definition$2(instance);
            Kind kind2 = Kind.Scoped;
            Intrinsics.reifiedOperationMarker(4, "T");
            beanDefinition = new BeanDefinition<>(qualifier, qualifier2, Reflection.getOrCreateKotlinClass(Object.class));
            beanDefinition.setDefinition(scope$declare$definition$2);
            beanDefinition.setKind(kind2);
        }
        if (secondaryTypes != null) {
            beanDefinition.getSecondaryTypes().addAll(secondaryTypes);
        }
        getBeanRegistry().saveDefinition(beanDefinition);
    }

    public static /* synthetic */ void declare$default(Scope scope, Object obj, Qualifier qualifier, List list, int i, Object obj2) {
        BeanDefinition<?> beanDefinition;
        if ((i & 2) != 0) {
            qualifier = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        if (scope.isRoot()) {
            DefinitionFactory definitionFactory = DefinitionFactory.a;
            Scope$declare$definition$1 scope$declare$definition$1 = new Scope$declare$definition$1(obj);
            Kind kind = Kind.Single;
            Intrinsics.reifiedOperationMarker(4, "T");
            beanDefinition = new BeanDefinition<>(qualifier, null, Reflection.getOrCreateKotlinClass(Object.class));
            beanDefinition.setDefinition(scope$declare$definition$1);
            beanDefinition.setKind(kind);
        } else {
            DefinitionFactory definitionFactory2 = DefinitionFactory.a;
            ScopeDefinition scopeDefinition = scope.getScopeDefinition();
            Qualifier qualifier2 = scopeDefinition != null ? scopeDefinition.getQualifier() : null;
            Scope$declare$definition$2 scope$declare$definition$2 = new Scope$declare$definition$2(obj);
            Kind kind2 = Kind.Scoped;
            Intrinsics.reifiedOperationMarker(4, "T");
            beanDefinition = new BeanDefinition<>(qualifier, qualifier2, Reflection.getOrCreateKotlinClass(Object.class));
            beanDefinition.setDefinition(scope$declare$definition$2);
            beanDefinition.setKind(kind2);
        }
        if (list != null) {
            beanDefinition.getSecondaryTypes().addAll(list);
        }
        scope.getBeanRegistry().saveDefinition(beanDefinition);
    }

    private final BeanDefinition<?> findDefinition(Qualifier qualifier, KClass<?> clazz) throws NoBeanDefFoundException {
        BeanDefinition<?> beanDefinitionFindDefinition = this.beanRegistry.findDefinition(qualifier, clazz);
        if (beanDefinitionFindDefinition != null) {
            return beanDefinitionFindDefinition;
        }
        if (!this.isRoot) {
            return this._koin.getRootScope().findDefinition(qualifier, clazz);
        }
        throw new NoBeanDefFoundException("No definition found for '" + KClassExtKt.getFullName(clazz) + "' has been found. Check your module definitions.");
    }

    @JvmOverloads
    private final <T> T get() {
        return (T) get$default(this, null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public static /* synthetic */ Object get$default(Scope scope, Class cls, Qualifier qualifier, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            qualifier = null;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        return scope.get((Class<?>) cls, qualifier, (Function0<DefinitionParameters>) function0);
    }

    private final <T> List<T> getAll() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return getAll(Reflection.getOrCreateKotlinClass(Object.class));
    }

    @JvmOverloads
    private final <T> T getOrNull() {
        return (T) getOrNull$default(this, null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public static /* synthetic */ Object getOrNull$default(Scope scope, Qualifier qualifier, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        try {
            Intrinsics.reifiedOperationMarker(4, "T");
            return scope.get((KClass<?>) Reflection.getOrCreateKotlinClass(Object.class), qualifier, (Function0<DefinitionParameters>) function0);
        } catch (Exception unused) {
            Logger logger = KoinApplication.INSTANCE.getLogger();
            StringBuilder sb = new StringBuilder();
            sb.append("Can't get instance for ");
            Intrinsics.reifiedOperationMarker(4, "T");
            sb.append(KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Object.class)));
            logger.error(sb.toString());
            return null;
        }
    }

    @JvmOverloads
    private final <T> Lazy<T> inject() {
        return inject$default(this, null, null, 3, null);
    }

    @JvmOverloads
    public static /* synthetic */ Lazy inject$default(Scope scope, Qualifier qualifier, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        Intrinsics.needClassReification();
        return LazyKt.lazy(scope.new AnonymousClass1(qualifier, function0));
    }

    @JvmOverloads
    private final <T> Lazy<T> injectOrNull() {
        return injectOrNull$default(this, null, null, 3, null);
    }

    @JvmOverloads
    public static /* synthetic */ Lazy injectOrNull$default(Scope scope, Qualifier qualifier, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        Intrinsics.needClassReification();
        return LazyKt.lazy(scope.new C12351(qualifier, function0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> T resolveInstance(Qualifier qualifier, KClass<?> clazz, Function0<DefinitionParameters> parameters) {
        return (T) findDefinition(qualifier, clazz).resolveInstance(new InstanceContext(this._koin, this, parameters));
    }

    public final void close() {
        synchronized (this) {
            try {
                KoinApplication.Companion companion = KoinApplication.INSTANCE;
                if (companion.getLogger().isAt(Level.DEBUG)) {
                    companion.getLogger().info("closing scope:'" + this.id + '\'');
                }
                Iterator it = this.callbacks.iterator();
                while (it.hasNext()) {
                    ((ScopeCallback) it.next()).onScopeClose(this);
                }
                this.callbacks.clear();
                ScopeDefinition scopeDefinition = this.scopeDefinition;
                if (scopeDefinition != null) {
                    scopeDefinition.release$koin_core(this);
                }
                this.beanRegistry.close();
                this._koin.deleteScope(this.id);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRoot() {
        return this.isRoot;
    }

    @NotNull
    /* JADX INFO: renamed from: component3$koin_core, reason: from getter */
    public final Koin get_koin() {
        return this._koin;
    }

    @NotNull
    public final Scope copy(@NotNull String id, boolean isRoot, @NotNull Koin _koin) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(_koin, "_koin");
        return new Scope(id, isRoot, _koin);
    }

    public final void createEagerInstances$koin_core() {
        if (this.isRoot) {
            Set<BeanDefinition<?>> setFindAllCreatedAtStartDefinition$koin_core = this.beanRegistry.findAllCreatedAtStartDefinition$koin_core();
            if (setFindAllCreatedAtStartDefinition$koin_core.isEmpty()) {
                return;
            }
            Iterator<T> it = setFindAllCreatedAtStartDefinition$koin_core.iterator();
            while (it.hasNext()) {
                ((BeanDefinition) it.next()).resolveInstance(new InstanceContext(this._koin, this, null, 4, null));
            }
        }
    }

    public final void declareDefinitionsFromScopeSet$koin_core() {
        HashSet<BeanDefinition<?>> definitions;
        ScopeDefinition scopeDefinition = this.scopeDefinition;
        if (scopeDefinition == null || (definitions = scopeDefinition.getDefinitions()) == null) {
            return;
        }
        for (BeanDefinition<?> beanDefinition : definitions) {
            this.beanRegistry.saveDefinition(beanDefinition);
            beanDefinition.createInstanceHolder();
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Scope)) {
            return false;
        }
        Scope scope = (Scope) other;
        return Intrinsics.areEqual(this.id, scope.id) && this.isRoot == scope.isRoot && Intrinsics.areEqual(this._koin, scope._koin);
    }

    @NotNull
    public final BeanRegistry getBeanRegistry() {
        return this.beanRegistry;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Koin getKoin() {
        return this._koin;
    }

    public final <T> T getProperty(@NotNull String key, T defaultValue) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return (T) this._koin.getProperty(key, defaultValue);
    }

    @Nullable
    public final <T> T getPropertyOrNull(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return (T) this._koin.getProperty(key);
    }

    @NotNull
    public final Scope getScope(@NotNull String scopeID) {
        Intrinsics.checkParameterIsNotNull(scopeID, "scopeID");
        return getKoin().getScope(scopeID);
    }

    @Nullable
    public final ScopeDefinition getScopeDefinition() {
        return this.scopeDefinition;
    }

    @NotNull
    public final Koin get_koin$koin_core() {
        return this._koin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.isRoot;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode + r2) * 31;
        Koin koin = this._koin;
        return i + (koin != null ? koin.hashCode() : 0);
    }

    public final boolean isRoot() {
        return this.isRoot;
    }

    public final void registerCallback(@NotNull ScopeCallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.callbacks.add(callback);
    }

    public final void setScopeDefinition(@Nullable ScopeDefinition scopeDefinition) {
        this.scopeDefinition = scopeDefinition;
    }

    @NotNull
    public String toString() {
        ScopeDefinition scopeDefinition = this.scopeDefinition;
        StringBuilder sb = new StringBuilder();
        sb.append(",set:'");
        sb.append(scopeDefinition != null ? scopeDefinition.getQualifier() : null);
        sb.append('\'');
        return "Scope[id:'" + this.id + '\'' + sb.toString() + ']';
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public static /* synthetic */ Object get$default(Scope scope, Qualifier qualifier, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            qualifier = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        return scope.get((KClass<?>) Reflection.getOrCreateKotlinClass(Object.class), qualifier, (Function0<DefinitionParameters>) function0);
    }

    @JvmOverloads
    private final <T> T getOrNull(Qualifier qualifier) {
        return (T) getOrNull$default(this, qualifier, null, 2, null);
    }

    @JvmOverloads
    private final <T> Lazy<T> inject(Qualifier qualifier) {
        return inject$default(this, qualifier, null, 2, null);
    }

    @JvmOverloads
    private final <T> Lazy<T> injectOrNull(Qualifier qualifier) {
        return injectOrNull$default(this, qualifier, null, 2, null);
    }

    @JvmOverloads
    public final <T> T get(@NotNull Class<?> cls) {
        return (T) get$default(this, cls, null, null, 6, null);
    }

    @NotNull
    public final <T> List<T> getAll(@NotNull KClass<?> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        List<BeanDefinition<?>> definitionsForClass = this.beanRegistry.getDefinitionsForClass(clazz);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(definitionsForClass, 10));
        Iterator<T> it = definitionsForClass.iterator();
        while (it.hasNext()) {
            DefinitionInstance<T> beanDefinition = ((BeanDefinition) it.next()).getInstance();
            if (beanDefinition == null) {
                Intrinsics.throwNpe();
            }
            arrayList.add(beanDefinition.get(new InstanceContext(this._koin, this, null, 4, null)));
        }
        return arrayList;
    }

    public final <T> T getProperty(@NotNull String key) throws MissingPropertyException {
        Intrinsics.checkParameterIsNotNull(key, "key");
        T t = (T) this._koin.getProperty(key);
        if (t != null) {
            return t;
        }
        throw new MissingPropertyException("Property '" + key + "' not found");
    }

    @JvmOverloads
    private final <T> T getOrNull(Qualifier qualifier, Function0<DefinitionParameters> parameters) {
        try {
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) get(Reflection.getOrCreateKotlinClass(Object.class), qualifier, parameters);
        } catch (Exception unused) {
            Logger logger = KoinApplication.INSTANCE.getLogger();
            StringBuilder sb = new StringBuilder();
            sb.append("Can't get instance for ");
            Intrinsics.reifiedOperationMarker(4, "T");
            sb.append(KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass(Object.class)));
            logger.error(sb.toString());
            return null;
        }
    }

    @JvmOverloads
    private final <T> Lazy<T> inject(Qualifier qualifier, Function0<DefinitionParameters> parameters) {
        Intrinsics.needClassReification();
        return LazyKt.lazy(new AnonymousClass1(qualifier, parameters));
    }

    @JvmOverloads
    private final <T> Lazy<T> injectOrNull(Qualifier qualifier, Function0<DefinitionParameters> parameters) {
        Intrinsics.needClassReification();
        return LazyKt.lazy(new C12351(qualifier, parameters));
    }

    @JvmOverloads
    public final <T> T get(@NotNull Class<?> cls, @Nullable Qualifier qualifier) {
        return (T) get$default(this, cls, qualifier, null, 4, null);
    }

    public /* synthetic */ Scope(String str, boolean z, Koin koin, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, koin);
    }

    @JvmOverloads
    private final <T> T get(Qualifier qualifier) {
        return (T) get$default(this, qualifier, null, 2, null);
    }

    public final <S> S bind(@NotNull KClass<?> primaryType, @NotNull KClass<?> secondaryType, @Nullable Function0<DefinitionParameters> parameters) {
        Intrinsics.checkParameterIsNotNull(primaryType, "primaryType");
        Intrinsics.checkParameterIsNotNull(secondaryType, "secondaryType");
        Iterator<T> it = this.beanRegistry.getAllDefinitions().iterator();
        while (it.hasNext()) {
            BeanDefinition beanDefinition = (BeanDefinition) it.next();
            if (Intrinsics.areEqual(beanDefinition.getPrimaryType(), primaryType) && beanDefinition.getSecondaryTypes().contains(secondaryType)) {
                DefinitionInstance beanDefinition2 = beanDefinition.getInstance();
                if (beanDefinition2 == null) {
                    Intrinsics.throwNpe();
                }
                return (S) beanDefinition2.get(new InstanceContext(getKoin(), this, parameters));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @JvmOverloads
    private final <T> T get(Qualifier qualifier, Function0<DefinitionParameters> parameters) {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) get(Reflection.getOrCreateKotlinClass(Object.class), qualifier, parameters);
    }

    public final <T> T get(@NotNull final KClass<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<DefinitionParameters> parameters) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        synchronized (this) {
            KoinApplication.Companion companion = KoinApplication.INSTANCE;
            if (companion.getLogger().isAt(Level.DEBUG)) {
                companion.getLogger().debug("+- get '" + KClassExtKt.getFullName(clazz) + '\'');
                Pair pairMeasureDuration = MeasureKt.measureDuration(new Function0<T>() { // from class: org.koin.core.scope.Scope$get$$inlined$synchronized$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final T invoke() {
                        return (T) this.this$0.resolveInstance(qualifier, clazz, parameters);
                    }
                });
                T t = (T) pairMeasureDuration.component1();
                double dDoubleValue = ((Number) pairMeasureDuration.component2()).doubleValue();
                companion.getLogger().debug("+- got '" + KClassExtKt.getFullName(clazz) + "' in " + dDoubleValue + " ms");
                return t;
            }
            return (T) resolveInstance(qualifier, clazz, parameters);
        }
    }

    @JvmOverloads
    public final <T> T get(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<DefinitionParameters> parameters) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        synchronized (this) {
            final KClass<?> kotlinClass = JvmClassMappingKt.getKotlinClass(clazz);
            KoinApplication.Companion companion = KoinApplication.INSTANCE;
            if (companion.getLogger().isAt(Level.DEBUG)) {
                companion.getLogger().debug("+- get '" + KClassExtKt.getFullName(kotlinClass) + '\'');
                Pair pairMeasureDuration = MeasureKt.measureDuration(new Function0<T>() { // from class: org.koin.core.scope.Scope$get$$inlined$synchronized$lambda$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final T invoke() {
                        return (T) this.resolveInstance(qualifier, kotlinClass, parameters);
                    }
                });
                T t = (T) pairMeasureDuration.component1();
                double dDoubleValue = ((Number) pairMeasureDuration.component2()).doubleValue();
                companion.getLogger().debug("+- got '" + KClassExtKt.getFullName(kotlinClass) + "' in " + dDoubleValue + " ms");
                return t;
            }
            return (T) resolveInstance(qualifier, kotlinClass, parameters);
        }
    }
}
