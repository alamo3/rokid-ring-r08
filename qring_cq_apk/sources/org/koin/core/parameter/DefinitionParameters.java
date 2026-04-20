package org.koin.core.parameter;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.koin.core.error.NoParameterFoundException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB!\b\u0000\u0012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0002\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0006\u0018\u0001H\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006H\u0086\u0002¢\u0006\u0004\b\r\u0010\fJ\u0016\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0016\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0016\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0016\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u001e\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016R!\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lorg/koin/core/parameter/DefinitionParameters;", "", "", "values", "<init>", "([Ljava/lang/Object;)V", "T", "", "i", "elementAt", "(I)Ljava/lang/Object;", "get", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "size", "()I", "", "isEmpty", "()Z", "isNotEmpty", "a", "[Ljava/lang/Object;", "getValues", "()[Ljava/lang/Object;", "b", "Companion", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class DefinitionParameters {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Object[] values;

    public DefinitionParameters(@NotNull Object... values) {
        Intrinsics.checkParameterIsNotNull(values, "values");
        this.values = values;
    }

    private final <T> T elementAt(int i) throws NoParameterFoundException {
        Object[] objArr = this.values;
        if (objArr.length > i) {
            return (T) objArr[i];
        }
        throw new NoParameterFoundException("Can't get parameter value #" + i + " from " + this);
    }

    public final <T> T component1() {
        return (T) elementAt(0);
    }

    public final <T> T component2() {
        return (T) elementAt(1);
    }

    public final <T> T component3() {
        return (T) elementAt(2);
    }

    public final <T> T component4() {
        return (T) elementAt(3);
    }

    public final <T> T component5() {
        return (T) elementAt(4);
    }

    public final <T> T get(int i) {
        return (T) this.values[i];
    }

    @NotNull
    public final Object[] getValues() {
        return this.values;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final boolean isNotEmpty() {
        return !isEmpty();
    }

    public final int size() {
        return this.values.length;
    }

    private final <T> Object get() {
        for (Object obj : getValues()) {
            Intrinsics.reifiedOperationMarker(3, "T");
            if (obj != null) {
                return obj;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
