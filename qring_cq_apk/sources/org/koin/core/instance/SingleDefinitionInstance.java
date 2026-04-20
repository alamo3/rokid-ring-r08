package org.koin.core.instance;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lorg/koin/core/instance/SingleDefinitionInstance;", "T", "Lorg/koin/core/instance/DefinitionInstance;", "Lorg/koin/core/definition/BeanDefinition;", "beanDefinition", "<init>", "(Lorg/koin/core/definition/BeanDefinition;)V", "Lorg/koin/core/instance/InstanceContext;", "context", "", "isCreated", "(Lorg/koin/core/instance/InstanceContext;)Z", "", "release", "(Lorg/koin/core/instance/InstanceContext;)V", "close", "()V", "get", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "c", "Ljava/lang/Object;", "value", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class SingleDefinitionInstance<T> extends DefinitionInstance<T> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Object value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDefinitionInstance(@NotNull BeanDefinition<T> beanDefinition) {
        super(beanDefinition);
        Intrinsics.checkParameterIsNotNull(beanDefinition, "beanDefinition");
    }

    @Override // org.koin.core.instance.DefinitionInstance
    public void close() {
        Function1<T, Unit> onClose = getBeanDefinition().getOnClose();
        if (onClose != null) {
        }
        this.value = null;
    }

    @Override // org.koin.core.instance.DefinitionInstance
    public <T> T get(@NotNull InstanceContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (this.value == null) {
            this.value = create(context);
        }
        T t = (T) this.value;
        if (t == null) {
            t = null;
        }
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Single instance created couldn't return value");
    }

    @Override // org.koin.core.instance.DefinitionInstance
    public boolean isCreated(@NotNull InstanceContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return this.value != null;
    }

    @Override // org.koin.core.instance.DefinitionInstance
    public void release(@NotNull InstanceContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
    }
}
