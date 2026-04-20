package kotlin.reflect;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004:\u0001\u0010J\u001d\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u000fR$\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X¦\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lkotlin/reflect/KMutableProperty1;", "T", "V", "Lkotlin/reflect/KProperty1;", "Lkotlin/reflect/KMutableProperty;", "setter", "Lkotlin/reflect/KMutableProperty1$Setter;", "getSetter$annotations", "()V", "getSetter", "()Lkotlin/reflect/KMutableProperty1$Setter;", "set", "", "receiver", "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Setter", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface KMutableProperty1<T, V> extends KProperty1<T, V>, KMutableProperty<V> {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getSetter$annotations() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/KMutableProperty1$Setter;", "T", "V", "Lkotlin/reflect/KMutableProperty$Setter;", "Lkotlin/Function2;", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Setter<T, V> extends KMutableProperty.Setter<V>, Function2<T, V, Unit> {
        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ Object call(@NotNull Object... objArr);

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ Object callBy(@NotNull Map map);

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable, kotlin.reflect.KAnnotatedElement
        @NotNull
        /* synthetic */ List getAnnotations();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction
        @NotNull
        /* synthetic */ String getName();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        @NotNull
        /* synthetic */ List getParameters();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KProperty.Accessor
        @NotNull
        /* synthetic */ KProperty getProperty();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        @NotNull
        /* synthetic */ KType getReturnType();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        @NotNull
        /* synthetic */ List getTypeParameters();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        @Nullable
        /* synthetic */ KVisibility getVisibility();

        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Unit invoke(Object obj, Object obj2);

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ boolean isAbstract();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction
        /* synthetic */ boolean isExternal();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ boolean isFinal();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction
        /* synthetic */ boolean isInfix();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction
        /* synthetic */ boolean isInline();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ boolean isOpen();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction
        /* synthetic */ boolean isOperator();

        @Override // kotlin.reflect.KMutableProperty.Setter, kotlin.reflect.KFunction, kotlin.reflect.KCallable
        /* synthetic */ boolean isSuspend();
    }

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ Object call(@NotNull Object... objArr);

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ Object callBy(@NotNull Map map);

    @Override // kotlin.reflect.KProperty1
    /* synthetic */ Object get(Object obj);

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable, kotlin.reflect.KAnnotatedElement
    @NotNull
    /* synthetic */ List getAnnotations();

    @Override // kotlin.reflect.KProperty1
    @SinceKotlin(version = "1.1")
    @Nullable
    /* synthetic */ Object getDelegate(Object obj);

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    @NotNull
    /* synthetic */ KProperty.Getter getGetter();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    @NotNull
    /* synthetic */ KProperty1.Getter getGetter();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable, kotlin.reflect.KFunction
    @NotNull
    /* synthetic */ String getName();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ List getParameters();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ KType getReturnType();

    @Override // kotlin.reflect.KMutableProperty
    @NotNull
    /* synthetic */ KMutableProperty.Setter getSetter();

    @Override // kotlin.reflect.KMutableProperty
    @NotNull
    Setter<T, V> getSetter();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ List getTypeParameters();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @Nullable
    /* synthetic */ KVisibility getVisibility();

    @Override // kotlin.reflect.KProperty1, kotlin.jvm.functions.Function1
    /* synthetic */ Object invoke(Object obj);

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isAbstract();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty
    /* synthetic */ boolean isConst();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isFinal();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty
    /* synthetic */ boolean isLateinit();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isOpen();

    @Override // kotlin.reflect.KProperty1, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isSuspend();

    void set(T receiver, V value);
}
