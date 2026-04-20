package androidx.health.platform.client.impl.error;

import android.os.RemoteException;
import androidx.health.platform.client.error.ErrorCode;
import androidx.health.platform.client.error.ErrorStatus;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\".\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/health/platform/client/error/ErrorStatus;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "toException", "(Landroidx/health/platform/client/error/ErrorStatus;)Ljava/lang/Exception;", "", "", "Lkotlin/reflect/KClass;", "a", "Ljava/util/Map;", "getErrorCodeExceptionMap", "()Ljava/util/Map;", "errorCodeExceptionMap", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ErrorStatusConverterKt {
    public static final Map a = MapsKt.mapOf(TuplesKt.to(1, Reflection.getOrCreateKotlinClass(UnsupportedOperationException.class)), TuplesKt.to(2, Reflection.getOrCreateKotlinClass(UnsupportedOperationException.class)), TuplesKt.to(3, Reflection.getOrCreateKotlinClass(UnsupportedOperationException.class)), TuplesKt.to(4, Reflection.getOrCreateKotlinClass(SecurityException.class)), TuplesKt.to(10000, Reflection.getOrCreateKotlinClass(SecurityException.class)), TuplesKt.to(10001, Reflection.getOrCreateKotlinClass(SecurityException.class)), TuplesKt.to(10002, Reflection.getOrCreateKotlinClass(IllegalArgumentException.class)), TuplesKt.to(Integer.valueOf(ErrorCode.PERMISSION_NOT_DECLARED), Reflection.getOrCreateKotlinClass(SecurityException.class)), TuplesKt.to(Integer.valueOf(ErrorCode.INVALID_PERMISSION_RATIONALE_DECLARATION), Reflection.getOrCreateKotlinClass(SecurityException.class)), TuplesKt.to(Integer.valueOf(ErrorCode.INVALID_UID), Reflection.getOrCreateKotlinClass(RemoteException.class)), TuplesKt.to(Integer.valueOf(ErrorCode.DATABASE_ERROR), Reflection.getOrCreateKotlinClass(IOException.class)), TuplesKt.to(Integer.valueOf(ErrorCode.INTERNAL_ERROR), Reflection.getOrCreateKotlinClass(RemoteException.class)), TuplesKt.to(Integer.valueOf(ErrorCode.CHANGES_TOKEN_OUTDATED), Reflection.getOrCreateKotlinClass(RemoteException.class)), TuplesKt.to(Integer.valueOf(ErrorCode.TRANSACTION_TOO_LARGE), Reflection.getOrCreateKotlinClass(RemoteException.class)));

    @NotNull
    public static final Map<Integer, KClass<? extends Exception>> getErrorCodeExceptionMap() {
        return a;
    }

    @NotNull
    public static final Exception toException(@NotNull ErrorStatus errorStatus) {
        Intrinsics.checkNotNullParameter(errorStatus, "<this>");
        KClass kClass = (KClass) a.get(Integer.valueOf(errorStatus.getErrorCode()));
        return kClass != null ? Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(SecurityException.class)) ? new SecurityException(errorStatus.getErrorMessage()) : Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(RemoteException.class)) ? new RemoteException(errorStatus.getErrorMessage()) : Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(IllegalArgumentException.class)) ? new IllegalArgumentException(errorStatus.getErrorMessage()) : Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(IOException.class)) ? new IOException(errorStatus.getErrorMessage()) : new UnsupportedOperationException(errorStatus.getErrorMessage()) : new UnsupportedOperationException(errorStatus.getErrorMessage());
    }
}
