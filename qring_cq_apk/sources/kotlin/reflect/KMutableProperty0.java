package kotlin.reflect;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u000eJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0002\u0010\rR\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X¦\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lkotlin/reflect/KMutableProperty0;", "V", "Lkotlin/reflect/KProperty0;", "Lkotlin/reflect/KMutableProperty;", "setter", "Lkotlin/reflect/KMutableProperty0$Setter;", "getSetter$annotations", "()V", "getSetter", "()Lkotlin/reflect/KMutableProperty0$Setter;", "set", "", "value", "(Ljava/lang/Object;)V", "Setter", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface KMutableProperty0<V> extends KProperty0<V>, KMutableProperty<V> {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getSetter$annotations() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0005"}, d2 = {"Lkotlin/reflect/KMutableProperty0$Setter;", "V", "Lkotlin/reflect/KMutableProperty$Setter;", "Lkotlin/Function1;", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Setter<V> extends KMutableProperty.Setter<V>, Function1<V, Unit> {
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

        @Override // kotlin.jvm.functions.Function1
        /* synthetic */ Unit invoke(Object obj);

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

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ Object call(@NotNull Object... objArr);

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ Object callBy(@NotNull Map map);

    @Override // kotlin.reflect.KProperty0
    /* synthetic */ Object get();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable, kotlin.reflect.KAnnotatedElement
    @NotNull
    /* synthetic */ List getAnnotations();

    @Override // kotlin.reflect.KProperty0
    @SinceKotlin(version = "1.1")
    @Nullable
    /* synthetic */ Object getDelegate();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    @NotNull
    /* synthetic */ KProperty.Getter getGetter();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    @NotNull
    /* synthetic */ KProperty0.Getter getGetter();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable, kotlin.reflect.KFunction
    @NotNull
    /* synthetic */ String getName();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ List getParameters();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ KType getReturnType();

    @Override // kotlin.reflect.KMutableProperty
    @NotNull
    /* synthetic */ KMutableProperty.Setter getSetter();

    @Override // kotlin.reflect.KMutableProperty
    @NotNull
    Setter<V> getSetter();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @NotNull
    /* synthetic */ List getTypeParameters();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    @Nullable
    /* synthetic */ KVisibility getVisibility();

    @Override // kotlin.reflect.KProperty0, kotlin.jvm.functions.Function0
    /* synthetic */ Object invoke();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isAbstract();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty
    /* synthetic */ boolean isConst();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isFinal();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty
    /* synthetic */ boolean isLateinit();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isOpen();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ boolean isSuspend();

    void set(V value);
}
