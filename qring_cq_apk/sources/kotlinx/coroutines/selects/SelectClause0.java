package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/selects/SelectClause0;", "Lkotlinx/coroutines/selects/SelectClause;", "Lkotlinx/coroutines/selects/SelectClause0Impl;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SelectClause0 extends SelectClause {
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
