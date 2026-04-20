package androidx.health.connect.client.impl.platform.response;

import android.health.connect.datatypes.AggregationType;
import android.health.connect.datatypes.DataOrigin;
import com.realsil.sdk.bbpro.u1.u;
import com.realsil.sdk.bbpro.v1.v;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class ResponseConvertersKt$toSdkResponse$platformDataOriginsGetter$3 extends FunctionReferenceImpl implements Function1<AggregationType<Object>, Set<DataOrigin>> {
    public ResponseConvertersKt$toSdkResponse$platformDataOriginsGetter$3(Object obj) {
        super(1, obj, v.a(), "getDataOrigins", "getDataOrigins(Landroid/health/connect/datatypes/AggregationType;)Ljava/util/Set;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Set<DataOrigin> invoke(AggregationType<Object> aggregationType) {
        return invoke2(u.a(aggregationType));
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Set<DataOrigin> invoke2(AggregationType<Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return com.realsil.sdk.bbpro.q1.u.a(this.receiver).getDataOrigins(p0);
    }
}
