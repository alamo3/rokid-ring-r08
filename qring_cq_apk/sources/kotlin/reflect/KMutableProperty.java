package kotlin.reflect;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0007R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkotlin/reflect/KMutableProperty;", "V", "Lkotlin/reflect/KProperty;", "setter", "Lkotlin/reflect/KMutableProperty$Setter;", "getSetter", "()Lkotlin/reflect/KMutableProperty$Setter;", "Setter", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface KMutableProperty<V> extends KProperty<V> {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, d2 = {"Lkotlin/reflect/KMutableProperty$Setter;", "V", "Lkotlin/reflect/KProperty$Accessor;", "Lkotlin/reflect/KFunction;", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Setter<V> extends KProperty.Accessor<V>, KFunction<Unit> {
        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ Object call(@NotNull Object... objArr);

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ Object callBy(@NotNull Map map);

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable, kotlin.reflect.KAnnotatedElement
        @NotNull
        /* synthetic */ List getAnnotations();

        @Override // kotlin.reflect.KFunction
        @NotNull
        /* synthetic */ String getName();

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        @NotNull
        /* synthetic */ List getParameters();

        @Override // kotlin.reflect.KProperty.Accessor
        @NotNull
        /* synthetic */ KProperty getProperty();

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        @NotNull
        /* synthetic */ KType getReturnType();

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        @NotNull
        /* synthetic */ List getTypeParameters();

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        @Nullable
        /* synthetic */ KVisibility getVisibility();

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ boolean isAbstract();

        @Override // kotlin.reflect.KFunction
        /* synthetic */ boolean isExternal();

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ boolean isFinal();

        @Override // kotlin.reflect.KFunction
        /* synthetic */ boolean isInfix();

        @Override // kotlin.reflect.KFunction
        /* synthetic */ boolean isInline();

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ boolean isOpen();

        @Override // kotlin.reflect.KFunction
        /* synthetic */ boolean isOperator();

        @Override // kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ boolean isSuspend();
    }

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ Object call(@NotNull Object... objArr);

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ Object callBy(@NotNull Map map);

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable, kotlin.reflect.KAnnotatedElement
    @NotNull
    /* synthetic */ List getAnnotations();

    @Override // 
    @NotNull
    /* synthetic */ KProperty.Getter getGetter();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable, kotlin.reflect.KFunction
    @NotNull
    /* synthetic */ String getName();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ List getParameters();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ KType getReturnType();

    @NotNull
    Setter<V> getSetter();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ List getTypeParameters();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @Nullable
    /* synthetic */ KVisibility getVisibility();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isAbstract();

    @Override // kotlin.reflect.KProperty
    /* synthetic */ boolean isConst();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isFinal();

    @Override // kotlin.reflect.KProperty
    /* synthetic */ boolean isLateinit();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isOpen();

    @Override // kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isSuspend();
}
