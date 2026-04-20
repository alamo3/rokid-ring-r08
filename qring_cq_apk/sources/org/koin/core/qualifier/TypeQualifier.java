package org.koin.core.qualifier;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lorg/koin/core/qualifier/TypeQualifier;", "Lorg/koin/core/qualifier/Qualifier;", "Lkotlin/reflect/KClass;", "type", "<init>", "(Lkotlin/reflect/KClass;)V", "", "toString", "()Ljava/lang/String;", "component1", "()Lkotlin/reflect/KClass;", "copy", "(Lkotlin/reflect/KClass;)Lorg/koin/core/qualifier/TypeQualifier;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlin/reflect/KClass;", "getType", "koin-core"}, k = 1, mv = {1, 4, 0})
public final /* data */ class TypeQualifier implements Qualifier {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final KClass type;

    public TypeQualifier(@NotNull KClass<?> type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        this.type = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static /* synthetic */ TypeQualifier copy$default(TypeQualifier typeQualifier, KClass kClass, int i, Object obj) {
        if ((i & 1) != 0) {
            kClass = typeQualifier.type;
        }
        return typeQualifier.copy(kClass);
    }

    @NotNull
    public final KClass<?> component1() {
        return this.type;
    }

    @NotNull
    public final TypeQualifier copy(@NotNull KClass<?> type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return new TypeQualifier(type);
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof TypeQualifier) && Intrinsics.areEqual(this.type, ((TypeQualifier) other).type);
        }
        return true;
    }

    @NotNull
    public final KClass<?> getType() {
        return this.type;
    }

    public int hashCode() {
        KClass kClass = this.type;
        if (kClass != null) {
            return kClass.hashCode();
        }
        return 0;
    }

    @NotNull
    public String toString() {
        return KClassExtKt.getFullName(this.type);
    }
}
