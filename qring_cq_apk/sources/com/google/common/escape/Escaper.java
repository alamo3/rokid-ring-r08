package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.errorprone.annotations.DoNotMock;

/* JADX INFO: loaded from: classes2.dex */
@DoNotMock("Use Escapers.nullEscaper() or another methods from the *Escapers classes")
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class Escaper {
    public final Function a = new Function() { // from class: com.realsil.sdk.bbpro.k3.a
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return this.a.escape((String) obj);
        }
    };

    public final Function<String, String> asFunction() {
        return this.a;
    }

    public abstract String escape(String str);
}
