package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/selects/SelectInstanceInternal;", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlinx/coroutines/Waiter;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SelectInstanceInternal<R> extends SelectInstance<R>, Waiter {
    @Override // kotlinx.coroutines.selects.SelectInstance
    /* synthetic */ void disposeOnCompletion(@NotNull DisposableHandle disposableHandle);

    @Override // kotlinx.coroutines.selects.SelectInstance
    @NotNull
    /* synthetic */ CoroutineContext getContext();

    /* synthetic */ void invokeOnCancellation(@NotNull Segment segment, int i);

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* synthetic */ void selectInRegistrationPhase(@Nullable Object obj);

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* synthetic */ boolean trySelect(@NotNull Object obj, @Nullable Object obj2);
}
