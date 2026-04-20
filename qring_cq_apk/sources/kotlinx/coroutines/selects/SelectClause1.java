package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/selects/SelectClause1;", "Q", "Lkotlinx/coroutines/selects/SelectClause;", "Lkotlinx/coroutines/selects/SelectClause1Impl;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SelectClause1<Q> extends SelectClause {
    @Override // kotlinx.coroutines.selects.SelectClause
    @NotNull
    /* synthetic */ Object getClauseObject();

    @Override // kotlinx.coroutines.selects.SelectClause
    @Nullable
    /* synthetic */ Function3 getOnCancellationConstructor();

    @Override // kotlinx.coroutines.selects.SelectClause
    @NotNull
    /* synthetic */ Function3 getProcessResFunc();

    @Override // kotlinx.coroutines.selects.SelectClause
    @NotNull
    /* synthetic */ Function3 getRegFunc();
}
