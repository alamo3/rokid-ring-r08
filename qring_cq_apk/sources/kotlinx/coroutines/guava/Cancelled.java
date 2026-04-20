package kotlinx.coroutines.guava;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/guava/Cancelled;", "", "Ljava/util/concurrent/CancellationException;", "exception", "<init>", "(Ljava/util/concurrent/CancellationException;)V", "a", "Ljava/util/concurrent/CancellationException;", "kotlinx-coroutines-guava"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class Cancelled {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CancellationException exception;

    public Cancelled(@NotNull CancellationException cancellationException) {
        this.exception = cancellationException;
    }
}
