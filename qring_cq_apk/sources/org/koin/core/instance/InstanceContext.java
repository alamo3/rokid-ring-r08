package org.koin.core.instance;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.Koin;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.parameter.DefinitionParametersKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lorg/koin/core/instance/InstanceContext;", "", "Lorg/koin/core/Koin;", "koin", "Lorg/koin/core/scope/Scope;", "scope", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "_parameters", "<init>", "(Lorg/koin/core/Koin;Lorg/koin/core/scope/Scope;Lkotlin/jvm/functions/Function0;)V", "a", "Lorg/koin/core/parameter/DefinitionParameters;", "getParameters", "()Lorg/koin/core/parameter/DefinitionParameters;", "parameters", "b", "Lorg/koin/core/Koin;", "getKoin", "()Lorg/koin/core/Koin;", "c", "Lorg/koin/core/scope/Scope;", "getScope", "()Lorg/koin/core/scope/Scope;", "d", "Lkotlin/jvm/functions/Function0;", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class InstanceContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DefinitionParameters parameters;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Koin koin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Scope scope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function0 _parameters;

    public InstanceContext() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final Koin getKoin() {
        return this.koin;
    }

    @NotNull
    public final DefinitionParameters getParameters() {
        return this.parameters;
    }

    @Nullable
    public final Scope getScope() {
        return this.scope;
    }

    public InstanceContext(@Nullable Koin koin, @Nullable Scope scope, @Nullable Function0<DefinitionParameters> function0) {
        DefinitionParameters definitionParametersInvoke;
        this.koin = koin;
        this.scope = scope;
        this._parameters = function0;
        this.parameters = (function0 == null || (definitionParametersInvoke = function0.invoke()) == null) ? DefinitionParametersKt.emptyParametersHolder() : definitionParametersInvoke;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InstanceContext(Koin koin, Scope scope, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        koin = (i & 1) != 0 ? null : koin;
        this(koin, (i & 2) != 0 ? koin != null ? koin.getRootScope() : null : scope, (i & 4) != 0 ? null : function0);
    }
}
